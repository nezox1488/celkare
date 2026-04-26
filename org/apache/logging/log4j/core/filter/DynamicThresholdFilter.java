package org.apache.logging.log4j.core.filter;

// Декомпилировано с демаппингом из: org/apache/logging/log4j/core/filter/DynamicThresholdFilter.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public final class DynamicThresholdFilter extends org.apache.logging.log4j.core.filter.AbstractFilter {

    // ========== ПОЛЯ ==========
    private org.apache.logging.log4j.Level defaultThreshold;
    private final java.lang.String key;
    private final org.apache.logging.log4j.core.ContextDataInjector injector;
    private java.util.Map levelMap;

    // ========== МЕТОДЫ ==========

    public static org.apache.logging.log4j.core.filter.DynamicThresholdFilter createFilter(java.lang.String arg0, org.apache.logging.log4j.core.util.KeyValuePair[] arg1, org.apache.logging.log4j.Level arg2, org.apache.logging.log4j.core.Filter$Result arg3, org.apache.logging.log4j.core.Filter$Result arg4) {
        // Байткод инструкций: 47
        // Вызовы методов: java.util.HashMap.<init>, org.apache.logging.log4j.core.util.KeyValuePair.getKey, org.apache.logging.log4j.core.util.KeyValuePair.getValue, org.apache.logging.log4j.Level.toLevel, java.util.Map.put
        // Доступ к полям: org.apache.logging.log4j.Level.ERROR
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private DynamicThresholdFilter(java.lang.String arg0, java.util.Map arg1, org.apache.logging.log4j.Level arg2, org.apache.logging.log4j.core.Filter$Result arg3, org.apache.logging.log4j.core.Filter$Result arg4) {
        // Байткод инструкций: 29
        // Строковые константы: "key cannot be null"
        // Вызовы методов: org.apache.logging.log4j.core.filter.AbstractFilter.<init>, org.apache.logging.log4j.core.impl.ContextDataInjectorFactory.createInjector, java.util.HashMap.<init>, java.util.Objects.requireNonNull
        // Доступ к полям: org.apache.logging.log4j.Level.ERROR, org.apache.logging.log4j.core.filter.DynamicThresholdFilter.defaultThreshold, org.apache.logging.log4j.core.filter.DynamicThresholdFilter.injector, org.apache.logging.log4j.core.filter.DynamicThresholdFilter.levelMap, org.apache.logging.log4j.core.filter.DynamicThresholdFilter.key
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean equals(java.lang.Object arg0) {
        // Байткод инструкций: 80
        // Вызовы методов: org.apache.logging.log4j.core.filter.AbstractFilter.equalsImpl, java.lang.Object.getClass, org.apache.logging.log4j.Level.equals, java.lang.String.equals, java.util.Map.equals и другие...
        // Доступ к полям: org.apache.logging.log4j.core.filter.DynamicThresholdFilter.defaultThreshold, org.apache.logging.log4j.core.filter.DynamicThresholdFilter.key, org.apache.logging.log4j.core.filter.DynamicThresholdFilter.levelMap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private org.apache.logging.log4j.core.Filter$Result filter(org.apache.logging.log4j.Level arg0, org.apache.logging.log4j.util.ReadOnlyStringMap arg1) {
        // Байткод инструкций: 35
        // Вызовы методов: org.apache.logging.log4j.util.ReadOnlyStringMap.getValue, java.util.Map.get, org.apache.logging.log4j.Level.isMoreSpecificThan
        // Доступ к полям: org.apache.logging.log4j.core.filter.DynamicThresholdFilter.key, org.apache.logging.log4j.core.filter.DynamicThresholdFilter.levelMap, org.apache.logging.log4j.core.filter.DynamicThresholdFilter.defaultThreshold, org.apache.logging.log4j.core.filter.DynamicThresholdFilter.onMatch, org.apache.logging.log4j.core.filter.DynamicThresholdFilter.onMismatch
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.logging.log4j.core.Filter$Result filter(org.apache.logging.log4j.core.LogEvent arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: org.apache.logging.log4j.core.LogEvent.getLevel, org.apache.logging.log4j.core.LogEvent.getContextData, org.apache.logging.log4j.core.filter.DynamicThresholdFilter.filter
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.logging.log4j.core.Filter$Result filter(org.apache.logging.log4j.core.Logger arg0, org.apache.logging.log4j.Level arg1, org.apache.logging.log4j.Marker arg2, org.apache.logging.log4j.message.Message arg3, java.lang.Throwable arg4) {
        // Байткод инструкций: 6
        // Вызовы методов: org.apache.logging.log4j.core.filter.DynamicThresholdFilter.currentContextData, org.apache.logging.log4j.core.filter.DynamicThresholdFilter.filter
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.logging.log4j.core.Filter$Result filter(org.apache.logging.log4j.core.Logger arg0, org.apache.logging.log4j.Level arg1, org.apache.logging.log4j.Marker arg2, java.lang.Object arg3, java.lang.Throwable arg4) {
        // Байткод инструкций: 6
        // Вызовы методов: org.apache.logging.log4j.core.filter.DynamicThresholdFilter.currentContextData, org.apache.logging.log4j.core.filter.DynamicThresholdFilter.filter
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.logging.log4j.core.Filter$Result filter(org.apache.logging.log4j.core.Logger arg0, org.apache.logging.log4j.Level arg1, org.apache.logging.log4j.Marker arg2, java.lang.String arg3, java.lang.Object[] arg4) {
        // Байткод инструкций: 6
        // Вызовы методов: org.apache.logging.log4j.core.filter.DynamicThresholdFilter.currentContextData, org.apache.logging.log4j.core.filter.DynamicThresholdFilter.filter
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private org.apache.logging.log4j.util.ReadOnlyStringMap currentContextData() {
        // Байткод инструкций: 4
        // Вызовы методов: org.apache.logging.log4j.core.ContextDataInjector.rawContextData
        // Доступ к полям: org.apache.logging.log4j.core.filter.DynamicThresholdFilter.injector
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.logging.log4j.core.Filter$Result filter(org.apache.logging.log4j.core.Logger arg0, org.apache.logging.log4j.Level arg1, org.apache.logging.log4j.Marker arg2, java.lang.String arg3, java.lang.Object arg4) {
        // Байткод инструкций: 6
        // Вызовы методов: org.apache.logging.log4j.core.filter.DynamicThresholdFilter.currentContextData, org.apache.logging.log4j.core.filter.DynamicThresholdFilter.filter
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.logging.log4j.core.Filter$Result filter(org.apache.logging.log4j.core.Logger arg0, org.apache.logging.log4j.Level arg1, org.apache.logging.log4j.Marker arg2, java.lang.String arg3, java.lang.Object arg4, java.lang.Object arg5) {
        // Байткод инструкций: 6
        // Вызовы методов: org.apache.logging.log4j.core.filter.DynamicThresholdFilter.currentContextData, org.apache.logging.log4j.core.filter.DynamicThresholdFilter.filter
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.logging.log4j.core.Filter$Result filter(org.apache.logging.log4j.core.Logger arg0, org.apache.logging.log4j.Level arg1, org.apache.logging.log4j.Marker arg2, java.lang.String arg3, java.lang.Object arg4, java.lang.Object arg5, java.lang.Object arg6) {
        // Байткод инструкций: 6
        // Вызовы методов: org.apache.logging.log4j.core.filter.DynamicThresholdFilter.currentContextData, org.apache.logging.log4j.core.filter.DynamicThresholdFilter.filter
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.logging.log4j.core.Filter$Result filter(org.apache.logging.log4j.core.Logger arg0, org.apache.logging.log4j.Level arg1, org.apache.logging.log4j.Marker arg2, java.lang.String arg3, java.lang.Object arg4, java.lang.Object arg5, java.lang.Object arg6, java.lang.Object arg7) {
        // Байткод инструкций: 6
        // Вызовы методов: org.apache.logging.log4j.core.filter.DynamicThresholdFilter.currentContextData, org.apache.logging.log4j.core.filter.DynamicThresholdFilter.filter
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.logging.log4j.core.Filter$Result filter(org.apache.logging.log4j.core.Logger arg0, org.apache.logging.log4j.Level arg1, org.apache.logging.log4j.Marker arg2, java.lang.String arg3, java.lang.Object arg4, java.lang.Object arg5, java.lang.Object arg6, java.lang.Object arg7, java.lang.Object arg8) {
        // Байткод инструкций: 6
        // Вызовы методов: org.apache.logging.log4j.core.filter.DynamicThresholdFilter.currentContextData, org.apache.logging.log4j.core.filter.DynamicThresholdFilter.filter
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.logging.log4j.core.Filter$Result filter(org.apache.logging.log4j.core.Logger arg0, org.apache.logging.log4j.Level arg1, org.apache.logging.log4j.Marker arg2, java.lang.String arg3, java.lang.Object arg4, java.lang.Object arg5, java.lang.Object arg6, java.lang.Object arg7, java.lang.Object arg8, java.lang.Object arg9) {
        // Байткод инструкций: 6
        // Вызовы методов: org.apache.logging.log4j.core.filter.DynamicThresholdFilter.currentContextData, org.apache.logging.log4j.core.filter.DynamicThresholdFilter.filter
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.logging.log4j.core.Filter$Result filter(org.apache.logging.log4j.core.Logger arg0, org.apache.logging.log4j.Level arg1, org.apache.logging.log4j.Marker arg2, java.lang.String arg3, java.lang.Object arg4, java.lang.Object arg5, java.lang.Object arg6, java.lang.Object arg7, java.lang.Object arg8, java.lang.Object arg9, java.lang.Object arg10) {
        // Байткод инструкций: 6
        // Вызовы методов: org.apache.logging.log4j.core.filter.DynamicThresholdFilter.currentContextData, org.apache.logging.log4j.core.filter.DynamicThresholdFilter.filter
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.logging.log4j.core.Filter$Result filter(org.apache.logging.log4j.core.Logger arg0, org.apache.logging.log4j.Level arg1, org.apache.logging.log4j.Marker arg2, java.lang.String arg3, java.lang.Object arg4, java.lang.Object arg5, java.lang.Object arg6, java.lang.Object arg7, java.lang.Object arg8, java.lang.Object arg9, java.lang.Object arg10, java.lang.Object arg11) {
        // Байткод инструкций: 6
        // Вызовы методов: org.apache.logging.log4j.core.filter.DynamicThresholdFilter.currentContextData, org.apache.logging.log4j.core.filter.DynamicThresholdFilter.filter
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.logging.log4j.core.Filter$Result filter(org.apache.logging.log4j.core.Logger arg0, org.apache.logging.log4j.Level arg1, org.apache.logging.log4j.Marker arg2, java.lang.String arg3, java.lang.Object arg4, java.lang.Object arg5, java.lang.Object arg6, java.lang.Object arg7, java.lang.Object arg8, java.lang.Object arg9, java.lang.Object arg10, java.lang.Object arg11, java.lang.Object arg12) {
        // Байткод инструкций: 6
        // Вызовы методов: org.apache.logging.log4j.core.filter.DynamicThresholdFilter.currentContextData, org.apache.logging.log4j.core.filter.DynamicThresholdFilter.filter
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.logging.log4j.core.Filter$Result filter(org.apache.logging.log4j.core.Logger arg0, org.apache.logging.log4j.Level arg1, org.apache.logging.log4j.Marker arg2, java.lang.String arg3, java.lang.Object arg4, java.lang.Object arg5, java.lang.Object arg6, java.lang.Object arg7, java.lang.Object arg8, java.lang.Object arg9, java.lang.Object arg10, java.lang.Object arg11, java.lang.Object arg12, java.lang.Object arg13) {
        // Байткод инструкций: 6
        // Вызовы методов: org.apache.logging.log4j.core.filter.DynamicThresholdFilter.currentContextData, org.apache.logging.log4j.core.filter.DynamicThresholdFilter.filter
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String getKey() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.logging.log4j.core.filter.DynamicThresholdFilter.key
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Map getLevelMap() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.logging.log4j.core.filter.DynamicThresholdFilter.levelMap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int hashCode() {
        // Байткод инструкций: 52
        // Вызовы методов: org.apache.logging.log4j.core.filter.AbstractFilter.hashCodeImpl, org.apache.logging.log4j.Level.hashCode, java.lang.String.hashCode, java.util.Map.hashCode и другие...
        // Доступ к полям: org.apache.logging.log4j.core.filter.DynamicThresholdFilter.defaultThreshold, org.apache.logging.log4j.core.filter.DynamicThresholdFilter.key, org.apache.logging.log4j.core.filter.DynamicThresholdFilter.levelMap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public java.lang.String toString() {
        // Байткод инструкций: 71
        // Строковые константы: "key=", ", default=", ", "
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.util.Map.size, java.util.Map.entrySet, java.util.Set.iterator и другие...
        // Доступ к полям: org.apache.logging.log4j.core.filter.DynamicThresholdFilter.key, org.apache.logging.log4j.core.filter.DynamicThresholdFilter.defaultThreshold, org.apache.logging.log4j.core.filter.DynamicThresholdFilter.levelMap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
