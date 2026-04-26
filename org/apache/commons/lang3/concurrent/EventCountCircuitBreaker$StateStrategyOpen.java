package org.apache.commons.lang3.concurrent;

// Декомпилировано с демаппингом из: org/apache/commons/lang3/concurrent/EventCountCircuitBreaker$StateStrategyOpen.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

class EventCountCircuitBreaker$StateStrategyOpen extends org.apache.commons.lang3.concurrent.EventCountCircuitBreaker$StateStrategy {

    // ========== МЕТОДЫ ==========

    private EventCountCircuitBreaker$StateStrategyOpen() {
        // Байткод инструкций: 4
        // Вызовы методов: org.apache.commons.lang3.concurrent.EventCountCircuitBreaker$StateStrategy.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean isStateTransition(org.apache.commons.lang3.concurrent.EventCountCircuitBreaker arg0, org.apache.commons.lang3.concurrent.EventCountCircuitBreaker$CheckIntervalData arg1, org.apache.commons.lang3.concurrent.EventCountCircuitBreaker$CheckIntervalData arg2) {
        // Байткод инструкций: 17
        // Вызовы методов: org.apache.commons.lang3.concurrent.EventCountCircuitBreaker$CheckIntervalData.getCheckIntervalStart, org.apache.commons.lang3.concurrent.EventCountCircuitBreaker$CheckIntervalData.getEventCount, org.apache.commons.lang3.concurrent.EventCountCircuitBreaker.getClosingThreshold
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    protected long fetchCheckInterval(org.apache.commons.lang3.concurrent.EventCountCircuitBreaker arg0) {
        // Байткод инструкций: 3
        // Вызовы методов: org.apache.commons.lang3.concurrent.EventCountCircuitBreaker.getClosingInterval
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    EventCountCircuitBreaker$StateStrategyOpen(org.apache.commons.lang3.concurrent.EventCountCircuitBreaker$1 arg0) {
        // Байткод инструкций: 3
        // Вызовы методов: org.apache.commons.lang3.concurrent.EventCountCircuitBreaker$StateStrategyOpen.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
