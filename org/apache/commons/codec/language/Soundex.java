package org.apache.commons.codec.language;

// Декомпилировано с демаппингом из: org/apache/commons/codec/language/Soundex.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public class Soundex implements org.apache.commons.codec.StringEncoder {

    // ========== ПОЛЯ ==========
    public static final java.lang.String US_ENGLISH_MAPPING_STRING = "01230120022455012623010202";
    private static final char[] US_ENGLISH_MAPPING;
    public static final org.apache.commons.codec.language.Soundex US_ENGLISH;
    private int maxLength;
    private final char[] soundexMapping;

    // ========== МЕТОДЫ ==========

    public Soundex() {
        // Байткод инструкций: 9
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: org.apache.commons.codec.language.Soundex.maxLength, org.apache.commons.codec.language.Soundex.US_ENGLISH_MAPPING, org.apache.commons.codec.language.Soundex.soundexMapping
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Soundex(char[] arg0) {
        // Байткод инструкций: 19
        // Вызовы методов: java.lang.Object.<init>, java.lang.System.arraycopy
        // Доступ к полям: org.apache.commons.codec.language.Soundex.maxLength, org.apache.commons.codec.language.Soundex.soundexMapping
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Soundex(java.lang.String arg0) {
        // Байткод инструкций: 10
        // Вызовы методов: java.lang.Object.<init>, java.lang.String.toCharArray
        // Доступ к полям: org.apache.commons.codec.language.Soundex.maxLength, org.apache.commons.codec.language.Soundex.soundexMapping
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int difference(java.lang.String arg0, java.lang.String arg1) throws org.apache.commons.codec.EncoderException {
        // Байткод инструкций: 5
        // Вызовы методов: org.apache.commons.codec.language.SoundexUtils.difference
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public java.lang.Object encode(java.lang.Object arg0) throws org.apache.commons.codec.EncoderException {
        // Байткод инструкций: 14
        // Строковые константы: "Parameter supplied to Soundex ..."
        // Вызовы методов: org.apache.commons.codec.EncoderException.<init>, org.apache.commons.codec.language.Soundex.soundex
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String encode(java.lang.String arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: org.apache.commons.codec.language.Soundex.soundex
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private char getMappingCode(java.lang.String arg0, int arg1) {
        // Байткод инструкций: 50
        // Вызовы методов: java.lang.String.charAt, org.apache.commons.codec.language.Soundex.map
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return '\0';
    }

    public int getMaxLength() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.commons.codec.language.Soundex.maxLength
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private char[] getSoundexMapping() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.commons.codec.language.Soundex.soundexMapping
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private char map(char arg0) {
        // Байткод инструкций: 30
        // Строковые константы: "The character is not mapped: "
        // Вызовы методов: org.apache.commons.codec.language.Soundex.getSoundexMapping, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.lang.IllegalArgumentException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return '\0';
    }

    public void setMaxLength(int arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: org.apache.commons.codec.language.Soundex.maxLength
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.String soundex(java.lang.String arg0) {
        // Байткод инструкций: 86
        // Вызовы методов: org.apache.commons.codec.language.SoundexUtils.clean, java.lang.String.length, java.lang.String.charAt, org.apache.commons.codec.language.Soundex.getMappingCode, java.lang.String.<init> и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
