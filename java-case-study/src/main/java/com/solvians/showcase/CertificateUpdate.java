package com.solvians.showcase;

public class CertificateUpdate {

    private final Long timestamp;
    private final String isin;
    private final Double bidPrice;
    private final Integer bidSize;
    private final Double askPrice;
    private final Integer askSize;

    public CertificateUpdate(Long timestamp, String isin, Double bidPrice, Integer bidSize, Double askPrice, Integer askSize) {
        this.timestamp = timestamp;
        this.isin = isin;
        this.bidPrice = bidPrice;
        this.bidSize = bidSize;
        this.askPrice = askPrice;
        this.askSize = askSize;
    }

    @Override
    public String toString() {
        return String.format("%s,%s,%.2f,%s,%.2f,%s",this.timestamp,this.isin,this.bidPrice,this.bidSize,this.askPrice,this.askSize);
    }

}
