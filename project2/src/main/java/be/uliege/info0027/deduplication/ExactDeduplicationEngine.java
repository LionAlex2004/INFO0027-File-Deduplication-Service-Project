package be.uliege.info0027.deduplication;

import java.util.*;

public class ExactDeduplicationEngine implements DeduplicationEngine{

    @Override
    public List<List<VirtualFileInfo>> findDuplicates(List<VirtualFileInfo> files){

        // STEP 1: group by size (fast filter)
        Map<Long, List<VirtualFileInfo>> sizeGroups = new HashMap<>();

        for(VirtualFileInfo file : files){
            long size = file.size();
            if (!sizeGroups.containsKey(size)) {
                sizeGroups.put(size, new ArrayList<VirtualFileInfo>());
            }

            sizeGroups.get(size).add(file);
        }

        List<List<VirtualFileInfo>> result = new ArrayList<>();

        // STEP 2: only hash groups with same size
        for(List<VirtualFileInfo> sameSizeFiles : sizeGroups.values()){

            if(sameSizeFiles.size() < 2) continue; //If only one file has this size, skip hashing

            Map<String, List<VirtualFileInfo>> hashGroups = new HashMap<>();

            for(VirtualFileInfo file : sameSizeFiles){
                String hash = HashUtils.hashFile(file.physicalPath());

                if (!hashGroups.containsKey(hash)) {
                    hashGroups.put(hash, new ArrayList<VirtualFileInfo>());
                }

                hashGroups.get(hash).add(file);
            }

            // STEP 3: keep only real duplicates
            for(List<VirtualFileInfo> group : hashGroups.values()){
                if(group.size() > 1){
                    result.add(group);
                }
            }
        }

        return result;
    }
}