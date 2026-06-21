package interveiwQuestions;

import java.util.*;
import java.util.stream.Collectors;




class LogObject {
    public String logLevel;

    public String getLogLevel() {
        return logLevel;
    }

    public void setLogLevel(String logLevel) {
        this.logLevel = logLevel;
    }

    public String getMethodType() {
        return methodType;
    }

    public void setMethodType(String methodType) {
        this.methodType = methodType;
    }

    public String getApiType() {
        return apiType;
    }

    public void setApiType(String apiType) {
        this.apiType = apiType;
    }

    public Integer getStatusCode() {
        return statusCode;
    }

    public void setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
    }

    public Integer getResponseTime() {
        return responseTime;
    }

    public void setResponseTime(Integer responseTime) {
        this.responseTime = responseTime;
    }

    public String methodType;
    public String apiType;
    public Integer statusCode;
    public Integer responseTime;
}


public class Test23 {

    public static void main(String[] args) {

        List<String> input = List.of("INFO[GET][/api/users][200][120ms]"
                ,"INFO[GET][/api/orders][404][60ms]"
                ,"INFO[GET][/api/users][500][95ms]"
                ,"INFO[GET][/api/orders][200][180ms]"
                ,"INFO[POST][/api/orders][200][310ms]"
                ,"DEBUG[OPTIONS][/api/orders][204][-]"
                ,"INFO[POST][/api/users][201][250ms]");


        List<LogObject> parsedData = new ArrayList<>();
        for(String i : input){
            parsedData.add(parseLog(i));
        }


        System.out.println(parsedData.stream().collect(Collectors.groupingBy(LogObject::getApiType,Collectors.counting()))
                .entrySet().stream()
                .sorted(Comparator.comparingLong((Map.Entry<String,Long> e) -> e.getValue()).reversed()).toList());

        System.out.println(
                parsedData.stream()
                        .collect(Collectors.groupingBy(LogObject::getApiType, Collectors.counting()))
                        .entrySet().stream()
                        .sorted(Comparator.comparingLong((Map.Entry<String, Long> e) -> e.getValue()).reversed())

        );


        Map<String,Integer> requestcount = new HashMap<>();
        for(LogObject i : parsedData){
            if (requestcount.containsKey(i.getApiType())){
                requestcount.put(i.getApiType(),requestcount.get(i.getApiType())+1);
            }
            else{
                requestcount.put(i.getApiType(),1);
            }
        }

        System.out.println(requestcount);


        Map<String,Integer> requestTime = new HashMap<>();
        for(LogObject i : parsedData){
            if (requestTime.containsKey(i.getApiType())){
                Integer timeCurrent =i.getResponseTime()!=null? i.getResponseTime() : 0;
                Integer existingTime = requestTime.get(i.getApiType());
                requestTime.put(i.getApiType(),timeCurrent+existingTime);
            }
            else{
                requestTime.put(i.getApiType(),i.getResponseTime());
            }
        }
        System.out.println(requestTime);


        LogObject logObject = parsedData.stream()
                .filter(o -> o.getResponseTime() != null) // skip nulls
                .max(Comparator.comparing(LogObject::getResponseTime))
                .orElse(null);

        if (logObject != null) {
            System.out.println("Slow Response Time : "
                    + logObject.getApiType() + ":" + logObject.getResponseTime()+"ms");
        }



        Integer error=0;
        for(LogObject i : parsedData){
            if (i.getStatusCode()>=400){
                error++;
            }
        }
        double rate = Double.valueOf(error) / Double.valueOf(parsedData.size())*100;
        rate = Math.round(rate * 100.0) / 100.0;
        System.out.println("Error Rate : " + rate);




    }

    private static LogObject parseLog(String log) {
        LogObject obj = new LogObject();

        String[] parts = log.split("\\[|\\]");

        obj.logLevel = parts[0];
        obj.methodType = parts[1];
        obj.apiType = parts[3];
        obj.statusCode = Integer.parseInt(parts[5]);

        obj.responseTime = parts[7].equals("-") ? null :
                Integer.parseInt(parts[7].replace("ms", ""));

        return obj;
    }




}






