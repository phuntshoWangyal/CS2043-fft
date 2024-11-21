package main.java.team12.fft.model;

// CategoryDAO.java 
// Contributing author: Nyidha Yoezer 
/**
Data Access Layer (CategoryDAO):

saveCategories writes all categories to categories.txt.
loadCategories reads the file and reconstructs each Category.
addCategory checks if a category already exists before adding it and saving the updated list.

*/

import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class CategoryDAO {
    private static final String FILE_NAME = "categories.txt";

    // Save categories to file
    // Contributing author: Nyidha Yoezer 
    public void saveCategories(List<Category> categories) {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(FILE_NAME))) {
            for (Category category : categories) {
                writer.write(category.getName());
                writer.newLine();
            }
        } catch (IOException e) {
            System.out.println("Error saving categories: " + e.getMessage());
        }
    }

    // Load categories from file
    // Contributing author: Nyidha Yoezer 
    public List<Category> loadCategories() {
        List<Category> categories = new ArrayList<>();
        try (BufferedReader reader = new BufferedReader(new FileReader(FILE_NAME))) {
            String line;
            while ((line = reader.readLine()) != null) {
                categories.add(new Category(line));
            }
        } catch (FileNotFoundException e) {
            System.out.println("Category file not found. A new one will be created on save.");
        } catch (IOException e) {
            System.out.println("Error loading categories: " + e.getMessage());
        }
        return categories;
    }

    // Add a new category
    // Contributing author: Nyidha Yoezer 
    public void addCategory(Category category, List<Category> categories) {
        if (!categories.contains(category)) {
            categories.add(category);
            saveCategories(categories);  // Save after adding a new category
        } else {
            System.out.println("Category already exists.");
        }
    }

}
