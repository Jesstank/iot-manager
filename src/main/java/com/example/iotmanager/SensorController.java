package com.example.iotmanager;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import java.util.List;

@RestController // 告诉 Spring：这是一个用来处理浏览器请求的类
public class SensorController {

    @Autowired
    private SensorDataRepository repository; // 呼叫管理员

    // 当你在浏览器访问 http://localhost:8080/api/data 时，执行这个方法
    @GetMapping("/api/data")
    public List<SensorData> getAllData() {
        // 命令管理员：把账本里所有的数据都拿出来！
        return repository.findAll();
    }
}