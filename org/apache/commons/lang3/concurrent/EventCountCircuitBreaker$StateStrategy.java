package org.apache.commons.lang3.concurrent;

// Декомпилировано с демаппингом из: org/apache/commons/lang3/concurrent/EventCountCircuitBreaker$StateStrategy.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

abstract class EventCountCircuitBreaker$StateStrategy {

    // ========== МЕТОДЫ ==========

    private EventCountCircuitBreaker$StateStrategy() {
        // Байткод инструкций: 3
        // Вызовы методов: java.lang.Object.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean isCheckIntervalFinished(org.apache.commons.lang3.concurrent.EventCountCircuitBreaker arg0, org.apache.commons.lang3.concurrent.EventCountCircuitBreaker$CheckIntervalData arg1, long arg2) {
        // Байткод инструкций: 15
        // Вызовы методов: org.apache.commons.lang3.concurrent.EventCountCircuitBreaker$CheckIntervalData.getCheckIntervalStart, org.apache.commons.lang3.concurrent.EventCountCircuitBreaker$StateStrategy.fetchCheckInterval
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public abstract boolean isStateTransition(org.apache.commons.lang3.concurrent.EventCountCircuitBreaker arg0, org.apache.commons.lang3.concurrent.EventCountCircuitBreaker$CheckIntervalData arg1, org.apache.commons.lang3.concurrent.EventCountCircuitBreaker$CheckIntervalData arg2);

    protected abstract long fetchCheckInterval(org.apache.commons.lang3.concurrent.EventCountCircuitBreaker arg0);

    EventCountCircuitBreaker$StateStrategy(org.apache.commons.lang3.concurrent.EventCountCircuitBreaker$1 arg0) {
        // Байткод инструкций: 3
        // Вызовы методов: org.apache.commons.lang3.concurrent.EventCountCircuitBreaker$StateStrategy.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
