package org.apache.logging.log4j.core.filter;

// Декомпилировано с демаппингом из: org/apache/logging/log4j/core/filter/StructuredDataFilter.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public final class StructuredDataFilter extends org.apache.logging.log4j.core.filter.MapFilter {

    // ========== ПОЛЯ ==========
    private static final int MAX_BUFFER_SIZE = 2048;
    private static java.lang.ThreadLocal threadLocalStringBuilder;

    // ========== МЕТОДЫ ==========

    private StructuredDataFilter(java.util.Map arg0, boolean arg1, org.apache.logging.log4j.core.Filter$Result arg2, org.apache.logging.log4j.core.Filter$Result arg3) {
        // Байткод инструкций: 7
        // Вызовы методов: org.apache.logging.log4j.core.filter.MapFilter.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public org.apache.logging.log4j.core.Filter$Result filter(org.apache.logging.log4j.core.Logger arg0, org.apache.logging.log4j.Level arg1, org.apache.logging.log4j.Marker arg2, org.apache.logging.log4j.message.Message arg3, java.lang.Throwable arg4) {
        // Байткод инструкций: 11
        // Вызовы методов: org.apache.logging.log4j.core.filter.StructuredDataFilter.filter
        // Доступ к полям: org.apache.logging.log4j.core.Filter$Result.NEUTRAL
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.logging.log4j.core.Filter$Result filter(org.apache.logging.log4j.core.LogEvent arg0) {
        // Байткод инструкций: 16
        // Вызовы методов: org.apache.logging.log4j.core.LogEvent.getMessage, org.apache.logging.log4j.core.filter.StructuredDataFilter.filter, org.apache.logging.log4j.core.filter.MapFilter.filter
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected org.apache.logging.log4j.core.Filter$Result filter(org.apache.logging.log4j.message.StructuredDataMessage arg0) {
        // Байткод инструкций: 60
        // Вызовы методов: org.apache.logging.log4j.core.filter.StructuredDataFilter.getStringMap, org.apache.logging.log4j.util.IndexedReadOnlyStringMap.size, org.apache.logging.log4j.util.IndexedReadOnlyStringMap.getKeyAt, org.apache.logging.log4j.core.filter.StructuredDataFilter.getValue, org.apache.logging.log4j.util.IndexedReadOnlyStringMap.getValueAt и другие...
        // Доступ к полям: org.apache.logging.log4j.core.filter.StructuredDataFilter.onMatch, org.apache.logging.log4j.core.filter.StructuredDataFilter.onMismatch
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private java.lang.StringBuilder getValue(org.apache.logging.log4j.message.StructuredDataMessage arg0, java.lang.String arg1) {
        // Байткод инструкций: 54
        // Строковые константы: "id", "id.name", "type" и еще 1
        // Вызовы методов: org.apache.logging.log4j.core.filter.StructuredDataFilter.getStringBuilder, java.lang.String.equalsIgnoreCase, org.apache.logging.log4j.message.StructuredDataMessage.getId, org.apache.logging.log4j.message.StructuredDataId.formatTo, org.apache.logging.log4j.message.StructuredDataId.getName и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private java.lang.StringBuilder getStringBuilder() {
        // Байткод инструкций: 29
        // Вызовы методов: java.lang.ThreadLocal.get, java.lang.StringBuilder.<init>, java.lang.ThreadLocal.set, java.lang.StringBuilder.length, java.lang.StringBuilder.setLength
        // Доступ к полям: org.apache.logging.log4j.core.filter.StructuredDataFilter.threadLocalStringBuilder
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private java.lang.StringBuilder appendOrNull(java.lang.String arg0, java.lang.StringBuilder arg1) {
        // Байткод инструкций: 11
        // Вызовы методов: java.lang.StringBuilder.append
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private boolean listContainsValue(java.util.List arg0, java.lang.StringBuilder arg1) {
        // Байткод инструкций: 59
        // Вызовы методов: java.util.List.size, java.util.List.get, java.lang.String.length, java.lang.StringBuilder.length, org.apache.logging.log4j.util.StringBuilders.equals и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static org.apache.logging.log4j.core.filter.StructuredDataFilter createFilter(org.apache.logging.log4j.core.util.KeyValuePair[] arg0, java.lang.String arg1, org.apache.logging.log4j.core.Filter$Result arg2, org.apache.logging.log4j.core.Filter$Result arg3) {
        // Байткод инструкций: 122
        // Строковые константы: "keys and values must be specif...", "A null key is not valid in Map...", "A null value for key " и еще 3
        // Вызовы методов: org.apache.logging.log4j.Logger.error, java.util.HashMap.<init>, org.apache.logging.log4j.core.util.KeyValuePair.getKey, org.apache.logging.log4j.core.util.KeyValuePair.getValue, java.lang.StringBuilder.<init> и другие...
        // Доступ к полям: org.apache.logging.log4j.core.filter.StructuredDataFilter.LOGGER
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
