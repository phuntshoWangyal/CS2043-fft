package main.java.team12.fft.datastore;

import java.io.IOException;
import java.util.Iterator;

import org.apache.poi.openxml4j.opc.OPCPackage;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.CellType;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

//Contributing authors: Hayden Lees

public class ExcelReader extends AbstractReader {
	private XSSFWorkbook wb;
	private static final String[] TYPES = {"xlsx"};
	private int curRow;
	private int curSheet;
	
	//Contributing authors: Hayden Lees
	public ExcelReader(String filepath) throws IOException {
		super(filepath, TYPES);
	}
	
	//Contributing authors: Hayden Lees
	@Override
	public boolean open() {
		try {
			OPCPackage pkg = OPCPackage.open(super.getFilePath());
			wb = new XSSFWorkbook(pkg);
			curRow = 0;
			curSheet = 0;
			super.isOpen = true;
		} catch (Exception e) {
			e.printStackTrace();
		}
		return super.isOpen();
	}
	
	//Contributing authors: Hayden Lees
	@Override
	public boolean close() {
		try {
			wb.close();
			super.isOpen = false;
		} catch (IOException e) {
			e.printStackTrace();
		}
		return !super.isOpen();
	}
	
	//Contributing authors: Hayden Lees
	public int getSheetQty() {
		if (!super.isOpen) {
			return -1;
		}
		return wb.getNumberOfSheets();
	}
	
	//Contributing authors: Hayden Lees
	public int getRowQty(int sheetNum) {
		if (!super.isOpen) {
			return -1;
		}
		return wb.getSheetAt(sheetNum).getLastRowNum();
	}
	
	//Contributing authors: Hayden Lees
	public int getSheetQty(int sheetNum) {
		if (!super.isOpen) {
			return -1;
		}
		return wb.getNumberOfSheets();
	}
	
	//Contributing authors: Hayden Lees
	private String stringifyCell(Cell c) {
		switch (c.getCellType()) {
		case CellType.STRING:
			return c.getStringCellValue();
		case CellType.NUMERIC:
			return String.format("%.2f", c.getNumericCellValue());
		default:
			return "";
		}
	}
	
	//Contributing authors: Hayden Lees
	public String getRowString(int sheetNum, int rowNum) {
		if (!super.isOpen) {
			return null;
		}
		XSSFSheet sheet = wb.getSheetAt(sheetNum);
		Row row = sheet.getRow(rowNum); 
		Iterator<Cell> cellIterator = row.cellIterator(); 
		String toReturn = "";
		while (cellIterator.hasNext()) {  
			Cell cell = cellIterator.next();
			String cellString = this.stringifyCell(cell);
            toReturn += (toReturn == "") ? cellString: String.format("|%s", cellString);
        }
		return toReturn;
	}
	
	//Contributing authors: Hayden Lees
	public String getSheetString(int sheetNum) {
		if (!super.isOpen) {
			return null;
		}
		XSSFSheet sheet = wb.getSheetAt(sheetNum);
		Iterator<Row> rows = sheet.iterator();
		String toReturn = "";
		while (rows.hasNext()) {
			Row row = rows.next();
			Iterator<Cell> cellIterator = row.cellIterator(); 
			while (cellIterator.hasNext()) {  
				Cell cell = cellIterator.next();
				String cellString = this.stringifyCell(cell);
	            toReturn += (toReturn == "") ? cellString: String.format("|%s", cellString);
	        }
			toReturn += "\n";
		}
		return toReturn;
	}
	
	//Contributing authors: Hayden Lees
	public String getColumnString(int sheetNum, int colNum) {
		if (!super.isOpen) {
			return null;
		}
		XSSFSheet sheet = wb.getSheetAt(sheetNum);
		Iterator<Row> rows = sheet.iterator();
		String toReturn = "";
		while (rows.hasNext()) {
			Row row = rows.next();
			Cell cell = row.getCell(colNum);
			String cellString = this.stringifyCell(cell);
			toReturn += (toReturn == "") ? cellString: String.format("|%s", cellString);
		}
		return toReturn;
	}

	@Override
	public String getNextLine() {
		if (curRow > this.getRowQty(curSheet)) {
			curSheet++;
			if (curSheet > this.getSheetQty()) {
				super.endOfFileReached = true;
				return null;
			}
			curRow = 0;
		}
		String toReturn = this.getRowString(curSheet, curRow);
		curRow++;
		return toReturn;
	}
}
