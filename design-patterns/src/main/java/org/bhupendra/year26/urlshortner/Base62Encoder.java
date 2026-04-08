package org.bhupendra.year26.urlshortner;

public class Base62Encoder {
    private final String BASE62;

    public Base62Encoder() {
        this.BASE62 = "0123456789abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ";
    }

    public String encode(long value){
        StringBuilder sb = new StringBuilder();
        while(value>0){
            sb.append(BASE62.charAt((int) (value%BASE62.length())));
            value/=BASE62.length();
        }
        return sb.toString();
    }
}
