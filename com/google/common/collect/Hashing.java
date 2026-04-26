package com.google.common.collect;

// Декомпилировано с демаппингом из: com/google/common/collect/Hashing.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

final class Hashing {

    // ========== ПОЛЯ ==========
    private static final int C1 = -862048943;
    private static final int C2 = 461845907;
    private static final int MAX_TABLE_SIZE = 1073741824;

    // ========== МЕТОДЫ ==========

    private Hashing() {
        // Байткод инструкций: 3
        // Вызовы методов: java.lang.Object.<init>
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

    static int smearedHash(java.lang.Object arg0) {
        // Байткод инструкций: 10
        // Вызовы методов: java.lang.Object.hashCode, com.google.common.collect.Hashing.smear
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    static int closedTableSize(int arg0, double arg1) {
        // Байткод инструкций: 29
        // Числовые константы: 1073741824
        // Вызовы методов: java.lang.Math.max, java.lang.Integer.highestOneBit
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    static boolean needsResizing(int arg0, int arg1, double arg2) {
        // Байткод инструкций: 17
        // Числовые константы: 1073741824
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

}
