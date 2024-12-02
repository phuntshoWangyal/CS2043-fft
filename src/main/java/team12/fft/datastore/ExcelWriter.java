package team12.fft.datastore;

public class ExcelWriter extends AbstractWriter {

	public ExcelWriter(String filepath) {
		super(filepath);
	}

	@Override
	public boolean open() {
		return false;
	}

	@Override
	public boolean close() {
		return false;
	}

}
