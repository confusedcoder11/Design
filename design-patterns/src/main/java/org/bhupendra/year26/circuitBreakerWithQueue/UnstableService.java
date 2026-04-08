package org.bhupendra.year26.circuitBreakerWithQueue;

import java.util.concurrent.Callable;

public class UnstableService {
    public static Callable<String> alwaysFail(){
        return ()->{
            System.out.println("➡️ Calling downstream...");
            throw new RuntimeException("Downstream failure");
        };
    }

    public static Callable<String> alwaysSucceed(){
        return ()->{
            System.out.println("✅ Downstream success");
            return "OK";
        };
    }
}
