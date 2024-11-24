package main.java.team12.fft.view.controllers;

import main.java.team12.fft.datastore.CsvReader;
import main.java.team12.fft.datastore.CsvWriter;
import main.java.team12.fft.datastore.ObjectWriter;
import main.java.team12.fft.model.BankTransaction;
import main.java.team12.fft.model.BankTransactionRepo;
import main.java.team12.fft.view.builders.BankTransactionView;

import java.io.File;
import java.io.FileOutputStream;
import java.io.ObjectOutputStream;
import java.util.ArrayList;

//Contributing author Phuntsho Wangyal Galay
public class BankTransactionController {
    private BankTransactionView view;
    private ArrayList<BankTransaction> transactions;

    public BankTransactionController(BankTransactionView view, ArrayList<BankTransaction> transactions) {
        this.view = view;
        this.transactions = transactions != null ? transactions : new ArrayList<>();

        // Add button event listeners
        this.view.addUploadButtonListener(this::handleUpload);
        this.view.addSaveButtonListener(this::handleSave);
    }

    private void handleUpload() {
        File file = view.showFileChooser("Select CSV File", false);

        if (file != null) {
            try {
                // Use CsvReader and BankTransactionRepo to load transactions
                CsvReader reader = new CsvReader(file.getAbsolutePath());
                BankTransactionRepo repo = new BankTransactionRepo(reader);
                repo.load(); // Load transactions into the repository

                // Update transactions list
                transactions.clear();
                transactions.addAll(repo.getList());
                
                //to check
                System.out.println("Number of transactions: " + transactions.size());
                for (BankTransaction transaction : transactions) {
                    System.out.println(transaction); // Ensure this outputs the correct transaction data
                }

                
                view.updateStatus("CSV file loaded successfully.");
            } catch (Exception ex) {
                ex.printStackTrace();
                view.updateStatus("Error loading CSV file: " + ex.getMessage());
            }
        } else {
            view.updateStatus("No file selected.");
        }
    }

    private void handleSave() {
        File file = view.showFileChooser("Save Transactions", true);

        if (file != null) {
            String filepath = file.getAbsolutePath();
            try {
                if (filepath.endsWith(".csv")) {
                    // Save as CSV
                    CsvWriter csvWriter = new CsvWriter(filepath);
                    if (csvWriter.open()) {
                      
                        csvWriter.writeLine("Date,Description,Credit,Debit,Balance");

                 
                        for (BankTransaction transaction : transactions) {
                            String line = String.format("%s,%s,%s,%s,%s",
                                    transaction.getDate(),
                                    transaction.getDescription(),
                                    transaction.getCredit() != null ? transaction.getCredit().toString() : "",
                                    transaction.getDebit() != null ? transaction.getDebit().toString() : "",
                                    transaction.getBalance() != null ? transaction.getBalance().toString() : "");
                            csvWriter.writeLine(line);
                        }
                        csvWriter.close();
                        view.updateStatus("Transactions saved to CSV successfully.");
                    } else {
                        view.updateStatus("Failed to open CSV file for writing.");
                    }
                } else if (filepath.endsWith(".obj")) {
                    // Save as Object File
                    String directory = file.getParent() + File.separator;
                    String filename = file.getName().replace(".obj", "");

                    ObjectWriter<ArrayList<BankTransaction>> objectWriter = new ObjectWriter<>(directory, filename);
                    objectWriter.writeThis(transactions); // Serialize the entire transactions list
                    objectWriter.close();

                    view.updateStatus("Transactions saved to object file successfully.");
                } else {
                    view.updateStatus("Unsupported file type. Use .csv or .obj.");
                }
            } catch (Exception ex) {
                ex.printStackTrace();
                view.updateStatus("Error saving transactions: " + ex.getMessage());
            }
        } else {
            view.updateStatus("No file selected.");
        }
    }






}
