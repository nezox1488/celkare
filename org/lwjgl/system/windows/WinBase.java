package org.lwjgl.system.windows;

// Декомпилировано с демаппингом из: org/lwjgl/system/windows/WinBase.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public class WinBase {

    // ========== ПОЛЯ ==========
    public static final int FALSE = 0;
    public static final int TRUE = 1;

    // ========== МЕТОДЫ ==========

    protected WinBase() {
        // Байткод инструкций: 6
        // Вызовы методов: java.lang.Object.<init>, java.lang.UnsupportedOperationException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static native int GetLastError();

    public static native int getLastError();

    public static native long nGetModuleHandle(long arg0);

    public static long GetModuleHandle(java.nio.ByteBuffer arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: org.lwjgl.system.Checks.checkNT2Safe, org.lwjgl.system.MemoryUtil.memAddressSafe, org.lwjgl.system.windows.WinBase.nGetModuleHandle
        // Доступ к полям: org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public static long GetModuleHandle(java.lang.CharSequence arg0) {
        // Байткод инструкций: 37
        // Вызовы методов: org.lwjgl.system.MemoryStack.stackGet, org.lwjgl.system.MemoryStack.getPointer, org.lwjgl.system.MemoryStack.nUTF16Safe, org.lwjgl.system.MemoryStack.getPointerAddress, org.lwjgl.system.windows.WinBase.nGetModuleHandle
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public static native long nLoadLibrary(long arg0);

    public static long LoadLibrary(java.nio.ByteBuffer arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: org.lwjgl.system.Checks.checkNT2, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.system.windows.WinBase.nLoadLibrary
        // Доступ к полям: org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public static long LoadLibrary(java.lang.CharSequence arg0) {
        // Байткод инструкций: 31
        // Вызовы методов: org.lwjgl.system.MemoryStack.stackGet, org.lwjgl.system.MemoryStack.getPointer, org.lwjgl.system.MemoryStack.nUTF16, org.lwjgl.system.MemoryStack.getPointerAddress, org.lwjgl.system.windows.WinBase.nLoadLibrary
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public static native long nGetProcAddress(long arg0, long arg1);

    public static long GetProcAddress(long arg0, java.nio.ByteBuffer arg1) {
        // Байткод инструкций: 13
        // Вызовы методов: org.lwjgl.system.Checks.check, org.lwjgl.system.Checks.checkNT1, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.system.windows.WinBase.nGetProcAddress
        // Доступ к полям: org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public static long GetProcAddress(long arg0, java.lang.CharSequence arg1) {
        // Байткод инструкций: 38
        // Вызовы методов: org.lwjgl.system.Checks.check, org.lwjgl.system.MemoryStack.stackGet, org.lwjgl.system.MemoryStack.getPointer, org.lwjgl.system.MemoryStack.nASCII, org.lwjgl.system.MemoryStack.getPointerAddress
        // Доступ к полям: org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public static native int nFreeLibrary(long arg0);

    public static boolean FreeLibrary(long arg0) {
        // Байткод инструкций: 15
        // Вызовы методов: org.lwjgl.system.Checks.check, org.lwjgl.system.windows.WinBase.nFreeLibrary
        // Доступ к полям: org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

}
