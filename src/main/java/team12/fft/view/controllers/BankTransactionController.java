import javafx.stage.FileChooser;
import team12.fft.datastore.CsvReader;
import team12.fft.datastore.CsvWriter;
import team12.fft.datastore.ObjectWriter;
import team12.fft.model.BankTransactionRepo;
import team12.fft.view.builders.BankTransactionViewBuilder;

import java.io.File;

// Contributing author: Phuntsho Wangyal Galay
public class BankTransactionController {
    private final BankTransactionViewBuilder viewBuilder; // View Builder to create UI components
    private final BankTransactionRepo transactionRepo; // Central repository for transactions

    public BankTransactionController(BankTransactionViewBuilder viewBuilder, BankTransactionRepo transactionRepo) {
        this.viewBuilder = viewBuilder;
        this.transactionRepo = transactionRepo;

      
        addEventListeners();
    }

    private void addEventListeners() {
        viewBuilder.addUploadButtonListener(this::handleUpload);
//        viewBuilder.addSaveButtonListener(this::handleSave);
    }

    private void handleUpload() {
    File selectedFile = showFileChooser("Select CSV File", false);

    if (selectedFile != null) {
        try {
           
            CsvReader reader = new CsvReader(selectedFile.getAbsolutePath());
            BankTransactionRepo transactionRepo = new BankTransactionRepo(reader);
            transactionRepo.load();

            // // Log transactions 
            // System.out.println("Number of transactions: " + transactionRepo.getList().size());
            // transactionRepo.getList().forEach(System.out::println);

            viewBuilder.updateStatus("CSV file loaded successfully.");
        } catch (Exception ex) {
            ex.printStackTrace();
            viewBuilder.updateStatus("Error loading CSV file: " + ex.getMessage());
        }
    } else {
        viewBuilder.updateStatus("No file selected.");
    }
}


    private void handleSave() {
        File selectedFile = showFileChooser("Save Transactions", true);

        if (selectedFile != null) {
            String filepath = selectedFile.getAbsolutePath();

            try {
                if (filepath.endsWith(".csv")) {
                    saveAsCsv(filepath);
                } else if (filepath.endsWith(".obj")) {
                    saveAsObjectFile(filepath);
                } else {
                    viewBuilder.updateStatus("Unsupported file type. Use .csv or .obj.");
                }
            } catch (Exception ex) {
                ex.printStackTrace();
                viewBuilder.updateStatus("Error saving transactions: " + ex.getMessage());
            }
        } else {
            viewBuilder.updateStatus("No file selected.");
        }
    }

    private void saveAsCsv(String filepath) throws Exception {
        CsvWriter csvWriter = new CsvWriter(filepath);

        if (csvWriter.open()) {
            csvWriter.writeLine("Date,Description,Credit,Debit,Balance");

            for (var transaction : transactionRepo.getList()) {
                String line = String.format("%s,%s,%s,%s,%s",
                        transaction.getDate(),
                        transaction.getDescription(),
                        transaction.getCredit() != null ? transaction.getCredit().toString() : "",
                        transaction.getDebit() != null ? transaction.getDebit().toString() : "",
                        transaction.getBalance() != null ? transaction.getBalance().toString() : ""
                );
                csvWriter.writeLine(line);
            }

            csvWriter.close();
            viewBuilder.updateStatus("Transactions saved to CSV successfully.");
        } else {
            viewBuilder.updateStatus("Failed to open CSV file for writing.");
        }
    }

    private void saveAsObjectFile(String filepath) throws Exception {
        String directory = new File(filepath).getParent() + File.separator;
        String filename = new File(filepath).getName().replace(".obj", "");

        ObjectWriter<Object> objectWriter = new ObjectWriter<>(directory, filename);
        objectWriter.writeThis(transactionRepo.getList());
        objectWriter.close();

        viewBuilder.updateStatus("Transactions saved to object file successfully.");
    }

    private File showFileChooser(String title, boolean save) {
        FileChooser fileChooser = new FileChooser();
        fileChooser.setTitle(title);

        // Add file extension filters
        fileChooser.getExtensionFilters().addAll(
                new FileChooser.ExtensionFilter("CSV Files", "*.csv"),
                new FileChooser.ExtensionFilter("Object Files", "*.obj")
        );

        return save ? fileChooser.showSaveDialog(viewBuilder.getStage()) : fileChooser.showOpenDialog(viewBuilder.getStage());
    }
}
