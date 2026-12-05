package com.smartagriculture;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
public class SensorApiController {

    @GetMapping("/api/sensors/latest")
    public Map<String, Object> latest() {
        return SerialSensorReader.latestData;
    }
}