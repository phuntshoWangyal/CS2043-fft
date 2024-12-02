package team12.fft.model;

//Contributing authors: Hayden Lees
public class StoredTransaction extends Transaction {
	/**
	 * 
	 */
	private static final long serialVersionUID = 2L;
	private Money value;
	private Buyer buyer;
	private Category category;
	
	//Contributing authors: Hayden Lees
	public StoredTransaction(String date, String desc, Money value) {
		super(date, desc);
		this.value = value;
		//ADD RepeatedTransaction auto assigner
		this.buyer = null;
		//ADD Category auto assigner
		this.category = null;
	}
	
	//Contributing authors: Hayden Lees
	public StoredTransaction(String date, String desc, Money value, Buyer buyer, Category category) {
		super(date, desc);
		this.value = value;
		this.buyer = buyer;
		this.category = category;
	}
	
	//Contributing authors: Hayden Lees
	public void setBuyer(Buyer buyer) {
		this.buyer = buyer;
	}
	
	//Contributing authors: Hayden Lees
	public void setCategory(Category category) {
		this.category = category;
	}
	
	//Contributing authors: Hayden Lees
	public Money getValue() {
		return value;
	}
	
	public Money getCredit() {
		if (value.getVal() < 0) {
			return null;
		}
		else {
			return value;
		}
	}
	
	public Money getDebit() {
		if (value.getVal() > 0) {
			return null;
		}
		else {
			String val = String.format("%f", -1*value.getVal());
			return new Money(val);
		}
	}
	
	//Contributing authors: Hayden Lees
	public Buyer getBuyer() {
		return buyer;
	}
	
	//Contributing authors: Hayden Lees
	public boolean hasBuyer() {
		return (buyer != null);
	}
	
	//Contributing authors: Hayden Lees
	public Category getCategory() {
		return category;
	}
	
	//Contributing authors: Hayden Lees
	//Update to the misc category when implemented.
	public boolean hasCategory() {
		return (category != null);
	}
	
	// Contributing Author Ian Millican
	@Override
	public String toString() {
		String str = String.format("%s, %s, %s", super.getDate(),super.getDescription(),value.toString());
		return str;
	}
}
