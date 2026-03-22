package com.app.web_server.http;
import lombok.AllArgsConstructor;
import lombok.Getter;

import java.util.Map;


@Getter
@AllArgsConstructor
public class Request {
    private final String method;
    private final String url;
    private final String version;
    private final Map<String,String> headers;

}
