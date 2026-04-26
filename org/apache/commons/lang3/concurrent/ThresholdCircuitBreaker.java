package org.apache.commons.lang3.concurrent;

// Декомпилировано с демаппингом из: org/apache/commons/lang3/concurrent/ThresholdCircuitBreaker.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public class ThresholdCircuitBreaker extends org.apache.commons.lang3.concurrent.AbstractCircuitBreaker {

    // ========== ПОЛЯ ==========
    private static final long INITIAL_COUNT = 0;
    private final long threshold;
    private final java.util.concurrent.atomic.AtomicLong used;

    // ========== МЕТОДЫ ==========

    public ThresholdCircuitBreaker(long arg0) {
        // Байткод инструкций: 12
        // Вызовы методов: org.apache.commons.lang3.concurrent.AbstractCircuitBreaker.<init>, java.util.concurrent.atomic.AtomicLong.<init>
        // Доступ к полям: org.apache.commons.lang3.concurrent.ThresholdCircuitBreaker.used, org.apache.commons.lang3.concurrent.ThresholdCircuitBreaker.threshold
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public long getThreshold() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.commons.lang3.concurrent.ThresholdCircuitBreaker.threshold
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public boolean checkState() throws org.apache.commons.lang3.concurrent.CircuitBreakingException {
        // Байткод инструкций: 3
        // Вызовы методов: org.apache.commons.lang3.concurrent.ThresholdCircuitBreaker.isOpen
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public void close() {
        // Байткод инструкций: 7
        // Вызовы методов: org.apache.commons.lang3.concurrent.AbstractCircuitBreaker.close, java.util.concurrent.atomic.AtomicLong.set
        // Доступ к полям: org.apache.commons.lang3.concurrent.ThresholdCircuitBreaker.used
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean incrementAndCheckState(java.lang.Long arg0) throws org.apache.commons.lang3.concurrent.CircuitBreakingException {
        // Байткод инструкций: 25
        // Вызовы методов: org.apache.commons.lang3.concurrent.ThresholdCircuitBreaker.open, java.lang.Long.longValue, java.util.concurrent.atomic.AtomicLong.addAndGet, org.apache.commons.lang3.concurrent.ThresholdCircuitBreaker.checkState
        // Доступ к полям: org.apache.commons.lang3.concurrent.ThresholdCircuitBreaker.threshold, org.apache.commons.lang3.concurrent.ThresholdCircuitBreaker.used
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean incrementAndCheckState(java.lang.Object arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: org.apache.commons.lang3.concurrent.ThresholdCircuitBreaker.incrementAndCheckState
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

}
