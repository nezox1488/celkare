package org.lwjgl.opengl;

// Декомпилировано с демаппингом из: org/lwjgl/opengl/NVBindlessMultiDrawIndirect.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public class NVBindlessMultiDrawIndirect {

    // ========== МЕТОДЫ ==========

    protected NVBindlessMultiDrawIndirect() {
        // Байткод инструкций: 6
        // Вызовы методов: java.lang.Object.<init>, java.lang.UnsupportedOperationException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static boolean isAvailable(org.lwjgl.opengl.GLCapabilities arg0) {
        // Байткод инструкций: 14
        // Вызовы методов: org.lwjgl.system.Checks.checkFunctions
        // Доступ к полям: org.lwjgl.opengl.GLCapabilities.glMultiDrawArraysIndirectBindlessNV, org.lwjgl.opengl.GLCapabilities.glMultiDrawElementsIndirectBindlessNV
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static native void nglMultiDrawArraysIndirectBindlessNV(int arg0, long arg1, int arg2, int arg3, int arg4);

    public static void glMultiDrawArraysIndirectBindlessNV(int arg0, java.nio.ByteBuffer arg1, int arg2, int arg3, int arg4) {
        // Байткод инструкций: 26
        // Вызовы методов: org.lwjgl.system.Checks.check, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.opengl.NVBindlessMultiDrawIndirect.nglMultiDrawArraysIndirectBindlessNV
        // Доступ к полям: org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glMultiDrawArraysIndirectBindlessNV(int arg0, long arg1, int arg2, int arg3, int arg4) {
        // Байткод инструкций: 7
        // Вызовы методов: org.lwjgl.opengl.NVBindlessMultiDrawIndirect.nglMultiDrawArraysIndirectBindlessNV
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static native void nglMultiDrawElementsIndirectBindlessNV(int arg0, int arg1, long arg2, int arg3, int arg4, int arg5);

    public static void glMultiDrawElementsIndirectBindlessNV(int arg0, int arg1, java.nio.ByteBuffer arg2, int arg3, int arg4, int arg5) {
        // Байткод инструкций: 27
        // Вызовы методов: org.lwjgl.system.Checks.check, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.opengl.NVBindlessMultiDrawIndirect.nglMultiDrawElementsIndirectBindlessNV
        // Доступ к полям: org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glMultiDrawElementsIndirectBindlessNV(int arg0, int arg1, long arg2, int arg3, int arg4, int arg5) {
        // Байткод инструкций: 8
        // Вызовы методов: org.lwjgl.opengl.NVBindlessMultiDrawIndirect.nglMultiDrawElementsIndirectBindlessNV
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
