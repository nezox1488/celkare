package org.lwjgl.opengl;

// Декомпилировано с демаппингом из: org/lwjgl/opengl/ARBIndirectParameters.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public class ARBIndirectParameters {

    // ========== ПОЛЯ ==========
    public static final int GL_PARAMETER_BUFFER_ARB = 33006;
    public static final int GL_PARAMETER_BUFFER_BINDING_ARB = 33007;

    // ========== МЕТОДЫ ==========

    protected ARBIndirectParameters() {
        // Байткод инструкций: 6
        // Вызовы методов: java.lang.Object.<init>, java.lang.UnsupportedOperationException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static boolean isAvailable(org.lwjgl.opengl.GLCapabilities arg0) {
        // Байткод инструкций: 14
        // Вызовы методов: org.lwjgl.system.Checks.checkFunctions
        // Доступ к полям: org.lwjgl.opengl.GLCapabilities.glMultiDrawArraysIndirectCountARB, org.lwjgl.opengl.GLCapabilities.glMultiDrawElementsIndirectCountARB
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static native void nglMultiDrawArraysIndirectCountARB(int arg0, long arg1, long arg2, int arg3, int arg4);

    public static void glMultiDrawArraysIndirectCountARB(int arg0, java.nio.ByteBuffer arg1, long arg2, int arg3, int arg4) {
        // Байткод инструкций: 22
        // Вызовы методов: org.lwjgl.system.Checks.check, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.opengl.ARBIndirectParameters.nglMultiDrawArraysIndirectCountARB
        // Доступ к полям: org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glMultiDrawArraysIndirectCountARB(int arg0, long arg1, long arg2, int arg3, int arg4) {
        // Байткод инструкций: 7
        // Вызовы методов: org.lwjgl.opengl.ARBIndirectParameters.nglMultiDrawArraysIndirectCountARB
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glMultiDrawArraysIndirectCountARB(int arg0, java.nio.IntBuffer arg1, long arg2, int arg3, int arg4) {
        // Байткод инструкций: 24
        // Вызовы методов: org.lwjgl.system.Checks.check, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.opengl.ARBIndirectParameters.nglMultiDrawArraysIndirectCountARB
        // Доступ к полям: org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static native void nglMultiDrawElementsIndirectCountARB(int arg0, int arg1, long arg2, long arg3, int arg4, int arg5);

    public static void glMultiDrawElementsIndirectCountARB(int arg0, int arg1, java.nio.ByteBuffer arg2, long arg3, int arg4, int arg5) {
        // Байткод инструкций: 23
        // Вызовы методов: org.lwjgl.system.Checks.check, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.opengl.ARBIndirectParameters.nglMultiDrawElementsIndirectCountARB
        // Доступ к полям: org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glMultiDrawElementsIndirectCountARB(int arg0, int arg1, long arg2, long arg3, int arg4, int arg5) {
        // Байткод инструкций: 8
        // Вызовы методов: org.lwjgl.opengl.ARBIndirectParameters.nglMultiDrawElementsIndirectCountARB
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glMultiDrawElementsIndirectCountARB(int arg0, int arg1, java.nio.IntBuffer arg2, long arg3, int arg4, int arg5) {
        // Байткод инструкций: 25
        // Вызовы методов: org.lwjgl.system.Checks.check, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.opengl.ARBIndirectParameters.nglMultiDrawElementsIndirectCountARB
        // Доступ к полям: org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glMultiDrawArraysIndirectCountARB(int arg0, int[] arg1, long arg2, int arg3, int arg4) {
        // Байткод инструкций: 30
        // Вызовы методов: org.lwjgl.opengl.GL.getICD, org.lwjgl.system.Checks.check, org.lwjgl.system.JNI.callPPV
        // Доступ к полям: org.lwjgl.opengl.GLCapabilities.glMultiDrawArraysIndirectCountARB, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glMultiDrawElementsIndirectCountARB(int arg0, int arg1, int[] arg2, long arg3, int arg4, int arg5) {
        // Байткод инструкций: 31
        // Вызовы методов: org.lwjgl.opengl.GL.getICD, org.lwjgl.system.Checks.check, org.lwjgl.system.JNI.callPPV
        // Доступ к полям: org.lwjgl.opengl.GLCapabilities.glMultiDrawElementsIndirectCountARB, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
