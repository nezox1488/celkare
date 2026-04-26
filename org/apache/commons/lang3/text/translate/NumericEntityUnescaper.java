package org.apache.commons.lang3.text.translate;

// Декомпилировано с демаппингом из: org/apache/commons/lang3/text/translate/NumericEntityUnescaper.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public class NumericEntityUnescaper extends org.apache.commons.lang3.text.translate.CharSequenceTranslator {

    // ========== ПОЛЯ ==========
    private final java.util.EnumSet options;

    // ========== МЕТОДЫ ==========

    public NumericEntityUnescaper(org.apache.commons.lang3.text.translate.NumericEntityUnescaper$OPTION[] arg0) {
        // Байткод инструкций: 24
        // Вызовы методов: org.apache.commons.lang3.text.translate.CharSequenceTranslator.<init>, java.util.Arrays.asList, java.util.EnumSet.copyOf
        // Доступ к полям: org.apache.commons.lang3.text.translate.NumericEntityUnescaper.options, org.apache.commons.lang3.text.translate.NumericEntityUnescaper$OPTION.semiColonRequired
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean isSet(org.apache.commons.lang3.text.translate.NumericEntityUnescaper$OPTION arg0) {
        // Байткод инструкций: 12
        // Вызовы методов: java.util.EnumSet.contains
        // Доступ к полям: org.apache.commons.lang3.text.translate.NumericEntityUnescaper.options
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public int translate(java.lang.CharSequence arg0, int arg1, java.io.Writer arg2) throws java.io.IOException {
        // Байткод инструкций: 195
        // Строковые константы: "Semi-colon required at end of ..."
        // Числовые константы: 65535
        // Вызовы методов: java.lang.CharSequence.length, java.lang.CharSequence.charAt, org.apache.commons.lang3.text.translate.NumericEntityUnescaper.isSet, java.lang.IllegalArgumentException.<init>, java.lang.CharSequence.subSequence и другие...
        // Доступ к полям: org.apache.commons.lang3.text.translate.NumericEntityUnescaper$OPTION.semiColonRequired, org.apache.commons.lang3.text.translate.NumericEntityUnescaper$OPTION.errorIfNoSemiColon
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

}
