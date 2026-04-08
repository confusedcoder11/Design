package org.bhupendra.year26.catalogSystemSwiggy;

import lombok.Getter;

import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Menu {
    @Getter
    private String version;
    private Map<String, MenuItem> items;

    public Menu(String version, List<MenuItem> items) {
        this.version=version;
        this.items=new HashMap<>();

        for(MenuItem item : items){
            this.items.put(item.getItemId(),item);
        }
    }


    public Collection<MenuItem> getAllItems(){
        return items.values();
    }

    public MenuItem getItem(String itemId){
        return items.getOrDefault(itemId,null);
    }
}
