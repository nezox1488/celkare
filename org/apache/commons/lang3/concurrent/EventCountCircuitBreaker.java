package org.apache.commons.lang3.concurrent;

// Декомпилировано с демаппингом из: org/apache/commons/lang3/concurrent/EventCountCircuitBreaker.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public class EventCountCircuitBreaker extends org.apache.commons.lang3.concurrent.AbstractCircuitBreaker {

    // ========== ПОЛЯ ==========
    private static final java.util.Map STRATEGY_MAP;
    private final java.util.concurrent.atomic.AtomicReference checkIntervalData;
    private final int openingThreshold;
    private final long openingInterval;
    private final int closingThreshold;
    private final long closingInterval;

    // ========== МЕТОДЫ ==========

    public EventCountCircuitBreaker(int arg0, long arg1, java.util.concurrent.TimeUnit arg2, int arg3, long arg4, java.util.concurrent.TimeUnit arg5) {
        // Байткод инструкций: 29
        // Вызовы методов: org.apache.commons.lang3.concurrent.AbstractCircuitBreaker.<init>, org.apache.commons.lang3.concurrent.EventCountCircuitBreaker$CheckIntervalData.<init>, java.util.concurrent.atomic.AtomicReference.<init>, java.util.concurrent.TimeUnit.toNanos
        // Доступ к полям: org.apache.commons.lang3.concurrent.EventCountCircuitBreaker.checkIntervalData, org.apache.commons.lang3.concurrent.EventCountCircuitBreaker.openingThreshold, org.apache.commons.lang3.concurrent.EventCountCircuitBreaker.openingInterval, org.apache.commons.lang3.concurrent.EventCountCircuitBreaker.closingThreshold, org.apache.commons.lang3.concurrent.EventCountCircuitBreaker.closingInterval
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public EventCountCircuitBreaker(int arg0, long arg1, java.util.concurrent.TimeUnit arg2, int arg3) {
        // Байткод инструкций: 9
        // Вызовы методов: org.apache.commons.lang3.concurrent.EventCountCircuitBreaker.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public EventCountCircuitBreaker(int arg0, long arg1, java.util.concurrent.TimeUnit arg2) {
        // Байткод инструкций: 7
        // Вызовы методов: org.apache.commons.lang3.concurrent.EventCountCircuitBreaker.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int getOpeningThreshold() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.commons.lang3.concurrent.EventCountCircuitBreaker.openingThreshold
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public long getOpeningInterval() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.commons.lang3.concurrent.EventCountCircuitBreaker.openingInterval
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public int getClosingThreshold() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.commons.lang3.concurrent.EventCountCircuitBreaker.closingThreshold
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public long getClosingInterval() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.commons.lang3.concurrent.EventCountCircuitBreaker.closingInterval
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public boolean checkState() {
        // Байткод инструкций: 4
        // Вызовы методов: org.apache.commons.lang3.concurrent.EventCountCircuitBreaker.performStateCheck
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean incrementAndCheckState(java.lang.Integer arg0) throws org.apache.commons.lang3.concurrent.CircuitBreakingException {
        // Байткод инструкций: 4
        // Вызовы методов: org.apache.commons.lang3.concurrent.EventCountCircuitBreaker.performStateCheck
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean incrementAndCheckState() {
        // Байткод инструкций: 5
        // Вызовы методов: java.lang.Integer.valueOf, org.apache.commons.lang3.concurrent.EventCountCircuitBreaker.incrementAndCheckState
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public void open() {
        // Байткод инструкций: 12
        // Вызовы методов: org.apache.commons.lang3.concurrent.AbstractCircuitBreaker.open, org.apache.commons.lang3.concurrent.EventCountCircuitBreaker.now, org.apache.commons.lang3.concurrent.EventCountCircuitBreaker$CheckIntervalData.<init>, java.util.concurrent.atomic.AtomicReference.set
        // Доступ к полям: org.apache.commons.lang3.concurrent.EventCountCircuitBreaker.checkIntervalData
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void close() {
        // Байткод инструкций: 12
        // Вызовы методов: org.apache.commons.lang3.concurrent.AbstractCircuitBreaker.close, org.apache.commons.lang3.concurrent.EventCountCircuitBreaker.now, org.apache.commons.lang3.concurrent.EventCountCircuitBreaker$CheckIntervalData.<init>, java.util.concurrent.atomic.AtomicReference.set
        // Доступ к полям: org.apache.commons.lang3.concurrent.EventCountCircuitBreaker.checkIntervalData
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private boolean performStateCheck(int arg0) {
        // Байткод инструкций: 49
        // Вызовы методов: org.apache.commons.lang3.concurrent.EventCountCircuitBreaker.now, java.util.concurrent.atomic.AtomicReference.get, org.apache.commons.lang3.concurrent.EventCountCircuitBreaker.nextCheckIntervalData, org.apache.commons.lang3.concurrent.EventCountCircuitBreaker.updateCheckIntervalData, org.apache.commons.lang3.concurrent.EventCountCircuitBreaker.stateStrategy
        // Доступ к полям: org.apache.commons.lang3.concurrent.EventCountCircuitBreaker.state, org.apache.commons.lang3.concurrent.EventCountCircuitBreaker.checkIntervalData
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private boolean updateCheckIntervalData(org.apache.commons.lang3.concurrent.EventCountCircuitBreaker$CheckIntervalData arg0, org.apache.commons.lang3.concurrent.EventCountCircuitBreaker$CheckIntervalData arg1) {
        // Байткод инструкций: 16
        // Вызовы методов: java.util.concurrent.atomic.AtomicReference.compareAndSet
        // Доступ к полям: org.apache.commons.lang3.concurrent.EventCountCircuitBreaker.checkIntervalData
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private void changeStateAndStartNewCheckInterval(org.apache.commons.lang3.concurrent.AbstractCircuitBreaker$State arg0) {
        // Байткод инструкций: 13
        // Вызовы методов: org.apache.commons.lang3.concurrent.EventCountCircuitBreaker.changeState, org.apache.commons.lang3.concurrent.EventCountCircuitBreaker.now, org.apache.commons.lang3.concurrent.EventCountCircuitBreaker$CheckIntervalData.<init>, java.util.concurrent.atomic.AtomicReference.set
        // Доступ к полям: org.apache.commons.lang3.concurrent.EventCountCircuitBreaker.checkIntervalData
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private org.apache.commons.lang3.concurrent.EventCountCircuitBreaker$CheckIntervalData nextCheckIntervalData(int arg0, org.apache.commons.lang3.concurrent.EventCountCircuitBreaker$CheckIntervalData arg1, org.apache.commons.lang3.concurrent.AbstractCircuitBreaker$State arg2, long arg3) {
        // Байткод инструкций: 22
        // Вызовы методов: org.apache.commons.lang3.concurrent.EventCountCircuitBreaker.stateStrategy, org.apache.commons.lang3.concurrent.EventCountCircuitBreaker$StateStrategy.isCheckIntervalFinished, org.apache.commons.lang3.concurrent.EventCountCircuitBreaker$CheckIntervalData.<init>, org.apache.commons.lang3.concurrent.EventCountCircuitBreaker$CheckIntervalData.increment
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    long now() {
        // Байткод инструкций: 2
        // Вызовы методов: java.lang.System.nanoTime
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    private static org.apache.commons.lang3.concurrent.EventCountCircuitBreaker$StateStrategy stateStrategy(org.apache.commons.lang3.concurrent.AbstractCircuitBreaker$State arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: java.util.Map.get
        // Доступ к полям: org.apache.commons.lang3.concurrent.EventCountCircuitBreaker.STRATEGY_MAP
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static java.util.Map createStrategyMap() {
        // Байткод инструкций: 23
        // Вызовы методов: java.util.EnumMap.<init>, org.apache.commons.lang3.concurrent.EventCountCircuitBreaker$StateStrategyClosed.<init>, java.util.Map.put, org.apache.commons.lang3.concurrent.EventCountCircuitBreaker$StateStrategyOpen.<init>
        // Доступ к полям: org.apache.commons.lang3.concurrent.AbstractCircuitBreaker$State.CLOSED, org.apache.commons.lang3.concurrent.AbstractCircuitBreaker$State.OPEN
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean incrementAndCheckState(java.lang.Object arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: org.apache.commons.lang3.concurrent.EventCountCircuitBreaker.incrementAndCheckState
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

}
