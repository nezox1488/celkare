package org.lwjgl.system;

// Декомпилировано с демаппингом из: org/lwjgl/system/MemoryStack$DebugMemoryStack.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

class MemoryStack$DebugMemoryStack extends org.lwjgl.system.MemoryStack {

    // ========== ПОЛЯ ==========
    private java.lang.Object[] debugFrames;

    // ========== МЕТОДЫ ==========

    MemoryStack$DebugMemoryStack(java.nio.ByteBuffer arg0, long arg1, int arg2) {
        // Байткод инструкций: 10
        // Вызовы методов: org.lwjgl.system.MemoryStack.<init>
        // Доступ к полям: org.lwjgl.system.MemoryStack$DebugMemoryStack.debugFrames
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public org.lwjgl.system.MemoryStack push() {
        // Байткод инструкций: 19
        // Вызовы методов: org.lwjgl.system.MemoryStack$DebugMemoryStack.frameOverflow, org.lwjgl.system.StackWalkUtil.stackWalkGetMethod, org.lwjgl.system.MemoryStack.push
        // Доступ к полям: org.lwjgl.system.MemoryStack$DebugMemoryStack.frameIndex, org.lwjgl.system.MemoryStack$DebugMemoryStack.debugFrames
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void frameOverflow() {
        // Байткод инструкций: 13
        // Вызовы методов: java.util.Arrays.copyOf
        // Доступ к полям: org.lwjgl.system.MemoryStack$DebugMemoryStack.debugFrames
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public org.lwjgl.system.MemoryStack pop() {
        // Байткод инструкций: 29
        // Вызовы методов: org.lwjgl.system.StackWalkUtil.stackWalkCheckPop, org.lwjgl.system.MemoryStack$DebugMemoryStack.reportAsymmetricPop, org.lwjgl.system.MemoryStack.pop
        // Доступ к полям: org.lwjgl.system.MemoryStack$DebugMemoryStack.debugFrames, org.lwjgl.system.MemoryStack$DebugMemoryStack.frameIndex
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static void reportAsymmetricPop(java.lang.Object arg0, java.lang.Object arg1) {
        // Байткод инструкций: 21
        // Строковые константы: "[LWJGL] Asymmetric pop detecte..."
        // Вызовы методов: java.lang.Object.toString, java.lang.Thread.currentThread, java.io.PrintStream.format
        // Доступ к полям: org.lwjgl.system.APIUtil.DEBUG_STREAM
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
