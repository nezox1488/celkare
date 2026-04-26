package org.lwjgl.opengl;

// Декомпилировано с демаппингом из: org/lwjgl/opengl/NVBindlessMultiDrawIndirectCount.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public class NVBindlessMultiDrawIndirectCount {

    // ========== МЕТОДЫ ==========

    protected NVBindlessMultiDrawIndirectCount() {
        // Байткод инструкций: 6
        // Вызовы методов: java.lang.Object.<init>, java.lang.UnsupportedOperationException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static boolean isAvailable(org.lwjgl.opengl.GLCapabilities arg0) {
        // Байткод инструкций: 14
        // Вызовы методов: org.lwjgl.system.Checks.checkFunctions
        // Доступ к полям: org.lwjgl.opengl.GLCapabilities.glMultiDrawArraysIndirectBindlessCountNV, org.lwjgl.opengl.GLCapabilities.glMultiDrawElementsIndirectBindlessCountNV
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static native void nglMultiDrawArraysIndirectBindlessCountNV(int arg0, long arg1, long arg2, int arg3, int arg4, int arg5);

    public static void glMultiDrawArraysIndirectBindlessCountNV(int arg0, java.nio.ByteBuffer arg1, long arg2, int arg3, int arg4, int arg5) {
        // Байткод инструкций: 27
        // Вызовы методов: org.lwjgl.system.Checks.check, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.opengl.NVBindlessMultiDrawIndirectCount.nglMultiDrawArraysIndirectBindlessCountNV
        // Доступ к полям: org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glMultiDrawArraysIndirectBindlessCountNV(int arg0, long arg1, long arg2, int arg3, int arg4, int arg5) {
        // Байткод инструкций: 8
        // Вызовы методов: org.lwjgl.opengl.NVBindlessMultiDrawIndirectCount.nglMultiDrawArraysIndirectBindlessCountNV
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static native void nglMultiDrawElementsIndirectBindlessCountNV(int arg0, int arg1, long arg2, long arg3, int arg4, int arg5, int arg6);

    public static void glMultiDrawElementsIndirectBindlessCountNV(int arg0, int arg1, java.nio.ByteBuffer arg2, long arg3, int arg4, int arg5, int arg6) {
        // Байткод инструкций: 28
        // Вызовы методов: org.lwjgl.system.Checks.check, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.opengl.NVBindlessMultiDrawIndirectCount.nglMultiDrawElementsIndirectBindlessCountNV
        // Доступ к полям: org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glMultiDrawElementsIndirectBindlessCountNV(int arg0, int arg1, long arg2, long arg3, int arg4, int arg5, int arg6) {
        // Байткод инструкций: 9
        // Вызовы методов: org.lwjgl.opengl.NVBindlessMultiDrawIndirectCount.nglMultiDrawElementsIndirectBindlessCountNV
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
