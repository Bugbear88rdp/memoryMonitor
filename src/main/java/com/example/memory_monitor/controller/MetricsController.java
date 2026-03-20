package com.example.memory_monitor.controller;

import com.example.memory_monitor.service.MemoryHogService;
import io.micrometer.core.instrument.Counter;
import io.micrometer.core.instrument.MeterRegistry;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api")
public class MetricsController {

    private final MemoryHogService memoryHogService;
    private final Counter customCounter;

    public MetricsController(MemoryHogService memoryHogService, MeterRegistry meterRegistry) {
        this.memoryHogService = memoryHogService;
        this.customCounter = Counter.builder("custom_controller_calls_total")
                .description("Total number of calls to custom controller methods")
                .register(meterRegistry);
    }

    @GetMapping("/success")
    public ResponseEntity<String> success() {
        customCounter.increment();
        return ResponseEntity.ok("OK (200)");
    }

    @GetMapping("/not-found")
    public ResponseEntity<String> notFound() {
        customCounter.increment();
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Not Found (404)");
    }

    @GetMapping("/error")
    public ResponseEntity<String> error() {
        customCounter.increment();
        throw new RuntimeException("Simulated Internal Server Error (500)");
    }

    @PostMapping("/consume-memory")
    public ResponseEntity<String> consumeMemory(@RequestParam(defaultValue = "10") int mb) {
        customCounter.increment();
        memoryHogService.allocateMemory(mb);
        return ResponseEntity.ok("Allocated " + mb + " MB. Total chunks: " + memoryHogService.getAllocatedChunks());
    }
}