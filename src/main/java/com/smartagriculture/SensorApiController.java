package com.smartagriculture;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

import java.util.Map;

@RestController
public class SensorApiController {

    @GetMapping("/api/sensors/latest")
    public Map<String, Object> latest() {
        return SerialSensorReader.latestData;
    }
    @PostMapping("/api/sensors/update")
    public Map<String, Object> update(@RequestBody Map<String, Object> data) {
        SerialSensorReader.latestData.putAll(data);
        return SerialSensorReader.latestData;
    }
}