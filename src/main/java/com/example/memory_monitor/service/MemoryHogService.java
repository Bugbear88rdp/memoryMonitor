package com.example.memory_monitor.service;

import org.springframework.stereotype.Service;
import java.util.ArrayList;
import java.util.List;

@Service
public class MemoryHogService {
    private final List<byte[]> memoryHog = new ArrayList<>();

    public void allocateMemory(int mb) {
        byte[] chunk = new byte[mb * 1024 * 1024];
        memoryHog.add(chunk);
    }

    public int getAllocatedChunks() {
        return memoryHog.size();
    }
}