package org.bhupendra.year26.busbookingsystem;

import java.util.List;

class SearchService {
    public Bus search(List<Bus> buses, String src, String dest) {
        return buses.stream()
                .filter(b -> b.matches(src, dest))
                .findFirst()
                .orElse(null);
    }
}

