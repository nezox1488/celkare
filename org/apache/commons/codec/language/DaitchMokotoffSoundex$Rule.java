package org.apache.commons.codec.language;

// Декомпилировано с демаппингом из: org/apache/commons/codec/language/DaitchMokotoffSoundex$Rule.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

final class DaitchMokotoffSoundex$Rule {

    // ========== ПОЛЯ ==========
    private final java.lang.String pattern;
    private final java.lang.String[] replacementAtStart;
    private final java.lang.String[] replacementBeforeVowel;
    private final java.lang.String[] replacementDefault;

    // ========== МЕТОДЫ ==========

    protected DaitchMokotoffSoundex$Rule(java.lang.String arg0, java.lang.String arg1, java.lang.String arg2, java.lang.String arg3) {
        // Байткод инструкций: 21
        // Строковые константы: "\|", "\|", "\|"
        // Вызовы методов: java.lang.Object.<init>, java.lang.String.split
        // Доступ к полям: org.apache.commons.codec.language.DaitchMokotoffSoundex$Rule.pattern, org.apache.commons.codec.language.DaitchMokotoffSoundex$Rule.replacementAtStart, org.apache.commons.codec.language.DaitchMokotoffSoundex$Rule.replacementBeforeVowel, org.apache.commons.codec.language.DaitchMokotoffSoundex$Rule.replacementDefault
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int getPatternLength() {
        // Байткод инструкций: 4
        // Вызовы методов: java.lang.String.length
        // Доступ к полям: org.apache.commons.codec.language.DaitchMokotoffSoundex$Rule.pattern
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public java.lang.String[] getReplacements(java.lang.String arg0, boolean arg1) {
        // Байткод инструкций: 32
        // Вызовы методов: org.apache.commons.codec.language.DaitchMokotoffSoundex$Rule.getPatternLength, java.lang.String.length, java.lang.String.charAt, org.apache.commons.codec.language.DaitchMokotoffSoundex$Rule.isVowel
        // Доступ к полям: org.apache.commons.codec.language.DaitchMokotoffSoundex$Rule.replacementAtStart, org.apache.commons.codec.language.DaitchMokotoffSoundex$Rule.replacementBeforeVowel, org.apache.commons.codec.language.DaitchMokotoffSoundex$Rule.replacementDefault
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private boolean isVowel(char arg0) {
        // Байткод инструкций: 22
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean matches(java.lang.String arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: java.lang.String.startsWith
        // Доступ к полям: org.apache.commons.codec.language.DaitchMokotoffSoundex$Rule.pattern
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public java.lang.String toString() {
        // Байткод инструкций: 28
        // Строковые константы: "%s=(%s,%s,%s)"
        // Вызовы методов: java.util.Arrays.asList, java.lang.String.format
        // Доступ к полям: org.apache.commons.codec.language.DaitchMokotoffSoundex$Rule.pattern, org.apache.commons.codec.language.DaitchMokotoffSoundex$Rule.replacementAtStart, org.apache.commons.codec.language.DaitchMokotoffSoundex$Rule.replacementBeforeVowel, org.apache.commons.codec.language.DaitchMokotoffSoundex$Rule.replacementDefault
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static java.lang.String access$000(org.apache.commons.codec.language.DaitchMokotoffSoundex$Rule arg0) {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.commons.codec.language.DaitchMokotoffSoundex$Rule.pattern
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
