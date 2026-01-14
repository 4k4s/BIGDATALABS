package edu.supmti.hadoop;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import org.apache.hadoop.conf.Configuration;
import org.apache.hadoop.fs.*;

public class ReadHDFS {
    public static void main(String[] args) throws IOException {
        // Check command-line arguments
        if (args.length != 1) {
            System.err.println("Usage: ReadHDFS <file_path>");
            System.exit(1);
        }
        
        String filePath = args[0];
        Configuration conf = new Configuration();
        FileSystem fs = FileSystem.get(conf);
        
        Path path = new Path(filePath);
        
        // Check if file exists
        if (!fs.exists(path)) {
            System.err.println("File does not exist: " + filePath);
            System.exit(1);
        }
        
        try (FSDataInputStream inStream = fs.open(path);
             InputStreamReader isr = new InputStreamReader(inStream);
             BufferedReader br = new BufferedReader(isr)) {
            
            String line = null;
            int lineCount = 0;
            
            while ((line = br.readLine()) != null) {
                System.out.println(line);
                lineCount++;
            }
            
            System.out.println("\n=== File reading completed ===");
            System.out.println("Total lines read: " + lineCount);
            
        } catch (IOException e) {
            System.err.println("Error reading file: " + e.getMessage());
            e.printStackTrace();
        } finally {
            fs.close();
        }
    }
}