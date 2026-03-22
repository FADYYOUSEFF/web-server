package com.app.web_server.server;

import com.app.web_server.http.HTMLGenerator;
import com.app.web_server.http.Request;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.net.Socket;
import java.util.HashMap;
import java.util.Map;

import static java.lang.String.format;


public class WorkerServerThread extends Thread {

    private final Socket clientSocket;

    WorkerServerThread(Socket clientSocket){
        this.clientSocket = clientSocket;
    }

    @Override
    public void run(){
        try{
            handleReqeust(clientSocket);
        }catch(Exception e){
            throw new RuntimeException("Failed to handle socket request",e);
        }
    }
    
    public static void handleReqeust(Socket clientSocket) throws Exception{
        InputStreamReader stream = new InputStreamReader(clientSocket.getInputStream());
        BufferedReader reader = new BufferedReader(stream);
        StringBuilder requestBuilder = new StringBuilder();
        String line;

        while(!(line = reader.readLine()).isEmpty()){
            requestBuilder.append(line+"\r\n");
        }

        Request request = getRequestObject(requestBuilder);
        String content = HTMLGenerator.generateHtml(request);
        String contentType = "text/html";
        String status = "200 OK";
        
        sendResponse(clientSocket, status, contentType, content.getBytes());
        
  }

  private static void sendResponse(Socket clienSocket, String status, String contentType, byte [] content) throws Exception{
      OutputStream outputStream = clienSocket.getOutputStream();
      outputStream.write(format("HTTP/1.1 %s ok\r\n", status).getBytes());
      outputStream.write(format("Content-Type: $s \r\n",contentType).getBytes());
      outputStream.write("\r\n".getBytes());
      outputStream.write(content);
      outputStream.flush();
      outputStream.close();
  }

  private static Request getRequestObject(StringBuilder requestBuilder){
    String request = requestBuilder.toString();
      System.out.println(request);
      String[] requestsLines = request.split("\r\n");
      String[] requestLine = requestsLines[0].split(" ");
      String method = requestLine[0];
      String url = requestLine[1];
      String version = requestLine[2];

      Map<String,String> headers = new HashMap<>();
      for (int h = 2; h < requestsLines.length; h++) {
        String [] header = requestsLines[h].split(":");
        headers.put(header[0],header[1]);
      }
      return new Request(method, url, version, headers);
  }
}
