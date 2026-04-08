package org.bhupendra.year26.splitWise;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.ToString;
import org.bhupendra.year26.splitWise.strategy.SplitType;

import java.util.List;

@Getter
@AllArgsConstructor
@ToString
public class Expense {
    String desc;
    User paidBy;
    Double amount;
    List<Split> splits;
    SplitType splitType;
}