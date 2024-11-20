package main.java.team12.fft.model;

import java.io.Serializable;
import java.math.BigDecimal;

// Contributing authors are Ian Millican and Phuntsho Wangyal Galay
public class Money implements Comparable<Money>, Serializable {

    private static final long serialVersionUID = 1L;

    private BigDecimal value;

    public Money(String valIn) {
        value = new BigDecimal(valIn);
    }

    @Override
    public int compareTo(Money valIn) {
        BigDecimal newVal = valIn.value;
        return value.compareTo(newVal);
    }

    public float getVal() {
        return value.floatValue();
    }

    public float add(String val1, String val2) {
        BigDecimal sum = new BigDecimal(val1);
        BigDecimal newVal = new BigDecimal(val2);
        sum = sum.add(newVal); // Fix to actually update the sum
        return sum.floatValue();
    }

    @Override
    public String toString() {
        return String.format("$%.2f", value.doubleValue());
    }
}
