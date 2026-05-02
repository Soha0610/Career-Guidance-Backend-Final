package com.example.demo;

import com.example.demo.model.Career;
import com.example.demo.repository.CareerRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class DataSeeder {

    @Bean
    CommandLineRunner seedCareers(CareerRepository careerRepository) {
        return args -> {
            // Only seed if the table is empty — safe to run on every startup
            if (careerRepository.count() == 0) {
                careerRepository.save(new Career(null,
                    "Software Engineer",
                    "Design, build, and maintain software systems. Work with languages like Java, Python, and JavaScript across web, mobile, and backend platforms."));

                careerRepository.save(new Career(null,
                    "Data Scientist",
                    "Analyse large datasets to uncover insights and build predictive models using tools like Python, R, TensorFlow, and SQL."));

                careerRepository.save(new Career(null,
                    "Cyber Security Analyst",
                    "Protect organisations from digital threats by monitoring systems, conducting vulnerability assessments, and responding to incidents."));

                careerRepository.save(new Career(null,
                    "Cloud Engineer",
                    "Design and manage cloud infrastructure on platforms like AWS, Azure, and GCP. Focus on scalability, reliability, and cost optimisation."));

                System.out.println("✅ Careers seeded successfully.");
            }
        };
    }
}
