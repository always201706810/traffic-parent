package org.example.utils;

import org.springframework.stereotype.Component;

import java.text.SimpleDateFormat;
import java.time.LocalDateTime;


@Component
public class DateUtil {
    public void printDate() {
        System.out.println("当前的时间：" + LocalDateTime.now());
    }
}
