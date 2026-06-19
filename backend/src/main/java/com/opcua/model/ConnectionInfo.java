package com.opcua.model;

import java.time.Instant;

public class ConnectionInfo {
    private ConnectionStatus status;
    private String serverUrl;
    private String lastError;
    private Instant lastErrorTime;
    private int reconnectCount;
    private Instant nextReconnectTime;

    public ConnectionInfo() {
    }

    public ConnectionInfo(ConnectionStatus status, String serverUrl) {
        this.status = status;
        this.serverUrl = serverUrl;
    }

    public ConnectionStatus getStatus() {
        return status;
    }

    public void setStatus(ConnectionStatus status) {
        this.status = status;
    }

    public String getServerUrl() {
        return serverUrl;
    }

    public void setServerUrl(String serverUrl) {
        this.serverUrl = serverUrl;
    }

    public String getLastError() {
        return lastError;
    }

    public void setLastError(String lastError) {
        this.lastError = lastError;
    }

    public Instant getLastErrorTime() {
        return lastErrorTime;
    }

    public void setLastErrorTime(Instant lastErrorTime) {
        this.lastErrorTime = lastErrorTime;
    }

    public int getReconnectCount() {
        return reconnectCount;
    }

    public void setReconnectCount(int reconnectCount) {
        this.reconnectCount = reconnectCount;
    }

    public Instant getNextReconnectTime() {
        return nextReconnectTime;
    }

    public void setNextReconnectTime(Instant nextReconnectTime) {
        this.nextReconnectTime = nextReconnectTime;
    }
}
