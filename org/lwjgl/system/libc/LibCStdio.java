package org.lwjgl.system.libc;

// Декомпилировано с демаппингом из: org/lwjgl/system/libc/LibCStdio.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public class LibCStdio {

    // ========== ПОЛЯ ==========
    public static final long sscanf;
    public static final long sprintf;
    public static final long snprintf;

    // ========== МЕТОДЫ ==========

    protected LibCStdio() {
        // Байткод инструкций: 6
        // Вызовы методов: java.lang.Object.<init>, java.lang.UnsupportedOperationException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static native long sscanf();

    public static native int nvsscanf(long arg0, long arg1, long arg2);

    public static int vsscanf(java.nio.ByteBuffer arg0, java.nio.ByteBuffer arg1, long arg2) {
        // Байткод инструкций: 17
        // Вызовы методов: org.lwjgl.system.Checks.checkNT1, org.lwjgl.system.Checks.check, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.system.libc.LibCStdio.nvsscanf
        // Доступ к полям: org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static int vsscanf(java.lang.CharSequence arg0, java.lang.CharSequence arg1, long arg2) {
        // Байткод инструкций: 47
        // Вызовы методов: org.lwjgl.system.Checks.check, org.lwjgl.system.MemoryStack.stackGet, org.lwjgl.system.MemoryStack.getPointer, org.lwjgl.system.MemoryStack.nASCII, org.lwjgl.system.MemoryStack.getPointerAddress
        // Доступ к полям: org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private static native long sprintf();

    private static native long snprintf();

    public static native int nvsnprintf(long arg0, long arg1, long arg2, long arg3);

    public static int vsnprintf(java.nio.ByteBuffer arg0, java.nio.ByteBuffer arg1, long arg2) {
        // Байткод инструкций: 18
        // Вызовы методов: org.lwjgl.system.Checks.checkNT1, org.lwjgl.system.Checks.check, org.lwjgl.system.MemoryUtil.memAddressSafe, org.lwjgl.system.Checks.remainingSafe, org.lwjgl.system.MemoryUtil.memAddress
        // Доступ к полям: org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static int vsnprintf(java.nio.ByteBuffer arg0, java.lang.CharSequence arg1, long arg2) {
        // Байткод инструкций: 43
        // Вызовы методов: org.lwjgl.system.Checks.check, org.lwjgl.system.MemoryStack.stackGet, org.lwjgl.system.MemoryStack.getPointer, org.lwjgl.system.MemoryStack.nASCII, org.lwjgl.system.MemoryStack.getPointerAddress
        // Доступ к полям: org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

}
