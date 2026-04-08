package org.bhupendra.lld.scheduler;


import lombok.Getter;

@Getter
public class HttpJob implements Job {
    private String url;
    private String method;

    public HttpJob(String url, String method) {
        this.method = method;
        this.url = url;
    }

    @Override
    public void execute() {
        // Logic to execute the HTTP request
        if(method.equals("GET")) {
            System.out.println("Executing GET request to " + url);
        }
    }
}
