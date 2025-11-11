package com.example.lucene;

import org.apache.lucene.analysis.Analyzer;
import org.apache.lucene.analysis.standard.StandardAnalyzer;
import org.apache.lucene.document.Document;
import org.apache.lucene.document.Field;
import org.apache.lucene.document.StringField;
import org.apache.lucene.document.TextField;
import org.apache.lucene.index.DirectoryReader;
import org.apache.lucene.index.IndexWriter;
import org.apache.lucene.index.IndexWriterConfig;
import org.apache.lucene.queryparser.classic.ParseException;
import org.apache.lucene.queryparser.classic.QueryParser;
import org.apache.lucene.search.IndexSearcher;
import org.apache.lucene.search.Query;
import org.apache.lucene.search.ScoreDoc;
import org.apache.lucene.search.TopDocs;
import org.apache.lucene.store.Directory;
import org.apache.lucene.store.FSDirectory;

import java.io.IOException;
import java.nio.file.Paths;

/**
 * Simple Lucene Demo
 * Demonstrates basic indexing and searching functionality
 */
public class SimpleLuceneDemo {
    
    private static final String INDEX_DIR = "index";
    private static final String FIELD_CONTENT = "content";
    private static final String FIELD_TITLE = "title";
    
    public static void main(String[] args) {
        try {
            // Create index
            System.out.println("=== Creating Index ===");
            createIndex();
            
            // Search
            System.out.println("\n=== Searching ===");
            search("Java programming");
            search("database");
            search("machine learning");
            
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    
    /**
     * Create index with sample documents
     */
    private static void createIndex() throws IOException {
        // Create analyzer for text processing
        Analyzer analyzer = new StandardAnalyzer();
        
        // Create index writer configuration
        IndexWriterConfig config = new IndexWriterConfig(analyzer);
        
        // Create directory for index storage
        Directory directory = FSDirectory.open(Paths.get(INDEX_DIR));
        IndexWriter writer = new IndexWriter(directory, config);
        
        // Add sample documents
        addDocument(writer, "1", "Introduction to Java Programming", 
                   "Java is a popular programming language used for building enterprise applications.");
        addDocument(writer, "2", "Database Management Systems", 
                   "Databases are essential for storing and managing large amounts of data efficiently.");
        addDocument(writer, "3", "Machine Learning Basics", 
                   "Machine learning is a subset of artificial intelligence that enables systems to learn from data.");
        addDocument(writer, "4", "Advanced Java Concepts", 
                   "Advanced Java topics include multithreading, networking, and database connectivity.");
        addDocument(writer, "5", "SQL Database Queries", 
                   "SQL is a standard language for querying and manipulating relational databases.");
        
        // Commit and close
        writer.commit();
        writer.close();
        
        System.out.println("Index created successfully with 5 documents");
    }
    
    /**
     * Add a document to the index
     */
    private static void addDocument(IndexWriter writer, String id, String title, String content) 
            throws IOException {
        Document doc = new Document();
        
        // StringField: stored but not analyzed (for exact matching)
        doc.add(new StringField("id", id, Field.Store.YES));
        
        // TextField: stored and analyzed (for full-text search)
        doc.add(new TextField(FIELD_TITLE, title, Field.Store.YES));
        doc.add(new TextField(FIELD_CONTENT, content, Field.Store.YES));
        
        writer.addDocument(doc);
    }
    
    /**
     * Search the index
     */
    private static void search(String queryString) throws IOException, ParseException {
        // Open index directory
        Directory directory = FSDirectory.open(Paths.get(INDEX_DIR));
        DirectoryReader reader = DirectoryReader.open(directory);
        IndexSearcher searcher = new IndexSearcher(reader);
        
        // Create analyzer (must match the one used for indexing)
        Analyzer analyzer = new StandardAnalyzer();
        
        // Create query parser
        QueryParser parser = new QueryParser(FIELD_CONTENT, analyzer);
        Query query = parser.parse(queryString);
        
        // Execute search (top 10 results)
        TopDocs results = searcher.search(query, 10);
        ScoreDoc[] hits = results.scoreDocs;
        
        System.out.println("\nQuery: \"" + queryString + "\"");
        System.out.println("Found " + results.totalHits + " document(s):");
        
        // Display results
        for (int i = 0; i < hits.length; i++) {
            Document doc = searcher.doc(hits[i].doc);
            System.out.println((i + 1) + ". Score: " + hits[i].score);
            System.out.println("   Title: " + doc.get(FIELD_TITLE));
            System.out.println("   Content: " + doc.get(FIELD_CONTENT).substring(0, 
                    Math.min(80, doc.get(FIELD_CONTENT).length())) + "...");
        }
        
        reader.close();
    }
}

