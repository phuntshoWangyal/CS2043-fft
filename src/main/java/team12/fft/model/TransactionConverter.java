package team12.fft.model;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.regex.*;

public class TransactionConverter {
	private final ArrayList<BankTransaction> rawIn;
	private final ArrayList<Category> categories;
	private final ArrayList<RepeatedTransaction> repeats;
	
	//USING BankTransactionRepo.getList() with it using the Bank given Bank Statement as Excel/Csv file (New not converted BankTransaction)
	//USING CategoryWorker.getList() after it is initialized in main.
	//USING RepeatedTransactionWorker.getList() after it is initialized in main.
	public TransactionConverter(ArrayList<BankTransaction> rawIn, ArrayList<Category> categories, ArrayList<RepeatedTransaction> repeats) {
		this.rawIn = rawIn;
		this.categories = categories;
		this.repeats = repeats;
	}
	
	public ArrayList<StoredTransaction> convert() {
		ArrayList<StoredTransaction> ret = new ArrayList<StoredTransaction>();
		for (BankTransaction bankT : rawIn) {
			String desc = bankT.getDescription();
			String date = bankT.getDate().toString();
			float val = (bankT.getCredit() == null) ? -1*bankT.getDebit().getVal() : bankT.getCredit().getVal();
			Money value = new Money(String.format("%f", val));
			StoredTransaction storedT = new StoredTransaction(desc, date, value);
			storedT.setCategory(getCategoryFromDesc(desc));
			storedT.setBuyer(getBuyerFromDesc(desc));
			ret.add(storedT);
		}
		return ret;
	}
	
	public Category getCategoryFromDesc(String desc) {
		HashMap<String, Integer> allKeywords = Category.getAllKeywords();
		int id = -1;
		for (String keyword : allKeywords.keySet()) {
			Pattern p = Pattern.compile(keyword);
			Matcher m = p.matcher(desc);
			if (m.matches()) {
				id = allKeywords.get(keyword).intValue();
				break;
			}
		}
		if (id == -1) {
			return null; //null is the misc
		}
		else {
			for (Category category: categories) {
				if (category.getID() == id) {
					return category;
				}			
			}
			return null;
		}
	}
	
	public Buyer getBuyerFromDesc(String desc) {
		for (RepeatedTransaction r : repeats) {
			String descOfRepeat = r.getDescription();
			if (descOfRepeat != desc) {
				continue;
			}
			return r.getBuyer();
		}
		return null; //Not found in RepeatedTransactions
	}
}
