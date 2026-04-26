package org.apache.commons.codec.language;

// Декомпилировано с демаппингом из: org/apache/commons/codec/language/Metaphone.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public class Metaphone implements org.apache.commons.codec.StringEncoder {

    // ========== ПОЛЯ ==========
    private static final java.lang.String VOWELS = "AEIOU";
    private static final java.lang.String FRONTV = "EIY";
    private static final java.lang.String VARSON = "CSPTG";
    private int maxCodeLen;

    // ========== МЕТОДЫ ==========

    public Metaphone() {
        // Байткод инструкций: 6
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: org.apache.commons.codec.language.Metaphone.maxCodeLen
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.String metaphone(java.lang.String arg0) {
        // Байткод инструкций: 648
        // Строковые константы: "", "EIY", "CIA" и еще 13
        // Вызовы методов: java.lang.String.length, java.lang.String.toUpperCase, java.lang.String.toCharArray, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append и другие...
        // Доступ к полям: java.util.Locale.ENGLISH
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private boolean isVowel(java.lang.StringBuilder arg0, int arg1) {
        // Байткод инструкций: 12
        // Строковые константы: "AEIOU"
        // Вызовы методов: java.lang.StringBuilder.charAt, java.lang.String.indexOf
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private boolean isPreviousChar(java.lang.StringBuilder arg0, int arg1, char arg2) {
        // Байткод инструкций: 24
        // Вызовы методов: java.lang.StringBuilder.length, java.lang.StringBuilder.charAt
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private boolean isNextChar(java.lang.StringBuilder arg0, int arg1, char arg2) {
        // Байткод инструкций: 26
        // Вызовы методов: java.lang.StringBuilder.length, java.lang.StringBuilder.charAt
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private boolean regionMatch(java.lang.StringBuilder arg0, int arg1, java.lang.String arg2) {
        // Байткод инструкций: 28
        // Вызовы методов: java.lang.String.length, java.lang.StringBuilder.length, java.lang.StringBuilder.substring, java.lang.String.equals
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private boolean isLastChar(int arg0, int arg1) {
        // Байткод инструкций: 11
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public java.lang.Object encode(java.lang.Object arg0) throws org.apache.commons.codec.EncoderException {
        // Байткод инструкций: 14
        // Строковые константы: "Parameter supplied to Metaphon..."
        // Вызовы методов: org.apache.commons.codec.EncoderException.<init>, org.apache.commons.codec.language.Metaphone.metaphone
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String encode(java.lang.String arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: org.apache.commons.codec.language.Metaphone.metaphone
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean isMetaphoneEqual(java.lang.String arg0, java.lang.String arg1) {
        // Байткод инструкций: 8
        // Вызовы методов: org.apache.commons.codec.language.Metaphone.metaphone, java.lang.String.equals
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public int getMaxCodeLen() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.commons.codec.language.Metaphone.maxCodeLen
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public void setMaxCodeLen(int arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: org.apache.commons.codec.language.Metaphone.maxCodeLen
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
