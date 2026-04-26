package org.yaml.snakeyaml.external.com.google.gdata.util.common.base;

// Декомпилировано с демаппингом из: org/yaml/snakeyaml/external/com/google/gdata/util/common/base/UnicodeEscaper.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public abstract class UnicodeEscaper implements org.yaml.snakeyaml.external.com.google.gdata.util.common.base.Escaper {

    // ========== ПОЛЯ ==========
    private static final int DEST_PAD = 32;
    private static final java.lang.ThreadLocal DEST_TL;
    static final boolean $assertionsDisabled;

    // ========== МЕТОДЫ ==========

    public UnicodeEscaper() {
        // Байткод инструкций: 3
        // Вызовы методов: java.lang.Object.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected abstract char[] escape(int arg0);

    protected int nextEscapeIndex(java.lang.CharSequence arg0, int arg1, int arg2) {
        // Байткод инструкций: 34
        // Вызовы методов: org.yaml.snakeyaml.external.com.google.gdata.util.common.base.UnicodeEscaper.codePointAt, org.yaml.snakeyaml.external.com.google.gdata.util.common.base.UnicodeEscaper.escape, java.lang.Character.isSupplementaryCodePoint
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public java.lang.String escape(java.lang.String arg0) {
        // Байткод инструкций: 21
        // Вызовы методов: java.lang.String.length, org.yaml.snakeyaml.external.com.google.gdata.util.common.base.UnicodeEscaper.nextEscapeIndex, org.yaml.snakeyaml.external.com.google.gdata.util.common.base.UnicodeEscaper.escapeSlow
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected final java.lang.String escapeSlow(java.lang.String arg0, int arg1) {
        // Байткод инструкций: 147
        // Строковые константы: "Trailing high surrogate at end..."
        // Вызовы методов: java.lang.String.length, java.lang.ThreadLocal.get, org.yaml.snakeyaml.external.com.google.gdata.util.common.base.UnicodeEscaper.codePointAt, java.lang.IllegalArgumentException.<init>, org.yaml.snakeyaml.external.com.google.gdata.util.common.base.UnicodeEscaper.escape и другие...
        // Доступ к полям: org.yaml.snakeyaml.external.com.google.gdata.util.common.base.UnicodeEscaper.DEST_TL
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Appendable escape(java.lang.Appendable arg0) {
        // Байткод инструкций: 15
        // Вызовы методов: java.lang.AssertionError.<init>, org.yaml.snakeyaml.external.com.google.gdata.util.common.base.UnicodeEscaper$1.<init>
        // Доступ к полям: org.yaml.snakeyaml.external.com.google.gdata.util.common.base.UnicodeEscaper.$assertionsDisabled
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected static final int codePointAt(java.lang.CharSequence arg0, int arg1, int arg2) {
        // Байткод инструкций: 89
        // Строковые константы: "Expected low surrogate but got...", "' with value ", " at index " и еще 4
        // Числовые константы: 55296, 57343, 56319
        // Вызовы методов: java.lang.CharSequence.charAt, java.lang.Character.isLowSurrogate, java.lang.Character.toCodePoint, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private static final char[] growBuffer(char[] arg0, int arg1, int arg2) {
        // Байткод инструкций: 14
        // Вызовы методов: java.lang.System.arraycopy
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
