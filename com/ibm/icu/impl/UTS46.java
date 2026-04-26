package com.ibm.icu.impl;

// Декомпилировано с демаппингом из: com/ibm/icu/impl/UTS46.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public final class UTS46 extends com.ibm.icu.text.IDNA {

    // ========== ПОЛЯ ==========
    private static final com.ibm.icu.text.Normalizer2 uts46Norm2;
    final int options;
    private static final java.util.EnumSet severeErrors;
    private static final byte[] asciiData;
    private static final int L_MASK;
    private static final int R_AL_MASK;
    private static final int L_R_AL_MASK;
    private static final int R_AL_AN_MASK;
    private static final int EN_AN_MASK;
    private static final int R_AL_EN_AN_MASK;
    private static final int L_EN_MASK;
    private static final int ES_CS_ET_ON_BN_NSM_MASK;
    private static final int L_EN_ES_CS_ET_ON_BN_NSM_MASK;
    private static final int R_AL_AN_EN_ES_CS_ET_ON_BN_NSM_MASK;
    private static int U_GC_M_MASK;

    // ========== МЕТОДЫ ==========

    public UTS46(int arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: com.ibm.icu.text.IDNA.<init>
        // Доступ к полям: com.ibm.icu.impl.UTS46.options
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.StringBuilder labelToASCII(java.lang.CharSequence arg0, java.lang.StringBuilder arg1, com.ibm.icu.text.IDNA$Info arg2) {
        // Байткод инструкций: 8
        // Вызовы методов: com.ibm.icu.impl.UTS46.process
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.StringBuilder labelToUnicode(java.lang.CharSequence arg0, java.lang.StringBuilder arg1, com.ibm.icu.text.IDNA$Info arg2) {
        // Байткод инструкций: 8
        // Вызовы методов: com.ibm.icu.impl.UTS46.process
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.StringBuilder nameToASCII(java.lang.CharSequence arg0, java.lang.StringBuilder arg1, com.ibm.icu.text.IDNA$Info arg2) {
        // Байткод инструкций: 36
        // Вызовы методов: com.ibm.icu.impl.UTS46.process, java.lang.StringBuilder.length, com.ibm.icu.text.IDNA$Info.getErrors, java.util.Set.contains, com.ibm.icu.impl.UTS46.isASCIIString
        // Доступ к полям: com.ibm.icu.text.IDNA$Error.DOMAIN_NAME_TOO_LONG
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.StringBuilder nameToUnicode(java.lang.CharSequence arg0, java.lang.StringBuilder arg1, com.ibm.icu.text.IDNA$Info arg2) {
        // Байткод инструкций: 8
        // Вызовы методов: com.ibm.icu.impl.UTS46.process
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static boolean isASCIIString(java.lang.CharSequence arg0) {
        // Байткод инструкций: 22
        // Вызовы методов: java.lang.CharSequence.length, java.lang.CharSequence.charAt
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private java.lang.StringBuilder process(java.lang.CharSequence arg0, boolean arg1, boolean arg2, java.lang.StringBuilder arg3, com.ibm.icu.text.IDNA$Info arg4) {
        // Байткод инструкций: 225
        // Числовые константы: 2147483647
        // Вызовы методов: java.lang.IllegalArgumentException.<init>, java.lang.StringBuilder.delete, com.ibm.icu.impl.UTS46.resetInfo, java.lang.CharSequence.length, com.ibm.icu.impl.UTS46.addError и другие...
        // Доступ к полям: com.ibm.icu.text.IDNA$Error.EMPTY_LABEL, com.ibm.icu.impl.UTS46.options, com.ibm.icu.text.IDNA$Error.LABEL_TOO_LONG, com.ibm.icu.text.IDNA$Error.DOMAIN_NAME_TOO_LONG, com.ibm.icu.impl.UTS46.asciiData
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private java.lang.StringBuilder processUnicode(java.lang.CharSequence arg0, int arg1, int arg2, boolean arg3, boolean arg4, java.lang.StringBuilder arg5, com.ibm.icu.text.IDNA$Info arg6) {
        // Байткод инструкций: 187
        // Числовые константы: 65533
        // Вызовы методов: com.ibm.icu.text.Normalizer2.normalize, java.lang.CharSequence.length, java.lang.CharSequence.subSequence, com.ibm.icu.text.Normalizer2.normalizeSecondAndAppend, java.lang.StringBuilder.length и другие...
        // Доступ к полям: com.ibm.icu.impl.UTS46.uts46Norm2, com.ibm.icu.impl.UTS46.options, com.ibm.icu.text.IDNA$Error.DISALLOWED
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private int mapDevChars(java.lang.StringBuilder arg0, int arg1, int arg2) {
        // Байткод инструкций: 81
        // Числовые константы: 2147483647
        // Вызовы методов: java.lang.StringBuilder.length, java.lang.StringBuilder.charAt, java.lang.StringBuilder.setCharAt, java.lang.StringBuilder.insert, java.lang.StringBuilder.delete и другие...
        // Доступ к полям: com.ibm.icu.impl.UTS46.uts46Norm2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private static boolean isNonASCIIDisallowedSTD3Valid(int arg0) {
        // Байткод инструкций: 16
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private static int replaceLabel(java.lang.StringBuilder arg0, int arg1, int arg2, java.lang.CharSequence arg3, int arg4) {
        // Байткод инструкций: 16
        // Вызовы методов: java.lang.StringBuilder.delete, java.lang.StringBuilder.insert
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private int processLabel(java.lang.StringBuilder arg0, int arg1, int arg2, boolean arg3, com.ibm.icu.text.IDNA$Info arg4) {
        // Байткод инструкций: 412
        // Строковые константы: "xn--"
        // Числовые константы: 65533, 65533, 65533, 65533, 65533 и еще 1
        // Вызовы методов: java.lang.StringBuilder.charAt, java.lang.StringBuilder.subSequence, com.ibm.icu.impl.Punycode.decode, com.ibm.icu.impl.UTS46.addLabelError, com.ibm.icu.impl.UTS46.markBadACELabel и другие...
        // Доступ к полям: com.ibm.icu.text.IDNA$Error.PUNYCODE, com.ibm.icu.impl.UTS46.uts46Norm2, com.ibm.icu.text.IDNA$Error.INVALID_ACE_LABEL, com.ibm.icu.text.IDNA$Error.EMPTY_LABEL, com.ibm.icu.text.IDNA$Error.HYPHEN_3_4
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private int markBadACELabel(java.lang.StringBuilder arg0, int arg1, int arg2, boolean arg3, com.ibm.icu.text.IDNA$Info arg4) {
        // Байткод инструкций: 97
        // Числовые константы: 65533, 65533, 65533
        // Вызовы методов: java.lang.StringBuilder.charAt, com.ibm.icu.impl.UTS46.addLabelError, java.lang.StringBuilder.setCharAt, java.lang.StringBuilder.insert и другие...
        // Доступ к полям: com.ibm.icu.impl.UTS46.options, com.ibm.icu.text.IDNA$Error.LABEL_HAS_DOT, com.ibm.icu.impl.UTS46.asciiData, com.ibm.icu.text.IDNA$Error.LABEL_TOO_LONG
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private void checkLabelBiDi(java.lang.CharSequence arg0, int arg1, int arg2, com.ibm.icu.text.IDNA$Info arg3) {
        // Байткод инструкций: 147
        // Вызовы методов: java.lang.Character.codePointAt, java.lang.Character.charCount, com.ibm.icu.impl.UBiDiProps.getClass, com.ibm.icu.impl.UTS46.U_MASK, com.ibm.icu.impl.UTS46.setNotOkBiDi и другие...
        // Доступ к полям: com.ibm.icu.impl.UBiDiProps.INSTANCE, com.ibm.icu.impl.UTS46.L_R_AL_MASK, com.ibm.icu.impl.UTS46.L_MASK, com.ibm.icu.impl.UTS46.L_EN_MASK, com.ibm.icu.impl.UTS46.R_AL_EN_AN_MASK
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static boolean isASCIIOkBiDi(java.lang.CharSequence arg0, int arg1) {
        // Байткод инструкций: 81
        // Вызовы методов: java.lang.CharSequence.charAt и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private boolean isLabelOkContextJ(java.lang.CharSequence arg0, int arg1, int arg2) {
        // Байткод инструкций: 147
        // Вызовы методов: java.lang.CharSequence.charAt, java.lang.Character.codePointBefore, java.lang.Character.charCount, com.ibm.icu.text.Normalizer2.getCombiningClass, com.ibm.icu.impl.UBiDiProps.getJoiningType и другие...
        // Доступ к полям: com.ibm.icu.impl.UTS46.uts46Norm2, com.ibm.icu.impl.UBiDiProps.INSTANCE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private void checkLabelContextO(java.lang.CharSequence arg0, int arg1, int arg2, com.ibm.icu.text.IDNA$Info arg3) {
        // Байткод инструкций: 169
        // Вызовы методов: java.lang.CharSequence.charAt, com.ibm.icu.impl.UTS46.addLabelError, java.lang.Character.codePointAt, com.ibm.icu.lang.UScript.getScript, java.lang.Character.codePointBefore и другие...
        // Доступ к полям: com.ibm.icu.text.IDNA$Error.CONTEXTO_PUNCTUATION, com.ibm.icu.text.IDNA$Error.CONTEXTO_DIGITS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static int U_MASK(int arg0) {
        // Байткод инструкций: 4
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private static int U_GET_GC_MASK(int arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.ibm.icu.lang.UCharacter.getType
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

}
