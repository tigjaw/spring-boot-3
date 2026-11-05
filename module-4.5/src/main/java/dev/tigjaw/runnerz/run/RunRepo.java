package dev.tigjaw.runnerz.run;

import org.springframework.data.repository.ListCrudRepository;

import java.util.List;

public interface RunRepo extends ListCrudRepository<Run, Integer> {

    //@Query("SELECT * FROM run WHERE location = :location")
    List<Run> findAllByLocation(String location);
}