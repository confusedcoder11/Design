package org.bhupendra.year26.circuitBreaker;

import java.util.HashMap;
import java.util.Map;

public class Main {
    public static void main(String[] args) throws Exception {
        Map<String, DownstreamConfig> configs =  new HashMap<>();

        configs.put("PAYMENTS",
                new DownstreamConfig(3,5000L,2,100L));

        configs.put("AUDIT",
                new DownstreamConfig(3,5000L,1,50L));

        CircuitBreakerManager cbManager= new CircuitBreakerManager(configs);

        ServiceExecutor executor = new ServiceExecutor(cbManager);

        String response = executor.executeRequest("PAYMENTS",
                ()-> {
                    if(Math.random()<0.7){
                        throw new RuntimeException("Payment Service failed");
                    }
                    return "SUCCESS";
                }
        );

        System.out.println(response);

    }
}
