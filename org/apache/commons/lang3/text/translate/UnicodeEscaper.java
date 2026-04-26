package org.apache.commons.lang3.text.translate;

// Декомпилировано с демаппингом из: org/apache/commons/lang3/text/translate/UnicodeEscaper.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public class UnicodeEscaper extends org.apache.commons.lang3.text.translate.CodePointTranslator {

    // ========== ПОЛЯ ==========
    private final int below;
    private final int above;
    private final boolean between;

    // ========== МЕТОДЫ ==========

    public UnicodeEscaper() {
        // Байткод инструкций: 6
        // Числовые константы: 2147483647
        // Вызовы методов: org.apache.commons.lang3.text.translate.UnicodeEscaper.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected UnicodeEscaper(int arg0, int arg1, boolean arg2) {
        // Байткод инструкций: 12
        // Вызовы методов: org.apache.commons.lang3.text.translate.CodePointTranslator.<init>
        // Доступ к полям: org.apache.commons.lang3.text.translate.UnicodeEscaper.below, org.apache.commons.lang3.text.translate.UnicodeEscaper.above, org.apache.commons.lang3.text.translate.UnicodeEscaper.between
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static org.apache.commons.lang3.text.translate.UnicodeEscaper below(int arg0) {
        // Байткод инструкций: 4
        // Числовые константы: 2147483647
        // Вызовы методов: org.apache.commons.lang3.text.translate.UnicodeEscaper.outsideOf
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static org.apache.commons.lang3.text.translate.UnicodeEscaper above(int arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: org.apache.commons.lang3.text.translate.UnicodeEscaper.outsideOf
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static org.apache.commons.lang3.text.translate.UnicodeEscaper outsideOf(int arg0, int arg1) {
        // Байткод инструкций: 7
        // Вызовы методов: org.apache.commons.lang3.text.translate.UnicodeEscaper.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static org.apache.commons.lang3.text.translate.UnicodeEscaper between(int arg0, int arg1) {
        // Байткод инструкций: 7
        // Вызовы методов: org.apache.commons.lang3.text.translate.UnicodeEscaper.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean translate(int arg0, java.io.Writer arg1) throws java.io.IOException {
        // Байткод инструкций: 76
        // Строковые константы: "\u"
        // Числовые константы: 65535
        // Вызовы методов: org.apache.commons.lang3.text.translate.UnicodeEscaper.toUtf16Escape, java.io.Writer.write и другие...
        // Доступ к полям: org.apache.commons.lang3.text.translate.UnicodeEscaper.between, org.apache.commons.lang3.text.translate.UnicodeEscaper.below, org.apache.commons.lang3.text.translate.UnicodeEscaper.above, org.apache.commons.lang3.text.translate.UnicodeEscaper.HEX_DIGITS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    protected java.lang.String toUtf16Escape(int arg0) {
        // Байткод инструкций: 10
        // Строковые константы: "\u"
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, org.apache.commons.lang3.text.translate.UnicodeEscaper.hex, java.lang.StringBuilder.toString
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
