package com.google.common.base;

// Декомпилировано с демаппингом из: com/google/common/base/SmallCharMatcher.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

final class SmallCharMatcher extends com.google.common.base.CharMatcher$NamedFastMatcher {

    // ========== ПОЛЯ ==========
    static final int MAX_SIZE = 1023;
    private final char[] table;
    private final boolean containsZero;
    private final long filter;
    private static final int C1 = -862048943;
    private static final int C2 = 461845907;
    private static final double DESIRED_LOAD_FACTOR = 0.5;

    // ========== МЕТОДЫ ==========

    private SmallCharMatcher(char[] arg0, long arg1, boolean arg2, java.lang.String arg3) {
        // Байткод инструкций: 13
        // Вызовы методов: com.google.common.base.CharMatcher$NamedFastMatcher.<init>
        // Доступ к полям: com.google.common.base.SmallCharMatcher.table, com.google.common.base.SmallCharMatcher.filter, com.google.common.base.SmallCharMatcher.containsZero
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static int smear(int arg0) {
        // Байткод инструкций: 8
        // Числовые константы: 461845907, -862048943
        // Вызовы методов: java.lang.Integer.rotateLeft
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private boolean checkFilter(int arg0) {
        // Байткод инструкций: 15
        // Доступ к полям: com.google.common.base.SmallCharMatcher.filter
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    static int chooseTableSize(int arg0) {
        // Байткод инструкций: 30
        // Числовые константы: 0.5
        // Вызовы методов: java.lang.Integer.highestOneBit
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    static com.google.common.base.CharMatcher from(java.util.BitSet arg0, java.lang.String arg1) {
        // Байткод инструкций: 73
        // Вызовы методов: java.util.BitSet.cardinality, java.util.BitSet.get, com.google.common.base.SmallCharMatcher.chooseTableSize, java.util.BitSet.nextSetBit, com.google.common.base.SmallCharMatcher.smear и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean matches(char arg0) {
        // Байткод инструкций: 55
        // Вызовы методов: com.google.common.base.SmallCharMatcher.checkFilter, com.google.common.base.SmallCharMatcher.smear и другие...
        // Доступ к полям: com.google.common.base.SmallCharMatcher.containsZero, com.google.common.base.SmallCharMatcher.table
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    void setBits(java.util.BitSet arg0) {
        // Байткод инструкций: 33
        // Вызовы методов: java.util.BitSet.set
        // Доступ к полям: com.google.common.base.SmallCharMatcher.containsZero, com.google.common.base.SmallCharMatcher.table
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
