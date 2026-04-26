package org.apache.commons.codec.language;

// Декомпилировано с демаппингом из: org/apache/commons/codec/language/Nysiis.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public class Nysiis implements org.apache.commons.codec.StringEncoder {

    // ========== ПОЛЯ ==========
    private static final char[] CHARS_A;
    private static final char[] CHARS_AF;
    private static final char[] CHARS_C;
    private static final char[] CHARS_FF;
    private static final char[] CHARS_G;
    private static final char[] CHARS_N;
    private static final char[] CHARS_NN;
    private static final char[] CHARS_S;
    private static final char[] CHARS_SSS;
    private static final java.util.regex.Pattern PAT_MAC;
    private static final java.util.regex.Pattern PAT_KN;
    private static final java.util.regex.Pattern PAT_K;
    private static final java.util.regex.Pattern PAT_PH_PF;
    private static final java.util.regex.Pattern PAT_SCH;
    private static final java.util.regex.Pattern PAT_EE_IE;
    private static final java.util.regex.Pattern PAT_DT_ETC;
    private static final char SPACE = 32;
    private static final int TRUE_LENGTH = 6;
    private final boolean strict;

    // ========== МЕТОДЫ ==========

    private static boolean isVowel(char arg0) {
        // Байткод инструкций: 22
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private static char[] transcodeRemaining(char arg0, char arg1, char arg2, char arg3) {
        // Байткод инструкций: 105
        // Вызовы методов: org.apache.commons.codec.language.Nysiis.isVowel и другие...
        // Доступ к полям: org.apache.commons.codec.language.Nysiis.CHARS_AF, org.apache.commons.codec.language.Nysiis.CHARS_A, org.apache.commons.codec.language.Nysiis.CHARS_G, org.apache.commons.codec.language.Nysiis.CHARS_S, org.apache.commons.codec.language.Nysiis.CHARS_N
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public Nysiis() {
        // Байткод инструкций: 4
        // Вызовы методов: org.apache.commons.codec.language.Nysiis.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Nysiis(boolean arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: org.apache.commons.codec.language.Nysiis.strict
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.Object encode(java.lang.Object arg0) throws org.apache.commons.codec.EncoderException {
        // Байткод инструкций: 14
        // Строковые константы: "Parameter supplied to Nysiis e..."
        // Вызовы методов: org.apache.commons.codec.EncoderException.<init>, org.apache.commons.codec.language.Nysiis.nysiis
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String encode(java.lang.String arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: org.apache.commons.codec.language.Nysiis.nysiis
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean isStrict() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.commons.codec.language.Nysiis.strict
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public java.lang.String nysiis(java.lang.String arg0) {
        // Байткод инструкций: 231
        // Строковые константы: "MCC", "NN", "C" и еще 4
        // Вызовы методов: org.apache.commons.codec.language.SoundexUtils.clean, java.lang.String.length, java.util.regex.Pattern.matcher, java.util.regex.Matcher.replaceFirst, java.lang.StringBuilder.<init> и другие...
        // Доступ к полям: org.apache.commons.codec.language.Nysiis.PAT_MAC, org.apache.commons.codec.language.Nysiis.PAT_KN, org.apache.commons.codec.language.Nysiis.PAT_K, org.apache.commons.codec.language.Nysiis.PAT_PH_PF, org.apache.commons.codec.language.Nysiis.PAT_SCH
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
