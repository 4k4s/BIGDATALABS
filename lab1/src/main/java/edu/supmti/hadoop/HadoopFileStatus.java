package edu.supmti.hadoop;

import java.io.IOException;
import org.apache.hadoop.conf.Configuration;
import org.apache.hadoop.fs.*;

public class HadoopFileStatus {
    public static void main(String[] args) throws IOException {
        if (args.length != 3) {
            System.err.println("Usage: HadoopFileStatus <file_path> <file_name> <new_file_name>");
            System.exit(1);
        }

        String path = args[0];
        String fileName = args[1];
        String newFileName = args[2];

        Configuration conf = new Configuration();
        FileSystem fs = FileSystem.get(conf);
        
        Path filePath = new Path(path + "/" + fileName);
        
        if (!fs.exists(filePath)) {
            System.out.println("File does not exist");
            System.exit(1);
        }

        FileStatus status = fs.getFileStatus(filePath);
        
        System.out.println(Long.toString(status.getLen()) + " bytes");
        System.out.println("File Name: " + filePath.getName());
        System.out.println("File Size: " + status.getLen());
        System.out.println("File owner: " + status.getOwner());
        System.out.println("File permission: " + status.getPermission());
        System.out.println("File Replication: " + status.getReplication());
        System.out.println("File Block Size: " + status.getBlockSize());

        BlockLocation[] blockLocations = fs.getFileBlockLocations(status, 0, status.getLen());
        for (BlockLocation blockLocation : blockLocations) {
            String[] hosts = blockLocation.getHosts();
            System.out.println("Block offset: " + blockLocation.getOffset());
            System.out.println("Block length: " + blockLocation.getLength());
            System.out.println("Block hosts: ");
            for (String host : hosts) {
                System.out.print(host + " ");
            }
            System.out.println();
        }

        Path newFilePath = new Path(path + "/" + newFileName);
        boolean renamed = fs.rename(filePath, newFilePath);
        if (renamed) {
            System.out.println("File renamed to: " + newFilePath.toString());
        } else {
            System.out.println("Failed to rename file");
        }
        
        fs.close();
    }
}