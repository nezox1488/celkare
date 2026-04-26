package io.netty.handler.ssl.util;

// Декомпилировано с демаппингом из: io/netty/handler/ssl/util/ThreadLocalInsecureRandom.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

final class ThreadLocalInsecureRandom extends java.security.SecureRandom {

    // ========== ПОЛЯ ==========
    private static final long serialVersionUID = -8209473337192526191;
    private static final java.security.SecureRandom INSTANCE;

    // ========== МЕТОДЫ ==========

    static java.security.SecureRandom current() {
        // Байткод инструкций: 2
        // Доступ к полям: io.netty.handler.ssl.util.ThreadLocalInsecureRandom.INSTANCE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private ThreadLocalInsecureRandom() {
        // Байткод инструкций: 3
        // Вызовы методов: java.security.SecureRandom.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.String getAlgorithm() {
        // Байткод инструкций: 2
        // Строковые константы: "insecure"
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void setSeed(byte[] arg0) {
        // Байткод инструкций: 1
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setSeed(long arg0) {
        // Байткод инструкций: 1
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void nextBytes(byte[] arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.handler.ssl.util.ThreadLocalInsecureRandom.random, java.util.Random.nextBytes
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public byte[] generateSeed(int arg0) {
        // Байткод инструкций: 8
        // Вызовы методов: io.netty.handler.ssl.util.ThreadLocalInsecureRandom.random, java.util.Random.nextBytes
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int nextInt() {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.handler.ssl.util.ThreadLocalInsecureRandom.random, java.util.Random.nextInt
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int nextInt(int arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.handler.ssl.util.ThreadLocalInsecureRandom.random, java.util.Random.nextInt
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public boolean nextBoolean() {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.handler.ssl.util.ThreadLocalInsecureRandom.random, java.util.Random.nextBoolean
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public long nextLong() {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.handler.ssl.util.ThreadLocalInsecureRandom.random, java.util.Random.nextLong
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public float nextFloat() {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.handler.ssl.util.ThreadLocalInsecureRandom.random, java.util.Random.nextFloat
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public double nextDouble() {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.handler.ssl.util.ThreadLocalInsecureRandom.random, java.util.Random.nextDouble
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public double nextGaussian() {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.handler.ssl.util.ThreadLocalInsecureRandom.random, java.util.Random.nextGaussian
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    private static java.util.Random random() {
        // Байткод инструкций: 2
        // Вызовы методов: io.netty.util.internal.PlatformDependent.threadLocalRandom
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
