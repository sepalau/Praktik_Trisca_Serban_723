package org.example.repository;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.example.model.*;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.List;
import java.util.Map;

public class AppRepository {
    private final ObjectMapper mapper = new ObjectMapper();

    public List<Event> readEvents(String filename) throws IOException {
        return mapper.readValue(new File(filename), new TypeReference<List<Event>>(){});
    }
    public List<Penalty> readPenalties(String filename) throws IOException {
        return mapper.readValue(new File(filename), new TypeReference<List<Penalty>>(){});
    }
    public List<Driver> readDrivers(String filename) throws IOException {
        return mapper.readValue(new File(filename), new TypeReference<List<Driver>>(){});
    }
    public void writeDriversToFile(String filename, List<Driver> drivers) throws IOException {
        List<String> lines = drivers.stream().map(Driver::toString).toList();
        Files.write(Paths.get(filename), lines);
    }
    public void writeReport(String filename, Map<EventType, Long> stats) throws IOException {
        List<String> lines = stats.entrySet().stream()
                .map(e -> e.getKey() + " -> " + e.getValue())
                .toList();
        Files.write(Paths.get(filename), lines);
    }
}
