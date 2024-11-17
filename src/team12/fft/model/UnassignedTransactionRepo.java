package team12.fft.model;

import java.util.ArrayList;

import team12.fft.datastore.AbstractReader;

//Contributing authors: Hayden Lees

public class UnassignedTransactionRepo extends StoredTransactionRepo{
	private ArrayList<StoredTransaction> unassignedList;
	
	//Contributing authors: Hayden Lees
	public UnassignedTransactionRepo(AbstractReader reader) {
		super(reader);
	}
	// Contributing Author Ian Millican
	public void load() {
		super.load();
		ArrayList<StoredTransaction> temp = super.getList();
		for(StoredTransaction t : temp) {
			if(t.getBuyer() == null) {
				unassignedList.add(t);
			}
		}
	}
	// Contributing Author Ian Millican
	public ArrayList<StoredTransaction> getList() {
		return unassignedList;
	}
	
}
