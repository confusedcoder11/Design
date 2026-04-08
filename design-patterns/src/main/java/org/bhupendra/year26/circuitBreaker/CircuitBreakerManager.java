package org.bhupendra.year26.circuitBreaker;

import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

public class CircuitBreakerManager {
    private final ConcurrentHashMap<String, CircuitBreaker> breakers= new ConcurrentHashMap<>();
    private final Map<String , DownstreamConfig> configs;

    public CircuitBreakerManager(Map<String, DownstreamConfig> configs) {
        this.configs = configs;
    }

    public CircuitBreaker getBreaker(String service){
        return breakers.computeIfAbsent(service, s->{
             DownstreamConfig config = configs.get(s);
             if (config == null) {
                 throw new IllegalArgumentException("No config for service: " + s);
             }
             return new CircuitBreaker(config.getFailureThreshold(),config.getBackOffMillis());
        });
    }

    public DownstreamConfig getConfig(String service){
        return configs.getOrDefault(service,null);
    }
}
