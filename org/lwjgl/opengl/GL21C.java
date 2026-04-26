package org.lwjgl.opengl;

// Декомпилировано с демаппингом из: org/lwjgl/opengl/GL21C.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public class GL21C extends org.lwjgl.opengl.GL20C {

    // ========== ПОЛЯ ==========
    public static final int GL_FLOAT_MAT2x3 = 35685;
    public static final int GL_FLOAT_MAT2x4 = 35686;
    public static final int GL_FLOAT_MAT3x2 = 35687;
    public static final int GL_FLOAT_MAT3x4 = 35688;
    public static final int GL_FLOAT_MAT4x2 = 35689;
    public static final int GL_FLOAT_MAT4x3 = 35690;
    public static final int GL_PIXEL_PACK_BUFFER = 35051;
    public static final int GL_PIXEL_UNPACK_BUFFER = 35052;
    public static final int GL_PIXEL_PACK_BUFFER_BINDING = 35053;
    public static final int GL_PIXEL_UNPACK_BUFFER_BINDING = 35055;
    public static final int GL_SRGB = 35904;
    public static final int GL_SRGB8 = 35905;
    public static final int GL_SRGB_ALPHA = 35906;
    public static final int GL_SRGB8_ALPHA8 = 35907;
    public static final int GL_COMPRESSED_SRGB = 35912;
    public static final int GL_COMPRESSED_SRGB_ALPHA = 35913;

    // ========== МЕТОДЫ ==========

    protected GL21C() {
        // Байткод инструкций: 6
        // Вызовы методов: org.lwjgl.opengl.GL20C.<init>, java.lang.UnsupportedOperationException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static native void nglUniformMatrix2x3fv(int arg0, int arg1, boolean arg2, long arg3);

    public static void glUniformMatrix2x3fv(int arg0, boolean arg1, java.nio.FloatBuffer arg2) {
        // Байткод инструкций: 10
        // Вызовы методов: java.nio.FloatBuffer.remaining, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.opengl.GL21C.nglUniformMatrix2x3fv
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static native void nglUniformMatrix3x2fv(int arg0, int arg1, boolean arg2, long arg3);

    public static void glUniformMatrix3x2fv(int arg0, boolean arg1, java.nio.FloatBuffer arg2) {
        // Байткод инструкций: 10
        // Вызовы методов: java.nio.FloatBuffer.remaining, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.opengl.GL21C.nglUniformMatrix3x2fv
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static native void nglUniformMatrix2x4fv(int arg0, int arg1, boolean arg2, long arg3);

    public static void glUniformMatrix2x4fv(int arg0, boolean arg1, java.nio.FloatBuffer arg2) {
        // Байткод инструкций: 10
        // Вызовы методов: java.nio.FloatBuffer.remaining, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.opengl.GL21C.nglUniformMatrix2x4fv
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static native void nglUniformMatrix4x2fv(int arg0, int arg1, boolean arg2, long arg3);

    public static void glUniformMatrix4x2fv(int arg0, boolean arg1, java.nio.FloatBuffer arg2) {
        // Байткод инструкций: 10
        // Вызовы методов: java.nio.FloatBuffer.remaining, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.opengl.GL21C.nglUniformMatrix4x2fv
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static native void nglUniformMatrix3x4fv(int arg0, int arg1, boolean arg2, long arg3);

    public static void glUniformMatrix3x4fv(int arg0, boolean arg1, java.nio.FloatBuffer arg2) {
        // Байткод инструкций: 10
        // Вызовы методов: java.nio.FloatBuffer.remaining, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.opengl.GL21C.nglUniformMatrix3x4fv
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static native void nglUniformMatrix4x3fv(int arg0, int arg1, boolean arg2, long arg3);

    public static void glUniformMatrix4x3fv(int arg0, boolean arg1, java.nio.FloatBuffer arg2) {
        // Байткод инструкций: 10
        // Вызовы методов: java.nio.FloatBuffer.remaining, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.opengl.GL21C.nglUniformMatrix4x3fv
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glUniformMatrix2x3fv(int arg0, boolean arg1, float[] arg2) {
        // Байткод инструкций: 19
        // Вызовы методов: org.lwjgl.opengl.GL.getICD, org.lwjgl.system.Checks.check, org.lwjgl.system.JNI.callPV
        // Доступ к полям: org.lwjgl.opengl.GLCapabilities.glUniformMatrix2x3fv, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glUniformMatrix3x2fv(int arg0, boolean arg1, float[] arg2) {
        // Байткод инструкций: 19
        // Вызовы методов: org.lwjgl.opengl.GL.getICD, org.lwjgl.system.Checks.check, org.lwjgl.system.JNI.callPV
        // Доступ к полям: org.lwjgl.opengl.GLCapabilities.glUniformMatrix3x2fv, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glUniformMatrix2x4fv(int arg0, boolean arg1, float[] arg2) {
        // Байткод инструкций: 19
        // Вызовы методов: org.lwjgl.opengl.GL.getICD, org.lwjgl.system.Checks.check, org.lwjgl.system.JNI.callPV
        // Доступ к полям: org.lwjgl.opengl.GLCapabilities.glUniformMatrix2x4fv, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glUniformMatrix4x2fv(int arg0, boolean arg1, float[] arg2) {
        // Байткод инструкций: 19
        // Вызовы методов: org.lwjgl.opengl.GL.getICD, org.lwjgl.system.Checks.check, org.lwjgl.system.JNI.callPV
        // Доступ к полям: org.lwjgl.opengl.GLCapabilities.glUniformMatrix4x2fv, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glUniformMatrix3x4fv(int arg0, boolean arg1, float[] arg2) {
        // Байткод инструкций: 19
        // Вызовы методов: org.lwjgl.opengl.GL.getICD, org.lwjgl.system.Checks.check, org.lwjgl.system.JNI.callPV
        // Доступ к полям: org.lwjgl.opengl.GLCapabilities.glUniformMatrix3x4fv, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glUniformMatrix4x3fv(int arg0, boolean arg1, float[] arg2) {
        // Байткод инструкций: 19
        // Вызовы методов: org.lwjgl.opengl.GL.getICD, org.lwjgl.system.Checks.check, org.lwjgl.system.JNI.callPV
        // Доступ к полям: org.lwjgl.opengl.GLCapabilities.glUniformMatrix4x3fv, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
