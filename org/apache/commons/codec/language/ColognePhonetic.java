package org.apache.commons.codec.language;

// Декомпилировано с демаппингом из: org/apache/commons/codec/language/ColognePhonetic.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public class ColognePhonetic implements org.apache.commons.codec.StringEncoder {

    // ========== ПОЛЯ ==========
    private static final char[] AEIJOUY;
    private static final char[] SCZ;
    private static final char[] WFPV;
    private static final char[] GKQ;
    private static final char[] CKQ;
    private static final char[] AHKLOQRUX;
    private static final char[] SZ;
    private static final char[] AHOUKQX;
    private static final char[] TDX;
    private static final char[][] PREPROCESS_MAP;

    // ========== МЕТОДЫ ==========

    public ColognePhonetic() {
        // Байткод инструкций: 3
        // Вызовы методов: java.lang.Object.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static boolean arrayContains(char[] arg0, char arg1) {
        // Байткод инструкций: 26
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public java.lang.String colognePhonetic(java.lang.String arg0) {
        // Байткод инструкций: 253
        // Вызовы методов: org.apache.commons.codec.language.ColognePhonetic.preprocess, java.lang.String.length, org.apache.commons.codec.language.ColognePhonetic$CologneOutputBuffer.<init>, java.lang.String.toCharArray, org.apache.commons.codec.language.ColognePhonetic$CologneInputBuffer.<init> и другие...
        // Доступ к полям: org.apache.commons.codec.language.ColognePhonetic.AEIJOUY, org.apache.commons.codec.language.ColognePhonetic.SCZ, org.apache.commons.codec.language.ColognePhonetic.WFPV, org.apache.commons.codec.language.ColognePhonetic.GKQ, org.apache.commons.codec.language.ColognePhonetic.CKQ
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object encode(java.lang.Object arg0) throws org.apache.commons.codec.EncoderException {
        // Байткод инструкций: 30
        // Строковые константы: "This method's parameter was ex...", ". But actually it was of the t...", "."
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.Class.getName, java.lang.Object.getClass, java.lang.StringBuilder.toString
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String encode(java.lang.String arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: org.apache.commons.codec.language.ColognePhonetic.colognePhonetic
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean isEncodeEqual(java.lang.String arg0, java.lang.String arg1) {
        // Байткод инструкций: 8
        // Вызовы методов: org.apache.commons.codec.language.ColognePhonetic.colognePhonetic, java.lang.String.equals
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private java.lang.String preprocess(java.lang.String arg0) {
        // Байткод инструкций: 60
        // Вызовы методов: java.lang.String.toUpperCase, java.lang.String.toCharArray, java.lang.String.<init> и другие...
        // Доступ к полям: java.util.Locale.GERMAN, org.apache.commons.codec.language.ColognePhonetic.PREPROCESS_MAP
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
