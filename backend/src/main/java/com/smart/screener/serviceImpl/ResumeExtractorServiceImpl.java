package com.smart.screener.serviceImpl;

import com.smart.screener.dto.CandidateExtractDto;
import com.smart.screener.service.ResumeExtractorService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.util.*;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

@Service
public class ResumeExtractorServiceImpl implements ResumeExtractorService {

    private static final Logger log = LoggerFactory.getLogger(ResumeExtractorServiceImpl.class);

    private static final List<String> COMPREHENSIVE_SKILL_DICTIONARY = List.of(
            // Languages
            "Java", "Python", "JavaScript", "TypeScript", "C++", "C#", "Go", "Rust", "Kotlin", "Swift", "PHP", "Ruby", "SQL", "HTML", "CSS", "Bash", "R",
            // Frontend
            "React", "React.js", "Vue", "Vue.js", "Angular", "Next.js", "Redux", "Context API", "Tailwind CSS", "Bootstrap", "Webpack", "Vite", "Axios", "GraphQL", "Sass",
            // Backend & Frameworks
            "Spring", "Spring Boot", "Hibernate", "JPA", "Node.js", "Express", "NestJS", "Django", "Flask", "FastAPI", "ASP.NET", "Ruby on Rails", "REST API", "Microservices",
            // Cloud & DevOps
            "AWS", "Amazon Web Services", "Azure", "GCP", "Google Cloud", "Docker", "Kubernetes", "CI/CD", "GitHub Actions", "Jenkins", "Terraform", "Linux",
            // Databases & Messaging
            "MySQL", "PostgreSQL", "MongoDB", "Redis", "Elasticsearch", "Kafka", "RabbitMQ", "Oracle", "SQLite",
            // AI & Data Science
            "Machine Learning", "Deep Learning", "TensorFlow", "PyTorch", "NLP", "LLM", "Generative AI", "Pandas", "NumPy", "Scikit-Learn", "OpenCV",
            // Testing & Tools
            "JUnit", "Mockito", "Jest", "Cypress", "Selenium", "Git", "Maven", "Gradle", "Postman", "Swagger", "Jira", "Agile", "Scrum"
    );

    private static final Pattern EMAIL_PATTERN = Pattern.compile("[a-zA-Z0-9_.+-]+@[a-zA-Z0-9-]+\\.[a-zA-Z0-9-.]+");
    private static final Pattern PHONE_PATTERN = Pattern.compile("(\\+?\\d{1,3}[-.\\s]?)?\\(?\\d{3}\\)?[-.\\s]?\\d{3}[-.\\s]?\\d{4}");

    @Override
    public CandidateExtractDto extractStructuredData(String rawText, String fallbackFileName) {
        if (rawText == null || rawText.trim().isEmpty()) {
            return CandidateExtractDto.builder()
                    .candidateName(formatFallbackName(fallbackFileName))
                    .email("")
                    .phone("")
                    .skills(Collections.emptyList())
                    .experience(Collections.emptyList())
                    .education(Collections.emptyList())
                    .rawText("")
                    .build();
        }

        String candidateName = extractCandidateName(rawText, fallbackFileName);
        String email = extractRegex(rawText, EMAIL_PATTERN);
        String phone = extractRegex(rawText, PHONE_PATTERN);

        List<String> skills = extractSkills(rawText);
        List<String> experience = extractSection(rawText, "(?i)(experience|employment|work history|professional background|work experience)");
        List<String> education = extractSection(rawText, "(?i)(education|academic background|qualification|academic qualification|degrees)");

        log.info("Extracted structured data for {}: {} skills, {} exp items, {} edu items",
                candidateName, skills.size(), experience.size(), education.size());

        return CandidateExtractDto.builder()
                .candidateName(candidateName)
                .email(email)
                .phone(phone)
                .skills(skills)
                .experience(experience)
                .education(education)
                .rawText(rawText)
                .build();
    }

    private String extractCandidateName(String text, String fallbackFileName) {
        String[] lines = text.split("\\r?\\n");
        for (String line : lines) {
            String trimmed = line.trim();
            // Look for first non-empty line that looks like a name (2 to 4 words, no special chars/emails/headers)
            if (trimmed.length() >= 3 && trimmed.length() <= 40
                    && !trimmed.contains("@") && !trimmed.contains("http") && !trimmed.contains(":")
                    && !Pattern.compile("(?i)^(resume|curriculum vitae|cv|page|profile|summary|skills|experience)$").matcher(trimmed).matches()) {
                String[] words = trimmed.split("\\s+");
                if (words.length >= 2 && words.length <= 4) {
                    return trimmed;
                }
            }
        }
        return formatFallbackName(fallbackFileName);
    }

    private String formatFallbackName(String fileName) {
        if (fileName == null || fileName.isEmpty()) return "Unknown Candidate";
        String clean = fileName.replaceAll("(?i)\\.(pdf|txt|md)$", "")
                .replace("_", " ")
                .replace("-", " ")
                .replaceAll("(?i)\\bresume\\b", "")
                .replaceAll("(?i)\\bcandidate\\b", "")
                .trim();
        if (clean.isEmpty()) return "Candidate";
        return Arrays.stream(clean.split("\\s+"))
                .filter(s -> !s.isEmpty())
                .map(s -> Character.toUpperCase(s.charAt(0)) + (s.length() > 1 ? s.substring(1) : ""))
                .reduce((a, b) -> a + " " + b)
                .orElse("Candidate");
    }

    private String extractRegex(String text, Pattern pattern) {
        Matcher matcher = pattern.matcher(text);
        if (matcher.find()) {
            return matcher.group();
        }
        return "";
    }

    private List<String> extractSkills(String text) {
        Set<String> matched = new LinkedHashSet<>();
        for (String skill : COMPREHENSIVE_SKILL_DICTIONARY) {
            Pattern p = Pattern.compile("(?i)\\b" + Pattern.quote(skill) + "\\b");
            if (p.matcher(text).find()) {
                matched.add(skill);
            }
        }
        return new ArrayList<>(matched);
    }

    private List<String> extractSection(String text, String headerRegex) {
        List<String> entries = new ArrayList<>();
        String[] lines = text.split("\\r?\\n");
        boolean inside = false;
        int collected = 0;

        for (String rawLine : lines) {
            String line = rawLine.trim();
            if (line.isEmpty()) continue;

            if (Pattern.compile(headerRegex).matcher(line).find() && line.length() < 50) {
                inside = true;
                continue;
            }

            if (inside) {
                // Terminate if we encounter another major section header
                if (Pattern.compile("(?i)^(skills|technical skills|experience|education|projects|certifications|awards|languages|references)$").matcher(line).find()) {
                    break;
                }
                entries.add(line);
                collected++;
                if (collected >= 8) break; // Keep top 8 relevant lines
            }
        }
        return entries;
    }
}
