package org.yaml.snakeyaml.external.com.google.gdata.util.common.base;

// Декомпилировано с демаппингом из: org/yaml/snakeyaml/external/com/google/gdata/util/common/base/PercentEscaper.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public class PercentEscaper extends org.yaml.snakeyaml.external.com.google.gdata.util.common.base.UnicodeEscaper {

    // ========== ПОЛЯ ==========
    public static final java.lang.String SAFECHARS_URLENCODER = "-_.*";
    public static final java.lang.String SAFEPATHCHARS_URLENCODER = "-_.!~*'()@:$&,;=";
    public static final java.lang.String SAFEQUERYSTRINGCHARS_URLENCODER = "-_.!~*'()@:$,;/?:";
    private static final char[] URI_ESCAPED_SPACE;
    private static final char[] UPPER_HEX_DIGITS;
    private final boolean plusForSpace;
    private final boolean[] safeOctets;

    // ========== МЕТОДЫ ==========

    public PercentEscaper(java.lang.String arg0, boolean arg1) {
        // Байткод инструкций: 42
        // Строковые константы: ".*[0-9A-Za-z].*", "Alphanumeric characters are al...", " " и еще 3
        // Вызовы методов: org.yaml.snakeyaml.external.com.google.gdata.util.common.base.UnicodeEscaper.<init>, java.lang.String.matches, java.lang.IllegalArgumentException.<init>, java.lang.String.contains, org.yaml.snakeyaml.external.com.google.gdata.util.common.base.PercentEscaper.createSafeOctets
        // Доступ к полям: org.yaml.snakeyaml.external.com.google.gdata.util.common.base.PercentEscaper.plusForSpace, org.yaml.snakeyaml.external.com.google.gdata.util.common.base.PercentEscaper.safeOctets
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static boolean[] createSafeOctets(java.lang.String arg0) {
        // Байткод инструкций: 95
        // Вызовы методов: java.lang.String.toCharArray, java.lang.Math.max и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected int nextEscapeIndex(java.lang.CharSequence arg0, int arg1, int arg2) {
        // Байткод инструкций: 25
        // Вызовы методов: java.lang.CharSequence.charAt
        // Доступ к полям: org.yaml.snakeyaml.external.com.google.gdata.util.common.base.PercentEscaper.safeOctets
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public java.lang.String escape(java.lang.String arg0) {
        // Байткод инструкций: 35
        // Вызовы методов: java.lang.String.length, java.lang.String.charAt, org.yaml.snakeyaml.external.com.google.gdata.util.common.base.PercentEscaper.escapeSlow
        // Доступ к полям: org.yaml.snakeyaml.external.com.google.gdata.util.common.base.PercentEscaper.safeOctets
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected char[] escape(int arg0) {
        // Байткод инструкций: 324
        // Строковые константы: "Invalid unicode character valu..."
        // Числовые константы: 65535, 1114111
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.lang.IllegalArgumentException.<init> и другие...
        // Доступ к полям: org.yaml.snakeyaml.external.com.google.gdata.util.common.base.PercentEscaper.safeOctets, org.yaml.snakeyaml.external.com.google.gdata.util.common.base.PercentEscaper.plusForSpace, org.yaml.snakeyaml.external.com.google.gdata.util.common.base.PercentEscaper.URI_ESCAPED_SPACE, org.yaml.snakeyaml.external.com.google.gdata.util.common.base.PercentEscaper.UPPER_HEX_DIGITS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
