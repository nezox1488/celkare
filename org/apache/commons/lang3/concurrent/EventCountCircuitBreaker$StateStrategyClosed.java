package org.apache.commons.lang3.concurrent;

// Декомпилировано с демаппингом из: org/apache/commons/lang3/concurrent/EventCountCircuitBreaker$StateStrategyClosed.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

class EventCountCircuitBreaker$StateStrategyClosed extends org.apache.commons.lang3.concurrent.EventCountCircuitBreaker$StateStrategy {

    // ========== МЕТОДЫ ==========

    private EventCountCircuitBreaker$StateStrategyClosed() {
        // Байткод инструкций: 4
        // Вызовы методов: org.apache.commons.lang3.concurrent.EventCountCircuitBreaker$StateStrategy.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean isStateTransition(org.apache.commons.lang3.concurrent.EventCountCircuitBreaker arg0, org.apache.commons.lang3.concurrent.EventCountCircuitBreaker$CheckIntervalData arg1, org.apache.commons.lang3.concurrent.EventCountCircuitBreaker$CheckIntervalData arg2) {
        // Байткод инструкций: 11
        // Вызовы методов: org.apache.commons.lang3.concurrent.EventCountCircuitBreaker$CheckIntervalData.getEventCount, org.apache.commons.lang3.concurrent.EventCountCircuitBreaker.getOpeningThreshold
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    protected long fetchCheckInterval(org.apache.commons.lang3.concurrent.EventCountCircuitBreaker arg0) {
        // Байткод инструкций: 3
        // Вызовы методов: org.apache.commons.lang3.concurrent.EventCountCircuitBreaker.getOpeningInterval
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    EventCountCircuitBreaker$StateStrategyClosed(org.apache.commons.lang3.concurrent.EventCountCircuitBreaker$1 arg0) {
        // Байткод инструкций: 3
        // Вызовы методов: org.apache.commons.lang3.concurrent.EventCountCircuitBreaker$StateStrategyClosed.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
