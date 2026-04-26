package org.apache.logging.log4j.core.pattern;

// Декомпилировано с демаппингом из: org/apache/logging/log4j/core/pattern/MdcPatternConverter.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public final class MdcPatternConverter extends org.apache.logging.log4j.core.pattern.LogEventPatternConverter {

    // ========== ПОЛЯ ==========
    private static final java.lang.ThreadLocal threadLocal;
    private static final int DEFAULT_STRING_BUILDER_SIZE = 64;
    private static final int MAX_STRING_BUILDER_SIZE;
    private final java.lang.String key;
    private final java.lang.String[] keys;
    private final boolean full;
    private static final org.apache.logging.log4j.util.TriConsumer WRITE_KEY_VALUES_INTO;

    // ========== МЕТОДЫ ==========

    private MdcPatternConverter(java.lang.String[] arg0) {
        // Байткод инструкций: 91
        // Строковые константы: "MDC{", "MDC", "mdc" и еще 1
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, org.apache.logging.log4j.core.pattern.LogEventPatternConverter.<init>, java.lang.String.indexOf и другие...
        // Доступ к полям: org.apache.logging.log4j.core.pattern.MdcPatternConverter.full, org.apache.logging.log4j.core.pattern.MdcPatternConverter.keys, org.apache.logging.log4j.core.pattern.MdcPatternConverter.key
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static org.apache.logging.log4j.core.pattern.MdcPatternConverter newInstance(java.lang.String[] arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: org.apache.logging.log4j.core.pattern.MdcPatternConverter.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void format(org.apache.logging.log4j.core.LogEvent arg0, java.lang.StringBuilder arg1) {
        // Байткод инструкций: 59
        // Строковые константы: "{}", "{}"
        // Вызовы методов: org.apache.logging.log4j.core.LogEvent.getContextData, org.apache.logging.log4j.util.ReadOnlyStringMap.size, java.lang.StringBuilder.append, org.apache.logging.log4j.core.pattern.MdcPatternConverter.appendFully, org.apache.logging.log4j.core.pattern.MdcPatternConverter.appendSelectedKeys и другие...
        // Доступ к полям: org.apache.logging.log4j.core.pattern.MdcPatternConverter.full, org.apache.logging.log4j.core.pattern.MdcPatternConverter.keys, org.apache.logging.log4j.core.pattern.MdcPatternConverter.key
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static void appendFully(org.apache.logging.log4j.util.ReadOnlyStringMap arg0, java.lang.StringBuilder arg1) {
        // Байткод инструкций: 21
        // Строковые константы: "{"
        // Вызовы методов: org.apache.logging.log4j.core.pattern.MdcPatternConverter.getStringBuilder, java.lang.StringBuilder.append, org.apache.logging.log4j.util.ReadOnlyStringMap.forEach, org.apache.logging.log4j.core.pattern.MdcPatternConverter.trimToMaxSize
        // Доступ к полям: org.apache.logging.log4j.core.pattern.MdcPatternConverter.WRITE_KEY_VALUES_INTO
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static void appendSelectedKeys(java.lang.String[] arg0, org.apache.logging.log4j.util.ReadOnlyStringMap arg1, java.lang.StringBuilder arg2) {
        // Байткод инструкций: 56
        // Строковые константы: "{", ", "
        // Вызовы методов: org.apache.logging.log4j.core.pattern.MdcPatternConverter.getStringBuilder, java.lang.StringBuilder.append, org.apache.logging.log4j.util.ReadOnlyStringMap.getValue, java.lang.StringBuilder.length, org.apache.logging.log4j.util.StringBuilders.appendValue и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static java.lang.StringBuilder getStringBuilder() {
        // Байткод инструкций: 20
        // Вызовы методов: java.lang.ThreadLocal.get, java.lang.StringBuilder.<init>, java.lang.ThreadLocal.set, java.lang.StringBuilder.setLength
        // Доступ к полям: org.apache.logging.log4j.core.pattern.MdcPatternConverter.threadLocal
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static void trimToMaxSize(java.lang.StringBuilder arg0) {
        // Байткод инструкций: 11
        // Вызовы методов: java.lang.StringBuilder.length, java.lang.StringBuilder.setLength, java.lang.StringBuilder.trimToSize
        // Доступ к полям: org.apache.logging.log4j.core.pattern.MdcPatternConverter.MAX_STRING_BUILDER_SIZE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
