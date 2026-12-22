package org.example;

import java.util.ArrayList;
import java.util.List;

public class SessionManager {
    private boolean connected = false;
    private final List<String> activeLogs = new ArrayList<>();

    public void connect(){
        connected = true;
    }

    public void disconnect(){
        connected = false;
        activeLogs.clear();
    }

    public void addLog(String message){
        if (!connected){
            throw new IllegalStateException("Cannot add log: Session is not connected");
        }
        activeLogs.add(message);
    }

    public List<String> getLogs(){
        return new ArrayList<>(activeLogs);
    }

    public void clearLogs(){
        activeLogs.clear();
    }

    public boolean isConnected(){
        return connected;
    }
}
