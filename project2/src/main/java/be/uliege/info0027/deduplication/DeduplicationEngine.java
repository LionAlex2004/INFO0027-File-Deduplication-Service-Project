package be.uliege.info0027.deduplication;

import java.util.List;

public interface DeduplicationEngine {
    List<List<VirtualFileInfo>> findDuplicates(List<VirtualFileInfo> files);
}