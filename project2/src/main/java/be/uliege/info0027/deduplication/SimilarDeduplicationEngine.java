package be.uliege.info0027.deduplication;

import java.util.ArrayList;
import java.util.List;

public class SimilarDeduplicationEngine
        implements DeduplicationEngine{

    @Override
    public List<List<VirtualFileInfo>> findDuplicates(
            List<VirtualFileInfo> files
    ){

        List<List<VirtualFileInfo>> result =
                new ArrayList<>();

        boolean[] used =
                new boolean[files.size()];

        for(int i = 0; i < files.size(); i++){

            if(used[i]){
                continue;
            }

            VirtualFileInfo fileOne =
                    files.get(i);

            if(!ImageSimilarityUtils.isImageFile(
                    fileOne.physicalPath()
            )){
                continue;
            }

            List<VirtualFileInfo> group =
                    new ArrayList<>();

            group.add(fileOne);

            for(int j = i + 1; j < files.size(); j++){

                if(used[j]){
                    continue;
                }

                VirtualFileInfo fileTwo =
                        files.get(j);

                if(!ImageSimilarityUtils.isImageFile(
                        fileTwo.physicalPath()
                )){
                    continue;
                }

                try{

                    boolean similar =
                            ImageSimilarityUtils.areImagesSimilar(
                                    fileOne.physicalPath(),
                                    fileTwo.physicalPath()
                            );

                    if(similar){

                        group.add(fileTwo);
                        used[j] = true;
                    }

                }catch (Exception ignored){

                    // ignore unreadable images
                }
            }

            if(group.size() > 1){
                result.add(group);
            }
        }

        return result;
    }
}