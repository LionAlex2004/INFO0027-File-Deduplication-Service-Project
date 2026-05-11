package be.uliege.info0027.deduplication;

import be.uliege.info0027.deduplication.HashUtils;

public final class VirtualFileInfoTools{

    private VirtualFileInfoTools(){}

    public static String path(VirtualFileInfo info){
        return info.virtualPath();
    }

    public static boolean isDirectory(VirtualFileInfo info){
        return Boolean.TRUE.equals(info.isDirectory());
    }

    public static String exactKey(VirtualFileInfo info){
        return HashUtils.hashFile(info.physicalPath());
    }
}