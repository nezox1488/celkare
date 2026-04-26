package org.apache.commons.lang3.text.translate;

// Декомпилировано с демаппингом из: org/apache/commons/lang3/text/translate/CharSequenceTranslator.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public abstract class CharSequenceTranslator {

    // ========== ПОЛЯ ==========
    static final char[] HEX_DIGITS;

    // ========== МЕТОДЫ ==========

    public CharSequenceTranslator() {
        // Байткод инструкций: 3
        // Вызовы методов: java.lang.Object.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public abstract int translate(java.lang.CharSequence arg0, int arg1, java.io.Writer arg2) throws java.io.IOException;

    public final java.lang.String translate(java.lang.CharSequence arg0) {
        // Байткод инструкций: 28
        // Вызовы методов: java.lang.CharSequence.length, java.io.StringWriter.<init>, org.apache.commons.lang3.text.translate.CharSequenceTranslator.translate, java.io.StringWriter.toString, java.lang.RuntimeException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final void translate(java.lang.CharSequence arg0, java.io.Writer arg1) throws java.io.IOException {
        // Байткод инструкций: 76
        // Строковые константы: "The Writer must not be null"
        // Вызовы методов: java.lang.IllegalArgumentException.<init>, java.lang.CharSequence.length, org.apache.commons.lang3.text.translate.CharSequenceTranslator.translate, java.lang.CharSequence.charAt, java.io.Writer.write и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final org.apache.commons.lang3.text.translate.CharSequenceTranslator with(org.apache.commons.lang3.text.translate.CharSequenceTranslator[] arg0) {
        // Байткод инструкций: 22
        // Вызовы методов: java.lang.System.arraycopy, org.apache.commons.lang3.text.translate.AggregateTranslator.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.lang.String hex(int arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: java.lang.Integer.toHexString, java.lang.String.toUpperCase
        // Доступ к полям: java.util.Locale.ENGLISH
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
