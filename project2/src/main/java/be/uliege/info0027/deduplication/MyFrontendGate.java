package be.uliege.info0027.deduplication;

import java.util.List;
import java.util.stream.Stream;

public class MyFrontendGate implements FrontendGate{

    private final DuplicateScanner scanner;

    public MyFrontendGate(DuplicateScanner scanner){
        this.scanner = scanner;
    }

    @Override
    public String accept(String jsonRequest){
        try{
            ScanRequest request = JsonTools.parseScanRequest(jsonRequest);
            DeduplicationEngine engine = engineFor(request.scanType);

            if(!request.action.equals("scan_duplicates")){
                return JsonTools.error("Unsupported action: " + request.action);
            }

            List<List<VirtualFileInfo>> groups =
                    scanner.scanUser(request.user, request.path, engine);

            return JsonTools.success(groups);

        }catch(IllegalArgumentException e){
            return JsonTools.error(e.getMessage());
        }catch (Exception e){
            return JsonTools.error("Internal error");
        }
    }

    @Override
    public Stream<String> acceptStream(String jsonRequest){
        try{
            ScanRequest request = JsonTools.parseScanRequest(jsonRequest);
            DeduplicationEngine engine = engineFor(request.scanType);

            if(!request.action.equals("scan_duplicates")){
                return Stream.of(JsonTools.error("Unsupported action: " + request.action));
            }

            return scanner.scanUser(request.user, request.path, engine)
                    .stream()
                    .map(JsonTools::group);

        }catch(Exception e){
            return Stream.of(JsonTools.error(e.getMessage()));
        }
    }

    private DeduplicationEngine engineFor(String scanType){
        if("exact".equals(scanType)){
            return new ExactDeduplicationEngine();
        } 
        else if("similar".equals(scanType)){
            return new SimilarDeduplicationEngine();
        } 
        else{
            throw new IllegalArgumentException("Unsupported scan_type: " + scanType);
        }
    }
}