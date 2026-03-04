package org.example;

import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Service
public class ViolationService {

    public List<Violation> getViolations() {
        List<Violation> list = List.of(
                new Violation("A123", "Speeding", 200, false),
                new Violation("B456", "Parking", 100, true),
                new Violation("C789", "Speeding", 200, true),
                new Violation("D012", "Speeding", 500, false)
        );
        return list;
    }
    public String checkViolation(String carId, String type) {
        return "车牌" + carId + ", 违规记录:" + type;
    }

    public List<String> getTargetViolations(){
        // 实现逻辑： 找到未缴费的超速车牌
        List<Violation> list = getViolations();
        List<String> targetCarIds = list.stream()
                .filter(violation -> "Speeding".equals(violation.type()) && !violation.isPaid())
                .map(Violation::carId)
                .toList();

        return targetCarIds;
    }

    public Map<String, Integer> getGroupViolations(){
        List<Violation> list = getViolations();
        Map<String, Integer> stats = list.stream()
                .collect(Collectors.groupingBy(
                        Violation::type,
                        Collectors.summingInt(Violation::fine)
                ));
        return stats;


    }
}


