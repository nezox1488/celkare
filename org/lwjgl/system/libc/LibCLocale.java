package org.lwjgl.system.libc;

// Декомпилировано с демаппингом из: org/lwjgl/system/libc/LibCLocale.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public class LibCLocale {

    // ========== ПОЛЯ ==========
    public static final int LC_ALL;
    public static final int LC_COLLATE;
    public static final int LC_CTYPE;
    public static final int LC_MONETARY;
    public static final int LC_NUMERIC;
    public static final int LC_TIME;

    // ========== МЕТОДЫ ==========

    protected LibCLocale() {
        // Байткод инструкций: 6
        // Вызовы методов: java.lang.Object.<init>, java.lang.UnsupportedOperationException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static native int LC_ALL();

    private static native int LC_COLLATE();

    private static native int LC_CTYPE();

    private static native int LC_MONETARY();

    private static native int LC_NUMERIC();

    private static native int LC_TIME();

    public static native long nsetlocale(int arg0, long arg1);

    public static java.lang.String setlocale(int arg0, java.nio.ByteBuffer arg1) {
        // Байткод инструкций: 13
        // Вызовы методов: org.lwjgl.system.Checks.checkNT1, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.system.libc.LibCLocale.nsetlocale, org.lwjgl.system.MemoryUtil.memASCIISafe
        // Доступ к полям: org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.lang.String setlocale(int arg0, java.lang.CharSequence arg1) {
        // Байткод инструкций: 35
        // Вызовы методов: org.lwjgl.system.MemoryStack.stackGet, org.lwjgl.system.MemoryStack.getPointer, org.lwjgl.system.MemoryStack.nASCII, org.lwjgl.system.MemoryStack.getPointerAddress, org.lwjgl.system.libc.LibCLocale.nsetlocale
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
