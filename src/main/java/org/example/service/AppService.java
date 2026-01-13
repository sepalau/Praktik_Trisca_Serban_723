package org.example.service;
import org.example.model.*;
import java.util.*;
import java.util.stream.Collectors;

public class AppService {
    public List<Driver> filterActiveDrivers(List<Driver>drivers , String team) {
        return drivers.stream()
                .filter(d -> d.getTeam().equalsIgnoreCase(team))
                .filter(d -> d.getStatus() == DriverStatus.ACTIVE)
                .collect(Collectors.toList());
    }
    public List<Driver> sortDrivers(List<Driver> drivers) {
        return drivers.stream()
                .sorted(Comparator.comparingInt(Driver::getSkillLevel).reversed()
                        .thenComparing(Driver::getName))
                .collect(Collectors.toList());
    }

    public int calculateEventPoints(Event e) {
        int p = e.getBasePoints();
        int d = e.getLap();

        return switch (e.getType()) {
            case OVERTAKE -> p + d;
            case FASTEST_LAP -> p - d;
            case TRACK_LIMITS -> (p * 2) + d;
            case COLLISION -> p + 5;
            case PIT_STOP -> p + 10;
        };
    }

    public List<Map.Entry<String, Integer>> getTop5Drivers(List<Driver> drivers, List<Event> events, List<Penalty> penalties) {
        Map<Integer, Integer> scores = new HashMap<>();

        for (Driver  d : drivers) scores.put(d.getId(), 0);

        for (Event e : events) {
            int computed = calculateEventPoints(e);
            scores.merge(e.getFahrerId(), computed, Integer::sum);
        }

        for (Penalty p : penalties) {
            scores.merge(p.getId(), p.getSeconds(), Integer::sum);
        }

        return drivers.stream()
                .map(t -> Map.entry(t.getName(), scores.getOrDefault(t.getId(), 0)))
                .sorted((e1, e2) -> {
                    int scoreCompare = e2.getValue().compareTo(e1.getValue());
                    if (scoreCompare == 0) {
                        return e1.getKey().compareTo(e2.getKey());
                    }
                    return scoreCompare;
                })
                .limit(5)
                .collect(Collectors.toList());
    }
    public Map<EventType, Long> getEventStats(List<Event> events) {
        return events.stream()
                .collect(Collectors.groupingBy(Event::getType, Collectors.counting()));
    }


}
