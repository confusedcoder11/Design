package org.bhupendra.year26.splitWise.strategy;

public class SplitStrategyFactory {
    public static SplitStrategy getSplitStrategy(SplitType type){
        return switch(type){
            case EQUAL -> new EqualSplitStrategy();
            case PERCENTAGE -> new PercentageSplitStrategy();
        };
    }
}
