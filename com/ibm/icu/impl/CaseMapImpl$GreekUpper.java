package com.ibm.icu.impl;

// Декомпилировано с демаппингом из: com/ibm/icu/impl/CaseMapImpl$GreekUpper.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

final class CaseMapImpl$GreekUpper {

    // ========== ПОЛЯ ==========
    private static final int UPPER_MASK = 1023;
    private static final int HAS_VOWEL = 4096;
    private static final int HAS_YPOGEGRAMMENI = 8192;
    private static final int HAS_ACCENT = 16384;
    private static final int HAS_DIALYTIKA = 32768;
    private static final int HAS_COMBINING_DIALYTIKA = 65536;
    private static final int HAS_OTHER_GREEK_DIACRITIC = 131072;
    private static final int HAS_VOWEL_AND_ACCENT = 20480;
    private static final int HAS_VOWEL_AND_ACCENT_AND_DIALYTIKA = 53248;
    private static final int HAS_EITHER_DIALYTIKA = 98304;
    private static final int AFTER_CASED = 1;
    private static final int AFTER_VOWEL_WITH_ACCENT = 2;
    private static final char[] data0370;
    private static final char[] data1F00;
    private static final char data2126 = 5033;

    // ========== МЕТОДЫ ==========

    private CaseMapImpl$GreekUpper() {
        // Байткод инструкций: 3
        // Вызовы методов: java.lang.Object.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static final int getLetterData(int arg0) {
        // Байткод инструкций: 44
        // Доступ к полям: com.ibm.icu.impl.CaseMapImpl$GreekUpper.data0370, com.ibm.icu.impl.CaseMapImpl$GreekUpper.data1F00
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private static final int getDiacriticData(int arg0) {
        // Байткод инструкций: 20
        // Числовые константы: 65536, 81920, 131072
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private static boolean isFollowedByCasedLetter(java.lang.CharSequence arg0, int arg1) {
        // Байткод инструкций: 36
        // Вызовы методов: java.lang.CharSequence.length, java.lang.Character.codePointAt, com.ibm.icu.impl.UCaseProps.getTypeOrIgnorable, java.lang.Character.charCount
        // Доступ к полям: com.ibm.icu.impl.UCaseProps.INSTANCE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private static java.lang.Appendable toUpper(int arg0, java.lang.CharSequence arg1, java.lang.Appendable arg2, com.ibm.icu.text.Edits arg3) throws java.io.IOException {
        // Байткод инструкций: 348
        // Числовые константы: 32768, 53248, 32768, -98305, -98305 и еще 2
        // Вызовы методов: java.lang.CharSequence.length, java.lang.Character.codePointAt, java.lang.Character.charCount, com.ibm.icu.impl.UCaseProps.getTypeOrIgnorable, com.ibm.icu.impl.CaseMapImpl$GreekUpper.getLetterData и другие...
        // Доступ к полям: com.ibm.icu.impl.UCaseProps.INSTANCE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static java.lang.Appendable access$100(int arg0, java.lang.CharSequence arg1, java.lang.Appendable arg2, com.ibm.icu.text.Edits arg3) throws java.io.IOException {
        // Байткод инструкций: 6
        // Вызовы методов: com.ibm.icu.impl.CaseMapImpl$GreekUpper.toUpper
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
