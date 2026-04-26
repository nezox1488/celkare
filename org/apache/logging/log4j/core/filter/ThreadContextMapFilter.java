package org.apache.logging.log4j.core.filter;

// Декомпилировано с демаппингом из: org/apache/logging/log4j/core/filter/ThreadContextMapFilter.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public class ThreadContextMapFilter extends org.apache.logging.log4j.core.filter.MapFilter {

    // ========== ПОЛЯ ==========
    private final org.apache.logging.log4j.core.ContextDataInjector injector;
    private final java.lang.String key;
    private final java.lang.String value;
    private final boolean useMap;

    // ========== МЕТОДЫ ==========

    public ThreadContextMapFilter(java.util.Map arg0, boolean arg1, org.apache.logging.log4j.core.Filter$Result arg2, org.apache.logging.log4j.core.Filter$Result arg3) {
        // Байткод инструкций: 68
        // Вызовы методов: org.apache.logging.log4j.core.filter.MapFilter.<init>, org.apache.logging.log4j.core.impl.ContextDataInjectorFactory.createInjector, java.util.Map.size, java.util.Map.entrySet, java.util.Set.iterator и другие...
        // Доступ к полям: org.apache.logging.log4j.core.filter.ThreadContextMapFilter.injector, org.apache.logging.log4j.core.filter.ThreadContextMapFilter.key, org.apache.logging.log4j.core.filter.ThreadContextMapFilter.value, org.apache.logging.log4j.core.filter.ThreadContextMapFilter.useMap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public org.apache.logging.log4j.core.Filter$Result filter(org.apache.logging.log4j.core.Logger arg0, org.apache.logging.log4j.Level arg1, org.apache.logging.log4j.Marker arg2, java.lang.String arg3, java.lang.Object[] arg4) {
        // Байткод инструкций: 3
        // Вызовы методов: org.apache.logging.log4j.core.filter.ThreadContextMapFilter.filter
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.logging.log4j.core.Filter$Result filter(org.apache.logging.log4j.core.Logger arg0, org.apache.logging.log4j.Level arg1, org.apache.logging.log4j.Marker arg2, java.lang.Object arg3, java.lang.Throwable arg4) {
        // Байткод инструкций: 3
        // Вызовы методов: org.apache.logging.log4j.core.filter.ThreadContextMapFilter.filter
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.logging.log4j.core.Filter$Result filter(org.apache.logging.log4j.core.Logger arg0, org.apache.logging.log4j.Level arg1, org.apache.logging.log4j.Marker arg2, org.apache.logging.log4j.message.Message arg3, java.lang.Throwable arg4) {
        // Байткод инструкций: 3
        // Вызовы методов: org.apache.logging.log4j.core.filter.ThreadContextMapFilter.filter
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private org.apache.logging.log4j.core.Filter$Result filter() {
        // Байткод инструкций: 83
        // Вызовы методов: org.apache.logging.log4j.core.filter.ThreadContextMapFilter.getStringMap, org.apache.logging.log4j.util.IndexedReadOnlyStringMap.size, org.apache.logging.log4j.core.filter.ThreadContextMapFilter.currentContextData, org.apache.logging.log4j.util.IndexedReadOnlyStringMap.getKeyAt, org.apache.logging.log4j.util.ReadOnlyStringMap.getValue и другие...
        // Доступ к полям: org.apache.logging.log4j.core.filter.ThreadContextMapFilter.useMap, org.apache.logging.log4j.core.filter.ThreadContextMapFilter.value, org.apache.logging.log4j.core.filter.ThreadContextMapFilter.key, org.apache.logging.log4j.core.filter.ThreadContextMapFilter.onMatch, org.apache.logging.log4j.core.filter.ThreadContextMapFilter.onMismatch
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private org.apache.logging.log4j.util.ReadOnlyStringMap currentContextData() {
        // Байткод инструкций: 4
        // Вызовы методов: org.apache.logging.log4j.core.ContextDataInjector.rawContextData
        // Доступ к полям: org.apache.logging.log4j.core.filter.ThreadContextMapFilter.injector
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.logging.log4j.core.Filter$Result filter(org.apache.logging.log4j.core.LogEvent arg0) {
        // Байткод инструкций: 13
        // Вызовы методов: org.apache.logging.log4j.core.LogEvent.getContextData, org.apache.logging.log4j.core.filter.MapFilter.filter
        // Доступ к полям: org.apache.logging.log4j.core.filter.ThreadContextMapFilter.onMatch, org.apache.logging.log4j.core.filter.ThreadContextMapFilter.onMismatch
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.logging.log4j.core.Filter$Result filter(org.apache.logging.log4j.core.Logger arg0, org.apache.logging.log4j.Level arg1, org.apache.logging.log4j.Marker arg2, java.lang.String arg3, java.lang.Object arg4) {
        // Байткод инструкций: 3
        // Вызовы методов: org.apache.logging.log4j.core.filter.ThreadContextMapFilter.filter
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.logging.log4j.core.Filter$Result filter(org.apache.logging.log4j.core.Logger arg0, org.apache.logging.log4j.Level arg1, org.apache.logging.log4j.Marker arg2, java.lang.String arg3, java.lang.Object arg4, java.lang.Object arg5) {
        // Байткод инструкций: 3
        // Вызовы методов: org.apache.logging.log4j.core.filter.ThreadContextMapFilter.filter
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.logging.log4j.core.Filter$Result filter(org.apache.logging.log4j.core.Logger arg0, org.apache.logging.log4j.Level arg1, org.apache.logging.log4j.Marker arg2, java.lang.String arg3, java.lang.Object arg4, java.lang.Object arg5, java.lang.Object arg6) {
        // Байткод инструкций: 3
        // Вызовы методов: org.apache.logging.log4j.core.filter.ThreadContextMapFilter.filter
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.logging.log4j.core.Filter$Result filter(org.apache.logging.log4j.core.Logger arg0, org.apache.logging.log4j.Level arg1, org.apache.logging.log4j.Marker arg2, java.lang.String arg3, java.lang.Object arg4, java.lang.Object arg5, java.lang.Object arg6, java.lang.Object arg7) {
        // Байткод инструкций: 3
        // Вызовы методов: org.apache.logging.log4j.core.filter.ThreadContextMapFilter.filter
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.logging.log4j.core.Filter$Result filter(org.apache.logging.log4j.core.Logger arg0, org.apache.logging.log4j.Level arg1, org.apache.logging.log4j.Marker arg2, java.lang.String arg3, java.lang.Object arg4, java.lang.Object arg5, java.lang.Object arg6, java.lang.Object arg7, java.lang.Object arg8) {
        // Байткод инструкций: 3
        // Вызовы методов: org.apache.logging.log4j.core.filter.ThreadContextMapFilter.filter
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.logging.log4j.core.Filter$Result filter(org.apache.logging.log4j.core.Logger arg0, org.apache.logging.log4j.Level arg1, org.apache.logging.log4j.Marker arg2, java.lang.String arg3, java.lang.Object arg4, java.lang.Object arg5, java.lang.Object arg6, java.lang.Object arg7, java.lang.Object arg8, java.lang.Object arg9) {
        // Байткод инструкций: 3
        // Вызовы методов: org.apache.logging.log4j.core.filter.ThreadContextMapFilter.filter
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.logging.log4j.core.Filter$Result filter(org.apache.logging.log4j.core.Logger arg0, org.apache.logging.log4j.Level arg1, org.apache.logging.log4j.Marker arg2, java.lang.String arg3, java.lang.Object arg4, java.lang.Object arg5, java.lang.Object arg6, java.lang.Object arg7, java.lang.Object arg8, java.lang.Object arg9, java.lang.Object arg10) {
        // Байткод инструкций: 3
        // Вызовы методов: org.apache.logging.log4j.core.filter.ThreadContextMapFilter.filter
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.logging.log4j.core.Filter$Result filter(org.apache.logging.log4j.core.Logger arg0, org.apache.logging.log4j.Level arg1, org.apache.logging.log4j.Marker arg2, java.lang.String arg3, java.lang.Object arg4, java.lang.Object arg5, java.lang.Object arg6, java.lang.Object arg7, java.lang.Object arg8, java.lang.Object arg9, java.lang.Object arg10, java.lang.Object arg11) {
        // Байткод инструкций: 3
        // Вызовы методов: org.apache.logging.log4j.core.filter.ThreadContextMapFilter.filter
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.logging.log4j.core.Filter$Result filter(org.apache.logging.log4j.core.Logger arg0, org.apache.logging.log4j.Level arg1, org.apache.logging.log4j.Marker arg2, java.lang.String arg3, java.lang.Object arg4, java.lang.Object arg5, java.lang.Object arg6, java.lang.Object arg7, java.lang.Object arg8, java.lang.Object arg9, java.lang.Object arg10, java.lang.Object arg11, java.lang.Object arg12) {
        // Байткод инструкций: 3
        // Вызовы методов: org.apache.logging.log4j.core.filter.ThreadContextMapFilter.filter
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.logging.log4j.core.Filter$Result filter(org.apache.logging.log4j.core.Logger arg0, org.apache.logging.log4j.Level arg1, org.apache.logging.log4j.Marker arg2, java.lang.String arg3, java.lang.Object arg4, java.lang.Object arg5, java.lang.Object arg6, java.lang.Object arg7, java.lang.Object arg8, java.lang.Object arg9, java.lang.Object arg10, java.lang.Object arg11, java.lang.Object arg12, java.lang.Object arg13) {
        // Байткод инструкций: 3
        // Вызовы методов: org.apache.logging.log4j.core.filter.ThreadContextMapFilter.filter
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static org.apache.logging.log4j.core.filter.ThreadContextMapFilter createFilter(org.apache.logging.log4j.core.util.KeyValuePair[] arg0, java.lang.String arg1, org.apache.logging.log4j.core.Filter$Result arg2, org.apache.logging.log4j.core.Filter$Result arg3) {
        // Байткод инструкций: 122
        // Строковые константы: "key and value pairs must be sp...", "A null key is not valid in Map...", "A null value for key " и еще 3
        // Вызовы методов: org.apache.logging.log4j.Logger.error, java.util.HashMap.<init>, org.apache.logging.log4j.core.util.KeyValuePair.getKey, org.apache.logging.log4j.core.util.KeyValuePair.getValue, java.lang.StringBuilder.<init> и другие...
        // Доступ к полям: org.apache.logging.log4j.core.filter.ThreadContextMapFilter.LOGGER
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
