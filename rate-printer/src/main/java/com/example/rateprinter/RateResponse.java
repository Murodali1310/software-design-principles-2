package com.example.rateprinter;

public class RateResponse {
    private String pair;
    private double rate;

    public RateResponse() {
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