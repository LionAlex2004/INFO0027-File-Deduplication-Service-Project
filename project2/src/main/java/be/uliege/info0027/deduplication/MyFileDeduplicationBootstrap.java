package be.uliege.info0027.deduplication;

public class MyFileDeduplicationBootstrap implements FileDeduplicationBootstrap{

    private VirtualFileSystem fileSystem;
    private FrontendGate frontendGate;
    private StorageChecker storageChecker;

    @Override
    public void initialize(VirtualFileSystem fileSystem){
        this.fileSystem = fileSystem;

        DuplicateScanner scanner = new DuplicateScanner(fileSystem);
        this.frontendGate = new MyFrontendGate(scanner);
        this.storageChecker = new MyStorageChecker(fileSystem);
    }

    @Override
    public FrontendGate getFrontendGate(){
        return frontendGate;
    }

    @Override
    public StorageChecker getStorageChecker(){
        return storageChecker;
    }
}