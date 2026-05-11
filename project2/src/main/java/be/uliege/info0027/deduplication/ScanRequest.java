package be.uliege.info0027.deduplication;

public class ScanRequest{
    public final String action;
    public final String scanType;
    public final String path;
    public final String user;

    public ScanRequest(String action, String scanType, String path, String user){
        this.action = action;
        this.scanType = scanType;
        this.path = path;
        this.user = user;
    }
}