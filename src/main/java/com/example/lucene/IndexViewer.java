package com.example.lucene;

import org.apache.lucene.document.Document;
import org.apache.lucene.index.DirectoryReader;
import org.apache.lucene.index.IndexReader;
import org.apache.lucene.index.Terms;
import org.apache.lucene.index.TermsEnum;
import org.apache.lucene.store.Directory;
import org.apache.lucene.store.FSDirectory;
import org.apache.lucene.util.BytesRef;

import java.io.IOException;
import java.nio.file.Paths;

/**
 * Simple Index Viewer
 * A command-line tool to view Lucene index contents
 */
public class IndexViewer {
    
    private static final String INDEX_DIR = "index";
    
    public static void main(String[] args) {
        try {
            System.out.println("=== Lucene Index Viewer ===\n");
            
            // Open index
            Directory directory = FSDirectory.open(Paths.get(INDEX_DIR));
            IndexReader reader = DirectoryReader.open(directory);
            
            // Print overview
            printOverview(reader);
            
            // Print documents
            printDocuments(reader);
            
            // Print terms
            printTerms(reader);
            
            reader.close();
            
        } catch (Exception e) {
            System.err.println("Error: " + e.getMessage());
            e.printStackTrace();
        }
    }
    
    /**
     * Print index overview
     */
    private static void printOverview(IndexReader reader) {
        System.out.println("--- Index Overview ---");
        System.out.println("Total Documents: " + reader.numDocs());
        System.out.println("Max Document ID: " + (reader.maxDoc() - 1));
        System.out.println("Deleted Documents: " + (reader.maxDoc() - reader.numDocs()));
        System.out.println();
    }
    
    /**
     * Print all documents
     */
    private static void printDocuments(IndexReader reader) throws IOException {
        System.out.println("--- Documents ---");
        
        for (int i = 0; i < reader.maxDoc(); i++) {
            // Check if document is deleted
            if (reader.hasDeletions()) {
                try {
                    // Try to get document, if it's deleted, it will throw exception
                    Document doc = reader.document(i);
                    printDocument(i, doc);
                } catch (Exception e) {
                    // Document is deleted, skip it
                    continue;
                }
            } else {
                Document doc = reader.document(i);
                printDocument(i, doc);
            }
        }
        System.out.println();
    }
    
    /**
     * Print a single document
     */
    private static void printDocument(int docId, Document doc) {
        System.out.println("\nDocument #" + docId + ":");
        
        // Print all fields
        for (org.apache.lucene.index.IndexableField field : doc.getFields()) {
            String name = field.name();
            String value = field.stringValue();
            if (value != null && value.length() > 100) {
                value = value.substring(0, 100) + "...";
            }
            System.out.println("  " + name + ": " + value);
        }
    }
    
    /**
     * Print terms for each field
     */
    private static void printTerms(IndexReader reader) throws IOException {
        System.out.println("--- Terms (Top 20 per field) ---");
        
        // Get all fields from the first document to determine field names
        // Then use MultiFields to get terms for each field
        java.util.Set<String> fieldNames = new java.util.HashSet<>();
        
        // Collect field names from all documents
        for (int i = 0; i < reader.maxDoc(); i++) {
            try {
                Document doc = reader.document(i);
                for (org.apache.lucene.index.IndexableField field : doc.getFields()) {
                    fieldNames.add(field.name());
                }
            } catch (Exception e) {
                // Skip deleted documents
                continue;
            }
        }
        
        // Get terms for each field
        for (String fieldName : fieldNames) {
            System.out.println("\nField: " + fieldName);
            System.out.println("  Terms:");
            
            try {
                // Use Fields API to get terms
                org.apache.lucene.index.Fields fields = org.apache.lucene.index.MultiFields.getFields(reader);
                if (fields == null) {
                    System.out.println("    (no indexed fields)");
                    continue;
                }
                
                Terms terms = fields.terms(fieldName);
                if (terms == null) {
                    System.out.println("    (no terms - field may not be indexed)");
                    continue;
                }
                
                TermsEnum termsEnum = terms.iterator();
                BytesRef term;
                int count = 0;
                
                while ((term = termsEnum.next()) != null && count < 20) {
                    String termText = term.utf8ToString();
                    long docFreq = termsEnum.docFreq();
                    System.out.println("    " + termText + " (docFreq: " + docFreq + ")");
                    count++;
                }
                
                if (count >= 20) {
                    System.out.println("    ... (showing first 20 terms)");
                }
            } catch (Exception e) {
                System.out.println("    (error reading terms: " + e.getMessage() + ")");
            }
        }
        System.out.println();
    }
}

