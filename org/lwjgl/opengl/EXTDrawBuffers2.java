package org.lwjgl.opengl;

// Декомпилировано с демаппингом из: org/lwjgl/opengl/EXTDrawBuffers2.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public class EXTDrawBuffers2 {

    // ========== МЕТОДЫ ==========

    protected EXTDrawBuffers2() {
        // Байткод инструкций: 6
        // Вызовы методов: java.lang.Object.<init>, java.lang.UnsupportedOperationException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static boolean isAvailable(org.lwjgl.opengl.GLCapabilities arg0) {
        // Байткод инструкций: 34
        // Вызовы методов: org.lwjgl.system.Checks.checkFunctions
        // Доступ к полям: org.lwjgl.opengl.GLCapabilities.glColorMaskIndexedEXT, org.lwjgl.opengl.GLCapabilities.glGetBooleanIndexedvEXT, org.lwjgl.opengl.GLCapabilities.glGetIntegerIndexedvEXT, org.lwjgl.opengl.GLCapabilities.glEnableIndexedEXT, org.lwjgl.opengl.GLCapabilities.glDisableIndexedEXT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static native void glColorMaskIndexedEXT(int arg0, boolean arg1, boolean arg2, boolean arg3, boolean arg4);

    public static native void nglGetBooleanIndexedvEXT(int arg0, int arg1, long arg2);

    public static void glGetBooleanIndexedvEXT(int arg0, int arg1, java.nio.ByteBuffer arg2) {
        // Байткод инструкций: 12
        // Вызовы методов: org.lwjgl.system.Checks.check, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.opengl.EXTDrawBuffers2.nglGetBooleanIndexedvEXT
        // Доступ к полям: org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static boolean glGetBooleanIndexedEXT(int arg0, int arg1) {
        // Байткод инструкций: 39
        // Вызовы методов: org.lwjgl.system.MemoryStack.stackGet, org.lwjgl.system.MemoryStack.getPointer, org.lwjgl.system.MemoryStack.calloc, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.opengl.EXTDrawBuffers2.nglGetBooleanIndexedvEXT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static native void nglGetIntegerIndexedvEXT(int arg0, int arg1, long arg2);

    public static void glGetIntegerIndexedvEXT(int arg0, int arg1, java.nio.IntBuffer arg2) {
        // Байткод инструкций: 12
        // Вызовы методов: org.lwjgl.system.Checks.check, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.opengl.EXTDrawBuffers2.nglGetIntegerIndexedvEXT
        // Доступ к полям: org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static int glGetIntegerIndexedEXT(int arg0, int arg1) {
        // Байткод инструкций: 33
        // Вызовы методов: org.lwjgl.system.MemoryStack.stackGet, org.lwjgl.system.MemoryStack.getPointer, org.lwjgl.system.MemoryStack.callocInt, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.opengl.EXTDrawBuffers2.nglGetIntegerIndexedvEXT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static native void glEnableIndexedEXT(int arg0, int arg1);

    public static native void glDisableIndexedEXT(int arg0, int arg1);

    public static native boolean glIsEnabledIndexedEXT(int arg0, int arg1);

    public static void glGetIntegerIndexedvEXT(int arg0, int arg1, int[] arg2) {
        // Байткод инструкций: 18
        // Вызовы методов: org.lwjgl.opengl.GL.getICD, org.lwjgl.system.Checks.check, org.lwjgl.system.JNI.callPV
        // Доступ к полям: org.lwjgl.opengl.GLCapabilities.glGetIntegerIndexedvEXT, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
