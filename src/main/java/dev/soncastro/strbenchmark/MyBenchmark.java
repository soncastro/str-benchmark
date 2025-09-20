package dev.soncastro.strbenchmark;

import org.openjdk.jmh.annotations.*;

import java.util.HashSet;
import java.util.concurrent.TimeUnit;

@BenchmarkMode(Mode.AverageTime)
@OutputTimeUnit(TimeUnit.MILLISECONDS)
public class MyBenchmark {

    private static final int N = 1_000;

    @Benchmark
    public void testString() {
        String s = "";
        for (int i = 0; i < N; i++) {
            s += "a";
        }
    }

    @Benchmark
    public void testStringBuilder() {
        StringBuilder s = new StringBuilder();
        for (int i = 0; i < N; i++) {
            s.append("a");
        }
    }

}



