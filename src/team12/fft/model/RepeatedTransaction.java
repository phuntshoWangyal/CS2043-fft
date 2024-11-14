package team12.fft.model;

public class RepeatedTransaction extends Transaction {
	
	Buyer buyer;
	Money value;
	
	public RepeatedTransaction(String date, String desc, String amount) {
		super(date, desc);
		value = new Money(amount);
		buyer = null;
	}
	public void setBuyer(Buyer buyer) {
		this.buyer=buyer;
	}

}
