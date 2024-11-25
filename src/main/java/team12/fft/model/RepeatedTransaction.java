package team12.fft.model;

//Contributing authors: Hayden Lees

public class RepeatedTransaction extends Transaction {
	/**
	 * 
	 */
	private static final long serialVersionUID = 7683106565009944527L;
	private Buyer buyer;
	
	//Contributing authors: Hayden Lees
	public RepeatedTransaction(String date, String desc, Buyer buyer) {
		super(date, desc);
		this.buyer = buyer;
	}
	
	//Contributing authors: Hayden Lees
	public Buyer getBuyer() {
		return buyer;
	}

}
