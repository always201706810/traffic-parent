package org.example;

import org.example.common.Result;
import org.example.utils.DateUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.Map;

@RestController
public class TrafficController {

    @Autowired
    private ViolationService violationService;
    @Autowired
    private DateUtil dateUtil ;
    @GetMapping("/checkone")
//    public String check(String carId) {
//        dateUtil.printDate();
//        return violationService.checkViolation(carId);
//    }
    public Result<String> check() {
        dateUtil.printDate();
        List<Violation> list = violationService.getViolations();
        String carId = list.get(1).carId();
        String type = list.get(1).type();
        return Result.success(violationService.checkViolation(carId, type));
    }

    @GetMapping("/checktarget")
    public Result<List<String>> checkTarget() {
        List<String> list = violationService.getTargetViolations();
        return Result.success(list);
    }

    @GetMapping("/getgrouping")
    public Result<Map<String, Integer>> getGrouping() {
        Map<String, Integer> map = violationService.getGroupViolations();
        return Result.success(map);

    }

}
