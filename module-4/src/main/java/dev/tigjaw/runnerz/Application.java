package dev.tigjaw.runnerz;

import java.time.LocalDateTime;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

import dev.tigjaw.runnerz.run.Location;
import dev.tigjaw.runnerz.run.Run;

@SpringBootApplication
public class Application {
	
	private static final Logger log = LoggerFactory.getLogger(Application.class);

	public static void main(String[] args) {
		SpringApplication.run(Application.class, args);
	}

	

	/*
	// using data.sql
	@Bean
	CommandLineRunner runner() {
		return args -> {
			Run run = new Run(
					1,
					"First Run",
					LocalDateTime.now(),
					LocalDateTime.now().plusHours(1),
					5,
					Location.OUTDOOR
			);
			log.info("Run: {}", run);
		};
	}
	*/

	/*
	// using runRepo.create(Run)
	@Bean
	CommandLineRunner runner(RunRepo runRepo) {
		return args -> {
			Run run = new Run(
					1,
					"First Run",
					LocalDateTime.now(),
					LocalDateTime.now().plusHours(1),
					5,
					Location.OUTDOOR
			);
			log.info("Run: {}", run);
			runRepo.create(run); // must delete data.sql.txt for this to run
		};
	}
	*/
}