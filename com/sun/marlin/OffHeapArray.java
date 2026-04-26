package com.sun.marlin;

// Декомпилировано с демаппингом из: com/sun/marlin/OffHeapArray.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

final class OffHeapArray {

    // ========== ПОЛЯ ==========
    static final sun.misc.Unsafe UNSAFE;
    static final int SIZE_INT;
    long address;
    long length;
    int used;

    // ========== МЕТОДЫ ==========

    OffHeapArray(java.lang.Object arg0, long arg1) {
        // Байткод инструкций: 29
        // Вызовы методов: java.lang.Object.<init>, sun.misc.Unsafe.allocateMemory, java.lang.System.currentTimeMillis, com.sun.marlin.MarlinUtils.logInfo, com.sun.marlin.MarlinUtils.getCleaner
        // Доступ к полям: com.sun.marlin.OffHeapArray.UNSAFE, com.sun.marlin.OffHeapArray.address, com.sun.marlin.OffHeapArray.length, com.sun.marlin.OffHeapArray.used, com.sun.marlin.MarlinConst.LOG_UNSAFE_MALLOC
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    void resize(long arg0) {
        // Байткод инструкций: 20
        // Вызовы методов: sun.misc.Unsafe.reallocateMemory, java.lang.System.currentTimeMillis, com.sun.marlin.MarlinUtils.logInfo
        // Доступ к полям: com.sun.marlin.OffHeapArray.UNSAFE, com.sun.marlin.OffHeapArray.address, com.sun.marlin.OffHeapArray.length, com.sun.marlin.MarlinConst.LOG_UNSAFE_MALLOC
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    void free() {
        // Байткод инструкций: 18
        // Вызовы методов: sun.misc.Unsafe.freeMemory, java.lang.System.currentTimeMillis, com.sun.marlin.MarlinUtils.logInfo
        // Доступ к полям: com.sun.marlin.OffHeapArray.UNSAFE, com.sun.marlin.OffHeapArray.address, com.sun.marlin.MarlinConst.LOG_UNSAFE_MALLOC, com.sun.marlin.OffHeapArray.length
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    void fill(byte arg0) {
        // Байткод инструкций: 8
        // Вызовы методов: sun.misc.Unsafe.setMemory
        // Доступ к полям: com.sun.marlin.OffHeapArray.UNSAFE, com.sun.marlin.OffHeapArray.address, com.sun.marlin.OffHeapArray.length
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void lambda$new$0() {
        // Байткод инструкций: 3
        // Вызовы методов: com.sun.marlin.OffHeapArray.free
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
