package org.apache.logging.log4j.core.filter;

// Декомпилировано с демаппингом из: org/apache/logging/log4j/core/filter/BurstFilter.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public final class BurstFilter extends org.apache.logging.log4j.core.filter.AbstractFilter {

    // ========== ПОЛЯ ==========
    private static final long NANOS_IN_SECONDS = 1000000000;
    private static final int DEFAULT_RATE = 10;
    private static final int DEFAULT_RATE_MULTIPLE = 100;
    private static final int HASH_SHIFT = 32;
    private final org.apache.logging.log4j.Level level;
    private final long burstInterval;
    private final java.util.concurrent.DelayQueue history;
    private final java.util.Queue available;

    // ========== МЕТОДЫ ==========

    static org.apache.logging.log4j.core.filter.BurstFilter$LogDelay createLogDelay(long arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: org.apache.logging.log4j.core.filter.BurstFilter$LogDelay.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private BurstFilter(org.apache.logging.log4j.Level arg0, float arg1, long arg2, org.apache.logging.log4j.core.Filter$Result arg3, org.apache.logging.log4j.core.Filter$Result arg4) {
        // Байткод инструкций: 44
        // Числовые константы: 1.0E9
        // Вызовы методов: org.apache.logging.log4j.core.filter.AbstractFilter.<init>, java.util.concurrent.DelayQueue.<init>, java.util.concurrent.ConcurrentLinkedQueue.<init>, org.apache.logging.log4j.core.filter.BurstFilter.createLogDelay, java.util.Queue.add
        // Доступ к полям: org.apache.logging.log4j.core.filter.BurstFilter.history, org.apache.logging.log4j.core.filter.BurstFilter.available, org.apache.logging.log4j.core.filter.BurstFilter.level, org.apache.logging.log4j.core.filter.BurstFilter.burstInterval
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public org.apache.logging.log4j.core.Filter$Result filter(org.apache.logging.log4j.core.Logger arg0, org.apache.logging.log4j.Level arg1, org.apache.logging.log4j.Marker arg2, java.lang.String arg3, java.lang.Object[] arg4) {
        // Байткод инструкций: 4
        // Вызовы методов: org.apache.logging.log4j.core.filter.BurstFilter.filter
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.logging.log4j.core.Filter$Result filter(org.apache.logging.log4j.core.Logger arg0, org.apache.logging.log4j.Level arg1, org.apache.logging.log4j.Marker arg2, java.lang.Object arg3, java.lang.Throwable arg4) {
        // Байткод инструкций: 4
        // Вызовы методов: org.apache.logging.log4j.core.filter.BurstFilter.filter
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.logging.log4j.core.Filter$Result filter(org.apache.logging.log4j.core.Logger arg0, org.apache.logging.log4j.Level arg1, org.apache.logging.log4j.Marker arg2, org.apache.logging.log4j.message.Message arg3, java.lang.Throwable arg4) {
        // Байткод инструкций: 4
        // Вызовы методов: org.apache.logging.log4j.core.filter.BurstFilter.filter
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.logging.log4j.core.Filter$Result filter(org.apache.logging.log4j.core.LogEvent arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: org.apache.logging.log4j.core.LogEvent.getLevel, org.apache.logging.log4j.core.filter.BurstFilter.filter
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.logging.log4j.core.Filter$Result filter(org.apache.logging.log4j.core.Logger arg0, org.apache.logging.log4j.Level arg1, org.apache.logging.log4j.Marker arg2, java.lang.String arg3, java.lang.Object arg4) {
        // Байткод инструкций: 4
        // Вызовы методов: org.apache.logging.log4j.core.filter.BurstFilter.filter
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.logging.log4j.core.Filter$Result filter(org.apache.logging.log4j.core.Logger arg0, org.apache.logging.log4j.Level arg1, org.apache.logging.log4j.Marker arg2, java.lang.String arg3, java.lang.Object arg4, java.lang.Object arg5) {
        // Байткод инструкций: 4
        // Вызовы методов: org.apache.logging.log4j.core.filter.BurstFilter.filter
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.logging.log4j.core.Filter$Result filter(org.apache.logging.log4j.core.Logger arg0, org.apache.logging.log4j.Level arg1, org.apache.logging.log4j.Marker arg2, java.lang.String arg3, java.lang.Object arg4, java.lang.Object arg5, java.lang.Object arg6) {
        // Байткод инструкций: 4
        // Вызовы методов: org.apache.logging.log4j.core.filter.BurstFilter.filter
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.logging.log4j.core.Filter$Result filter(org.apache.logging.log4j.core.Logger arg0, org.apache.logging.log4j.Level arg1, org.apache.logging.log4j.Marker arg2, java.lang.String arg3, java.lang.Object arg4, java.lang.Object arg5, java.lang.Object arg6, java.lang.Object arg7) {
        // Байткод инструкций: 4
        // Вызовы методов: org.apache.logging.log4j.core.filter.BurstFilter.filter
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.logging.log4j.core.Filter$Result filter(org.apache.logging.log4j.core.Logger arg0, org.apache.logging.log4j.Level arg1, org.apache.logging.log4j.Marker arg2, java.lang.String arg3, java.lang.Object arg4, java.lang.Object arg5, java.lang.Object arg6, java.lang.Object arg7, java.lang.Object arg8) {
        // Байткод инструкций: 4
        // Вызовы методов: org.apache.logging.log4j.core.filter.BurstFilter.filter
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.logging.log4j.core.Filter$Result filter(org.apache.logging.log4j.core.Logger arg0, org.apache.logging.log4j.Level arg1, org.apache.logging.log4j.Marker arg2, java.lang.String arg3, java.lang.Object arg4, java.lang.Object arg5, java.lang.Object arg6, java.lang.Object arg7, java.lang.Object arg8, java.lang.Object arg9) {
        // Байткод инструкций: 4
        // Вызовы методов: org.apache.logging.log4j.core.filter.BurstFilter.filter
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.logging.log4j.core.Filter$Result filter(org.apache.logging.log4j.core.Logger arg0, org.apache.logging.log4j.Level arg1, org.apache.logging.log4j.Marker arg2, java.lang.String arg3, java.lang.Object arg4, java.lang.Object arg5, java.lang.Object arg6, java.lang.Object arg7, java.lang.Object arg8, java.lang.Object arg9, java.lang.Object arg10) {
        // Байткод инструкций: 4
        // Вызовы методов: org.apache.logging.log4j.core.filter.BurstFilter.filter
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.logging.log4j.core.Filter$Result filter(org.apache.logging.log4j.core.Logger arg0, org.apache.logging.log4j.Level arg1, org.apache.logging.log4j.Marker arg2, java.lang.String arg3, java.lang.Object arg4, java.lang.Object arg5, java.lang.Object arg6, java.lang.Object arg7, java.lang.Object arg8, java.lang.Object arg9, java.lang.Object arg10, java.lang.Object arg11) {
        // Байткод инструкций: 4
        // Вызовы методов: org.apache.logging.log4j.core.filter.BurstFilter.filter
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.logging.log4j.core.Filter$Result filter(org.apache.logging.log4j.core.Logger arg0, org.apache.logging.log4j.Level arg1, org.apache.logging.log4j.Marker arg2, java.lang.String arg3, java.lang.Object arg4, java.lang.Object arg5, java.lang.Object arg6, java.lang.Object arg7, java.lang.Object arg8, java.lang.Object arg9, java.lang.Object arg10, java.lang.Object arg11, java.lang.Object arg12) {
        // Байткод инструкций: 4
        // Вызовы методов: org.apache.logging.log4j.core.filter.BurstFilter.filter
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.logging.log4j.core.Filter$Result filter(org.apache.logging.log4j.core.Logger arg0, org.apache.logging.log4j.Level arg1, org.apache.logging.log4j.Marker arg2, java.lang.String arg3, java.lang.Object arg4, java.lang.Object arg5, java.lang.Object arg6, java.lang.Object arg7, java.lang.Object arg8, java.lang.Object arg9, java.lang.Object arg10, java.lang.Object arg11, java.lang.Object arg12, java.lang.Object arg13) {
        // Байткод инструкций: 4
        // Вызовы методов: org.apache.logging.log4j.core.filter.BurstFilter.filter
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private org.apache.logging.log4j.core.Filter$Result filter(org.apache.logging.log4j.Level arg0) {
        // Байткод инструкций: 52
        // Вызовы методов: org.apache.logging.log4j.Level.isMoreSpecificThan, java.util.concurrent.DelayQueue.poll, java.util.Queue.add, java.util.Queue.poll, org.apache.logging.log4j.core.filter.BurstFilter$LogDelay.setDelay и другие...
        // Доступ к полям: org.apache.logging.log4j.core.filter.BurstFilter.level, org.apache.logging.log4j.core.filter.BurstFilter.history, org.apache.logging.log4j.core.filter.BurstFilter.available, org.apache.logging.log4j.core.filter.BurstFilter.burstInterval, org.apache.logging.log4j.core.filter.BurstFilter.onMatch
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int getAvailable() {
        // Байткод инструкций: 4
        // Вызовы методов: java.util.Queue.size
        // Доступ к полям: org.apache.logging.log4j.core.filter.BurstFilter.available
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public void clear() {
        // Байткод инструкций: 25
        // Вызовы методов: java.util.concurrent.DelayQueue.iterator, java.util.Iterator.hasNext, java.util.Iterator.next, java.util.concurrent.DelayQueue.remove, java.util.Queue.add
        // Доступ к полям: org.apache.logging.log4j.core.filter.BurstFilter.history, org.apache.logging.log4j.core.filter.BurstFilter.available
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.String toString() {
        // Байткод инструкций: 22
        // Строковые константы: "level=", ", interval=", ", max="
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, org.apache.logging.log4j.Level.toString, java.util.concurrent.DelayQueue.size, java.lang.StringBuilder.toString
        // Доступ к полям: org.apache.logging.log4j.core.filter.BurstFilter.level, org.apache.logging.log4j.core.filter.BurstFilter.burstInterval, org.apache.logging.log4j.core.filter.BurstFilter.history
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static org.apache.logging.log4j.core.filter.BurstFilter$Builder newBuilder() {
        // Байткод инструкций: 4
        // Вызовы методов: org.apache.logging.log4j.core.filter.BurstFilter$Builder.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    BurstFilter(org.apache.logging.log4j.Level arg0, float arg1, long arg2, org.apache.logging.log4j.core.Filter$Result arg3, org.apache.logging.log4j.core.Filter$Result arg4, org.apache.logging.log4j.core.filter.BurstFilter$1 arg5) {
        // Байткод инструкций: 8
        // Вызовы методов: org.apache.logging.log4j.core.filter.BurstFilter.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
