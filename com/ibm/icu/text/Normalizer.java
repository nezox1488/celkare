package com.ibm.icu.text;

// Декомпилировано с демаппингом из: com/ibm/icu/text/Normalizer.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public final class Normalizer implements java.lang.Cloneable {

    // ========== ПОЛЯ ==========
    private com.ibm.icu.text.UCharacterIterator text;
    private com.ibm.icu.text.Normalizer2 norm2;
    private com.ibm.icu.text.Normalizer$Mode mode;
    private int options;
    private int currentIndex;
    private int nextIndex;
    private java.lang.StringBuilder buffer;
    private int bufferPos;
    public static final int UNICODE_3_2 = 32;
    public static final int DONE = -1;
    public static final com.ibm.icu.text.Normalizer$Mode NONE;
    public static final com.ibm.icu.text.Normalizer$Mode NFD;
    public static final com.ibm.icu.text.Normalizer$Mode NFKD;
    public static final com.ibm.icu.text.Normalizer$Mode NFC;
    public static final com.ibm.icu.text.Normalizer$Mode DEFAULT;
    public static final com.ibm.icu.text.Normalizer$Mode NFKC;
    public static final com.ibm.icu.text.Normalizer$Mode FCD;
    public static final com.ibm.icu.text.Normalizer$Mode NO_OP;
    public static final com.ibm.icu.text.Normalizer$Mode COMPOSE;
    public static final com.ibm.icu.text.Normalizer$Mode COMPOSE_COMPAT;
    public static final com.ibm.icu.text.Normalizer$Mode DECOMP;
    public static final com.ibm.icu.text.Normalizer$Mode DECOMP_COMPAT;
    public static final int IGNORE_HANGUL = 1;
    public static final com.ibm.icu.text.Normalizer$QuickCheckResult NO;
    public static final com.ibm.icu.text.Normalizer$QuickCheckResult YES;
    public static final com.ibm.icu.text.Normalizer$QuickCheckResult MAYBE;
    public static final int FOLD_CASE_DEFAULT = 0;
    public static final int INPUT_IS_FCD = 131072;
    public static final int COMPARE_IGNORE_CASE = 65536;
    public static final int COMPARE_CODE_POINT_ORDER = 32768;
    public static final int FOLD_CASE_EXCLUDE_SPECIAL_I = 1;
    public static final int COMPARE_NORM_OPTIONS_SHIFT = 20;
    private static final int COMPARE_EQUIV = 524288;

    // ========== МЕТОДЫ ==========

    public Normalizer(java.lang.String arg0, com.ibm.icu.text.Normalizer$Mode arg1, int arg2) {
        // Байткод инструкций: 23
        // Вызовы методов: java.lang.Object.<init>, com.ibm.icu.text.UCharacterIterator.getInstance, com.ibm.icu.text.Normalizer$Mode.getNormalizer2, java.lang.StringBuilder.<init>
        // Доступ к полям: com.ibm.icu.text.Normalizer.text, com.ibm.icu.text.Normalizer.mode, com.ibm.icu.text.Normalizer.options, com.ibm.icu.text.Normalizer.norm2, com.ibm.icu.text.Normalizer.buffer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Normalizer(java.text.CharacterIterator arg0, com.ibm.icu.text.Normalizer$Mode arg1, int arg2) {
        // Байткод инструкций: 25
        // Вызовы методов: java.lang.Object.<init>, java.text.CharacterIterator.clone, com.ibm.icu.text.UCharacterIterator.getInstance, com.ibm.icu.text.Normalizer$Mode.getNormalizer2, java.lang.StringBuilder.<init>
        // Доступ к полям: com.ibm.icu.text.Normalizer.text, com.ibm.icu.text.Normalizer.mode, com.ibm.icu.text.Normalizer.options, com.ibm.icu.text.Normalizer.norm2, com.ibm.icu.text.Normalizer.buffer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Normalizer(com.ibm.icu.text.UCharacterIterator arg0, com.ibm.icu.text.Normalizer$Mode arg1, int arg2) {
        // Байткод инструкций: 35
        // Вызовы методов: java.lang.Object.<init>, com.ibm.icu.text.UCharacterIterator.clone, com.ibm.icu.text.Normalizer$Mode.getNormalizer2, java.lang.StringBuilder.<init>, com.ibm.icu.util.ICUCloneNotSupportedException.<init>
        // Доступ к полям: com.ibm.icu.text.Normalizer.text, com.ibm.icu.text.Normalizer.mode, com.ibm.icu.text.Normalizer.options, com.ibm.icu.text.Normalizer.norm2, com.ibm.icu.text.Normalizer.buffer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.Object clone() {
        // Байткод инструкций: 52
        // Вызовы методов: java.lang.Object.clone, com.ibm.icu.text.UCharacterIterator.clone, java.lang.StringBuilder.<init>, com.ibm.icu.util.ICUCloneNotSupportedException.<init> и другие...
        // Доступ к полям: com.ibm.icu.text.Normalizer.text, com.ibm.icu.text.Normalizer.mode, com.ibm.icu.text.Normalizer.options, com.ibm.icu.text.Normalizer.norm2, com.ibm.icu.text.Normalizer.buffer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static final com.ibm.icu.text.Normalizer2 getComposeNormalizer2(boolean arg0, int arg1) {
        // Байткод инструкций: 10
        // Вызовы методов: com.ibm.icu.text.Normalizer$Mode.getNormalizer2
        // Доступ к полям: com.ibm.icu.text.Normalizer.NFKC, com.ibm.icu.text.Normalizer.NFC
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static final com.ibm.icu.text.Normalizer2 getDecomposeNormalizer2(boolean arg0, int arg1) {
        // Байткод инструкций: 10
        // Вызовы методов: com.ibm.icu.text.Normalizer$Mode.getNormalizer2
        // Доступ к полям: com.ibm.icu.text.Normalizer.NFKD, com.ibm.icu.text.Normalizer.NFD
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.lang.String compose(java.lang.String arg0, boolean arg1) {
        // Байткод инструкций: 5
        // Вызовы методов: com.ibm.icu.text.Normalizer.compose
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.lang.String compose(java.lang.String arg0, boolean arg1, int arg2) {
        // Байткод инструкций: 6
        // Вызовы методов: com.ibm.icu.text.Normalizer.getComposeNormalizer2, com.ibm.icu.text.Normalizer2.normalize
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static int compose(char[] arg0, char[] arg1, boolean arg2, int arg3) {
        // Байткод инструкций: 12
        // Вызовы методов: com.ibm.icu.text.Normalizer.compose
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static int compose(char[] arg0, int arg1, int arg2, char[] arg3, int arg4, int arg5, boolean arg6, int arg7) {
        // Байткод инструкций: 24
        // Вызовы методов: java.nio.CharBuffer.wrap, com.ibm.icu.text.Normalizer$CharsAppendable.<init>, com.ibm.icu.text.Normalizer.getComposeNormalizer2, com.ibm.icu.text.Normalizer2.normalize, com.ibm.icu.text.Normalizer$CharsAppendable.length
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static java.lang.String decompose(java.lang.String arg0, boolean arg1) {
        // Байткод инструкций: 5
        // Вызовы методов: com.ibm.icu.text.Normalizer.decompose
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.lang.String decompose(java.lang.String arg0, boolean arg1, int arg2) {
        // Байткод инструкций: 6
        // Вызовы методов: com.ibm.icu.text.Normalizer.getDecomposeNormalizer2, com.ibm.icu.text.Normalizer2.normalize
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static int decompose(char[] arg0, char[] arg1, boolean arg2, int arg3) {
        // Байткод инструкций: 12
        // Вызовы методов: com.ibm.icu.text.Normalizer.decompose
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static int decompose(char[] arg0, int arg1, int arg2, char[] arg3, int arg4, int arg5, boolean arg6, int arg7) {
        // Байткод инструкций: 24
        // Вызовы методов: java.nio.CharBuffer.wrap, com.ibm.icu.text.Normalizer$CharsAppendable.<init>, com.ibm.icu.text.Normalizer.getDecomposeNormalizer2, com.ibm.icu.text.Normalizer2.normalize, com.ibm.icu.text.Normalizer$CharsAppendable.length
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static java.lang.String normalize(java.lang.String arg0, com.ibm.icu.text.Normalizer$Mode arg1, int arg2) {
        // Байткод инструкций: 6
        // Вызовы методов: com.ibm.icu.text.Normalizer$Mode.getNormalizer2, com.ibm.icu.text.Normalizer2.normalize
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.lang.String normalize(java.lang.String arg0, com.ibm.icu.text.Normalizer$Mode arg1) {
        // Байткод инструкций: 5
        // Вызовы методов: com.ibm.icu.text.Normalizer.normalize
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static int normalize(char[] arg0, char[] arg1, com.ibm.icu.text.Normalizer$Mode arg2, int arg3) {
        // Байткод инструкций: 12
        // Вызовы методов: com.ibm.icu.text.Normalizer.normalize
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static int normalize(char[] arg0, int arg1, int arg2, char[] arg3, int arg4, int arg5, com.ibm.icu.text.Normalizer$Mode arg6, int arg7) {
        // Байткод инструкций: 24
        // Вызовы методов: java.nio.CharBuffer.wrap, com.ibm.icu.text.Normalizer$CharsAppendable.<init>, com.ibm.icu.text.Normalizer$Mode.getNormalizer2, com.ibm.icu.text.Normalizer2.normalize, com.ibm.icu.text.Normalizer$CharsAppendable.length
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static java.lang.String normalize(int arg0, com.ibm.icu.text.Normalizer$Mode arg1, int arg2) {
        // Байткод инструкций: 24
        // Вызовы методов: com.ibm.icu.text.Normalizer2.getNFCInstance, com.ibm.icu.text.Normalizer2.getDecomposition, com.ibm.icu.text.UTF16.valueOf, com.ibm.icu.text.Normalizer.normalize
        // Доступ к полям: com.ibm.icu.text.Normalizer.NFD
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.lang.String normalize(int arg0, com.ibm.icu.text.Normalizer$Mode arg1) {
        // Байткод инструкций: 5
        // Вызовы методов: com.ibm.icu.text.Normalizer.normalize
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.ibm.icu.text.Normalizer$QuickCheckResult quickCheck(java.lang.String arg0, com.ibm.icu.text.Normalizer$Mode arg1) {
        // Байткод инструкций: 5
        // Вызовы методов: com.ibm.icu.text.Normalizer.quickCheck
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.ibm.icu.text.Normalizer$QuickCheckResult quickCheck(java.lang.String arg0, com.ibm.icu.text.Normalizer$Mode arg1, int arg2) {
        // Байткод инструкций: 6
        // Вызовы методов: com.ibm.icu.text.Normalizer$Mode.getNormalizer2, com.ibm.icu.text.Normalizer2.quickCheck
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.ibm.icu.text.Normalizer$QuickCheckResult quickCheck(char[] arg0, com.ibm.icu.text.Normalizer$Mode arg1, int arg2) {
        // Байткод инструкций: 8
        // Вызовы методов: com.ibm.icu.text.Normalizer.quickCheck
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.ibm.icu.text.Normalizer$QuickCheckResult quickCheck(char[] arg0, int arg1, int arg2, com.ibm.icu.text.Normalizer$Mode arg3, int arg4) {
        // Байткод инструкций: 13
        // Вызовы методов: java.nio.CharBuffer.wrap, com.ibm.icu.text.Normalizer$Mode.getNormalizer2, com.ibm.icu.text.Normalizer2.quickCheck
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static boolean isNormalized(char[] arg0, int arg1, int arg2, com.ibm.icu.text.Normalizer$Mode arg3, int arg4) {
        // Байткод инструкций: 13
        // Вызовы методов: java.nio.CharBuffer.wrap, com.ibm.icu.text.Normalizer$Mode.getNormalizer2, com.ibm.icu.text.Normalizer2.isNormalized
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static boolean isNormalized(java.lang.String arg0, com.ibm.icu.text.Normalizer$Mode arg1, int arg2) {
        // Байткод инструкций: 6
        // Вызовы методов: com.ibm.icu.text.Normalizer$Mode.getNormalizer2, com.ibm.icu.text.Normalizer2.isNormalized
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static boolean isNormalized(int arg0, com.ibm.icu.text.Normalizer$Mode arg1, int arg2) {
        // Байткод инструкций: 6
        // Вызовы методов: com.ibm.icu.text.UTF16.valueOf, com.ibm.icu.text.Normalizer.isNormalized
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static int compare(char[] arg0, int arg1, int arg2, char[] arg3, int arg4, int arg5, int arg6) {
        // Байткод инструкций: 39
        // Вызовы методов: java.lang.IllegalArgumentException.<init>, java.nio.CharBuffer.wrap, com.ibm.icu.text.Normalizer.internalCompare
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static int compare(java.lang.String arg0, java.lang.String arg1, int arg2) {
        // Байткод инструкций: 5
        // Вызовы методов: com.ibm.icu.text.Normalizer.internalCompare
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static int compare(char[] arg0, char[] arg1, int arg2) {
        // Байткод инструкций: 7
        // Вызовы методов: java.nio.CharBuffer.wrap, com.ibm.icu.text.Normalizer.internalCompare
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static int compare(int arg0, int arg1, int arg2) {
        // Байткод инструкций: 9
        // Числовые константы: 131072
        // Вызовы методов: com.ibm.icu.text.UTF16.valueOf, com.ibm.icu.text.Normalizer.internalCompare
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static int compare(int arg0, java.lang.String arg1, int arg2) {
        // Байткод инструкций: 6
        // Вызовы методов: com.ibm.icu.text.UTF16.valueOf, com.ibm.icu.text.Normalizer.internalCompare
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static int concatenate(char[] arg0, int arg1, int arg2, char[] arg3, int arg4, int arg5, char[] arg6, int arg7, int arg8, com.ibm.icu.text.Normalizer$Mode arg9, int arg10) {
        // Байткод инструкций: 80
        // Строковые константы: "overlapping right and dst rang..."
        // Вызовы методов: java.lang.IllegalArgumentException.<init>, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.nio.CharBuffer.wrap, com.ibm.icu.text.Normalizer$Mode.getNormalizer2 и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static java.lang.String concatenate(char[] arg0, char[] arg1, com.ibm.icu.text.Normalizer$Mode arg2, int arg3) {
        // Байткод инструкций: 22
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, com.ibm.icu.text.Normalizer$Mode.getNormalizer2, java.nio.CharBuffer.wrap, com.ibm.icu.text.Normalizer2.append
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.lang.String concatenate(java.lang.String arg0, java.lang.String arg1, com.ibm.icu.text.Normalizer$Mode arg2, int arg3) {
        // Байткод инструкций: 21
        // Вызовы методов: java.lang.String.length, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, com.ibm.icu.text.Normalizer$Mode.getNormalizer2, com.ibm.icu.text.Normalizer2.append
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static int getFC_NFKC_Closure(int arg0, char[] arg1) {
        // Байткод инструкций: 23
        // Вызовы методов: com.ibm.icu.text.Normalizer.getFC_NFKC_Closure, java.lang.String.length, java.lang.String.getChars
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static java.lang.String getFC_NFKC_Closure(int arg0) {
        // Байткод инструкций: 63
        // Строковые константы: "", ""
        // Вызовы методов: com.ibm.icu.text.Normalizer$NFKCModeImpl.access$1000, com.ibm.icu.text.Normalizer$ModeImpl.access$300, java.lang.StringBuilder.<init>, com.ibm.icu.impl.UCaseProps.toFullFolding, com.ibm.icu.impl.Normalizer2Impl.getNorm16 и другие...
        // Доступ к полям: com.ibm.icu.impl.UCaseProps.INSTANCE, com.ibm.icu.impl.Norm2AllModes$Normalizer2WithImpl.impl
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int current() {
        // Байткод инструкций: 19
        // Вызовы методов: java.lang.StringBuilder.length, com.ibm.icu.text.Normalizer.nextNormalize, java.lang.StringBuilder.codePointAt
        // Доступ к полям: com.ibm.icu.text.Normalizer.bufferPos, com.ibm.icu.text.Normalizer.buffer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int next() {
        // Байткод инструкций: 28
        // Вызовы методов: java.lang.StringBuilder.length, com.ibm.icu.text.Normalizer.nextNormalize, java.lang.StringBuilder.codePointAt, java.lang.Character.charCount
        // Доступ к полям: com.ibm.icu.text.Normalizer.bufferPos, com.ibm.icu.text.Normalizer.buffer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int previous() {
        // Байткод инструкций: 25
        // Вызовы методов: com.ibm.icu.text.Normalizer.previousNormalize, java.lang.StringBuilder.codePointBefore, java.lang.Character.charCount
        // Доступ к полям: com.ibm.icu.text.Normalizer.bufferPos, com.ibm.icu.text.Normalizer.buffer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public void reset() {
        // Байткод инструкций: 12
        // Вызовы методов: com.ibm.icu.text.UCharacterIterator.setToStart, com.ibm.icu.text.Normalizer.clearBuffer
        // Доступ к полям: com.ibm.icu.text.Normalizer.text, com.ibm.icu.text.Normalizer.nextIndex, com.ibm.icu.text.Normalizer.currentIndex
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setIndexOnly(int arg0) {
        // Байткод инструкций: 13
        // Вызовы методов: com.ibm.icu.text.UCharacterIterator.setIndex, com.ibm.icu.text.Normalizer.clearBuffer
        // Доступ к полям: com.ibm.icu.text.Normalizer.text, com.ibm.icu.text.Normalizer.nextIndex, com.ibm.icu.text.Normalizer.currentIndex
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int setIndex(int arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: com.ibm.icu.text.Normalizer.setIndexOnly, com.ibm.icu.text.Normalizer.current
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int getBeginIndex() {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int getEndIndex() {
        // Байткод инструкций: 3
        // Вызовы методов: com.ibm.icu.text.Normalizer.endIndex
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int first() {
        // Байткод инструкций: 5
        // Вызовы методов: com.ibm.icu.text.Normalizer.reset, com.ibm.icu.text.Normalizer.next
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int last() {
        // Байткод инструкций: 16
        // Вызовы методов: com.ibm.icu.text.UCharacterIterator.setToLimit, com.ibm.icu.text.UCharacterIterator.getIndex, com.ibm.icu.text.Normalizer.clearBuffer, com.ibm.icu.text.Normalizer.previous
        // Доступ к полям: com.ibm.icu.text.Normalizer.text, com.ibm.icu.text.Normalizer.nextIndex, com.ibm.icu.text.Normalizer.currentIndex
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int getIndex() {
        // Байткод инструкций: 13
        // Вызовы методов: java.lang.StringBuilder.length
        // Доступ к полям: com.ibm.icu.text.Normalizer.bufferPos, com.ibm.icu.text.Normalizer.buffer, com.ibm.icu.text.Normalizer.currentIndex, com.ibm.icu.text.Normalizer.nextIndex
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int startIndex() {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int endIndex() {
        // Байткод инструкций: 4
        // Вызовы методов: com.ibm.icu.text.UCharacterIterator.getLength
        // Доступ к полям: com.ibm.icu.text.Normalizer.text
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public void setMode(com.ibm.icu.text.Normalizer$Mode arg0) {
        // Байткод инструкций: 11
        // Вызовы методов: com.ibm.icu.text.Normalizer$Mode.getNormalizer2
        // Доступ к полям: com.ibm.icu.text.Normalizer.mode, com.ibm.icu.text.Normalizer.options, com.ibm.icu.text.Normalizer.norm2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public com.ibm.icu.text.Normalizer$Mode getMode() {
        // Байткод инструкций: 3
        // Доступ к полям: com.ibm.icu.text.Normalizer.mode
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void setOption(int arg0, boolean arg1) {
        // Байткод инструкций: 27
        // Вызовы методов: com.ibm.icu.text.Normalizer$Mode.getNormalizer2
        // Доступ к полям: com.ibm.icu.text.Normalizer.options, com.ibm.icu.text.Normalizer.mode, com.ibm.icu.text.Normalizer.norm2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int getOption(int arg0) {
        // Байткод инструкций: 10
        // Доступ к полям: com.ibm.icu.text.Normalizer.options
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int getText(char[] arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.ibm.icu.text.UCharacterIterator.getText
        // Доступ к полям: com.ibm.icu.text.Normalizer.text
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int getLength() {
        // Байткод инструкций: 4
        // Вызовы методов: com.ibm.icu.text.UCharacterIterator.getLength
        // Доступ к полям: com.ibm.icu.text.Normalizer.text
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public java.lang.String getText() {
        // Байткод инструкций: 4
        // Вызовы методов: com.ibm.icu.text.UCharacterIterator.getText
        // Доступ к полям: com.ibm.icu.text.Normalizer.text
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void setText(java.lang.StringBuffer arg0) {
        // Байткод инструкций: 17
        // Строковые константы: "Could not create a new UCharac..."
        // Вызовы методов: com.ibm.icu.text.UCharacterIterator.getInstance, java.lang.IllegalStateException.<init>, com.ibm.icu.text.Normalizer.reset
        // Доступ к полям: com.ibm.icu.text.Normalizer.text
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setText(char[] arg0) {
        // Байткод инструкций: 17
        // Строковые константы: "Could not create a new UCharac..."
        // Вызовы методов: com.ibm.icu.text.UCharacterIterator.getInstance, java.lang.IllegalStateException.<init>, com.ibm.icu.text.Normalizer.reset
        // Доступ к полям: com.ibm.icu.text.Normalizer.text
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setText(java.lang.String arg0) {
        // Байткод инструкций: 17
        // Строковые константы: "Could not create a new UCharac..."
        // Вызовы методов: com.ibm.icu.text.UCharacterIterator.getInstance, java.lang.IllegalStateException.<init>, com.ibm.icu.text.Normalizer.reset
        // Доступ к полям: com.ibm.icu.text.Normalizer.text
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setText(java.text.CharacterIterator arg0) {
        // Байткод инструкций: 17
        // Строковые константы: "Could not create a new UCharac..."
        // Вызовы методов: com.ibm.icu.text.UCharacterIterator.getInstance, java.lang.IllegalStateException.<init>, com.ibm.icu.text.Normalizer.reset
        // Доступ к полям: com.ibm.icu.text.Normalizer.text
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setText(com.ibm.icu.text.UCharacterIterator arg0) {
        // Байткод инструкций: 30
        // Строковые константы: "Could not create a new UCharac...", "Could not clone the UCharacter..."
        // Вызовы методов: com.ibm.icu.text.UCharacterIterator.clone, java.lang.IllegalStateException.<init>, com.ibm.icu.text.Normalizer.reset, com.ibm.icu.util.ICUCloneNotSupportedException.<init>
        // Доступ к полям: com.ibm.icu.text.Normalizer.text
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void clearBuffer() {
        // Байткод инструкций: 8
        // Вызовы методов: java.lang.StringBuilder.setLength
        // Доступ к полям: com.ibm.icu.text.Normalizer.buffer, com.ibm.icu.text.Normalizer.bufferPos
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private boolean nextNormalize() {
        // Байткод инструкций: 73
        // Вызовы методов: com.ibm.icu.text.Normalizer.clearBuffer, com.ibm.icu.text.UCharacterIterator.setIndex, com.ibm.icu.text.UCharacterIterator.nextCodePoint, java.lang.StringBuilder.<init>, java.lang.StringBuilder.appendCodePoint и другие...
        // Доступ к полям: com.ibm.icu.text.Normalizer.nextIndex, com.ibm.icu.text.Normalizer.currentIndex, com.ibm.icu.text.Normalizer.text, com.ibm.icu.text.Normalizer.norm2, com.ibm.icu.text.Normalizer.buffer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private boolean previousNormalize() {
        // Байткод инструкций: 74
        // Числовые константы: 65535
        // Вызовы методов: com.ibm.icu.text.Normalizer.clearBuffer, com.ibm.icu.text.UCharacterIterator.setIndex, java.lang.StringBuilder.<init>, com.ibm.icu.text.UCharacterIterator.previousCodePoint, java.lang.StringBuilder.insert и другие...
        // Доступ к полям: com.ibm.icu.text.Normalizer.currentIndex, com.ibm.icu.text.Normalizer.nextIndex, com.ibm.icu.text.Normalizer.text, com.ibm.icu.text.Normalizer.norm2, com.ibm.icu.text.Normalizer.buffer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private static int internalCompare(java.lang.CharSequence arg0, java.lang.CharSequence arg1, int arg2) {
        // Байткод инструкций: 97
        // Числовые константы: 524288, 131072
        // Вызовы методов: com.ibm.icu.text.Normalizer$Mode.getNormalizer2, com.ibm.icu.text.Normalizer2.spanQuickCheckYes, java.lang.CharSequence.length, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append и другие...
        // Доступ к полям: com.ibm.icu.text.Normalizer.NFD, com.ibm.icu.text.Normalizer.FCD
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private static final com.ibm.icu.text.Normalizer$CmpEquivLevel[] createCmpEquivLevelStack() {
        // Байткод инструкций: 17
        // Вызовы методов: com.ibm.icu.text.Normalizer$CmpEquivLevel.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static int cmpEquivFold(java.lang.CharSequence arg0, java.lang.CharSequence arg1, int arg2) {
        // Байткод инструкций: 622
        // Числовые константы: 524288, 65536, 65536, 65536, 524288 и еще 6
        // Вызовы методов: com.ibm.icu.impl.Norm2AllModes.getNFCInstance, java.lang.StringBuilder.<init>, java.lang.CharSequence.length, java.lang.CharSequence.charAt, com.ibm.icu.text.UTF16.isSurrogate и другие...
        // Доступ к полям: com.ibm.icu.impl.Norm2AllModes.impl, com.ibm.icu.impl.UCaseProps.INSTANCE, com.ibm.icu.text.Normalizer$CmpEquivLevel.cs, com.ibm.icu.text.Normalizer$CmpEquivLevel.s
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

}
