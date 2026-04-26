package com.ibm.icu.lang;

// Декомпилировано с демаппингом из: com/ibm/icu/lang/UScriptRun.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public final class UScriptRun {

    // ========== ПОЛЯ ==========
    private char[] emptyCharArray;
    private char[] text;
    private int textIndex;
    private int textStart;
    private int textLimit;
    private int scriptStart;
    private int scriptLimit;
    private int scriptCode;
    private static int PAREN_STACK_DEPTH;
    private static com.ibm.icu.lang.UScriptRun$ParenStackEntry[] parenStack;
    private int parenSP;
    private int pushCount;
    private int fixupCount;
    private static int[] pairedChars;
    private static int pairedCharPower;
    private static int pairedCharExtra;

    // ========== МЕТОДЫ ==========

    public UScriptRun() {
        // Байткод инструкций: 23
        // Вызовы методов: java.lang.Object.<init>, com.ibm.icu.lang.UScriptRun.reset
        // Доступ к полям: com.ibm.icu.lang.UScriptRun.emptyCharArray, com.ibm.icu.lang.UScriptRun.parenSP, com.ibm.icu.lang.UScriptRun.pushCount, com.ibm.icu.lang.UScriptRun.fixupCount
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public UScriptRun(java.lang.String arg0) {
        // Байткод инструкций: 19
        // Вызовы методов: java.lang.Object.<init>, com.ibm.icu.lang.UScriptRun.reset
        // Доступ к полям: com.ibm.icu.lang.UScriptRun.emptyCharArray, com.ibm.icu.lang.UScriptRun.parenSP, com.ibm.icu.lang.UScriptRun.pushCount, com.ibm.icu.lang.UScriptRun.fixupCount
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public UScriptRun(java.lang.String arg0, int arg1, int arg2) {
        // Байткод инструкций: 21
        // Вызовы методов: java.lang.Object.<init>, com.ibm.icu.lang.UScriptRun.reset
        // Доступ к полям: com.ibm.icu.lang.UScriptRun.emptyCharArray, com.ibm.icu.lang.UScriptRun.parenSP, com.ibm.icu.lang.UScriptRun.pushCount, com.ibm.icu.lang.UScriptRun.fixupCount
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public UScriptRun(char[] arg0) {
        // Байткод инструкций: 19
        // Вызовы методов: java.lang.Object.<init>, com.ibm.icu.lang.UScriptRun.reset
        // Доступ к полям: com.ibm.icu.lang.UScriptRun.emptyCharArray, com.ibm.icu.lang.UScriptRun.parenSP, com.ibm.icu.lang.UScriptRun.pushCount, com.ibm.icu.lang.UScriptRun.fixupCount
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public UScriptRun(char[] arg0, int arg1, int arg2) {
        // Байткод инструкций: 21
        // Вызовы методов: java.lang.Object.<init>, com.ibm.icu.lang.UScriptRun.reset
        // Доступ к полям: com.ibm.icu.lang.UScriptRun.emptyCharArray, com.ibm.icu.lang.UScriptRun.parenSP, com.ibm.icu.lang.UScriptRun.pushCount, com.ibm.icu.lang.UScriptRun.fixupCount
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final void reset() {
        // Байткод инструкций: 33
        // Вызовы методов: com.ibm.icu.lang.UScriptRun.stackIsNotEmpty, com.ibm.icu.lang.UScriptRun.pop
        // Доступ к полям: com.ibm.icu.lang.UScriptRun.textStart, com.ibm.icu.lang.UScriptRun.scriptStart, com.ibm.icu.lang.UScriptRun.scriptLimit, com.ibm.icu.lang.UScriptRun.scriptCode, com.ibm.icu.lang.UScriptRun.parenSP
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final void reset(int arg0, int arg1) throws java.lang.IllegalArgumentException {
        // Байткод инструкций: 36
        // Вызовы методов: java.lang.IllegalArgumentException.<init>, com.ibm.icu.lang.UScriptRun.reset
        // Доступ к полям: com.ibm.icu.lang.UScriptRun.text, com.ibm.icu.lang.UScriptRun.textStart, com.ibm.icu.lang.UScriptRun.textLimit
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final void reset(char[] arg0, int arg1, int arg2) {
        // Байткод инструкций: 14
        // Вызовы методов: com.ibm.icu.lang.UScriptRun.reset
        // Доступ к полям: com.ibm.icu.lang.UScriptRun.emptyCharArray, com.ibm.icu.lang.UScriptRun.text
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final void reset(char[] arg0) {
        // Байткод инструкций: 14
        // Вызовы методов: com.ibm.icu.lang.UScriptRun.reset
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final void reset(java.lang.String arg0, int arg1, int arg2) {
        // Байткод инструкций: 14
        // Вызовы методов: java.lang.String.toCharArray, com.ibm.icu.lang.UScriptRun.reset
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final void reset(java.lang.String arg0) {
        // Байткод инструкций: 14
        // Вызовы методов: java.lang.String.length, com.ibm.icu.lang.UScriptRun.reset
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final int getScriptStart() {
        // Байткод инструкций: 3
        // Доступ к полям: com.ibm.icu.lang.UScriptRun.scriptStart
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public final int getScriptLimit() {
        // Байткод инструкций: 3
        // Доступ к полям: com.ibm.icu.lang.UScriptRun.scriptLimit
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public final int getScriptCode() {
        // Байткод инструкций: 3
        // Доступ к полям: com.ibm.icu.lang.UScriptRun.scriptCode
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public final boolean next() {
        // Байткод инструкций: 135
        // Вызовы методов: com.ibm.icu.lang.UScriptRun.syncFixup, com.ibm.icu.text.UTF16.charAt, com.ibm.icu.text.UTF16.getCharCount, com.ibm.icu.lang.UScript.getScript, com.ibm.icu.lang.UScriptRun.getPairIndex и другие...
        // Доступ к полям: com.ibm.icu.lang.UScriptRun.scriptLimit, com.ibm.icu.lang.UScriptRun.textLimit, com.ibm.icu.lang.UScriptRun.scriptCode, com.ibm.icu.lang.UScriptRun.scriptStart, com.ibm.icu.lang.UScriptRun.textIndex
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private static boolean sameScript(int arg0, int arg1) {
        // Байткод инструкций: 16
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private static final int mod(int arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: com.ibm.icu.lang.UScriptRun.PAREN_STACK_DEPTH
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private static final int inc(int arg0, int arg1) {
        // Байткод инструкций: 5
        // Вызовы методов: com.ibm.icu.lang.UScriptRun.mod
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private static final int inc(int arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: com.ibm.icu.lang.UScriptRun.inc
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private static final int dec(int arg0, int arg1) {
        // Байткод инструкций: 7
        // Вызовы методов: com.ibm.icu.lang.UScriptRun.mod
        // Доступ к полям: com.ibm.icu.lang.UScriptRun.PAREN_STACK_DEPTH
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private static final int dec(int arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: com.ibm.icu.lang.UScriptRun.dec
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private static final int limitInc(int arg0) {
        // Байткод инструкций: 7
        // Доступ к полям: com.ibm.icu.lang.UScriptRun.PAREN_STACK_DEPTH
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private final boolean stackIsEmpty() {
        // Байткод инструкций: 9
        // Доступ к полям: com.ibm.icu.lang.UScriptRun.pushCount
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private final boolean stackIsNotEmpty() {
        // Байткод инструкций: 9
        // Вызовы методов: com.ibm.icu.lang.UScriptRun.stackIsEmpty
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private final void push(int arg0, int arg1) {
        // Байткод инструкций: 25
        // Вызовы методов: com.ibm.icu.lang.UScriptRun.limitInc, com.ibm.icu.lang.UScriptRun.inc, com.ibm.icu.lang.UScriptRun$ParenStackEntry.<init>
        // Доступ к полям: com.ibm.icu.lang.UScriptRun.pushCount, com.ibm.icu.lang.UScriptRun.fixupCount, com.ibm.icu.lang.UScriptRun.parenSP, com.ibm.icu.lang.UScriptRun.parenStack
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private final void pop() {
        // Байткод инструкций: 39
        // Вызовы методов: com.ibm.icu.lang.UScriptRun.stackIsEmpty, com.ibm.icu.lang.UScriptRun.dec
        // Доступ к полям: com.ibm.icu.lang.UScriptRun.parenStack, com.ibm.icu.lang.UScriptRun.parenSP, com.ibm.icu.lang.UScriptRun.fixupCount, com.ibm.icu.lang.UScriptRun.pushCount
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private final com.ibm.icu.lang.UScriptRun$ParenStackEntry top() {
        // Байткод инструкций: 5
        // Доступ к полям: com.ibm.icu.lang.UScriptRun.parenStack, com.ibm.icu.lang.UScriptRun.parenSP
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private final void syncFixup() {
        // Байткод инструкций: 4
        // Доступ к полям: com.ibm.icu.lang.UScriptRun.fixupCount
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private final void fixup(int arg0) {
        // Байткод инструкций: 26
        // Вызовы методов: com.ibm.icu.lang.UScriptRun.dec, com.ibm.icu.lang.UScriptRun.inc
        // Доступ к полям: com.ibm.icu.lang.UScriptRun.parenSP, com.ibm.icu.lang.UScriptRun.fixupCount, com.ibm.icu.lang.UScriptRun.parenStack, com.ibm.icu.lang.UScriptRun$ParenStackEntry.scriptCode
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static final byte highBit(int arg0) {
        // Байткод инструкций: 74
        // Числовые константы: 65536
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private static int getPairIndex(int arg0) {
        // Байткод инструкций: 42
        // Доступ к полям: com.ibm.icu.lang.UScriptRun.pairedCharPower, com.ibm.icu.lang.UScriptRun.pairedChars, com.ibm.icu.lang.UScriptRun.pairedCharExtra
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

}
