package com.example.currencyrateprovider;

public class RateResponse {
    private String pair;
    private double rate;

    public RateResponse() {
    }

    public RateResponse(String pair, double rate) {
        this.pair = pair;
        this.rate = rate;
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
}