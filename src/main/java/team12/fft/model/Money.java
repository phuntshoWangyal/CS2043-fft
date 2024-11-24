package main.java.team12.fft.model;
import java.math.BigDecimal;

//Contributing authors are Ian Millican and Phuntsho Wangyal Galay
public class Money implements Comparable<Money> {
	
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
		sum.add(newVal);
		return sum.floatValue();
	}
	
	@Override
	public String toString() {
		return String.format("$%.2f", value.doubleValue());
	}

}
