package dev.tigjaw.runnerz.run;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Repository;

import jakarta.annotation.PostConstruct;

@Repository
public class RunRepo {

	private List<Run> runs = new ArrayList<>();;

	List<Run> findAll() {
		return runs;
	}

	@PostConstruct
	private void init() {
		runs.add(new Run(1, "First Run", LocalDateTime.now(), LocalDateTime.now().plusHours(1), 5, Location.OUTDOOR));
		runs.add(new Run(2, "Second Run", LocalDateTime.now().plusDays(1), LocalDateTime.now().plusDays(1).plusHours(1),
				10, Location.INDOOR));
	}

}