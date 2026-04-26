package com.ibm.icu.util;

// Декомпилировано с демаппингом из: com/ibm/icu/util/CharsTrieBuilder.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public final class CharsTrieBuilder extends com.ibm.icu.util.StringTrieBuilder {

    // ========== ПОЛЯ ==========
    private final char[] intUnits;
    private char[] chars;
    private int charsLength;
    static final boolean $assertionsDisabled;

    // ========== МЕТОДЫ ==========

    public CharsTrieBuilder() {
        // Байткод инструкций: 7
        // Вызовы методов: com.ibm.icu.util.StringTrieBuilder.<init>
        // Доступ к полям: com.ibm.icu.util.CharsTrieBuilder.intUnits
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public com.ibm.icu.util.CharsTrieBuilder add(java.lang.CharSequence arg0, int arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: com.ibm.icu.util.CharsTrieBuilder.addImpl
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.ibm.icu.util.CharsTrie build(com.ibm.icu.util.StringTrieBuilder$Option arg0) {
        // Байткод инструкций: 8
        // Вызовы методов: com.ibm.icu.util.CharsTrieBuilder.buildCharSequence, com.ibm.icu.util.CharsTrie.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.CharSequence buildCharSequence(com.ibm.icu.util.StringTrieBuilder$Option arg0) {
        // Байткод инструкций: 15
        // Вызовы методов: com.ibm.icu.util.CharsTrieBuilder.buildChars, java.nio.CharBuffer.wrap
        // Доступ к полям: com.ibm.icu.util.CharsTrieBuilder.chars, com.ibm.icu.util.CharsTrieBuilder.charsLength
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void buildChars(com.ibm.icu.util.StringTrieBuilder$Option arg0) {
        // Байткод инструкций: 12
        // Вызовы методов: com.ibm.icu.util.CharsTrieBuilder.buildImpl
        // Доступ к полям: com.ibm.icu.util.CharsTrieBuilder.chars
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public com.ibm.icu.util.CharsTrieBuilder clear() {
        // Байткод инструкций: 10
        // Вызовы методов: com.ibm.icu.util.CharsTrieBuilder.clearImpl
        // Доступ к полям: com.ibm.icu.util.CharsTrieBuilder.chars, com.ibm.icu.util.CharsTrieBuilder.charsLength
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected boolean matchNodesCanHaveValues() {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    protected int getMaxBranchLinearSubNodeLength() {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    protected int getMinLinearMatch() {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    protected int getMaxLinearMatchLength() {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private void ensureCapacity(int arg0) {
        // Байткод инструкций: 42
        // Вызовы методов: java.lang.System.arraycopy
        // Доступ к полям: com.ibm.icu.util.CharsTrieBuilder.chars, com.ibm.icu.util.CharsTrieBuilder.charsLength
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected int write(int arg0) {
        // Байткод инструкций: 25
        // Вызовы методов: com.ibm.icu.util.CharsTrieBuilder.ensureCapacity
        // Доступ к полям: com.ibm.icu.util.CharsTrieBuilder.charsLength, com.ibm.icu.util.CharsTrieBuilder.chars
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    protected int write(int arg0, int arg1) {
        // Байткод инструкций: 37
        // Вызовы методов: com.ibm.icu.util.CharsTrieBuilder.ensureCapacity, java.lang.StringBuilder.charAt
        // Доступ к полям: com.ibm.icu.util.CharsTrieBuilder.charsLength, com.ibm.icu.util.CharsTrieBuilder.chars, com.ibm.icu.util.CharsTrieBuilder.strings
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private int write(char[] arg0, int arg1) {
        // Байткод инструкций: 26
        // Вызовы методов: com.ibm.icu.util.CharsTrieBuilder.ensureCapacity, java.lang.System.arraycopy
        // Доступ к полям: com.ibm.icu.util.CharsTrieBuilder.charsLength, com.ibm.icu.util.CharsTrieBuilder.chars
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    protected int writeValueAndFinal(int arg0, boolean arg1) {
        // Байткод инструкций: 90
        // Числовые константы: 32768, 1073676287, 32768
        // Вызовы методов: com.ibm.icu.util.CharsTrieBuilder.write и другие...
        // Доступ к полям: com.ibm.icu.util.CharsTrieBuilder.intUnits
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    protected int writeValueAndType(boolean arg0, int arg1, int arg2) {
        // Байткод инструкций: 90
        // Числовые константы: 16646143
        // Вызовы методов: com.ibm.icu.util.CharsTrieBuilder.write и другие...
        // Доступ к полям: com.ibm.icu.util.CharsTrieBuilder.intUnits
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    protected int writeDeltaTo(int arg0) {
        // Байткод инструкций: 68
        // Числовые константы: 64511, 67043327, 64512, 65535
        // Вызовы методов: java.lang.AssertionError.<init>, com.ibm.icu.util.CharsTrieBuilder.write и другие...
        // Доступ к полям: com.ibm.icu.util.CharsTrieBuilder.charsLength, com.ibm.icu.util.CharsTrieBuilder.$assertionsDisabled, com.ibm.icu.util.CharsTrieBuilder.intUnits
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

}
