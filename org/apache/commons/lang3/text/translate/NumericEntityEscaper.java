package org.apache.commons.lang3.text.translate;

// Декомпилировано с демаппингом из: org/apache/commons/lang3/text/translate/NumericEntityEscaper.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public class NumericEntityEscaper extends org.apache.commons.lang3.text.translate.CodePointTranslator {

    // ========== ПОЛЯ ==========
    private final int below;
    private final int above;
    private final boolean between;

    // ========== МЕТОДЫ ==========

    private NumericEntityEscaper(int arg0, int arg1, boolean arg2) {
        // Байткод инструкций: 12
        // Вызовы методов: org.apache.commons.lang3.text.translate.CodePointTranslator.<init>
        // Доступ к полям: org.apache.commons.lang3.text.translate.NumericEntityEscaper.below, org.apache.commons.lang3.text.translate.NumericEntityEscaper.above, org.apache.commons.lang3.text.translate.NumericEntityEscaper.between
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public NumericEntityEscaper() {
        // Байткод инструкций: 6
        // Числовые константы: 2147483647
        // Вызовы методов: org.apache.commons.lang3.text.translate.NumericEntityEscaper.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static org.apache.commons.lang3.text.translate.NumericEntityEscaper below(int arg0) {
        // Байткод инструкций: 4
        // Числовые константы: 2147483647
        // Вызовы методов: org.apache.commons.lang3.text.translate.NumericEntityEscaper.outsideOf
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static org.apache.commons.lang3.text.translate.NumericEntityEscaper above(int arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: org.apache.commons.lang3.text.translate.NumericEntityEscaper.outsideOf
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static org.apache.commons.lang3.text.translate.NumericEntityEscaper between(int arg0, int arg1) {
        // Байткод инструкций: 7
        // Вызовы методов: org.apache.commons.lang3.text.translate.NumericEntityEscaper.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static org.apache.commons.lang3.text.translate.NumericEntityEscaper outsideOf(int arg0, int arg1) {
        // Байткод инструкций: 7
        // Вызовы методов: org.apache.commons.lang3.text.translate.NumericEntityEscaper.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean translate(int arg0, java.io.Writer arg1) throws java.io.IOException {
        // Байткод инструкций: 39
        // Строковые константы: "&#"
        // Вызовы методов: java.io.Writer.write, java.lang.Integer.toString
        // Доступ к полям: org.apache.commons.lang3.text.translate.NumericEntityEscaper.between, org.apache.commons.lang3.text.translate.NumericEntityEscaper.below, org.apache.commons.lang3.text.translate.NumericEntityEscaper.above
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

}
