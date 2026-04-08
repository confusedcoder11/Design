package org.bhupendra.year26.uberSimple.v2;

import lombok.Getter;
import lombok.ToString;

@Getter
@ToString
public abstract class User {
    private String id;
    private String name;

    User(String id,String name){
        this.id=id;
        this.name=name;
    }
}


