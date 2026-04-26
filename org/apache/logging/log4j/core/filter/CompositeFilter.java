package org.apache.logging.log4j.core.filter;

// Декомпилировано с демаппингом из: org/apache/logging/log4j/core/filter/CompositeFilter.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public final class CompositeFilter extends org.apache.logging.log4j.core.AbstractLifeCycle implements java.lang.Iterable, org.apache.logging.log4j.core.Filter {

    // ========== ПОЛЯ ==========
    private static final org.apache.logging.log4j.core.Filter[] EMPTY_FILTERS;
    private final org.apache.logging.log4j.core.Filter[] filters;

    // ========== МЕТОДЫ ==========

    private CompositeFilter() {
        // Байткод инструкций: 6
        // Вызовы методов: org.apache.logging.log4j.core.AbstractLifeCycle.<init>
        // Доступ к полям: org.apache.logging.log4j.core.filter.CompositeFilter.EMPTY_FILTERS, org.apache.logging.log4j.core.filter.CompositeFilter.filters
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private CompositeFilter(org.apache.logging.log4j.core.Filter[] arg0) {
        // Байткод инструкций: 12
        // Вызовы методов: org.apache.logging.log4j.core.AbstractLifeCycle.<init>
        // Доступ к полям: org.apache.logging.log4j.core.filter.CompositeFilter.EMPTY_FILTERS, org.apache.logging.log4j.core.filter.CompositeFilter.filters
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public org.apache.logging.log4j.core.filter.CompositeFilter addFilter(org.apache.logging.log4j.core.Filter arg0) {
        // Байткод инструкций: 77
        // Вызовы методов: org.apache.logging.log4j.core.filter.CompositeFilter.size, java.util.Arrays.copyOf, org.apache.logging.log4j.core.filter.CompositeFilter.<init> и другие...
        // Доступ к полям: org.apache.logging.log4j.core.filter.CompositeFilter.filters
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.logging.log4j.core.filter.CompositeFilter removeFilter(org.apache.logging.log4j.core.Filter arg0) {
        // Байткод инструкций: 59
        // Вызовы методов: java.util.Arrays.asList, java.util.ArrayList.<init>, java.util.List.remove, java.util.List.toArray, org.apache.logging.log4j.core.filter.CompositeFilter.<init> и другие...
        // Доступ к полям: org.apache.logging.log4j.core.filter.CompositeFilter.filters
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Iterator iterator() {
        // Байткод инструкций: 6
        // Вызовы методов: org.apache.logging.log4j.core.util.ObjectArrayIterator.<init>
        // Доступ к полям: org.apache.logging.log4j.core.filter.CompositeFilter.filters
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.List getFilters() {
        // Байткод инструкций: 4
        // Вызовы методов: java.util.Arrays.asList
        // Доступ к полям: org.apache.logging.log4j.core.filter.CompositeFilter.filters
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.logging.log4j.core.Filter[] getFiltersArray() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.logging.log4j.core.filter.CompositeFilter.filters
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean isEmpty() {
        // Байткод инструкций: 10
        // Доступ к полям: org.apache.logging.log4j.core.filter.CompositeFilter.filters
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public int size() {
        // Байткод инструкций: 4
        // Доступ к полям: org.apache.logging.log4j.core.filter.CompositeFilter.filters
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public void start() {
        // Байткод инструкций: 26
        // Вызовы методов: org.apache.logging.log4j.core.filter.CompositeFilter.setStarting, org.apache.logging.log4j.core.Filter.start, org.apache.logging.log4j.core.filter.CompositeFilter.setStarted
        // Доступ к полям: org.apache.logging.log4j.core.filter.CompositeFilter.filters
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean stop(long arg0, java.util.concurrent.TimeUnit arg1) {
        // Байткод инструкций: 39
        // Вызовы методов: org.apache.logging.log4j.core.filter.CompositeFilter.setStopping, org.apache.logging.log4j.core.LifeCycle2.stop, org.apache.logging.log4j.core.Filter.stop, org.apache.logging.log4j.core.filter.CompositeFilter.setStopped
        // Доступ к полям: org.apache.logging.log4j.core.filter.CompositeFilter.filters
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public org.apache.logging.log4j.core.Filter$Result getOnMismatch() {
        // Байткод инструкций: 2
        // Доступ к полям: org.apache.logging.log4j.core.Filter$Result.NEUTRAL
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.logging.log4j.core.Filter$Result getOnMatch() {
        // Байткод инструкций: 2
        // Доступ к полям: org.apache.logging.log4j.core.Filter$Result.NEUTRAL
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.logging.log4j.core.Filter$Result filter(org.apache.logging.log4j.core.Logger arg0, org.apache.logging.log4j.Level arg1, org.apache.logging.log4j.Marker arg2, java.lang.String arg3, java.lang.Object[] arg4) {
        // Байткод инструкций: 36
        // Вызовы методов: org.apache.logging.log4j.core.Filter.filter
        // Доступ к полям: org.apache.logging.log4j.core.Filter$Result.NEUTRAL, org.apache.logging.log4j.core.filter.CompositeFilter.filters, org.apache.logging.log4j.core.Filter$Result.ACCEPT, org.apache.logging.log4j.core.Filter$Result.DENY
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.logging.log4j.core.Filter$Result filter(org.apache.logging.log4j.core.Logger arg0, org.apache.logging.log4j.Level arg1, org.apache.logging.log4j.Marker arg2, java.lang.String arg3, java.lang.Object arg4) {
        // Байткод инструкций: 36
        // Вызовы методов: org.apache.logging.log4j.core.Filter.filter
        // Доступ к полям: org.apache.logging.log4j.core.Filter$Result.NEUTRAL, org.apache.logging.log4j.core.filter.CompositeFilter.filters, org.apache.logging.log4j.core.Filter$Result.ACCEPT, org.apache.logging.log4j.core.Filter$Result.DENY
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.logging.log4j.core.Filter$Result filter(org.apache.logging.log4j.core.Logger arg0, org.apache.logging.log4j.Level arg1, org.apache.logging.log4j.Marker arg2, java.lang.String arg3, java.lang.Object arg4, java.lang.Object arg5) {
        // Байткод инструкций: 37
        // Вызовы методов: org.apache.logging.log4j.core.Filter.filter
        // Доступ к полям: org.apache.logging.log4j.core.Filter$Result.NEUTRAL, org.apache.logging.log4j.core.filter.CompositeFilter.filters, org.apache.logging.log4j.core.Filter$Result.ACCEPT, org.apache.logging.log4j.core.Filter$Result.DENY
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.logging.log4j.core.Filter$Result filter(org.apache.logging.log4j.core.Logger arg0, org.apache.logging.log4j.Level arg1, org.apache.logging.log4j.Marker arg2, java.lang.String arg3, java.lang.Object arg4, java.lang.Object arg5, java.lang.Object arg6) {
        // Байткод инструкций: 38
        // Вызовы методов: org.apache.logging.log4j.core.Filter.filter
        // Доступ к полям: org.apache.logging.log4j.core.Filter$Result.NEUTRAL, org.apache.logging.log4j.core.filter.CompositeFilter.filters, org.apache.logging.log4j.core.Filter$Result.ACCEPT, org.apache.logging.log4j.core.Filter$Result.DENY
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.logging.log4j.core.Filter$Result filter(org.apache.logging.log4j.core.Logger arg0, org.apache.logging.log4j.Level arg1, org.apache.logging.log4j.Marker arg2, java.lang.String arg3, java.lang.Object arg4, java.lang.Object arg5, java.lang.Object arg6, java.lang.Object arg7) {
        // Байткод инструкций: 39
        // Вызовы методов: org.apache.logging.log4j.core.Filter.filter
        // Доступ к полям: org.apache.logging.log4j.core.Filter$Result.NEUTRAL, org.apache.logging.log4j.core.filter.CompositeFilter.filters, org.apache.logging.log4j.core.Filter$Result.ACCEPT, org.apache.logging.log4j.core.Filter$Result.DENY
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.logging.log4j.core.Filter$Result filter(org.apache.logging.log4j.core.Logger arg0, org.apache.logging.log4j.Level arg1, org.apache.logging.log4j.Marker arg2, java.lang.String arg3, java.lang.Object arg4, java.lang.Object arg5, java.lang.Object arg6, java.lang.Object arg7, java.lang.Object arg8) {
        // Байткод инструкций: 40
        // Вызовы методов: org.apache.logging.log4j.core.Filter.filter
        // Доступ к полям: org.apache.logging.log4j.core.Filter$Result.NEUTRAL, org.apache.logging.log4j.core.filter.CompositeFilter.filters, org.apache.logging.log4j.core.Filter$Result.ACCEPT, org.apache.logging.log4j.core.Filter$Result.DENY
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.logging.log4j.core.Filter$Result filter(org.apache.logging.log4j.core.Logger arg0, org.apache.logging.log4j.Level arg1, org.apache.logging.log4j.Marker arg2, java.lang.String arg3, java.lang.Object arg4, java.lang.Object arg5, java.lang.Object arg6, java.lang.Object arg7, java.lang.Object arg8, java.lang.Object arg9) {
        // Байткод инструкций: 41
        // Вызовы методов: org.apache.logging.log4j.core.Filter.filter
        // Доступ к полям: org.apache.logging.log4j.core.Filter$Result.NEUTRAL, org.apache.logging.log4j.core.filter.CompositeFilter.filters, org.apache.logging.log4j.core.Filter$Result.ACCEPT, org.apache.logging.log4j.core.Filter$Result.DENY
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.logging.log4j.core.Filter$Result filter(org.apache.logging.log4j.core.Logger arg0, org.apache.logging.log4j.Level arg1, org.apache.logging.log4j.Marker arg2, java.lang.String arg3, java.lang.Object arg4, java.lang.Object arg5, java.lang.Object arg6, java.lang.Object arg7, java.lang.Object arg8, java.lang.Object arg9, java.lang.Object arg10) {
        // Байткод инструкций: 42
        // Вызовы методов: org.apache.logging.log4j.core.Filter.filter
        // Доступ к полям: org.apache.logging.log4j.core.Filter$Result.NEUTRAL, org.apache.logging.log4j.core.filter.CompositeFilter.filters, org.apache.logging.log4j.core.Filter$Result.ACCEPT, org.apache.logging.log4j.core.Filter$Result.DENY
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.logging.log4j.core.Filter$Result filter(org.apache.logging.log4j.core.Logger arg0, org.apache.logging.log4j.Level arg1, org.apache.logging.log4j.Marker arg2, java.lang.String arg3, java.lang.Object arg4, java.lang.Object arg5, java.lang.Object arg6, java.lang.Object arg7, java.lang.Object arg8, java.lang.Object arg9, java.lang.Object arg10, java.lang.Object arg11) {
        // Байткод инструкций: 43
        // Вызовы методов: org.apache.logging.log4j.core.Filter.filter
        // Доступ к полям: org.apache.logging.log4j.core.Filter$Result.NEUTRAL, org.apache.logging.log4j.core.filter.CompositeFilter.filters, org.apache.logging.log4j.core.Filter$Result.ACCEPT, org.apache.logging.log4j.core.Filter$Result.DENY
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.logging.log4j.core.Filter$Result filter(org.apache.logging.log4j.core.Logger arg0, org.apache.logging.log4j.Level arg1, org.apache.logging.log4j.Marker arg2, java.lang.String arg3, java.lang.Object arg4, java.lang.Object arg5, java.lang.Object arg6, java.lang.Object arg7, java.lang.Object arg8, java.lang.Object arg9, java.lang.Object arg10, java.lang.Object arg11, java.lang.Object arg12) {
        // Байткод инструкций: 44
        // Вызовы методов: org.apache.logging.log4j.core.Filter.filter
        // Доступ к полям: org.apache.logging.log4j.core.Filter$Result.NEUTRAL, org.apache.logging.log4j.core.filter.CompositeFilter.filters, org.apache.logging.log4j.core.Filter$Result.ACCEPT, org.apache.logging.log4j.core.Filter$Result.DENY
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.logging.log4j.core.Filter$Result filter(org.apache.logging.log4j.core.Logger arg0, org.apache.logging.log4j.Level arg1, org.apache.logging.log4j.Marker arg2, java.lang.String arg3, java.lang.Object arg4, java.lang.Object arg5, java.lang.Object arg6, java.lang.Object arg7, java.lang.Object arg8, java.lang.Object arg9, java.lang.Object arg10, java.lang.Object arg11, java.lang.Object arg12, java.lang.Object arg13) {
        // Байткод инструкций: 45
        // Вызовы методов: org.apache.logging.log4j.core.Filter.filter
        // Доступ к полям: org.apache.logging.log4j.core.Filter$Result.NEUTRAL, org.apache.logging.log4j.core.filter.CompositeFilter.filters, org.apache.logging.log4j.core.Filter$Result.ACCEPT, org.apache.logging.log4j.core.Filter$Result.DENY
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.logging.log4j.core.Filter$Result filter(org.apache.logging.log4j.core.Logger arg0, org.apache.logging.log4j.Level arg1, org.apache.logging.log4j.Marker arg2, java.lang.Object arg3, java.lang.Throwable arg4) {
        // Байткод инструкций: 36
        // Вызовы методов: org.apache.logging.log4j.core.Filter.filter
        // Доступ к полям: org.apache.logging.log4j.core.Filter$Result.NEUTRAL, org.apache.logging.log4j.core.filter.CompositeFilter.filters, org.apache.logging.log4j.core.Filter$Result.ACCEPT, org.apache.logging.log4j.core.Filter$Result.DENY
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.logging.log4j.core.Filter$Result filter(org.apache.logging.log4j.core.Logger arg0, org.apache.logging.log4j.Level arg1, org.apache.logging.log4j.Marker arg2, org.apache.logging.log4j.message.Message arg3, java.lang.Throwable arg4) {
        // Байткод инструкций: 36
        // Вызовы методов: org.apache.logging.log4j.core.Filter.filter
        // Доступ к полям: org.apache.logging.log4j.core.Filter$Result.NEUTRAL, org.apache.logging.log4j.core.filter.CompositeFilter.filters, org.apache.logging.log4j.core.Filter$Result.ACCEPT, org.apache.logging.log4j.core.Filter$Result.DENY
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.logging.log4j.core.Filter$Result filter(org.apache.logging.log4j.core.LogEvent arg0) {
        // Байткод инструкций: 32
        // Вызовы методов: org.apache.logging.log4j.core.Filter.filter
        // Доступ к полям: org.apache.logging.log4j.core.Filter$Result.NEUTRAL, org.apache.logging.log4j.core.filter.CompositeFilter.filters, org.apache.logging.log4j.core.Filter$Result.ACCEPT, org.apache.logging.log4j.core.Filter$Result.DENY
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String toString() {
        // Байткод инструкций: 48
        // Строковые константы: ", "
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.length, java.lang.StringBuilder.append, java.lang.Object.toString, java.lang.StringBuilder.toString
        // Доступ к полям: org.apache.logging.log4j.core.filter.CompositeFilter.filters
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static org.apache.logging.log4j.core.filter.CompositeFilter createFilters(org.apache.logging.log4j.core.Filter[] arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: org.apache.logging.log4j.core.filter.CompositeFilter.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
