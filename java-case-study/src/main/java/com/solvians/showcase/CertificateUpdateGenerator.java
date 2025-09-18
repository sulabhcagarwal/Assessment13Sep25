package com.solvians.showcase;

import java.time.LocalDateTime;
import java.time.ZoneId;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ThreadLocalRandom;
import java.util.stream.Stream;

public class CertificateUpdateGenerator {
    private final int threads;
    private final int quotes;

    public CertificateUpdateGenerator(int threads, int quotes) {
        this.threads = threads;
        this.quotes = quotes;
    }

    public Stream<CertificateUpdate> generateQuotes() {
        ThreadLocalRandom random = ThreadLocalRandom.current();
        return Stream.generate(()->new CertificateUpdate(System.currentTimeMillis(),
                    IsinGenerator.generateIsin(),
                    random.nextDouble(100.00d,200.00d),
                    random.nextInt(1000,5000),
                    random.nextDouble(100.00d,200.00d),
                    random.nextInt(1000,10000))).parallel().limit(threads * quotes);
    }
}
