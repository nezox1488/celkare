package org.apache.logging.log4j.core.filter;

// Декомпилировано с демаппингом из: org/apache/logging/log4j/core/filter/MapFilter.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public class MapFilter extends org.apache.logging.log4j.core.filter.AbstractFilter {

    // ========== ПОЛЯ ==========
    private final org.apache.logging.log4j.util.IndexedStringMap map;
    private final boolean isAnd;

    // ========== МЕТОДЫ ==========

    protected MapFilter(java.util.Map arg0, boolean arg1, org.apache.logging.log4j.core.Filter$Result arg2, org.apache.logging.log4j.core.Filter$Result arg3) {
        // Байткод инструкций: 41
        // Строковые константы: "map cannot be null"
        // Вызовы методов: org.apache.logging.log4j.core.filter.AbstractFilter.<init>, java.util.Objects.requireNonNull, java.util.Map.size, org.apache.logging.log4j.util.SortedArrayStringMap.<init>, java.util.Map.entrySet
        // Доступ к полям: org.apache.logging.log4j.core.filter.MapFilter.isAnd, org.apache.logging.log4j.core.filter.MapFilter.map
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public org.apache.logging.log4j.core.Filter$Result filter(org.apache.logging.log4j.core.Logger arg0, org.apache.logging.log4j.Level arg1, org.apache.logging.log4j.Marker arg2, org.apache.logging.log4j.message.Message arg3, java.lang.Throwable arg4) {
        // Байткод инструкций: 19
        // Вызовы методов: org.apache.logging.log4j.core.filter.MapFilter.filter
        // Доступ к полям: org.apache.logging.log4j.core.filter.MapFilter.onMatch, org.apache.logging.log4j.core.filter.MapFilter.onMismatch, org.apache.logging.log4j.core.Filter$Result.NEUTRAL
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.logging.log4j.core.Filter$Result filter(org.apache.logging.log4j.core.LogEvent arg0) {
        // Байткод инструкций: 22
        // Вызовы методов: org.apache.logging.log4j.core.LogEvent.getMessage, org.apache.logging.log4j.core.filter.MapFilter.filter
        // Доступ к полям: org.apache.logging.log4j.core.filter.MapFilter.onMatch, org.apache.logging.log4j.core.filter.MapFilter.onMismatch, org.apache.logging.log4j.core.Filter$Result.NEUTRAL
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected boolean filter(org.apache.logging.log4j.message.MapMessage arg0) {
        // Байткод инструкций: 51
        // Вызовы методов: org.apache.logging.log4j.util.IndexedStringMap.size, org.apache.logging.log4j.util.IndexedStringMap.getKeyAt, org.apache.logging.log4j.message.MapMessage.get, org.apache.logging.log4j.util.IndexedStringMap.getValueAt, java.util.List.contains и другие...
        // Доступ к полям: org.apache.logging.log4j.core.filter.MapFilter.map, org.apache.logging.log4j.core.filter.MapFilter.isAnd
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    protected boolean filter(java.util.Map arg0) {
        // Байткод инструкций: 52
        // Вызовы методов: org.apache.logging.log4j.util.IndexedStringMap.size, org.apache.logging.log4j.util.IndexedStringMap.getKeyAt, java.util.Map.get, org.apache.logging.log4j.util.IndexedStringMap.getValueAt, java.util.List.contains и другие...
        // Доступ к полям: org.apache.logging.log4j.core.filter.MapFilter.map, org.apache.logging.log4j.core.filter.MapFilter.isAnd
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    protected boolean filter(org.apache.logging.log4j.util.ReadOnlyStringMap arg0) {
        // Байткод инструкций: 52
        // Вызовы методов: org.apache.logging.log4j.util.IndexedStringMap.size, org.apache.logging.log4j.util.IndexedStringMap.getKeyAt, org.apache.logging.log4j.util.ReadOnlyStringMap.getValue, org.apache.logging.log4j.util.IndexedStringMap.getValueAt, java.util.List.contains и другие...
        // Доступ к полям: org.apache.logging.log4j.core.filter.MapFilter.map, org.apache.logging.log4j.core.filter.MapFilter.isAnd
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public org.apache.logging.log4j.core.Filter$Result filter(org.apache.logging.log4j.core.Logger arg0, org.apache.logging.log4j.Level arg1, org.apache.logging.log4j.Marker arg2, java.lang.String arg3, java.lang.Object arg4) {
        // Байткод инструкций: 2
        // Доступ к полям: org.apache.logging.log4j.core.Filter$Result.NEUTRAL
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.logging.log4j.core.Filter$Result filter(org.apache.logging.log4j.core.Logger arg0, org.apache.logging.log4j.Level arg1, org.apache.logging.log4j.Marker arg2, java.lang.String arg3, java.lang.Object arg4, java.lang.Object arg5) {
        // Байткод инструкций: 2
        // Доступ к полям: org.apache.logging.log4j.core.Filter$Result.NEUTRAL
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.logging.log4j.core.Filter$Result filter(org.apache.logging.log4j.core.Logger arg0, org.apache.logging.log4j.Level arg1, org.apache.logging.log4j.Marker arg2, java.lang.String arg3, java.lang.Object arg4, java.lang.Object arg5, java.lang.Object arg6) {
        // Байткод инструкций: 2
        // Доступ к полям: org.apache.logging.log4j.core.Filter$Result.NEUTRAL
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.logging.log4j.core.Filter$Result filter(org.apache.logging.log4j.core.Logger arg0, org.apache.logging.log4j.Level arg1, org.apache.logging.log4j.Marker arg2, java.lang.String arg3, java.lang.Object arg4, java.lang.Object arg5, java.lang.Object arg6, java.lang.Object arg7) {
        // Байткод инструкций: 2
        // Доступ к полям: org.apache.logging.log4j.core.Filter$Result.NEUTRAL
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.logging.log4j.core.Filter$Result filter(org.apache.logging.log4j.core.Logger arg0, org.apache.logging.log4j.Level arg1, org.apache.logging.log4j.Marker arg2, java.lang.String arg3, java.lang.Object arg4, java.lang.Object arg5, java.lang.Object arg6, java.lang.Object arg7, java.lang.Object arg8) {
        // Байткод инструкций: 2
        // Доступ к полям: org.apache.logging.log4j.core.Filter$Result.NEUTRAL
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.logging.log4j.core.Filter$Result filter(org.apache.logging.log4j.core.Logger arg0, org.apache.logging.log4j.Level arg1, org.apache.logging.log4j.Marker arg2, java.lang.String arg3, java.lang.Object arg4, java.lang.Object arg5, java.lang.Object arg6, java.lang.Object arg7, java.lang.Object arg8, java.lang.Object arg9) {
        // Байткод инструкций: 2
        // Доступ к полям: org.apache.logging.log4j.core.Filter$Result.NEUTRAL
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.logging.log4j.core.Filter$Result filter(org.apache.logging.log4j.core.Logger arg0, org.apache.logging.log4j.Level arg1, org.apache.logging.log4j.Marker arg2, java.lang.String arg3, java.lang.Object arg4, java.lang.Object arg5, java.lang.Object arg6, java.lang.Object arg7, java.lang.Object arg8, java.lang.Object arg9, java.lang.Object arg10) {
        // Байткод инструкций: 2
        // Доступ к полям: org.apache.logging.log4j.core.Filter$Result.NEUTRAL
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.logging.log4j.core.Filter$Result filter(org.apache.logging.log4j.core.Logger arg0, org.apache.logging.log4j.Level arg1, org.apache.logging.log4j.Marker arg2, java.lang.String arg3, java.lang.Object arg4, java.lang.Object arg5, java.lang.Object arg6, java.lang.Object arg7, java.lang.Object arg8, java.lang.Object arg9, java.lang.Object arg10, java.lang.Object arg11) {
        // Байткод инструкций: 2
        // Доступ к полям: org.apache.logging.log4j.core.Filter$Result.NEUTRAL
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.logging.log4j.core.Filter$Result filter(org.apache.logging.log4j.core.Logger arg0, org.apache.logging.log4j.Level arg1, org.apache.logging.log4j.Marker arg2, java.lang.String arg3, java.lang.Object arg4, java.lang.Object arg5, java.lang.Object arg6, java.lang.Object arg7, java.lang.Object arg8, java.lang.Object arg9, java.lang.Object arg10, java.lang.Object arg11, java.lang.Object arg12) {
        // Байткод инструкций: 2
        // Доступ к полям: org.apache.logging.log4j.core.Filter$Result.NEUTRAL
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.logging.log4j.core.Filter$Result filter(org.apache.logging.log4j.core.Logger arg0, org.apache.logging.log4j.Level arg1, org.apache.logging.log4j.Marker arg2, java.lang.String arg3, java.lang.Object arg4, java.lang.Object arg5, java.lang.Object arg6, java.lang.Object arg7, java.lang.Object arg8, java.lang.Object arg9, java.lang.Object arg10, java.lang.Object arg11, java.lang.Object arg12, java.lang.Object arg13) {
        // Байткод инструкций: 2
        // Доступ к полям: org.apache.logging.log4j.core.Filter$Result.NEUTRAL
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String toString() {
        // Байткод инструкций: 76
        // Строковые константы: "isAnd=", ", {", ", "
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, org.apache.logging.log4j.util.IndexedStringMap.size, org.apache.logging.log4j.util.IndexedStringMap.getValueAt, java.util.List.size и другие...
        // Доступ к полям: org.apache.logging.log4j.core.filter.MapFilter.isAnd, org.apache.logging.log4j.core.filter.MapFilter.map
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected boolean isAnd() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.logging.log4j.core.filter.MapFilter.isAnd
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    protected java.util.Map getMap() {
        // Байткод инструкций: 17
        // Вызовы методов: org.apache.logging.log4j.util.IndexedStringMap.size, java.util.HashMap.<init>, org.apache.logging.log4j.core.filter.MapFilter$1.<init>, org.apache.logging.log4j.util.IndexedStringMap.forEach
        // Доступ к полям: org.apache.logging.log4j.core.filter.MapFilter.map
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected org.apache.logging.log4j.util.IndexedReadOnlyStringMap getStringMap() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.logging.log4j.core.filter.MapFilter.map
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static org.apache.logging.log4j.core.filter.MapFilter createFilter(org.apache.logging.log4j.core.util.KeyValuePair[] arg0, java.lang.String arg1, org.apache.logging.log4j.core.Filter$Result arg2, org.apache.logging.log4j.core.Filter$Result arg3) {
        // Байткод инструкций: 122
        // Строковые константы: "keys and values must be specif...", "A null key is not valid in Map...", "A null value for key " и еще 3
        // Вызовы методов: org.apache.logging.log4j.Logger.error, java.util.HashMap.<init>, org.apache.logging.log4j.core.util.KeyValuePair.getKey, org.apache.logging.log4j.core.util.KeyValuePair.getValue, java.lang.StringBuilder.<init> и другие...
        // Доступ к полям: org.apache.logging.log4j.core.filter.MapFilter.LOGGER
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
