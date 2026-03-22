package com.app.web_server.server;

import com.app.web_server.config.Config;

import java.io.IOException;
import java.net.ServerSocket;
import java.net.Socket;


public class ServerListenerThread extends Thread {

    private final ServerSocket server;

    public ServerListenerThread(Config config) throws IOException{
        this.server = new ServerSocket(config.getPort());
    }
    
    @Override
    public void run() throws RuntimeException {
        try{
            while(!server.isClosed() && server.isBound()){
                Socket clienSocket  = server.accept();
                WorkerServerThread workerServerThread = new WorkerServerThread(clienSocket);
                workerServerThread.start();
            }
        } catch (Exception e) {
                throw new RuntimeException("Failed to create a worker server thread",e);
        } finally{
            try{
                server.close();
            } catch(Exception e){
                throw new RuntimeException("Failed to close server socket", e);
            }
        }
        
    }
 
}
