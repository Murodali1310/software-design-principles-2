package com.example.currencyrateprovider;

public class RateResponse {
    private String pair;
    private double rate;
    private String instanceId;
    private int port;

    public RateResponse() {
    }

    public RateResponse(String pair, double rate, String instanceId, int port) {
        this.pair = pair;
        this.rate = rate;
        this.instanceId = instanceId;
        this.port = port;
    }

    public String getPair() {
        return pair;
    }

    public void setPair(String pair) {
        this.pair = pair;
    }

    public double getRate() {
        return rate;
    }

    public void setRate(double rate) {
        this.rate = rate;
    }

    public String getInstanceId() {
        return instanceId;
    }

    public void setInstanceId(String instanceId) {
        this.instanceId = instanceId;
    }

    public int getPort() {
        return port;
    }

    public void setPort(int port) {
        this.port = port;
    }
}
