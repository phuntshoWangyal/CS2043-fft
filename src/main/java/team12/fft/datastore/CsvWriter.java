package main.java.team12.fft.datastore;

import java.io.FileWriter;
import java.io.IOException;

public class CsvWriter extends AbstractWriter {
    private FileWriter writer;

    public CsvWriter(String filepath) {
        super(filepath);
    }
    
    //contributing author Phuntsho Wangyal Galay
    @Override
    public boolean open() {
        try {
            writer = new FileWriter(getFilePath());
            isOpen = true;
        } catch (IOException e) {
            e.printStackTrace();
            isOpen = false;
        }
        return isOpen;
    }

    @Override
    public boolean close() {
        try {
            if (writer != null) {
                writer.flush(); 
                writer.close();
            }
            isOpen = false;
        } catch (IOException e) {
            e.printStackTrace();
        }
        return !isOpen;
    }
    
    //contributing author Phuntsho Wangyal Galay
    public void writeLine(String line) throws IOException {
        if (isOpen && writer != null) {
            writer.write(line + "\n");
        } else {
            throw new IOException("CsvWriter is not open.");
        }
    }
}
