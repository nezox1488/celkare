package com.ibm.icu.impl;

// Декомпилировано с демаппингом из: com/ibm/icu/impl/IDNA2003.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public final class IDNA2003 {

    // ========== ПОЛЯ ==========
    private static char[] ACE_PREFIX;
    private static final int MAX_LABEL_LENGTH = 63;
    private static final int HYPHEN = 45;
    private static final int CAPITAL_A = 65;
    private static final int CAPITAL_Z = 90;
    private static final int LOWER_CASE_DELTA = 32;
    private static final int FULL_STOP = 46;
    private static final int MAX_DOMAIN_NAME_LENGTH = 255;
    private static final com.ibm.icu.text.StringPrep namePrep;

    // ========== МЕТОДЫ ==========

    public IDNA2003() {
        // Байткод инструкций: 3
        // Вызовы методов: java.lang.Object.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static boolean startsWithPrefix(java.lang.StringBuffer arg0) {
        // Байткод инструкций: 31
        // Вызовы методов: java.lang.StringBuffer.length, java.lang.StringBuffer.charAt, com.ibm.icu.impl.IDNA2003.toASCIILower
        // Доступ к полям: com.ibm.icu.impl.IDNA2003.ACE_PREFIX
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private static char toASCIILower(char arg0) {
        // Байткод инструкций: 14
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return '\0';
    }

    private static java.lang.StringBuffer toASCIILower(java.lang.CharSequence arg0) {
        // Байткод инструкций: 23
        // Вызовы методов: java.lang.StringBuffer.<init>, java.lang.CharSequence.length, java.lang.CharSequence.charAt, com.ibm.icu.impl.IDNA2003.toASCIILower, java.lang.StringBuffer.append
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static int compareCaseInsensitiveASCII(java.lang.StringBuffer arg0, java.lang.StringBuffer arg1) {
        // Байткод инструкций: 34
        // Вызовы методов: java.lang.StringBuffer.length, java.lang.StringBuffer.charAt, com.ibm.icu.impl.IDNA2003.toASCIILower
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private static int getSeparatorIndex(char[] arg0, int arg1, int arg2) {
        // Байткод инструкций: 17
        // Вызовы методов: com.ibm.icu.impl.IDNA2003.isLabelSeparator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private static boolean isLDHChar(int arg0) {
        // Байткод инструкций: 35
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private static boolean isLabelSeparator(int arg0) {
        // Байткод инструкций: 8
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static java.lang.StringBuffer convertToASCII(com.ibm.icu.text.UCharacterIterator arg0, int arg1) throws com.ibm.icu.text.StringPrepParseException {
        // Байткод инструкций: 228
        // Строковые константы: "Found zero length lable after ...", "The input does not conform to ...", "The input does not conform to ..." и еще 3
        // Вызовы методов: com.ibm.icu.text.UCharacterIterator.next, com.ibm.icu.text.UCharacterIterator.setToStart, com.ibm.icu.text.StringPrep.prepare, com.ibm.icu.text.UCharacterIterator.getText, java.lang.StringBuffer.<init> и другие...
        // Доступ к полям: com.ibm.icu.impl.IDNA2003.namePrep, com.ibm.icu.impl.IDNA2003.ACE_PREFIX
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.lang.StringBuffer convertIDNToASCII(java.lang.String arg0, int arg1) throws com.ibm.icu.text.StringPrepParseException {
        // Байткод инструкций: 73
        // Строковые константы: "The output exceed the max allo..."
        // Вызовы методов: java.lang.String.toCharArray, java.lang.StringBuffer.<init>, com.ibm.icu.impl.IDNA2003.getSeparatorIndex, java.lang.String.<init>, java.lang.String.length и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.lang.StringBuffer convertToUnicode(com.ibm.icu.text.UCharacterIterator arg0, int arg1) throws com.ibm.icu.text.StringPrepParseException {
        // Байткод инструкций: 102
        // Вызовы методов: com.ibm.icu.text.UCharacterIterator.getIndex, com.ibm.icu.text.UCharacterIterator.next, com.ibm.icu.text.UCharacterIterator.setIndex, com.ibm.icu.text.StringPrep.prepare, com.ibm.icu.text.UCharacterIterator.getText и другие...
        // Доступ к полям: com.ibm.icu.impl.IDNA2003.namePrep, com.ibm.icu.impl.IDNA2003.ACE_PREFIX
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.lang.StringBuffer convertIDNToUnicode(java.lang.String arg0, int arg1) throws com.ibm.icu.text.StringPrepParseException {
        // Байткод инструкций: 80
        // Строковые константы: "Found zero length lable after ...", "The output exceed the max allo..."
        // Вызовы методов: java.lang.String.toCharArray, java.lang.StringBuffer.<init>, com.ibm.icu.impl.IDNA2003.getSeparatorIndex, java.lang.String.<init>, java.lang.String.length и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static int compare(java.lang.String arg0, java.lang.String arg1, int arg2) throws com.ibm.icu.text.StringPrepParseException {
        // Байткод инструкций: 12
        // Вызовы методов: com.ibm.icu.impl.IDNA2003.convertIDNToASCII, com.ibm.icu.impl.IDNA2003.compareCaseInsensitiveASCII
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

}
