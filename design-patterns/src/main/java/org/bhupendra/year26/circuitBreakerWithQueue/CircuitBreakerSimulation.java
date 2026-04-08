package org.bhupendra.year26.circuitBreakerWithQueue;

import java.util.HashMap;
import java.util.Map;

public class CircuitBreakerSimulation {
    public static void main(String[] args) throws Exception{

        Map<String, DownstreamConfig> configs = new HashMap<>();

        configs.put(
                "PAYMENTS",
                new DownstreamConfig(
                        3,      // failure threshold
                        3000L,   // backoff (3s)
                        0,      // retries disabled for clarity
                        0L
                )
        );
        CircuitBreakerManager manager = new CircuitBreakerManager(configs);
        ServiceExecutor executor = new ServiceExecutor(manager);
        String service = "PAYMENTS";
        // 🔴 Trigger failures
        for (int i = 1; i <= 5; i++) {
            try {
                System.out.println("\nAttempt " + i);
                executor.executeRequest(service, UnstableService.alwaysFail(),               "xyz",
                        1L);
            } catch (Exception e) {
                System.out.println("❌ Failure recorded");
            }
        }

        // ⛔ Circuit should now be OPEN
        try {
            System.out.println("\nAttempt after circuit OPEN");
            executor.executeRequest(service, UnstableService.alwaysFail(),               "xyz",
                    1L);
        } catch (Exception e) {
            System.out.println("🚫 Blocked by Circuit Breaker");
        }

        // ⏳ Wait for backoff
        System.out.println("\n⏳ Waiting for backoff...");
        Thread.sleep(3500);

        // 🧪 HALF_OPEN trial
        try {
            System.out.println("\nHALF_OPEN trial attempt");
            executor.executeRequest(service, UnstableService.alwaysSucceed(),               "xyz",
                    1L);
            System.out.println("🟢 Circuit CLOSED again");
        } catch (Exception e) {
            System.out.println("🔴 Trial failed → circuit OPEN again");
        }


    }
}
