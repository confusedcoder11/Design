package org.bhupendra.lld.coffeeVendingMachine;

import lombok.Getter;

import java.util.Map;


@Getter
public class CoffeeRecipe {
    private String coffeeName;
    private Integer coffeePrice;
    private Map<String, Integer> ingredients;

    public CoffeeRecipe(String coffeeName,Integer coffeePrice, Map<String, Integer> ingredients) {
        this.coffeeName = coffeeName;
        this.coffeePrice=coffeePrice;
        this.ingredients = ingredients;
    }

}
