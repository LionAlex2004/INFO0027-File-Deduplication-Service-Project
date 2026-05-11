package be.uliege.info0027.deduplication;

import java.util.*;

public final class JsonTools{

    private JsonTools(){}

    public static ScanRequest parseScanRequest(String json){
        if(json == null || json.trim().isEmpty()){
            throw new IllegalArgumentException("Invalid JSON request");
        }

        Map<String, String> map = new HashMap<>();

        String cleaned = json.trim();
        cleaned = cleaned.substring(1, cleaned.length() - 1);

        String[] parts = cleaned.split(",");

        for(String part : parts){
            String[] kv = part.split(":", 2);

            if(kv.length == 2){
                String key = unquote(kv[0].trim());
                String value = unquote(kv[1].trim());
                map.put(key, value);
            }
        }

        String action = map.get("action");
        String scanType = map.get("scan_type");
        String path = map.get("path");
        String user = map.get("user");

        if(action == null) throw new IllegalArgumentException("Missing action");
        if(scanType == null) throw new IllegalArgumentException("Missing scan_type");
        if(user == null) throw new IllegalArgumentException("Missing user");
        if(path == null) path = "/";

        return new ScanRequest(action, scanType, path, user);
    }

    public static String success(List<List<VirtualFileInfo>> groups){
        StringBuilder sb = new StringBuilder();
        sb.append("{\"status\":\"success\",\"groups\":[");

        for(int i = 0; i < groups.size(); i++){
            if(i > 0) sb.append(",");
            sb.append(group(groups.get(i)));
        }

        sb.append("]}");
        return sb.toString();
    }

    public static String group(List<VirtualFileInfo> group){
        StringBuilder sb = new StringBuilder();
        sb.append("[");

        for(int i = 0; i < group.size(); i++){
            if(i > 0) sb.append(",");
            sb.append("\"")
              .append(escape(VirtualFileInfoTools.path(group.get(i))))
              .append("\"");
        }

        sb.append("]");
        return sb.toString();
    }

    public static String error(String message){
        return "{\"status\":\"error\",\"message\":\"" + escape(message) + "\"}";
    }

    private static String unquote(String s){
        s = s.trim();

        if(s.startsWith("\"") && s.endsWith("\"")){
            return s.substring(1, s.length() - 1);
        }

        return s;
    }

    private static String escape(String s){
        return s.replace("\\", "\\\\").replace("\"", "\\\"");
    }
}