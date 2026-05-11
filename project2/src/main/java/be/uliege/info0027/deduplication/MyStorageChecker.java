package be.uliege.info0027.deduplication;

import java.nio.file.Path;

public class MyStorageChecker implements StorageChecker{

    private final VirtualFileSystem fileSystem;

    public MyStorageChecker(VirtualFileSystem fileSystem){
        this.fileSystem = fileSystem;
    }

    @Override
    public VirtualFileInfo findDuplicate(Path file){

        String targetHash =
                HashUtils.hashFile(file.toString());

        for (VirtualFileInfo root : fileSystem.listContent()){

            String user = root.userId();
                    //VirtualFileInfoTools.path(root); ----------------------- A MODIF

            VirtualFileInfo duplicate =
                    searchRecursively(user, "/", targetHash);

            if(duplicate != null){
                return duplicate;
            }
        }

        return null;
    }
    //StorageChecker directly traverses filesystem itself, so that we can stop 
    //stops immediately when first duplicate is found
    private VirtualFileInfo searchRecursively(
            String user,
            String path,
            String targetHash
    ){

        for(VirtualFileInfo info :
                fileSystem.listContent(user, path)){

            if(VirtualFileInfoTools.isDirectory(info)){

                VirtualFileInfo found =
                        searchRecursively(
                                user,
                                VirtualFileInfoTools.path(info),
                                targetHash
                        );

                if(found != null){
                    return found;
                }

            }
            else{

                String hash =
                        HashUtils.hashFile(
                                info.physicalPath()
                        );

                if(hash.equals(targetHash)){
                    return info;
                }
            }
        }

        return null;
    }
}