package be.uliege.info0027.deduplication;

import java.io.FileInputStream;
import java.io.InputStream;
import java.security.MessageDigest;

public final class HashUtils{

    private HashUtils(){}

    public static String hashFile(String filePath){
        try(InputStream is = new FileInputStream(filePath)){

            MessageDigest md = MessageDigest.getInstance("SHA-256");

            byte[] buffer = new byte[8192]; //Instead of reading 1 byte at a time, we read in chunks
            int read;

            while((read = is.read(buffer)) != -1){
                md.update(buffer, 0, read);
            }

            byte[] hash = md.digest();

            StringBuilder sb = new StringBuilder();
            for(byte b : hash){
                sb.append(String.format("%02x", b));
            }

            return sb.toString();

        } catch(Exception e){
            throw new RuntimeException("Failed to hash file: " + filePath, e);
        }
    }
}