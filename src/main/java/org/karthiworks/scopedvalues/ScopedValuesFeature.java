package org.karthiworks.scopedvalues;

import java.util.UUID;


public class ScopedValuesFeature {

    private static final ScopedValue<String> requestId = ScopedValue.newInstance();

    void main(){
        handleRequest(UUID.randomUUID().toString());
    }

    static void handleRequest(String reqId) {
        ScopedValue.where(requestId, reqId).run(
                () -> {
                    log("Start processing request");
                    //simulate some processing
                    authenticate();
                    fetchData();
                    log("Finished processing request");
                }
        );
    }

    static void fetchData() {
        log("Fetching data from DB");
    }

    static void authenticate() {
        log("Authenticating request");
    }

    static void log(String message){
        IO.println("["+requestId.get()+ "]"+ message);
    }
}
