package org.apache.logging.log4j.core.util;

// Декомпилировано с демаппингом из: org/apache/logging/log4j/core/util/Transform.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public final class Transform {

    // ========== ПОЛЯ ==========
    private static final java.lang.String CDATA_START = "<![CDATA[";
    private static final java.lang.String CDATA_END = "]]>";
    private static final java.lang.String CDATA_PSEUDO_END = "]]&gt;";
    private static final java.lang.String CDATA_EMBEDED_END = "]]>]]&gt;<![CDATA[";
    private static final int CDATA_END_LEN;

    // ========== МЕТОДЫ ==========

    private Transform() {
        // Байткод инструкций: 3
        // Вызовы методов: java.lang.Object.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static java.lang.String escapeHtmlTags(java.lang.String arg0) {
        // Байткод инструкций: 104
        // Строковые константы: "&lt;", "&gt;", "&amp;" и еще 1
        // Вызовы методов: org.apache.logging.log4j.util.Strings.isEmpty, java.lang.String.indexOf, java.lang.String.length, java.lang.StringBuilder.<init>, java.lang.String.charAt и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static void appendEscapingCData(java.lang.StringBuilder arg0, java.lang.String arg1) {
        // Байткод инструкций: 56
        // Строковые константы: "]]>", "]]>]]&gt;<![CDATA[", "]]>"
        // Вызовы методов: java.lang.String.indexOf, java.lang.StringBuilder.append, java.lang.String.substring, java.lang.String.length и другие...
        // Доступ к полям: org.apache.logging.log4j.core.util.Transform.CDATA_END_LEN
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static java.lang.String escapeJsonControlCharacters(java.lang.String arg0) {
        // Байткод инструкций: 164
        // Строковые константы: "\", "\", "\" и еще 6
        // Вызовы методов: org.apache.logging.log4j.util.Strings.isEmpty, java.lang.String.indexOf, java.lang.String.length, java.lang.StringBuilder.<init>, java.lang.String.charAt и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
