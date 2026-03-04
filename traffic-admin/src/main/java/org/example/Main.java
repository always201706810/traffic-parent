package org.example;

import org.example.utils.DateUtil;
import org.springframework.beans.factory.annotation.Autowired;

import java.util.*;
import java.util.stream.Collectors;

public class Main {
    // 这就是 Record，是不是超级简单？
    record User(Integer id, String name) {}
    @Autowired
    DateUtil dateUtil;
    public static void main(String[] args) {
        List<User> list = Arrays.asList(
                new User(1, "张三"),
                new User(2, "李四"),
                new User(1, "王五") // 注意这里 ID 和张三重复了
        );

        // 所谓的 Stream 逻辑：把 List 转成 Map，如果 ID 重复，就用后面那个人的名字
        Map<Integer, String> map = list.stream()
                .collect(Collectors.toMap(
                        User::id,
                        User::name,
                        (oldValue, newValue) -> newValue // 处理 Key 重复的逻辑
                ));

        System.out.println(map);

        // 预想结果：{1=王五, 2=李四}
    }
}
