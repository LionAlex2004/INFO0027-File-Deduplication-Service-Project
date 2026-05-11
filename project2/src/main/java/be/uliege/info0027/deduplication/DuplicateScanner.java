package be.uliege.info0027.deduplication;

import java.util.ArrayList;
import java.util.List;

public class DuplicateScanner{

    private final VirtualFileSystem fileSystem;

    public DuplicateScanner(VirtualFileSystem fileSystem){
        this.fileSystem = fileSystem;
    }

    public List<List<VirtualFileInfo>> scanUser(
            String user,
            String rootPath,
            DeduplicationEngine engine
    ){
        List<VirtualFileInfo> files = new ArrayList<>();
        collectUserFiles(user, rootPath, files);
        return engine.findDuplicates(files);
    }

    public List<List<VirtualFileInfo>> scanUsers(DeduplicationEngine engine) {
        List<VirtualFileInfo> files = new ArrayList<>();

        for (VirtualFileInfo root : fileSystem.listContent()) {
            String user = VirtualFileInfoTools.path(root);
            collectUserFiles(user, "/", files);
        }

        return engine.findDuplicates(files);
    }

    private void collectUserFiles(
            String user,
            String path,
            List<VirtualFileInfo> files
    ) {
        for (VirtualFileInfo child : fileSystem.listContent(user, path)) {
            if (VirtualFileInfoTools.isDirectory(child)) {
                collectUserFiles(user, VirtualFileInfoTools.path(child), files);
            } else {
                files.add(child);
            }
        }
    }
}