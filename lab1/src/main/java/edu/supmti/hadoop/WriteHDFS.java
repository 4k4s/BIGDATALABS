package edu.supmti.hadoop;

import java.io.IOException;
import org.apache.hadoop.conf.Configuration;
import org.apache.hadoop.fs.*;

public class WriteHDFS {
    public static void main(String[] args) throws IOException {
        // Check command-line arguments
        if (args.length < 1) {
            System.err.println("Usage: WriteHDFS <file_path> [content]");
            System.err.println("If content is not provided, writes default text");
            System.exit(1);
        }
        
        String filePath = args[0];
        String content = (args.length > 1) ? args[1] : "Default content written by WriteHDFS program";
        
        Configuration conf = new Configuration();
        FileSystem fs = FileSystem.get(conf);
        
        Path path = new Path(filePath);
        
        // Check if file already exists
        if (fs.exists(path)) {
            System.err.println("File already exists: " + filePath);
            System.err.println("Use a different filename or delete the existing file");
            System.exit(1);
        }
        
        try (FSDataOutputStream outStream = fs.create(path)) {
            // Write content to file
            outStream.writeBytes(content);
            System.out.println("Successfully wrote to: " + filePath);
            System.out.println("Content: " + content);
            
            // Show file details
            FileStatus status = fs.getFileStatus(path);
            System.out.println("\nFile created with details:");
            System.out.println("Size: " + status.getLen() + " bytes");
            System.out.println("Owner: " + status.getOwner());
            System.out.println("Permissions: " + status.getPermission());
            
        } catch (IOException e) {
            System.err.println("Error writing file: " + e.getMessage());
            e.printStackTrace();
        } finally {
            fs.close();
        }
    }
}