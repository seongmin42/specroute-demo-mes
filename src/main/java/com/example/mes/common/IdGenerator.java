package com.example.mes.common;

import java.util.concurrent.atomic.AtomicInteger;
import org.springframework.stereotype.Component;

/** 채번. 데모용이라 메모리 시퀀스를 쓴다. */
@Component
public class IdGenerator {

    private final AtomicInteger seq = new AtomicInteger(1000);

    public String next(String prefix) {
        return prefix + "-" + seq.incrementAndGet();
    }
}
