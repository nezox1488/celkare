package org.lwjgl.system;

// Декомпилировано с демаппингом из: org/lwjgl/system/MemoryManage$DebugAllocator$Allocation.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

class MemoryManage$DebugAllocator$Allocation {

    // ========== ПОЛЯ ==========
    private final java.lang.Object[] stackTrace;
    private java.lang.StackTraceElement[] elements;
    final long size;
    final long threadId;

    // ========== МЕТОДЫ ==========

    MemoryManage$DebugAllocator$Allocation(java.lang.Object[] arg0, long arg1) {
        // Байткод инструкций: 13
        // Вызовы методов: java.lang.Object.<init>, java.lang.Thread.currentThread, java.lang.Thread.getId
        // Доступ к полям: org.lwjgl.system.MemoryManage$DebugAllocator$Allocation.stackTrace, org.lwjgl.system.MemoryManage$DebugAllocator$Allocation.size, org.lwjgl.system.MemoryManage$DebugAllocator$Allocation.threadId
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private java.lang.StackTraceElement[] getElements() {
        // Байткод инструкций: 12
        // Вызовы методов: org.lwjgl.system.StackWalkUtil.stackWalkArray
        // Доступ к полям: org.lwjgl.system.MemoryManage$DebugAllocator$Allocation.elements, org.lwjgl.system.MemoryManage$DebugAllocator$Allocation.stackTrace
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean equals(java.lang.Object arg0) {
        // Байткод инструкций: 26
        // Вызовы методов: java.lang.Object.getClass, org.lwjgl.system.MemoryManage$DebugAllocator$Allocation.getElements, java.util.Arrays.equals
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public int hashCode() {
        // Байткод инструкций: 4
        // Вызовы методов: org.lwjgl.system.MemoryManage$DebugAllocator$Allocation.getElements, java.util.Arrays.hashCode
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    static java.lang.StackTraceElement[] access$100(org.lwjgl.system.MemoryManage$DebugAllocator$Allocation arg0) {
        // Байткод инструкций: 3
        // Вызовы методов: org.lwjgl.system.MemoryManage$DebugAllocator$Allocation.getElements
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static java.lang.Object[] access$200(org.lwjgl.system.MemoryManage$DebugAllocator$Allocation arg0) {
        // Байткод инструкций: 3
        // Доступ к полям: org.lwjgl.system.MemoryManage$DebugAllocator$Allocation.stackTrace
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
