package io.netty.util.internal;

// Декомпилировано с демаппингом из: io/netty/util/internal/ThreadLocalRandom.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public final class ThreadLocalRandom extends java.util.Random {

    // ========== ПОЛЯ ==========
    private static final io.netty.util.internal.logging.InternalLogger logger;
    private static final java.util.concurrent.atomic.AtomicLong seedUniquifier;
    private static volatile long initialSeedUniquifier;
    private static final java.lang.Thread seedGeneratorThread;
    private static final java.util.concurrent.BlockingQueue seedQueue;
    private static final long seedGeneratorStartTime;
    private static volatile long seedGeneratorEndTime;
    private static final long multiplier = 25214903917;
    private static final long addend = 11;
    private static final long mask = 281474976710655;
    private long rnd;
    boolean initialized;
    private long pad0;
    private long pad1;
    private long pad2;
    private long pad3;
    private long pad4;
    private long pad5;
    private long pad6;
    private long pad7;
    private static final long serialVersionUID = -5851777807851030925;

    // ========== МЕТОДЫ ==========

    public static void setInitialSeedUniquifier(long arg0) {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.util.internal.ThreadLocalRandom.initialSeedUniquifier
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static long getInitialSeedUniquifier() {
        // Байткод инструкций: 129
        // Строковые константы: "Failed to generate a seed from...", "Failed to generate a seed from..."
        // Числовые константы: 3, 3, 3, 3627065505421648153
        // Вызовы методов: java.util.concurrent.TimeUnit.toNanos, java.lang.System.nanoTime, java.util.concurrent.BlockingQueue.poll, java.lang.Long.longValue, io.netty.util.internal.logging.InternalLogger.warn и другие...
        // Доступ к полям: io.netty.util.internal.ThreadLocalRandom.initialSeedUniquifier, io.netty.util.internal.ThreadLocalRandom.seedGeneratorStartTime, java.util.concurrent.TimeUnit.SECONDS, io.netty.util.internal.ThreadLocalRandom.seedQueue, java.util.concurrent.TimeUnit.NANOSECONDS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    private static long newSeed() {
        // Байткод инструкций: 74
        // Строковые константы: "-Dio.netty.initialSeedUniquifi...", "-Dio.netty.initialSeedUniquifi..."
        // Числовые константы: 181783497276652981
        // Вызовы методов: java.util.concurrent.atomic.AtomicLong.get, io.netty.util.internal.ThreadLocalRandom.getInitialSeedUniquifier, java.util.concurrent.atomic.AtomicLong.compareAndSet, io.netty.util.internal.logging.InternalLogger.isDebugEnabled, java.lang.Long.valueOf и другие...
        // Доступ к полям: io.netty.util.internal.ThreadLocalRandom.seedUniquifier, io.netty.util.internal.ThreadLocalRandom.logger, io.netty.util.internal.ThreadLocalRandom.seedGeneratorEndTime, java.util.concurrent.TimeUnit.NANOSECONDS, io.netty.util.internal.ThreadLocalRandom.seedGeneratorStartTime
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    private static long mix64(long arg0) {
        // Байткод инструкций: 22
        // Числовые константы: -49064778989728563, -4265267296055464877
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    ThreadLocalRandom() {
        // Байткод инструкций: 7
        // Вызовы методов: io.netty.util.internal.ThreadLocalRandom.newSeed, java.util.Random.<init>
        // Доступ к полям: io.netty.util.internal.ThreadLocalRandom.initialized
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static io.netty.util.internal.ThreadLocalRandom current() {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.util.internal.InternalThreadLocalMap.get, io.netty.util.internal.InternalThreadLocalMap.random
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void setSeed(long arg0) {
        // Байткод инструкций: 16
        // Числовые константы: 25214903917, 281474976710655
        // Вызовы методов: java.lang.UnsupportedOperationException.<init>
        // Доступ к полям: io.netty.util.internal.ThreadLocalRandom.initialized, io.netty.util.internal.ThreadLocalRandom.rnd
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected int next(int arg0) {
        // Байткод инструкций: 18
        // Числовые константы: 25214903917, 11, 281474976710655
        // Доступ к полям: io.netty.util.internal.ThreadLocalRandom.rnd
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int nextInt(int arg0, int arg1) {
        // Байткод инструкций: 16
        // Вызовы методов: java.lang.IllegalArgumentException.<init>, io.netty.util.internal.ThreadLocalRandom.nextInt
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public long nextLong(long arg0) {
        // Байткод инструкций: 60
        // Строковые константы: "n must be positive"
        // Числовые константы: 2147483647
        // Вызовы методов: java.lang.IllegalArgumentException.<init>, io.netty.util.internal.ThreadLocalRandom.next, io.netty.util.internal.ThreadLocalRandom.nextInt и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public long nextLong(long arg0, long arg1) {
        // Байткод инструкций: 17
        // Вызовы методов: java.lang.IllegalArgumentException.<init>, io.netty.util.internal.ThreadLocalRandom.nextLong
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public double nextDouble(double arg0) {
        // Байткод инструкций: 15
        // Строковые константы: "n must be positive"
        // Вызовы методов: java.lang.IllegalArgumentException.<init>, io.netty.util.internal.ThreadLocalRandom.nextDouble
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public double nextDouble(double arg0, double arg1) {
        // Байткод инструкций: 18
        // Вызовы методов: java.lang.IllegalArgumentException.<init>, io.netty.util.internal.ThreadLocalRandom.nextDouble
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    static long access$002(long arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: io.netty.util.internal.ThreadLocalRandom.seedGeneratorEndTime
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    static java.util.concurrent.BlockingQueue access$100() {
        // Байткод инструкций: 2
        // Доступ к полям: io.netty.util.internal.ThreadLocalRandom.seedQueue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static io.netty.util.internal.logging.InternalLogger access$200() {
        // Байткод инструкций: 2
        // Доступ к полям: io.netty.util.internal.ThreadLocalRandom.logger
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
