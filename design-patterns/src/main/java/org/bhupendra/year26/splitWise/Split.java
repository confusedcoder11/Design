package org.bhupendra.year26.splitWise;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;


@Getter
@AllArgsConstructor
@ToString
public class Split {
    private User user;
    @Setter
    private Double amount;
}
