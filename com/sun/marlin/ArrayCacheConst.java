package com.sun.marlin;

// Декомпилировано с демаппингом из: com/sun/marlin/ArrayCacheConst.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

public final class ArrayCacheConst implements com.sun.marlin.MarlinConst {

    // ========== ПОЛЯ ==========
    static final int BUCKETS = 8;
    static final int MIN_ARRAY_SIZE = 4096;
    static final int MAX_ARRAY_SIZE;
    static final int THRESHOLD_SMALL_ARRAY_SIZE = 4194304;
    static final int THRESHOLD_ARRAY_SIZE;
    static final long THRESHOLD_HUGE_ARRAY_SIZE;
    static final int[] ARRAY_SIZES;
    static final boolean $assertionsDisabled;

    // ========== МЕТОДЫ ==========

    private ArrayCacheConst() {
        // Байткод инструкций: 3
        // Вызовы методов: java.lang.Object.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static int getBucket(int arg0) {
        // Байткод инструкций: 20
        // Доступ к полям: com.sun.marlin.ArrayCacheConst.ARRAY_SIZES
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static int getNewSize(int arg0, int arg1) {
        // Байткод инструкций: 54
        // Строковые константы: "array exceeds maximum capacity..."
        // Числовые константы: 2147483647
        // Вызовы методов: java.lang.ArrayIndexOutOfBoundsException.<init>, java.lang.AssertionError.<init> и другие...
        // Доступ к полям: com.sun.marlin.ArrayCacheConst.$assertionsDisabled, com.sun.marlin.ArrayCacheConst.THRESHOLD_ARRAY_SIZE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static long getNewLargeSize(long arg0, long arg1) {
        // Байткод инструкций: 85
        // Строковые константы: "array exceeds maximum capacity..."
        // Числовые константы: 4194304, 2147483647, 2147483647
        // Вызовы методов: java.lang.ArrayIndexOutOfBoundsException.<init>, java.lang.AssertionError.<init> и другие...
        // Доступ к полям: com.sun.marlin.ArrayCacheConst.$assertionsDisabled, com.sun.marlin.ArrayCacheConst.THRESHOLD_HUGE_ARRAY_SIZE, com.sun.marlin.ArrayCacheConst.THRESHOLD_ARRAY_SIZE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

}
