package org.apache.commons.codec.language;

// Декомпилировано с демаппингом из: org/apache/commons/codec/language/RefinedSoundex.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public class RefinedSoundex implements org.apache.commons.codec.StringEncoder {

    // ========== ПОЛЯ ==========
    public static final java.lang.String US_ENGLISH_MAPPING_STRING = "01360240043788015936020505";
    private static final char[] US_ENGLISH_MAPPING;
    private final char[] soundexMapping;
    public static final org.apache.commons.codec.language.RefinedSoundex US_ENGLISH;

    // ========== МЕТОДЫ ==========

    public RefinedSoundex() {
        // Байткод инструкций: 6
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: org.apache.commons.codec.language.RefinedSoundex.US_ENGLISH_MAPPING, org.apache.commons.codec.language.RefinedSoundex.soundexMapping
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public RefinedSoundex(char[] arg0) {
        // Байткод инструкций: 16
        // Вызовы методов: java.lang.Object.<init>, java.lang.System.arraycopy
        // Доступ к полям: org.apache.commons.codec.language.RefinedSoundex.soundexMapping
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public RefinedSoundex(java.lang.String arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: java.lang.Object.<init>, java.lang.String.toCharArray
        // Доступ к полям: org.apache.commons.codec.language.RefinedSoundex.soundexMapping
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
        // Строковые константы: "Parameter supplied to RefinedS..."
        // Вызовы методов: org.apache.commons.codec.EncoderException.<init>, org.apache.commons.codec.language.RefinedSoundex.soundex
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String encode(java.lang.String arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: org.apache.commons.codec.language.RefinedSoundex.soundex
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    char getMappingCode(char arg0) {
        // Байткод инструкций: 14
        // Вызовы методов: java.lang.Character.isLetter, java.lang.Character.toUpperCase
        // Доступ к полям: org.apache.commons.codec.language.RefinedSoundex.soundexMapping
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return '\0';
    }

    public java.lang.String soundex(java.lang.String arg0) {
        // Байткод инструкций: 60
        // Вызовы методов: org.apache.commons.codec.language.SoundexUtils.clean, java.lang.String.length, java.lang.StringBuilder.<init>, java.lang.String.charAt, java.lang.StringBuilder.append и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
