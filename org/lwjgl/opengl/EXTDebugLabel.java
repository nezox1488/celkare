package org.lwjgl.opengl;

// Декомпилировано с демаппингом из: org/lwjgl/opengl/EXTDebugLabel.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public class EXTDebugLabel {

    // ========== ПОЛЯ ==========
    public static final int GL_BUFFER_OBJECT_EXT = 37201;
    public static final int GL_SHADER_OBJECT_EXT = 35656;
    public static final int GL_PROGRAM_OBJECT_EXT = 35648;
    public static final int GL_VERTEX_ARRAY_OBJECT_EXT = 37204;
    public static final int GL_QUERY_OBJECT_EXT = 37203;
    public static final int GL_PROGRAM_PIPELINE_OBJECT_EXT = 35407;

    // ========== МЕТОДЫ ==========

    protected EXTDebugLabel() {
        // Байткод инструкций: 6
        // Вызовы методов: java.lang.Object.<init>, java.lang.UnsupportedOperationException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static boolean isAvailable(org.lwjgl.opengl.GLCapabilities arg0) {
        // Байткод инструкций: 14
        // Вызовы методов: org.lwjgl.system.Checks.checkFunctions
        // Доступ к полям: org.lwjgl.opengl.GLCapabilities.glLabelObjectEXT, org.lwjgl.opengl.GLCapabilities.glGetObjectLabelEXT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static native void nglLabelObjectEXT(int arg0, int arg1, int arg2, long arg3);

    public static void glLabelObjectEXT(int arg0, int arg1, java.nio.ByteBuffer arg2) {
        // Байткод инструкций: 8
        // Вызовы методов: java.nio.ByteBuffer.remaining, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.opengl.EXTDebugLabel.nglLabelObjectEXT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glLabelObjectEXT(int arg0, int arg1, java.lang.CharSequence arg2) {
        // Байткод инструкций: 34
        // Вызовы методов: org.lwjgl.system.MemoryStack.stackGet, org.lwjgl.system.MemoryStack.getPointer, org.lwjgl.system.MemoryStack.nUTF8, org.lwjgl.system.MemoryStack.getPointerAddress, org.lwjgl.opengl.EXTDebugLabel.nglLabelObjectEXT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static native void nglGetObjectLabelEXT(int arg0, int arg1, int arg2, long arg3, long arg4);

    public static void glGetObjectLabelEXT(int arg0, int arg1, java.nio.IntBuffer arg2, java.nio.ByteBuffer arg3) {
        // Байткод инструкций: 16
        // Вызовы методов: org.lwjgl.system.Checks.check, java.nio.ByteBuffer.remaining, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.opengl.EXTDebugLabel.nglGetObjectLabelEXT
        // Доступ к полям: org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static java.lang.String glGetObjectLabelEXT(int arg0, int arg1, int arg2) {
        // Байткод инструкций: 42
        // Вызовы методов: org.lwjgl.system.MemoryStack.stackGet, org.lwjgl.system.MemoryStack.getPointer, org.lwjgl.system.MemoryStack.ints, org.lwjgl.system.MemoryStack.malloc, org.lwjgl.system.MemoryUtil.memAddress
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static void glGetObjectLabelEXT(int arg0, int arg1, int[] arg2, java.nio.ByteBuffer arg3) {
        // Байткод инструкций: 22
        // Вызовы методов: org.lwjgl.opengl.GL.getICD, org.lwjgl.system.Checks.check, java.nio.ByteBuffer.remaining, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.system.JNI.callPPV
        // Доступ к полям: org.lwjgl.opengl.GLCapabilities.glGetObjectLabelEXT, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
