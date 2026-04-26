package org.lwjgl.opengl;

// Декомпилировано с демаппингом из: org/lwjgl/opengl/EXTDirectStateAccess.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public class EXTDirectStateAccess {

    // ========== ПОЛЯ ==========
    public static final int GL_PROGRAM_MATRIX_EXT = 36397;
    public static final int GL_TRANSPOSE_PROGRAM_MATRIX_EXT = 36398;
    public static final int GL_PROGRAM_MATRIX_STACK_DEPTH_EXT = 36399;

    // ========== МЕТОДЫ ==========

    protected EXTDirectStateAccess() {
        // Байткод инструкций: 6
        // Вызовы методов: java.lang.Object.<init>, java.lang.UnsupportedOperationException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static boolean isAvailable(org.lwjgl.opengl.GLCapabilities arg0, java.util.Set arg1) {
        // Байткод инструкций: 2503
        // Строковые константы: "OpenGL12", "OpenGL12", "OpenGL12" и еще 178
        // Числовые константы: -1, -1, -1, -1, -1 и еще 173
        // Вызовы методов: java.util.Set.contains, org.lwjgl.system.Checks.checkFunctions и другие...
        // Доступ к полям: org.lwjgl.opengl.GLCapabilities.glClientAttribDefaultEXT, org.lwjgl.opengl.GLCapabilities.glPushClientAttribDefaultEXT, org.lwjgl.opengl.GLCapabilities.glMatrixLoadfEXT, org.lwjgl.opengl.GLCapabilities.glMatrixLoaddEXT, org.lwjgl.opengl.GLCapabilities.glMatrixMultfEXT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static native void glClientAttribDefaultEXT(int arg0);

    public static native void glPushClientAttribDefaultEXT(int arg0);

    public static native void nglMatrixLoadfEXT(int arg0, long arg1);

    public static void glMatrixLoadfEXT(int arg0, java.nio.FloatBuffer arg1) {
        // Байткод инструкций: 11
        // Вызовы методов: org.lwjgl.system.Checks.check, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.opengl.EXTDirectStateAccess.nglMatrixLoadfEXT
        // Доступ к полям: org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static native void nglMatrixLoaddEXT(int arg0, long arg1);

    public static void glMatrixLoaddEXT(int arg0, java.nio.DoubleBuffer arg1) {
        // Байткод инструкций: 11
        // Вызовы методов: org.lwjgl.system.Checks.check, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.opengl.EXTDirectStateAccess.nglMatrixLoaddEXT
        // Доступ к полям: org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static native void nglMatrixMultfEXT(int arg0, long arg1);

    public static void glMatrixMultfEXT(int arg0, java.nio.FloatBuffer arg1) {
        // Байткод инструкций: 11
        // Вызовы методов: org.lwjgl.system.Checks.check, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.opengl.EXTDirectStateAccess.nglMatrixMultfEXT
        // Доступ к полям: org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static native void nglMatrixMultdEXT(int arg0, long arg1);

    public static void glMatrixMultdEXT(int arg0, java.nio.DoubleBuffer arg1) {
        // Байткод инструкций: 11
        // Вызовы методов: org.lwjgl.system.Checks.check, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.opengl.EXTDirectStateAccess.nglMatrixMultdEXT
        // Доступ к полям: org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static native void glMatrixLoadIdentityEXT(int arg0);

    public static native void glMatrixRotatefEXT(int arg0, float arg1, float arg2, float arg3, float arg4);

    public static native void glMatrixRotatedEXT(int arg0, double arg1, double arg2, double arg3, double arg4);

    public static native void glMatrixScalefEXT(int arg0, float arg1, float arg2, float arg3);

    public static native void glMatrixScaledEXT(int arg0, double arg1, double arg2, double arg3);

    public static native void glMatrixTranslatefEXT(int arg0, float arg1, float arg2, float arg3);

    public static native void glMatrixTranslatedEXT(int arg0, double arg1, double arg2, double arg3);

    public static native void glMatrixOrthoEXT(int arg0, double arg1, double arg2, double arg3, double arg4, double arg5, double arg6);

    public static native void glMatrixFrustumEXT(int arg0, double arg1, double arg2, double arg3, double arg4, double arg5, double arg6);

    public static native void glMatrixPushEXT(int arg0);

    public static native void glMatrixPopEXT(int arg0);

    public static native void glTextureParameteriEXT(int arg0, int arg1, int arg2, int arg3);

    public static native void nglTextureParameterivEXT(int arg0, int arg1, int arg2, long arg3);

    public static void glTextureParameterivEXT(int arg0, int arg1, int arg2, java.nio.IntBuffer arg3) {
        // Байткод инструкций: 13
        // Вызовы методов: org.lwjgl.system.Checks.check, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.opengl.EXTDirectStateAccess.nglTextureParameterivEXT
        // Доступ к полям: org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static native void glTextureParameterfEXT(int arg0, int arg1, int arg2, float arg3);

    public static native void nglTextureParameterfvEXT(int arg0, int arg1, int arg2, long arg3);

    public static void glTextureParameterfvEXT(int arg0, int arg1, int arg2, java.nio.FloatBuffer arg3) {
        // Байткод инструкций: 13
        // Вызовы методов: org.lwjgl.system.Checks.check, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.opengl.EXTDirectStateAccess.nglTextureParameterfvEXT
        // Доступ к полям: org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static native void nglTextureImage1DEXT(int arg0, int arg1, int arg2, int arg3, int arg4, int arg5, int arg6, int arg7, long arg8);

    public static void glTextureImage1DEXT(int arg0, int arg1, int arg2, int arg3, int arg4, int arg5, int arg6, int arg7, java.nio.ByteBuffer arg8) {
        // Байткод инструкций: 12
        // Вызовы методов: org.lwjgl.system.MemoryUtil.memAddressSafe, org.lwjgl.opengl.EXTDirectStateAccess.nglTextureImage1DEXT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glTextureImage1DEXT(int arg0, int arg1, int arg2, int arg3, int arg4, int arg5, int arg6, int arg7, long arg8) {
        // Байткод инструкций: 11
        // Вызовы методов: org.lwjgl.opengl.EXTDirectStateAccess.nglTextureImage1DEXT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glTextureImage1DEXT(int arg0, int arg1, int arg2, int arg3, int arg4, int arg5, int arg6, int arg7, java.nio.ShortBuffer arg8) {
        // Байткод инструкций: 12
        // Вызовы методов: org.lwjgl.system.MemoryUtil.memAddressSafe, org.lwjgl.opengl.EXTDirectStateAccess.nglTextureImage1DEXT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glTextureImage1DEXT(int arg0, int arg1, int arg2, int arg3, int arg4, int arg5, int arg6, int arg7, java.nio.IntBuffer arg8) {
        // Байткод инструкций: 12
        // Вызовы методов: org.lwjgl.system.MemoryUtil.memAddressSafe, org.lwjgl.opengl.EXTDirectStateAccess.nglTextureImage1DEXT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glTextureImage1DEXT(int arg0, int arg1, int arg2, int arg3, int arg4, int arg5, int arg6, int arg7, java.nio.FloatBuffer arg8) {
        // Байткод инструкций: 12
        // Вызовы методов: org.lwjgl.system.MemoryUtil.memAddressSafe, org.lwjgl.opengl.EXTDirectStateAccess.nglTextureImage1DEXT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glTextureImage1DEXT(int arg0, int arg1, int arg2, int arg3, int arg4, int arg5, int arg6, int arg7, java.nio.DoubleBuffer arg8) {
        // Байткод инструкций: 12
        // Вызовы методов: org.lwjgl.system.MemoryUtil.memAddressSafe, org.lwjgl.opengl.EXTDirectStateAccess.nglTextureImage1DEXT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static native void nglTextureImage2DEXT(int arg0, int arg1, int arg2, int arg3, int arg4, int arg5, int arg6, int arg7, int arg8, long arg9);

    public static void glTextureImage2DEXT(int arg0, int arg1, int arg2, int arg3, int arg4, int arg5, int arg6, int arg7, int arg8, java.nio.ByteBuffer arg9) {
        // Байткод инструкций: 13
        // Вызовы методов: org.lwjgl.system.MemoryUtil.memAddressSafe, org.lwjgl.opengl.EXTDirectStateAccess.nglTextureImage2DEXT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glTextureImage2DEXT(int arg0, int arg1, int arg2, int arg3, int arg4, int arg5, int arg6, int arg7, int arg8, long arg9) {
        // Байткод инструкций: 12
        // Вызовы методов: org.lwjgl.opengl.EXTDirectStateAccess.nglTextureImage2DEXT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glTextureImage2DEXT(int arg0, int arg1, int arg2, int arg3, int arg4, int arg5, int arg6, int arg7, int arg8, java.nio.ShortBuffer arg9) {
        // Байткод инструкций: 13
        // Вызовы методов: org.lwjgl.system.MemoryUtil.memAddressSafe, org.lwjgl.opengl.EXTDirectStateAccess.nglTextureImage2DEXT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glTextureImage2DEXT(int arg0, int arg1, int arg2, int arg3, int arg4, int arg5, int arg6, int arg7, int arg8, java.nio.IntBuffer arg9) {
        // Байткод инструкций: 13
        // Вызовы методов: org.lwjgl.system.MemoryUtil.memAddressSafe, org.lwjgl.opengl.EXTDirectStateAccess.nglTextureImage2DEXT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glTextureImage2DEXT(int arg0, int arg1, int arg2, int arg3, int arg4, int arg5, int arg6, int arg7, int arg8, java.nio.FloatBuffer arg9) {
        // Байткод инструкций: 13
        // Вызовы методов: org.lwjgl.system.MemoryUtil.memAddressSafe, org.lwjgl.opengl.EXTDirectStateAccess.nglTextureImage2DEXT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glTextureImage2DEXT(int arg0, int arg1, int arg2, int arg3, int arg4, int arg5, int arg6, int arg7, int arg8, java.nio.DoubleBuffer arg9) {
        // Байткод инструкций: 13
        // Вызовы методов: org.lwjgl.system.MemoryUtil.memAddressSafe, org.lwjgl.opengl.EXTDirectStateAccess.nglTextureImage2DEXT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static native void nglTextureSubImage1DEXT(int arg0, int arg1, int arg2, int arg3, int arg4, int arg5, int arg6, long arg7);

    public static void glTextureSubImage1DEXT(int arg0, int arg1, int arg2, int arg3, int arg4, int arg5, int arg6, java.nio.ByteBuffer arg7) {
        // Байткод инструкций: 11
        // Вызовы методов: org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.opengl.EXTDirectStateAccess.nglTextureSubImage1DEXT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glTextureSubImage1DEXT(int arg0, int arg1, int arg2, int arg3, int arg4, int arg5, int arg6, long arg7) {
        // Байткод инструкций: 10
        // Вызовы методов: org.lwjgl.opengl.EXTDirectStateAccess.nglTextureSubImage1DEXT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glTextureSubImage1DEXT(int arg0, int arg1, int arg2, int arg3, int arg4, int arg5, int arg6, java.nio.ShortBuffer arg7) {
        // Байткод инструкций: 11
        // Вызовы методов: org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.opengl.EXTDirectStateAccess.nglTextureSubImage1DEXT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glTextureSubImage1DEXT(int arg0, int arg1, int arg2, int arg3, int arg4, int arg5, int arg6, java.nio.IntBuffer arg7) {
        // Байткод инструкций: 11
        // Вызовы методов: org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.opengl.EXTDirectStateAccess.nglTextureSubImage1DEXT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glTextureSubImage1DEXT(int arg0, int arg1, int arg2, int arg3, int arg4, int arg5, int arg6, java.nio.FloatBuffer arg7) {
        // Байткод инструкций: 11
        // Вызовы методов: org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.opengl.EXTDirectStateAccess.nglTextureSubImage1DEXT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glTextureSubImage1DEXT(int arg0, int arg1, int arg2, int arg3, int arg4, int arg5, int arg6, java.nio.DoubleBuffer arg7) {
        // Байткод инструкций: 11
        // Вызовы методов: org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.opengl.EXTDirectStateAccess.nglTextureSubImage1DEXT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static native void nglTextureSubImage2DEXT(int arg0, int arg1, int arg2, int arg3, int arg4, int arg5, int arg6, int arg7, int arg8, long arg9);

    public static void glTextureSubImage2DEXT(int arg0, int arg1, int arg2, int arg3, int arg4, int arg5, int arg6, int arg7, int arg8, java.nio.ByteBuffer arg9) {
        // Байткод инструкций: 13
        // Вызовы методов: org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.opengl.EXTDirectStateAccess.nglTextureSubImage2DEXT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glTextureSubImage2DEXT(int arg0, int arg1, int arg2, int arg3, int arg4, int arg5, int arg6, int arg7, int arg8, long arg9) {
        // Байткод инструкций: 12
        // Вызовы методов: org.lwjgl.opengl.EXTDirectStateAccess.nglTextureSubImage2DEXT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glTextureSubImage2DEXT(int arg0, int arg1, int arg2, int arg3, int arg4, int arg5, int arg6, int arg7, int arg8, java.nio.ShortBuffer arg9) {
        // Байткод инструкций: 13
        // Вызовы методов: org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.opengl.EXTDirectStateAccess.nglTextureSubImage2DEXT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glTextureSubImage2DEXT(int arg0, int arg1, int arg2, int arg3, int arg4, int arg5, int arg6, int arg7, int arg8, java.nio.IntBuffer arg9) {
        // Байткод инструкций: 13
        // Вызовы методов: org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.opengl.EXTDirectStateAccess.nglTextureSubImage2DEXT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glTextureSubImage2DEXT(int arg0, int arg1, int arg2, int arg3, int arg4, int arg5, int arg6, int arg7, int arg8, java.nio.FloatBuffer arg9) {
        // Байткод инструкций: 13
        // Вызовы методов: org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.opengl.EXTDirectStateAccess.nglTextureSubImage2DEXT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glTextureSubImage2DEXT(int arg0, int arg1, int arg2, int arg3, int arg4, int arg5, int arg6, int arg7, int arg8, java.nio.DoubleBuffer arg9) {
        // Байткод инструкций: 13
        // Вызовы методов: org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.opengl.EXTDirectStateAccess.nglTextureSubImage2DEXT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static native void glCopyTextureImage1DEXT(int arg0, int arg1, int arg2, int arg3, int arg4, int arg5, int arg6, int arg7);

    public static native void glCopyTextureImage2DEXT(int arg0, int arg1, int arg2, int arg3, int arg4, int arg5, int arg6, int arg7, int arg8);

    public static native void glCopyTextureSubImage1DEXT(int arg0, int arg1, int arg2, int arg3, int arg4, int arg5, int arg6);

    public static native void glCopyTextureSubImage2DEXT(int arg0, int arg1, int arg2, int arg3, int arg4, int arg5, int arg6, int arg7, int arg8);

    public static native void nglGetTextureImageEXT(int arg0, int arg1, int arg2, int arg3, int arg4, long arg5);

    public static void glGetTextureImageEXT(int arg0, int arg1, int arg2, int arg3, int arg4, java.nio.ByteBuffer arg5) {
        // Байткод инструкций: 9
        // Вызовы методов: org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.opengl.EXTDirectStateAccess.nglGetTextureImageEXT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glGetTextureImageEXT(int arg0, int arg1, int arg2, int arg3, int arg4, long arg5) {
        // Байткод инструкций: 8
        // Вызовы методов: org.lwjgl.opengl.EXTDirectStateAccess.nglGetTextureImageEXT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glGetTextureImageEXT(int arg0, int arg1, int arg2, int arg3, int arg4, java.nio.ShortBuffer arg5) {
        // Байткод инструкций: 9
        // Вызовы методов: org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.opengl.EXTDirectStateAccess.nglGetTextureImageEXT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glGetTextureImageEXT(int arg0, int arg1, int arg2, int arg3, int arg4, java.nio.IntBuffer arg5) {
        // Байткод инструкций: 9
        // Вызовы методов: org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.opengl.EXTDirectStateAccess.nglGetTextureImageEXT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glGetTextureImageEXT(int arg0, int arg1, int arg2, int arg3, int arg4, java.nio.FloatBuffer arg5) {
        // Байткод инструкций: 9
        // Вызовы методов: org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.opengl.EXTDirectStateAccess.nglGetTextureImageEXT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glGetTextureImageEXT(int arg0, int arg1, int arg2, int arg3, int arg4, java.nio.DoubleBuffer arg5) {
        // Байткод инструкций: 9
        // Вызовы методов: org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.opengl.EXTDirectStateAccess.nglGetTextureImageEXT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static native void nglGetTextureParameterfvEXT(int arg0, int arg1, int arg2, long arg3);

    public static void glGetTextureParameterfvEXT(int arg0, int arg1, int arg2, java.nio.FloatBuffer arg3) {
        // Байткод инструкций: 13
        // Вызовы методов: org.lwjgl.system.Checks.check, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.opengl.EXTDirectStateAccess.nglGetTextureParameterfvEXT
        // Доступ к полям: org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static float glGetTextureParameterfEXT(int arg0, int arg1, int arg2) {
        // Байткод инструкций: 34
        // Вызовы методов: org.lwjgl.system.MemoryStack.stackGet, org.lwjgl.system.MemoryStack.getPointer, org.lwjgl.system.MemoryStack.callocFloat, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.opengl.EXTDirectStateAccess.nglGetTextureParameterfvEXT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public static native void nglGetTextureParameterivEXT(int arg0, int arg1, int arg2, long arg3);

    public static void glGetTextureParameterivEXT(int arg0, int arg1, int arg2, java.nio.IntBuffer arg3) {
        // Байткод инструкций: 13
        // Вызовы методов: org.lwjgl.system.Checks.check, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.opengl.EXTDirectStateAccess.nglGetTextureParameterivEXT
        // Доступ к полям: org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static int glGetTextureParameteriEXT(int arg0, int arg1, int arg2) {
        // Байткод инструкций: 34
        // Вызовы методов: org.lwjgl.system.MemoryStack.stackGet, org.lwjgl.system.MemoryStack.getPointer, org.lwjgl.system.MemoryStack.callocInt, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.opengl.EXTDirectStateAccess.nglGetTextureParameterivEXT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static native void nglGetTextureLevelParameterfvEXT(int arg0, int arg1, int arg2, int arg3, long arg4);

    public static void glGetTextureLevelParameterfvEXT(int arg0, int arg1, int arg2, int arg3, java.nio.FloatBuffer arg4) {
        // Байткод инструкций: 14
        // Вызовы методов: org.lwjgl.system.Checks.check, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.opengl.EXTDirectStateAccess.nglGetTextureLevelParameterfvEXT
        // Доступ к полям: org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static float glGetTextureLevelParameterfEXT(int arg0, int arg1, int arg2, int arg3) {
        // Байткод инструкций: 35
        // Вызовы методов: org.lwjgl.system.MemoryStack.stackGet, org.lwjgl.system.MemoryStack.getPointer, org.lwjgl.system.MemoryStack.callocFloat, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.opengl.EXTDirectStateAccess.nglGetTextureLevelParameterfvEXT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public static native void nglGetTextureLevelParameterivEXT(int arg0, int arg1, int arg2, int arg3, long arg4);

    public static void glGetTextureLevelParameterivEXT(int arg0, int arg1, int arg2, int arg3, java.nio.IntBuffer arg4) {
        // Байткод инструкций: 14
        // Вызовы методов: org.lwjgl.system.Checks.check, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.opengl.EXTDirectStateAccess.nglGetTextureLevelParameterivEXT
        // Доступ к полям: org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static int glGetTextureLevelParameteriEXT(int arg0, int arg1, int arg2, int arg3) {
        // Байткод инструкций: 35
        // Вызовы методов: org.lwjgl.system.MemoryStack.stackGet, org.lwjgl.system.MemoryStack.getPointer, org.lwjgl.system.MemoryStack.callocInt, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.opengl.EXTDirectStateAccess.nglGetTextureLevelParameterivEXT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static native void nglTextureImage3DEXT(int arg0, int arg1, int arg2, int arg3, int arg4, int arg5, int arg6, int arg7, int arg8, int arg9, long arg10);

    public static void glTextureImage3DEXT(int arg0, int arg1, int arg2, int arg3, int arg4, int arg5, int arg6, int arg7, int arg8, int arg9, java.nio.ByteBuffer arg10) {
        // Байткод инструкций: 14
        // Вызовы методов: org.lwjgl.system.MemoryUtil.memAddressSafe, org.lwjgl.opengl.EXTDirectStateAccess.nglTextureImage3DEXT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glTextureImage3DEXT(int arg0, int arg1, int arg2, int arg3, int arg4, int arg5, int arg6, int arg7, int arg8, int arg9, long arg10) {
        // Байткод инструкций: 13
        // Вызовы методов: org.lwjgl.opengl.EXTDirectStateAccess.nglTextureImage3DEXT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glTextureImage3DEXT(int arg0, int arg1, int arg2, int arg3, int arg4, int arg5, int arg6, int arg7, int arg8, int arg9, java.nio.ShortBuffer arg10) {
        // Байткод инструкций: 14
        // Вызовы методов: org.lwjgl.system.MemoryUtil.memAddressSafe, org.lwjgl.opengl.EXTDirectStateAccess.nglTextureImage3DEXT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glTextureImage3DEXT(int arg0, int arg1, int arg2, int arg3, int arg4, int arg5, int arg6, int arg7, int arg8, int arg9, java.nio.IntBuffer arg10) {
        // Байткод инструкций: 14
        // Вызовы методов: org.lwjgl.system.MemoryUtil.memAddressSafe, org.lwjgl.opengl.EXTDirectStateAccess.nglTextureImage3DEXT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glTextureImage3DEXT(int arg0, int arg1, int arg2, int arg3, int arg4, int arg5, int arg6, int arg7, int arg8, int arg9, java.nio.FloatBuffer arg10) {
        // Байткод инструкций: 14
        // Вызовы методов: org.lwjgl.system.MemoryUtil.memAddressSafe, org.lwjgl.opengl.EXTDirectStateAccess.nglTextureImage3DEXT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glTextureImage3DEXT(int arg0, int arg1, int arg2, int arg3, int arg4, int arg5, int arg6, int arg7, int arg8, int arg9, java.nio.DoubleBuffer arg10) {
        // Байткод инструкций: 14
        // Вызовы методов: org.lwjgl.system.MemoryUtil.memAddressSafe, org.lwjgl.opengl.EXTDirectStateAccess.nglTextureImage3DEXT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static native void nglTextureSubImage3DEXT(int arg0, int arg1, int arg2, int arg3, int arg4, int arg5, int arg6, int arg7, int arg8, int arg9, int arg10, long arg11);

    public static void glTextureSubImage3DEXT(int arg0, int arg1, int arg2, int arg3, int arg4, int arg5, int arg6, int arg7, int arg8, int arg9, int arg10, java.nio.ByteBuffer arg11) {
        // Байткод инструкций: 15
        // Вызовы методов: org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.opengl.EXTDirectStateAccess.nglTextureSubImage3DEXT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glTextureSubImage3DEXT(int arg0, int arg1, int arg2, int arg3, int arg4, int arg5, int arg6, int arg7, int arg8, int arg9, int arg10, long arg11) {
        // Байткод инструкций: 14
        // Вызовы методов: org.lwjgl.opengl.EXTDirectStateAccess.nglTextureSubImage3DEXT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glTextureSubImage3DEXT(int arg0, int arg1, int arg2, int arg3, int arg4, int arg5, int arg6, int arg7, int arg8, int arg9, int arg10, java.nio.ShortBuffer arg11) {
        // Байткод инструкций: 15
        // Вызовы методов: org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.opengl.EXTDirectStateAccess.nglTextureSubImage3DEXT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glTextureSubImage3DEXT(int arg0, int arg1, int arg2, int arg3, int arg4, int arg5, int arg6, int arg7, int arg8, int arg9, int arg10, java.nio.IntBuffer arg11) {
        // Байткод инструкций: 15
        // Вызовы методов: org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.opengl.EXTDirectStateAccess.nglTextureSubImage3DEXT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glTextureSubImage3DEXT(int arg0, int arg1, int arg2, int arg3, int arg4, int arg5, int arg6, int arg7, int arg8, int arg9, int arg10, java.nio.FloatBuffer arg11) {
        // Байткод инструкций: 15
        // Вызовы методов: org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.opengl.EXTDirectStateAccess.nglTextureSubImage3DEXT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glTextureSubImage3DEXT(int arg0, int arg1, int arg2, int arg3, int arg4, int arg5, int arg6, int arg7, int arg8, int arg9, int arg10, java.nio.DoubleBuffer arg11) {
        // Байткод инструкций: 15
        // Вызовы методов: org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.opengl.EXTDirectStateAccess.nglTextureSubImage3DEXT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static native void glCopyTextureSubImage3DEXT(int arg0, int arg1, int arg2, int arg3, int arg4, int arg5, int arg6, int arg7, int arg8, int arg9);

    public static native void glBindMultiTextureEXT(int arg0, int arg1, int arg2);

    public static native void nglMultiTexCoordPointerEXT(int arg0, int arg1, int arg2, int arg3, long arg4);

    public static void glMultiTexCoordPointerEXT(int arg0, int arg1, int arg2, int arg3, java.nio.ByteBuffer arg4) {
        // Байткод инструкций: 8
        // Вызовы методов: org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.opengl.EXTDirectStateAccess.nglMultiTexCoordPointerEXT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glMultiTexCoordPointerEXT(int arg0, int arg1, int arg2, int arg3, long arg4) {
        // Байткод инструкций: 7
        // Вызовы методов: org.lwjgl.opengl.EXTDirectStateAccess.nglMultiTexCoordPointerEXT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glMultiTexCoordPointerEXT(int arg0, int arg1, int arg2, int arg3, java.nio.ShortBuffer arg4) {
        // Байткод инструкций: 8
        // Вызовы методов: org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.opengl.EXTDirectStateAccess.nglMultiTexCoordPointerEXT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glMultiTexCoordPointerEXT(int arg0, int arg1, int arg2, int arg3, java.nio.IntBuffer arg4) {
        // Байткод инструкций: 8
        // Вызовы методов: org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.opengl.EXTDirectStateAccess.nglMultiTexCoordPointerEXT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glMultiTexCoordPointerEXT(int arg0, int arg1, int arg2, int arg3, java.nio.FloatBuffer arg4) {
        // Байткод инструкций: 8
        // Вызовы методов: org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.opengl.EXTDirectStateAccess.nglMultiTexCoordPointerEXT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static native void glMultiTexEnvfEXT(int arg0, int arg1, int arg2, float arg3);

    public static native void nglMultiTexEnvfvEXT(int arg0, int arg1, int arg2, long arg3);

    public static void glMultiTexEnvfvEXT(int arg0, int arg1, int arg2, java.nio.FloatBuffer arg3) {
        // Байткод инструкций: 13
        // Вызовы методов: org.lwjgl.system.Checks.check, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.opengl.EXTDirectStateAccess.nglMultiTexEnvfvEXT
        // Доступ к полям: org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static native void glMultiTexEnviEXT(int arg0, int arg1, int arg2, int arg3);

    public static native void nglMultiTexEnvivEXT(int arg0, int arg1, int arg2, long arg3);

    public static void glMultiTexEnvivEXT(int arg0, int arg1, int arg2, java.nio.IntBuffer arg3) {
        // Байткод инструкций: 13
        // Вызовы методов: org.lwjgl.system.Checks.check, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.opengl.EXTDirectStateAccess.nglMultiTexEnvivEXT
        // Доступ к полям: org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static native void glMultiTexGendEXT(int arg0, int arg1, int arg2, double arg3);

    public static native void nglMultiTexGendvEXT(int arg0, int arg1, int arg2, long arg3);

    public static void glMultiTexGendvEXT(int arg0, int arg1, int arg2, java.nio.DoubleBuffer arg3) {
        // Байткод инструкций: 13
        // Вызовы методов: org.lwjgl.system.Checks.check, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.opengl.EXTDirectStateAccess.nglMultiTexGendvEXT
        // Доступ к полям: org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static native void glMultiTexGenfEXT(int arg0, int arg1, int arg2, float arg3);

    public static native void nglMultiTexGenfvEXT(int arg0, int arg1, int arg2, long arg3);

    public static void glMultiTexGenfvEXT(int arg0, int arg1, int arg2, java.nio.FloatBuffer arg3) {
        // Байткод инструкций: 13
        // Вызовы методов: org.lwjgl.system.Checks.check, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.opengl.EXTDirectStateAccess.nglMultiTexGenfvEXT
        // Доступ к полям: org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static native void glMultiTexGeniEXT(int arg0, int arg1, int arg2, int arg3);

    public static native void nglMultiTexGenivEXT(int arg0, int arg1, int arg2, long arg3);

    public static void glMultiTexGenivEXT(int arg0, int arg1, int arg2, java.nio.IntBuffer arg3) {
        // Байткод инструкций: 13
        // Вызовы методов: org.lwjgl.system.Checks.check, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.opengl.EXTDirectStateAccess.nglMultiTexGenivEXT
        // Доступ к полям: org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static native void nglGetMultiTexEnvfvEXT(int arg0, int arg1, int arg2, long arg3);

    public static void glGetMultiTexEnvfvEXT(int arg0, int arg1, int arg2, java.nio.FloatBuffer arg3) {
        // Байткод инструкций: 13
        // Вызовы методов: org.lwjgl.system.Checks.check, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.opengl.EXTDirectStateAccess.nglGetMultiTexEnvfvEXT
        // Доступ к полям: org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static float glGetMultiTexEnvfEXT(int arg0, int arg1, int arg2) {
        // Байткод инструкций: 34
        // Вызовы методов: org.lwjgl.system.MemoryStack.stackGet, org.lwjgl.system.MemoryStack.getPointer, org.lwjgl.system.MemoryStack.callocFloat, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.opengl.EXTDirectStateAccess.nglGetMultiTexEnvfvEXT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public static native void nglGetMultiTexEnvivEXT(int arg0, int arg1, int arg2, long arg3);

    public static void glGetMultiTexEnvivEXT(int arg0, int arg1, int arg2, java.nio.IntBuffer arg3) {
        // Байткод инструкций: 13
        // Вызовы методов: org.lwjgl.system.Checks.check, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.opengl.EXTDirectStateAccess.nglGetMultiTexEnvivEXT
        // Доступ к полям: org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static int glGetMultiTexEnviEXT(int arg0, int arg1, int arg2) {
        // Байткод инструкций: 34
        // Вызовы методов: org.lwjgl.system.MemoryStack.stackGet, org.lwjgl.system.MemoryStack.getPointer, org.lwjgl.system.MemoryStack.callocInt, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.opengl.EXTDirectStateAccess.nglGetMultiTexEnvivEXT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static native void nglGetMultiTexGendvEXT(int arg0, int arg1, int arg2, long arg3);

    public static void glGetMultiTexGendvEXT(int arg0, int arg1, int arg2, java.nio.DoubleBuffer arg3) {
        // Байткод инструкций: 13
        // Вызовы методов: org.lwjgl.system.Checks.check, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.opengl.EXTDirectStateAccess.nglGetMultiTexGendvEXT
        // Доступ к полям: org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static double glGetMultiTexGendEXT(int arg0, int arg1, int arg2) {
        // Байткод инструкций: 34
        // Вызовы методов: org.lwjgl.system.MemoryStack.stackGet, org.lwjgl.system.MemoryStack.getPointer, org.lwjgl.system.MemoryStack.callocDouble, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.opengl.EXTDirectStateAccess.nglGetMultiTexGendvEXT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public static native void nglGetMultiTexGenfvEXT(int arg0, int arg1, int arg2, long arg3);

    public static void glGetMultiTexGenfvEXT(int arg0, int arg1, int arg2, java.nio.FloatBuffer arg3) {
        // Байткод инструкций: 13
        // Вызовы методов: org.lwjgl.system.Checks.check, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.opengl.EXTDirectStateAccess.nglGetMultiTexGenfvEXT
        // Доступ к полям: org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static float glGetMultiTexGenfEXT(int arg0, int arg1, int arg2) {
        // Байткод инструкций: 34
        // Вызовы методов: org.lwjgl.system.MemoryStack.stackGet, org.lwjgl.system.MemoryStack.getPointer, org.lwjgl.system.MemoryStack.callocFloat, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.opengl.EXTDirectStateAccess.nglGetMultiTexGenfvEXT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public static native void nglGetMultiTexGenivEXT(int arg0, int arg1, int arg2, long arg3);

    public static void glGetMultiTexGenivEXT(int arg0, int arg1, int arg2, java.nio.IntBuffer arg3) {
        // Байткод инструкций: 13
        // Вызовы методов: org.lwjgl.system.Checks.check, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.opengl.EXTDirectStateAccess.nglGetMultiTexGenivEXT
        // Доступ к полям: org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static int glGetMultiTexGeniEXT(int arg0, int arg1, int arg2) {
        // Байткод инструкций: 34
        // Вызовы методов: org.lwjgl.system.MemoryStack.stackGet, org.lwjgl.system.MemoryStack.getPointer, org.lwjgl.system.MemoryStack.callocInt, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.opengl.EXTDirectStateAccess.nglGetMultiTexGenivEXT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static native void glMultiTexParameteriEXT(int arg0, int arg1, int arg2, int arg3);

    public static native void nglMultiTexParameterivEXT(int arg0, int arg1, int arg2, long arg3);

    public static void glMultiTexParameterivEXT(int arg0, int arg1, int arg2, java.nio.IntBuffer arg3) {
        // Байткод инструкций: 13
        // Вызовы методов: org.lwjgl.system.Checks.check, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.opengl.EXTDirectStateAccess.nglMultiTexParameterivEXT
        // Доступ к полям: org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static native void glMultiTexParameterfEXT(int arg0, int arg1, int arg2, float arg3);

    public static native void nglMultiTexParameterfvEXT(int arg0, int arg1, int arg2, long arg3);

    public static void glMultiTexParameterfvEXT(int arg0, int arg1, int arg2, java.nio.FloatBuffer arg3) {
        // Байткод инструкций: 13
        // Вызовы методов: org.lwjgl.system.Checks.check, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.opengl.EXTDirectStateAccess.nglMultiTexParameterfvEXT
        // Доступ к полям: org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static native void nglMultiTexImage1DEXT(int arg0, int arg1, int arg2, int arg3, int arg4, int arg5, int arg6, int arg7, long arg8);

    public static void glMultiTexImage1DEXT(int arg0, int arg1, int arg2, int arg3, int arg4, int arg5, int arg6, int arg7, java.nio.ByteBuffer arg8) {
        // Байткод инструкций: 12
        // Вызовы методов: org.lwjgl.system.MemoryUtil.memAddressSafe, org.lwjgl.opengl.EXTDirectStateAccess.nglMultiTexImage1DEXT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glMultiTexImage1DEXT(int arg0, int arg1, int arg2, int arg3, int arg4, int arg5, int arg6, int arg7, long arg8) {
        // Байткод инструкций: 11
        // Вызовы методов: org.lwjgl.opengl.EXTDirectStateAccess.nglMultiTexImage1DEXT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glMultiTexImage1DEXT(int arg0, int arg1, int arg2, int arg3, int arg4, int arg5, int arg6, int arg7, java.nio.ShortBuffer arg8) {
        // Байткод инструкций: 12
        // Вызовы методов: org.lwjgl.system.MemoryUtil.memAddressSafe, org.lwjgl.opengl.EXTDirectStateAccess.nglMultiTexImage1DEXT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glMultiTexImage1DEXT(int arg0, int arg1, int arg2, int arg3, int arg4, int arg5, int arg6, int arg7, java.nio.IntBuffer arg8) {
        // Байткод инструкций: 12
        // Вызовы методов: org.lwjgl.system.MemoryUtil.memAddressSafe, org.lwjgl.opengl.EXTDirectStateAccess.nglMultiTexImage1DEXT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glMultiTexImage1DEXT(int arg0, int arg1, int arg2, int arg3, int arg4, int arg5, int arg6, int arg7, java.nio.FloatBuffer arg8) {
        // Байткод инструкций: 12
        // Вызовы методов: org.lwjgl.system.MemoryUtil.memAddressSafe, org.lwjgl.opengl.EXTDirectStateAccess.nglMultiTexImage1DEXT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glMultiTexImage1DEXT(int arg0, int arg1, int arg2, int arg3, int arg4, int arg5, int arg6, int arg7, java.nio.DoubleBuffer arg8) {
        // Байткод инструкций: 12
        // Вызовы методов: org.lwjgl.system.MemoryUtil.memAddressSafe, org.lwjgl.opengl.EXTDirectStateAccess.nglMultiTexImage1DEXT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static native void nglMultiTexImage2DEXT(int arg0, int arg1, int arg2, int arg3, int arg4, int arg5, int arg6, int arg7, int arg8, long arg9);

    public static void glMultiTexImage2DEXT(int arg0, int arg1, int arg2, int arg3, int arg4, int arg5, int arg6, int arg7, int arg8, java.nio.ByteBuffer arg9) {
        // Байткод инструкций: 13
        // Вызовы методов: org.lwjgl.system.MemoryUtil.memAddressSafe, org.lwjgl.opengl.EXTDirectStateAccess.nglMultiTexImage2DEXT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glMultiTexImage2DEXT(int arg0, int arg1, int arg2, int arg3, int arg4, int arg5, int arg6, int arg7, int arg8, long arg9) {
        // Байткод инструкций: 12
        // Вызовы методов: org.lwjgl.opengl.EXTDirectStateAccess.nglMultiTexImage2DEXT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glMultiTexImage2DEXT(int arg0, int arg1, int arg2, int arg3, int arg4, int arg5, int arg6, int arg7, int arg8, java.nio.ShortBuffer arg9) {
        // Байткод инструкций: 13
        // Вызовы методов: org.lwjgl.system.MemoryUtil.memAddressSafe, org.lwjgl.opengl.EXTDirectStateAccess.nglMultiTexImage2DEXT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glMultiTexImage2DEXT(int arg0, int arg1, int arg2, int arg3, int arg4, int arg5, int arg6, int arg7, int arg8, java.nio.IntBuffer arg9) {
        // Байткод инструкций: 13
        // Вызовы методов: org.lwjgl.system.MemoryUtil.memAddressSafe, org.lwjgl.opengl.EXTDirectStateAccess.nglMultiTexImage2DEXT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glMultiTexImage2DEXT(int arg0, int arg1, int arg2, int arg3, int arg4, int arg5, int arg6, int arg7, int arg8, java.nio.FloatBuffer arg9) {
        // Байткод инструкций: 13
        // Вызовы методов: org.lwjgl.system.MemoryUtil.memAddressSafe, org.lwjgl.opengl.EXTDirectStateAccess.nglMultiTexImage2DEXT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glMultiTexImage2DEXT(int arg0, int arg1, int arg2, int arg3, int arg4, int arg5, int arg6, int arg7, int arg8, java.nio.DoubleBuffer arg9) {
        // Байткод инструкций: 13
        // Вызовы методов: org.lwjgl.system.MemoryUtil.memAddressSafe, org.lwjgl.opengl.EXTDirectStateAccess.nglMultiTexImage2DEXT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static native void nglMultiTexSubImage1DEXT(int arg0, int arg1, int arg2, int arg3, int arg4, int arg5, int arg6, long arg7);

    public static void glMultiTexSubImage1DEXT(int arg0, int arg1, int arg2, int arg3, int arg4, int arg5, int arg6, java.nio.ByteBuffer arg7) {
        // Байткод инструкций: 11
        // Вызовы методов: org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.opengl.EXTDirectStateAccess.nglMultiTexSubImage1DEXT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glMultiTexSubImage1DEXT(int arg0, int arg1, int arg2, int arg3, int arg4, int arg5, int arg6, long arg7) {
        // Байткод инструкций: 10
        // Вызовы методов: org.lwjgl.opengl.EXTDirectStateAccess.nglMultiTexSubImage1DEXT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glMultiTexSubImage1DEXT(int arg0, int arg1, int arg2, int arg3, int arg4, int arg5, int arg6, java.nio.ShortBuffer arg7) {
        // Байткод инструкций: 11
        // Вызовы методов: org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.opengl.EXTDirectStateAccess.nglMultiTexSubImage1DEXT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glMultiTexSubImage1DEXT(int arg0, int arg1, int arg2, int arg3, int arg4, int arg5, int arg6, java.nio.IntBuffer arg7) {
        // Байткод инструкций: 11
        // Вызовы методов: org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.opengl.EXTDirectStateAccess.nglMultiTexSubImage1DEXT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glMultiTexSubImage1DEXT(int arg0, int arg1, int arg2, int arg3, int arg4, int arg5, int arg6, java.nio.FloatBuffer arg7) {
        // Байткод инструкций: 11
        // Вызовы методов: org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.opengl.EXTDirectStateAccess.nglMultiTexSubImage1DEXT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glMultiTexSubImage1DEXT(int arg0, int arg1, int arg2, int arg3, int arg4, int arg5, int arg6, java.nio.DoubleBuffer arg7) {
        // Байткод инструкций: 11
        // Вызовы методов: org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.opengl.EXTDirectStateAccess.nglMultiTexSubImage1DEXT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static native void nglMultiTexSubImage2DEXT(int arg0, int arg1, int arg2, int arg3, int arg4, int arg5, int arg6, int arg7, int arg8, long arg9);

    public static void glMultiTexSubImage2DEXT(int arg0, int arg1, int arg2, int arg3, int arg4, int arg5, int arg6, int arg7, int arg8, java.nio.ByteBuffer arg9) {
        // Байткод инструкций: 13
        // Вызовы методов: org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.opengl.EXTDirectStateAccess.nglMultiTexSubImage2DEXT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glMultiTexSubImage2DEXT(int arg0, int arg1, int arg2, int arg3, int arg4, int arg5, int arg6, int arg7, int arg8, long arg9) {
        // Байткод инструкций: 12
        // Вызовы методов: org.lwjgl.opengl.EXTDirectStateAccess.nglMultiTexSubImage2DEXT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glMultiTexSubImage2DEXT(int arg0, int arg1, int arg2, int arg3, int arg4, int arg5, int arg6, int arg7, int arg8, java.nio.ShortBuffer arg9) {
        // Байткод инструкций: 13
        // Вызовы методов: org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.opengl.EXTDirectStateAccess.nglMultiTexSubImage2DEXT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glMultiTexSubImage2DEXT(int arg0, int arg1, int arg2, int arg3, int arg4, int arg5, int arg6, int arg7, int arg8, java.nio.IntBuffer arg9) {
        // Байткод инструкций: 13
        // Вызовы методов: org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.opengl.EXTDirectStateAccess.nglMultiTexSubImage2DEXT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glMultiTexSubImage2DEXT(int arg0, int arg1, int arg2, int arg3, int arg4, int arg5, int arg6, int arg7, int arg8, java.nio.FloatBuffer arg9) {
        // Байткод инструкций: 13
        // Вызовы методов: org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.opengl.EXTDirectStateAccess.nglMultiTexSubImage2DEXT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glMultiTexSubImage2DEXT(int arg0, int arg1, int arg2, int arg3, int arg4, int arg5, int arg6, int arg7, int arg8, java.nio.DoubleBuffer arg9) {
        // Байткод инструкций: 13
        // Вызовы методов: org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.opengl.EXTDirectStateAccess.nglMultiTexSubImage2DEXT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static native void glCopyMultiTexImage1DEXT(int arg0, int arg1, int arg2, int arg3, int arg4, int arg5, int arg6, int arg7);

    public static native void glCopyMultiTexImage2DEXT(int arg0, int arg1, int arg2, int arg3, int arg4, int arg5, int arg6, int arg7, int arg8);

    public static native void glCopyMultiTexSubImage1DEXT(int arg0, int arg1, int arg2, int arg3, int arg4, int arg5, int arg6);

    public static native void glCopyMultiTexSubImage2DEXT(int arg0, int arg1, int arg2, int arg3, int arg4, int arg5, int arg6, int arg7, int arg8);

    public static native void nglGetMultiTexImageEXT(int arg0, int arg1, int arg2, int arg3, int arg4, long arg5);

    public static void glGetMultiTexImageEXT(int arg0, int arg1, int arg2, int arg3, int arg4, java.nio.ByteBuffer arg5) {
        // Байткод инструкций: 9
        // Вызовы методов: org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.opengl.EXTDirectStateAccess.nglGetMultiTexImageEXT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glGetMultiTexImageEXT(int arg0, int arg1, int arg2, int arg3, int arg4, long arg5) {
        // Байткод инструкций: 8
        // Вызовы методов: org.lwjgl.opengl.EXTDirectStateAccess.nglGetMultiTexImageEXT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glGetMultiTexImageEXT(int arg0, int arg1, int arg2, int arg3, int arg4, java.nio.ShortBuffer arg5) {
        // Байткод инструкций: 9
        // Вызовы методов: org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.opengl.EXTDirectStateAccess.nglGetMultiTexImageEXT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glGetMultiTexImageEXT(int arg0, int arg1, int arg2, int arg3, int arg4, java.nio.IntBuffer arg5) {
        // Байткод инструкций: 9
        // Вызовы методов: org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.opengl.EXTDirectStateAccess.nglGetMultiTexImageEXT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glGetMultiTexImageEXT(int arg0, int arg1, int arg2, int arg3, int arg4, java.nio.FloatBuffer arg5) {
        // Байткод инструкций: 9
        // Вызовы методов: org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.opengl.EXTDirectStateAccess.nglGetMultiTexImageEXT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glGetMultiTexImageEXT(int arg0, int arg1, int arg2, int arg3, int arg4, java.nio.DoubleBuffer arg5) {
        // Байткод инструкций: 9
        // Вызовы методов: org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.opengl.EXTDirectStateAccess.nglGetMultiTexImageEXT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static native void nglGetMultiTexParameterfvEXT(int arg0, int arg1, int arg2, long arg3);

    public static void glGetMultiTexParameterfvEXT(int arg0, int arg1, int arg2, java.nio.FloatBuffer arg3) {
        // Байткод инструкций: 13
        // Вызовы методов: org.lwjgl.system.Checks.check, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.opengl.EXTDirectStateAccess.nglGetMultiTexParameterfvEXT
        // Доступ к полям: org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static float glGetMultiTexParameterfEXT(int arg0, int arg1, int arg2) {
        // Байткод инструкций: 34
        // Вызовы методов: org.lwjgl.system.MemoryStack.stackGet, org.lwjgl.system.MemoryStack.getPointer, org.lwjgl.system.MemoryStack.callocFloat, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.opengl.EXTDirectStateAccess.nglGetMultiTexParameterfvEXT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public static native void nglGetMultiTexParameterivEXT(int arg0, int arg1, int arg2, long arg3);

    public static void glGetMultiTexParameterivEXT(int arg0, int arg1, int arg2, java.nio.IntBuffer arg3) {
        // Байткод инструкций: 13
        // Вызовы методов: org.lwjgl.system.Checks.check, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.opengl.EXTDirectStateAccess.nglGetMultiTexParameterivEXT
        // Доступ к полям: org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static int glGetMultiTexParameteriEXT(int arg0, int arg1, int arg2) {
        // Байткод инструкций: 34
        // Вызовы методов: org.lwjgl.system.MemoryStack.stackGet, org.lwjgl.system.MemoryStack.getPointer, org.lwjgl.system.MemoryStack.callocInt, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.opengl.EXTDirectStateAccess.nglGetMultiTexParameterivEXT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static native void nglGetMultiTexLevelParameterfvEXT(int arg0, int arg1, int arg2, int arg3, long arg4);

    public static void glGetMultiTexLevelParameterfvEXT(int arg0, int arg1, int arg2, int arg3, java.nio.FloatBuffer arg4) {
        // Байткод инструкций: 14
        // Вызовы методов: org.lwjgl.system.Checks.check, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.opengl.EXTDirectStateAccess.nglGetMultiTexLevelParameterfvEXT
        // Доступ к полям: org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static float glGetMultiTexLevelParameterfEXT(int arg0, int arg1, int arg2, int arg3) {
        // Байткод инструкций: 35
        // Вызовы методов: org.lwjgl.system.MemoryStack.stackGet, org.lwjgl.system.MemoryStack.getPointer, org.lwjgl.system.MemoryStack.callocFloat, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.opengl.EXTDirectStateAccess.nglGetMultiTexLevelParameterfvEXT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public static native void nglGetMultiTexLevelParameterivEXT(int arg0, int arg1, int arg2, int arg3, long arg4);

    public static void glGetMultiTexLevelParameterivEXT(int arg0, int arg1, int arg2, int arg3, java.nio.IntBuffer arg4) {
        // Байткод инструкций: 14
        // Вызовы методов: org.lwjgl.system.Checks.check, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.opengl.EXTDirectStateAccess.nglGetMultiTexLevelParameterivEXT
        // Доступ к полям: org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static int glGetMultiTexLevelParameteriEXT(int arg0, int arg1, int arg2, int arg3) {
        // Байткод инструкций: 35
        // Вызовы методов: org.lwjgl.system.MemoryStack.stackGet, org.lwjgl.system.MemoryStack.getPointer, org.lwjgl.system.MemoryStack.callocInt, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.opengl.EXTDirectStateAccess.nglGetMultiTexLevelParameterivEXT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static native void nglMultiTexImage3DEXT(int arg0, int arg1, int arg2, int arg3, int arg4, int arg5, int arg6, int arg7, int arg8, int arg9, long arg10);

    public static void glMultiTexImage3DEXT(int arg0, int arg1, int arg2, int arg3, int arg4, int arg5, int arg6, int arg7, int arg8, int arg9, java.nio.ByteBuffer arg10) {
        // Байткод инструкций: 14
        // Вызовы методов: org.lwjgl.system.MemoryUtil.memAddressSafe, org.lwjgl.opengl.EXTDirectStateAccess.nglMultiTexImage3DEXT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glMultiTexImage3DEXT(int arg0, int arg1, int arg2, int arg3, int arg4, int arg5, int arg6, int arg7, int arg8, int arg9, long arg10) {
        // Байткод инструкций: 13
        // Вызовы методов: org.lwjgl.opengl.EXTDirectStateAccess.nglMultiTexImage3DEXT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glMultiTexImage3DEXT(int arg0, int arg1, int arg2, int arg3, int arg4, int arg5, int arg6, int arg7, int arg8, int arg9, java.nio.ShortBuffer arg10) {
        // Байткод инструкций: 14
        // Вызовы методов: org.lwjgl.system.MemoryUtil.memAddressSafe, org.lwjgl.opengl.EXTDirectStateAccess.nglMultiTexImage3DEXT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glMultiTexImage3DEXT(int arg0, int arg1, int arg2, int arg3, int arg4, int arg5, int arg6, int arg7, int arg8, int arg9, java.nio.IntBuffer arg10) {
        // Байткод инструкций: 14
        // Вызовы методов: org.lwjgl.system.MemoryUtil.memAddressSafe, org.lwjgl.opengl.EXTDirectStateAccess.nglMultiTexImage3DEXT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glMultiTexImage3DEXT(int arg0, int arg1, int arg2, int arg3, int arg4, int arg5, int arg6, int arg7, int arg8, int arg9, java.nio.FloatBuffer arg10) {
        // Байткод инструкций: 14
        // Вызовы методов: org.lwjgl.system.MemoryUtil.memAddressSafe, org.lwjgl.opengl.EXTDirectStateAccess.nglMultiTexImage3DEXT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glMultiTexImage3DEXT(int arg0, int arg1, int arg2, int arg3, int arg4, int arg5, int arg6, int arg7, int arg8, int arg9, java.nio.DoubleBuffer arg10) {
        // Байткод инструкций: 14
        // Вызовы методов: org.lwjgl.system.MemoryUtil.memAddressSafe, org.lwjgl.opengl.EXTDirectStateAccess.nglMultiTexImage3DEXT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static native void nglMultiTexSubImage3DEXT(int arg0, int arg1, int arg2, int arg3, int arg4, int arg5, int arg6, int arg7, int arg8, int arg9, int arg10, long arg11);

    public static void glMultiTexSubImage3DEXT(int arg0, int arg1, int arg2, int arg3, int arg4, int arg5, int arg6, int arg7, int arg8, int arg9, int arg10, java.nio.ByteBuffer arg11) {
        // Байткод инструкций: 15
        // Вызовы методов: org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.opengl.EXTDirectStateAccess.nglMultiTexSubImage3DEXT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glMultiTexSubImage3DEXT(int arg0, int arg1, int arg2, int arg3, int arg4, int arg5, int arg6, int arg7, int arg8, int arg9, int arg10, long arg11) {
        // Байткод инструкций: 14
        // Вызовы методов: org.lwjgl.opengl.EXTDirectStateAccess.nglMultiTexSubImage3DEXT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glMultiTexSubImage3DEXT(int arg0, int arg1, int arg2, int arg3, int arg4, int arg5, int arg6, int arg7, int arg8, int arg9, int arg10, java.nio.ShortBuffer arg11) {
        // Байткод инструкций: 15
        // Вызовы методов: org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.opengl.EXTDirectStateAccess.nglMultiTexSubImage3DEXT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glMultiTexSubImage3DEXT(int arg0, int arg1, int arg2, int arg3, int arg4, int arg5, int arg6, int arg7, int arg8, int arg9, int arg10, java.nio.IntBuffer arg11) {
        // Байткод инструкций: 15
        // Вызовы методов: org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.opengl.EXTDirectStateAccess.nglMultiTexSubImage3DEXT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glMultiTexSubImage3DEXT(int arg0, int arg1, int arg2, int arg3, int arg4, int arg5, int arg6, int arg7, int arg8, int arg9, int arg10, java.nio.FloatBuffer arg11) {
        // Байткод инструкций: 15
        // Вызовы методов: org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.opengl.EXTDirectStateAccess.nglMultiTexSubImage3DEXT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glMultiTexSubImage3DEXT(int arg0, int arg1, int arg2, int arg3, int arg4, int arg5, int arg6, int arg7, int arg8, int arg9, int arg10, java.nio.DoubleBuffer arg11) {
        // Байткод инструкций: 15
        // Вызовы методов: org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.opengl.EXTDirectStateAccess.nglMultiTexSubImage3DEXT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static native void glCopyMultiTexSubImage3DEXT(int arg0, int arg1, int arg2, int arg3, int arg4, int arg5, int arg6, int arg7, int arg8, int arg9);

    public static native void glEnableClientStateIndexedEXT(int arg0, int arg1);

    public static native void glDisableClientStateIndexedEXT(int arg0, int arg1);

    public static native void glEnableClientStateiEXT(int arg0, int arg1);

    public static native void glDisableClientStateiEXT(int arg0, int arg1);

    public static native void nglGetFloatIndexedvEXT(int arg0, int arg1, long arg2);

    public static void glGetFloatIndexedvEXT(int arg0, int arg1, java.nio.FloatBuffer arg2) {
        // Байткод инструкций: 12
        // Вызовы методов: org.lwjgl.system.Checks.check, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.opengl.EXTDirectStateAccess.nglGetFloatIndexedvEXT
        // Доступ к полям: org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static float glGetFloatIndexedEXT(int arg0, int arg1) {
        // Байткод инструкций: 33
        // Вызовы методов: org.lwjgl.system.MemoryStack.stackGet, org.lwjgl.system.MemoryStack.getPointer, org.lwjgl.system.MemoryStack.callocFloat, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.opengl.EXTDirectStateAccess.nglGetFloatIndexedvEXT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public static native void nglGetDoubleIndexedvEXT(int arg0, int arg1, long arg2);

    public static void glGetDoubleIndexedvEXT(int arg0, int arg1, java.nio.DoubleBuffer arg2) {
        // Байткод инструкций: 12
        // Вызовы методов: org.lwjgl.system.Checks.check, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.opengl.EXTDirectStateAccess.nglGetDoubleIndexedvEXT
        // Доступ к полям: org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static double glGetDoubleIndexedEXT(int arg0, int arg1) {
        // Байткод инструкций: 33
        // Вызовы методов: org.lwjgl.system.MemoryStack.stackGet, org.lwjgl.system.MemoryStack.getPointer, org.lwjgl.system.MemoryStack.callocDouble, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.opengl.EXTDirectStateAccess.nglGetDoubleIndexedvEXT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public static native void nglGetPointerIndexedvEXT(int arg0, int arg1, long arg2);

    public static void glGetPointerIndexedvEXT(int arg0, int arg1, org.lwjgl.PointerBuffer arg2) {
        // Байткод инструкций: 12
        // Вызовы методов: org.lwjgl.system.Checks.check, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.opengl.EXTDirectStateAccess.nglGetPointerIndexedvEXT
        // Доступ к полям: org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static long glGetPointerIndexedEXT(int arg0, int arg1) {
        // Байткод инструкций: 33
        // Вызовы методов: org.lwjgl.system.MemoryStack.stackGet, org.lwjgl.system.MemoryStack.getPointer, org.lwjgl.system.MemoryStack.callocPointer, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.opengl.EXTDirectStateAccess.nglGetPointerIndexedvEXT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public static native void nglGetFloati_vEXT(int arg0, int arg1, long arg2);

    public static void glGetFloati_vEXT(int arg0, int arg1, java.nio.FloatBuffer arg2) {
        // Байткод инструкций: 12
        // Вызовы методов: org.lwjgl.system.Checks.check, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.opengl.EXTDirectStateAccess.nglGetFloati_vEXT
        // Доступ к полям: org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static float glGetFloatiEXT(int arg0, int arg1) {
        // Байткод инструкций: 33
        // Вызовы методов: org.lwjgl.system.MemoryStack.stackGet, org.lwjgl.system.MemoryStack.getPointer, org.lwjgl.system.MemoryStack.callocFloat, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.opengl.EXTDirectStateAccess.nglGetFloati_vEXT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public static native void nglGetDoublei_vEXT(int arg0, int arg1, long arg2);

    public static void glGetDoublei_vEXT(int arg0, int arg1, java.nio.DoubleBuffer arg2) {
        // Байткод инструкций: 12
        // Вызовы методов: org.lwjgl.system.Checks.check, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.opengl.EXTDirectStateAccess.nglGetDoublei_vEXT
        // Доступ к полям: org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static double glGetDoubleiEXT(int arg0, int arg1) {
        // Байткод инструкций: 33
        // Вызовы методов: org.lwjgl.system.MemoryStack.stackGet, org.lwjgl.system.MemoryStack.getPointer, org.lwjgl.system.MemoryStack.callocDouble, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.opengl.EXTDirectStateAccess.nglGetDoublei_vEXT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public static native void nglGetPointeri_vEXT(int arg0, int arg1, long arg2);

    public static void glGetPointeri_vEXT(int arg0, int arg1, org.lwjgl.PointerBuffer arg2) {
        // Байткод инструкций: 12
        // Вызовы методов: org.lwjgl.system.Checks.check, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.opengl.EXTDirectStateAccess.nglGetPointeri_vEXT
        // Доступ к полям: org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static long glGetPointeriEXT(int arg0, int arg1) {
        // Байткод инструкций: 33
        // Вызовы методов: org.lwjgl.system.MemoryStack.stackGet, org.lwjgl.system.MemoryStack.getPointer, org.lwjgl.system.MemoryStack.callocPointer, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.opengl.EXTDirectStateAccess.nglGetPointeri_vEXT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public static void glEnableIndexedEXT(int arg0, int arg1) {
        // Байткод инструкций: 4
        // Вызовы методов: org.lwjgl.opengl.EXTDrawBuffers2.glEnableIndexedEXT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glDisableIndexedEXT(int arg0, int arg1) {
        // Байткод инструкций: 4
        // Вызовы методов: org.lwjgl.opengl.EXTDrawBuffers2.glDisableIndexedEXT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static boolean glIsEnabledIndexedEXT(int arg0, int arg1) {
        // Байткод инструкций: 4
        // Вызовы методов: org.lwjgl.opengl.EXTDrawBuffers2.glIsEnabledIndexedEXT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static void nglGetIntegerIndexedvEXT(int arg0, int arg1, long arg2) {
        // Байткод инструкций: 5
        // Вызовы методов: org.lwjgl.opengl.EXTDrawBuffers2.nglGetIntegerIndexedvEXT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glGetIntegerIndexedvEXT(int arg0, int arg1, java.nio.IntBuffer arg2) {
        // Байткод инструкций: 5
        // Вызовы методов: org.lwjgl.opengl.EXTDrawBuffers2.glGetIntegerIndexedvEXT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static int glGetIntegerIndexedEXT(int arg0, int arg1) {
        // Байткод инструкций: 4
        // Вызовы методов: org.lwjgl.opengl.EXTDrawBuffers2.glGetIntegerIndexedEXT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static void nglGetBooleanIndexedvEXT(int arg0, int arg1, long arg2) {
        // Байткод инструкций: 5
        // Вызовы методов: org.lwjgl.opengl.EXTDrawBuffers2.nglGetBooleanIndexedvEXT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glGetBooleanIndexedvEXT(int arg0, int arg1, java.nio.ByteBuffer arg2) {
        // Байткод инструкций: 5
        // Вызовы методов: org.lwjgl.opengl.EXTDrawBuffers2.glGetBooleanIndexedvEXT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static boolean glGetBooleanIndexedEXT(int arg0, int arg1) {
        // Байткод инструкций: 4
        // Вызовы методов: org.lwjgl.opengl.EXTDrawBuffers2.glGetBooleanIndexedEXT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static native void nglNamedProgramStringEXT(int arg0, int arg1, int arg2, int arg3, long arg4);

    public static void glNamedProgramStringEXT(int arg0, int arg1, int arg2, java.nio.ByteBuffer arg3) {
        // Байткод инструкций: 9
        // Вызовы методов: java.nio.ByteBuffer.remaining, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.opengl.EXTDirectStateAccess.nglNamedProgramStringEXT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static native void glNamedProgramLocalParameter4dEXT(int arg0, int arg1, int arg2, double arg3, double arg4, double arg5, double arg6);

    public static native void nglNamedProgramLocalParameter4dvEXT(int arg0, int arg1, int arg2, long arg3);

    public static void glNamedProgramLocalParameter4dvEXT(int arg0, int arg1, int arg2, java.nio.DoubleBuffer arg3) {
        // Байткод инструкций: 13
        // Вызовы методов: org.lwjgl.system.Checks.check, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.opengl.EXTDirectStateAccess.nglNamedProgramLocalParameter4dvEXT
        // Доступ к полям: org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static native void glNamedProgramLocalParameter4fEXT(int arg0, int arg1, int arg2, float arg3, float arg4, float arg5, float arg6);

    public static native void nglNamedProgramLocalParameter4fvEXT(int arg0, int arg1, int arg2, long arg3);

    public static void glNamedProgramLocalParameter4fvEXT(int arg0, int arg1, int arg2, java.nio.FloatBuffer arg3) {
        // Байткод инструкций: 13
        // Вызовы методов: org.lwjgl.system.Checks.check, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.opengl.EXTDirectStateAccess.nglNamedProgramLocalParameter4fvEXT
        // Доступ к полям: org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static native void nglGetNamedProgramLocalParameterdvEXT(int arg0, int arg1, int arg2, long arg3);

    public static void glGetNamedProgramLocalParameterdvEXT(int arg0, int arg1, int arg2, java.nio.DoubleBuffer arg3) {
        // Байткод инструкций: 13
        // Вызовы методов: org.lwjgl.system.Checks.check, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.opengl.EXTDirectStateAccess.nglGetNamedProgramLocalParameterdvEXT
        // Доступ к полям: org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static native void nglGetNamedProgramLocalParameterfvEXT(int arg0, int arg1, int arg2, long arg3);

    public static void glGetNamedProgramLocalParameterfvEXT(int arg0, int arg1, int arg2, java.nio.FloatBuffer arg3) {
        // Байткод инструкций: 13
        // Вызовы методов: org.lwjgl.system.Checks.check, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.opengl.EXTDirectStateAccess.nglGetNamedProgramLocalParameterfvEXT
        // Доступ к полям: org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static native void nglGetNamedProgramivEXT(int arg0, int arg1, int arg2, long arg3);

    public static void glGetNamedProgramivEXT(int arg0, int arg1, int arg2, java.nio.IntBuffer arg3) {
        // Байткод инструкций: 13
        // Вызовы методов: org.lwjgl.system.Checks.check, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.opengl.EXTDirectStateAccess.nglGetNamedProgramivEXT
        // Доступ к полям: org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static int glGetNamedProgramiEXT(int arg0, int arg1, int arg2) {
        // Байткод инструкций: 34
        // Вызовы методов: org.lwjgl.system.MemoryStack.stackGet, org.lwjgl.system.MemoryStack.getPointer, org.lwjgl.system.MemoryStack.callocInt, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.opengl.EXTDirectStateAccess.nglGetNamedProgramivEXT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static native void nglGetNamedProgramStringEXT(int arg0, int arg1, int arg2, long arg3);

    public static void glGetNamedProgramStringEXT(int arg0, int arg1, int arg2, java.nio.ByteBuffer arg3) {
        // Байткод инструкций: 18
        // Числовые константы: 34343
        // Вызовы методов: org.lwjgl.opengl.EXTDirectStateAccess.glGetNamedProgramiEXT, org.lwjgl.system.Checks.check, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.opengl.EXTDirectStateAccess.nglGetNamedProgramStringEXT
        // Доступ к полям: org.lwjgl.system.Checks.CHECKS, org.lwjgl.system.Checks.DEBUG
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static native void nglCompressedTextureImage3DEXT(int arg0, int arg1, int arg2, int arg3, int arg4, int arg5, int arg6, int arg7, int arg8, long arg9);

    public static void glCompressedTextureImage3DEXT(int arg0, int arg1, int arg2, int arg3, int arg4, int arg5, int arg6, int arg7, int arg8, long arg9) {
        // Байткод инструкций: 12
        // Вызовы методов: org.lwjgl.opengl.EXTDirectStateAccess.nglCompressedTextureImage3DEXT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glCompressedTextureImage3DEXT(int arg0, int arg1, int arg2, int arg3, int arg4, int arg5, int arg6, int arg7, java.nio.ByteBuffer arg8) {
        // Байткод инструкций: 14
        // Вызовы методов: org.lwjgl.system.Checks.remainingSafe, org.lwjgl.system.MemoryUtil.memAddressSafe, org.lwjgl.opengl.EXTDirectStateAccess.nglCompressedTextureImage3DEXT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static native void nglCompressedTextureImage2DEXT(int arg0, int arg1, int arg2, int arg3, int arg4, int arg5, int arg6, int arg7, long arg8);

    public static void glCompressedTextureImage2DEXT(int arg0, int arg1, int arg2, int arg3, int arg4, int arg5, int arg6, int arg7, long arg8) {
        // Байткод инструкций: 11
        // Вызовы методов: org.lwjgl.opengl.EXTDirectStateAccess.nglCompressedTextureImage2DEXT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glCompressedTextureImage2DEXT(int arg0, int arg1, int arg2, int arg3, int arg4, int arg5, int arg6, java.nio.ByteBuffer arg7) {
        // Байткод инструкций: 13
        // Вызовы методов: org.lwjgl.system.Checks.remainingSafe, org.lwjgl.system.MemoryUtil.memAddressSafe, org.lwjgl.opengl.EXTDirectStateAccess.nglCompressedTextureImage2DEXT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static native void nglCompressedTextureImage1DEXT(int arg0, int arg1, int arg2, int arg3, int arg4, int arg5, int arg6, long arg7);

    public static void glCompressedTextureImage1DEXT(int arg0, int arg1, int arg2, int arg3, int arg4, int arg5, int arg6, long arg7) {
        // Байткод инструкций: 10
        // Вызовы методов: org.lwjgl.opengl.EXTDirectStateAccess.nglCompressedTextureImage1DEXT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glCompressedTextureImage1DEXT(int arg0, int arg1, int arg2, int arg3, int arg4, int arg5, java.nio.ByteBuffer arg6) {
        // Байткод инструкций: 12
        // Вызовы методов: org.lwjgl.system.Checks.remainingSafe, org.lwjgl.system.MemoryUtil.memAddressSafe, org.lwjgl.opengl.EXTDirectStateAccess.nglCompressedTextureImage1DEXT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static native void nglCompressedTextureSubImage3DEXT(int arg0, int arg1, int arg2, int arg3, int arg4, int arg5, int arg6, int arg7, int arg8, int arg9, int arg10, long arg11);

    public static void glCompressedTextureSubImage3DEXT(int arg0, int arg1, int arg2, int arg3, int arg4, int arg5, int arg6, int arg7, int arg8, int arg9, int arg10, long arg11) {
        // Байткод инструкций: 14
        // Вызовы методов: org.lwjgl.opengl.EXTDirectStateAccess.nglCompressedTextureSubImage3DEXT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glCompressedTextureSubImage3DEXT(int arg0, int arg1, int arg2, int arg3, int arg4, int arg5, int arg6, int arg7, int arg8, int arg9, java.nio.ByteBuffer arg10) {
        // Байткод инструкций: 16
        // Вызовы методов: java.nio.ByteBuffer.remaining, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.opengl.EXTDirectStateAccess.nglCompressedTextureSubImage3DEXT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static native void nglCompressedTextureSubImage2DEXT(int arg0, int arg1, int arg2, int arg3, int arg4, int arg5, int arg6, int arg7, int arg8, long arg9);

    public static void glCompressedTextureSubImage2DEXT(int arg0, int arg1, int arg2, int arg3, int arg4, int arg5, int arg6, int arg7, int arg8, long arg9) {
        // Байткод инструкций: 12
        // Вызовы методов: org.lwjgl.opengl.EXTDirectStateAccess.nglCompressedTextureSubImage2DEXT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glCompressedTextureSubImage2DEXT(int arg0, int arg1, int arg2, int arg3, int arg4, int arg5, int arg6, int arg7, java.nio.ByteBuffer arg8) {
        // Байткод инструкций: 14
        // Вызовы методов: java.nio.ByteBuffer.remaining, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.opengl.EXTDirectStateAccess.nglCompressedTextureSubImage2DEXT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static native void nglCompressedTextureSubImage1DEXT(int arg0, int arg1, int arg2, int arg3, int arg4, int arg5, int arg6, long arg7);

    public static void glCompressedTextureSubImage1DEXT(int arg0, int arg1, int arg2, int arg3, int arg4, int arg5, int arg6, long arg7) {
        // Байткод инструкций: 10
        // Вызовы методов: org.lwjgl.opengl.EXTDirectStateAccess.nglCompressedTextureSubImage1DEXT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glCompressedTextureSubImage1DEXT(int arg0, int arg1, int arg2, int arg3, int arg4, int arg5, java.nio.ByteBuffer arg6) {
        // Байткод инструкций: 12
        // Вызовы методов: java.nio.ByteBuffer.remaining, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.opengl.EXTDirectStateAccess.nglCompressedTextureSubImage1DEXT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static native void nglGetCompressedTextureImageEXT(int arg0, int arg1, int arg2, long arg3);

    public static void glGetCompressedTextureImageEXT(int arg0, int arg1, int arg2, java.nio.ByteBuffer arg3) {
        // Байткод инструкций: 19
        // Числовые константы: 34464
        // Вызовы методов: org.lwjgl.opengl.EXTDirectStateAccess.glGetTextureLevelParameteriEXT, org.lwjgl.system.Checks.check, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.opengl.EXTDirectStateAccess.nglGetCompressedTextureImageEXT
        // Доступ к полям: org.lwjgl.system.Checks.CHECKS, org.lwjgl.system.Checks.DEBUG
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glGetCompressedTextureImageEXT(int arg0, int arg1, int arg2, long arg3) {
        // Байткод инструкций: 6
        // Вызовы методов: org.lwjgl.opengl.EXTDirectStateAccess.nglGetCompressedTextureImageEXT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static native void nglCompressedMultiTexImage3DEXT(int arg0, int arg1, int arg2, int arg3, int arg4, int arg5, int arg6, int arg7, int arg8, long arg9);

    public static void glCompressedMultiTexImage3DEXT(int arg0, int arg1, int arg2, int arg3, int arg4, int arg5, int arg6, int arg7, int arg8, long arg9) {
        // Байткод инструкций: 12
        // Вызовы методов: org.lwjgl.opengl.EXTDirectStateAccess.nglCompressedMultiTexImage3DEXT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glCompressedMultiTexImage3DEXT(int arg0, int arg1, int arg2, int arg3, int arg4, int arg5, int arg6, int arg7, java.nio.ByteBuffer arg8) {
        // Байткод инструкций: 14
        // Вызовы методов: org.lwjgl.system.Checks.remainingSafe, org.lwjgl.system.MemoryUtil.memAddressSafe, org.lwjgl.opengl.EXTDirectStateAccess.nglCompressedMultiTexImage3DEXT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static native void nglCompressedMultiTexImage2DEXT(int arg0, int arg1, int arg2, int arg3, int arg4, int arg5, int arg6, int arg7, long arg8);

    public static void glCompressedMultiTexImage2DEXT(int arg0, int arg1, int arg2, int arg3, int arg4, int arg5, int arg6, int arg7, long arg8) {
        // Байткод инструкций: 11
        // Вызовы методов: org.lwjgl.opengl.EXTDirectStateAccess.nglCompressedMultiTexImage2DEXT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glCompressedMultiTexImage2DEXT(int arg0, int arg1, int arg2, int arg3, int arg4, int arg5, int arg6, java.nio.ByteBuffer arg7) {
        // Байткод инструкций: 13
        // Вызовы методов: org.lwjgl.system.Checks.remainingSafe, org.lwjgl.system.MemoryUtil.memAddressSafe, org.lwjgl.opengl.EXTDirectStateAccess.nglCompressedMultiTexImage2DEXT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static native void nglCompressedMultiTexImage1DEXT(int arg0, int arg1, int arg2, int arg3, int arg4, int arg5, int arg6, long arg7);

    public static void glCompressedMultiTexImage1DEXT(int arg0, int arg1, int arg2, int arg3, int arg4, int arg5, int arg6, long arg7) {
        // Байткод инструкций: 10
        // Вызовы методов: org.lwjgl.opengl.EXTDirectStateAccess.nglCompressedMultiTexImage1DEXT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glCompressedMultiTexImage1DEXT(int arg0, int arg1, int arg2, int arg3, int arg4, int arg5, java.nio.ByteBuffer arg6) {
        // Байткод инструкций: 12
        // Вызовы методов: org.lwjgl.system.Checks.remainingSafe, org.lwjgl.system.MemoryUtil.memAddressSafe, org.lwjgl.opengl.EXTDirectStateAccess.nglCompressedMultiTexImage1DEXT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static native void nglCompressedMultiTexSubImage3DEXT(int arg0, int arg1, int arg2, int arg3, int arg4, int arg5, int arg6, int arg7, int arg8, int arg9, int arg10, long arg11);

    public static void glCompressedMultiTexSubImage3DEXT(int arg0, int arg1, int arg2, int arg3, int arg4, int arg5, int arg6, int arg7, int arg8, int arg9, int arg10, long arg11) {
        // Байткод инструкций: 14
        // Вызовы методов: org.lwjgl.opengl.EXTDirectStateAccess.nglCompressedMultiTexSubImage3DEXT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glCompressedMultiTexSubImage3DEXT(int arg0, int arg1, int arg2, int arg3, int arg4, int arg5, int arg6, int arg7, int arg8, int arg9, java.nio.ByteBuffer arg10) {
        // Байткод инструкций: 16
        // Вызовы методов: java.nio.ByteBuffer.remaining, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.opengl.EXTDirectStateAccess.nglCompressedMultiTexSubImage3DEXT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static native void nglCompressedMultiTexSubImage2DEXT(int arg0, int arg1, int arg2, int arg3, int arg4, int arg5, int arg6, int arg7, int arg8, long arg9);

    public static void glCompressedMultiTexSubImage2DEXT(int arg0, int arg1, int arg2, int arg3, int arg4, int arg5, int arg6, int arg7, int arg8, long arg9) {
        // Байткод инструкций: 12
        // Вызовы методов: org.lwjgl.opengl.EXTDirectStateAccess.nglCompressedMultiTexSubImage2DEXT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glCompressedMultiTexSubImage2DEXT(int arg0, int arg1, int arg2, int arg3, int arg4, int arg5, int arg6, int arg7, java.nio.ByteBuffer arg8) {
        // Байткод инструкций: 14
        // Вызовы методов: java.nio.ByteBuffer.remaining, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.opengl.EXTDirectStateAccess.nglCompressedMultiTexSubImage2DEXT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static native void nglCompressedMultiTexSubImage1DEXT(int arg0, int arg1, int arg2, int arg3, int arg4, int arg5, int arg6, long arg7);

    public static void glCompressedMultiTexSubImage1DEXT(int arg0, int arg1, int arg2, int arg3, int arg4, int arg5, int arg6, long arg7) {
        // Байткод инструкций: 10
        // Вызовы методов: org.lwjgl.opengl.EXTDirectStateAccess.nglCompressedMultiTexSubImage1DEXT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glCompressedMultiTexSubImage1DEXT(int arg0, int arg1, int arg2, int arg3, int arg4, int arg5, java.nio.ByteBuffer arg6) {
        // Байткод инструкций: 12
        // Вызовы методов: java.nio.ByteBuffer.remaining, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.opengl.EXTDirectStateAccess.nglCompressedMultiTexSubImage1DEXT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static native void nglGetCompressedMultiTexImageEXT(int arg0, int arg1, int arg2, long arg3);

    public static void glGetCompressedMultiTexImageEXT(int arg0, int arg1, int arg2, java.nio.ByteBuffer arg3) {
        // Байткод инструкций: 19
        // Числовые константы: 34464
        // Вызовы методов: org.lwjgl.opengl.EXTDirectStateAccess.glGetMultiTexLevelParameteriEXT, org.lwjgl.system.Checks.check, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.opengl.EXTDirectStateAccess.nglGetCompressedMultiTexImageEXT
        // Доступ к полям: org.lwjgl.system.Checks.CHECKS, org.lwjgl.system.Checks.DEBUG
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glGetCompressedMultiTexImageEXT(int arg0, int arg1, int arg2, long arg3) {
        // Байткод инструкций: 6
        // Вызовы методов: org.lwjgl.opengl.EXTDirectStateAccess.nglGetCompressedMultiTexImageEXT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static native void nglMatrixLoadTransposefEXT(int arg0, long arg1);

    public static void glMatrixLoadTransposefEXT(int arg0, java.nio.FloatBuffer arg1) {
        // Байткод инструкций: 11
        // Вызовы методов: org.lwjgl.system.Checks.check, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.opengl.EXTDirectStateAccess.nglMatrixLoadTransposefEXT
        // Доступ к полям: org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static native void nglMatrixLoadTransposedEXT(int arg0, long arg1);

    public static void glMatrixLoadTransposedEXT(int arg0, java.nio.DoubleBuffer arg1) {
        // Байткод инструкций: 11
        // Вызовы методов: org.lwjgl.system.Checks.check, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.opengl.EXTDirectStateAccess.nglMatrixLoadTransposedEXT
        // Доступ к полям: org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static native void nglMatrixMultTransposefEXT(int arg0, long arg1);

    public static void glMatrixMultTransposefEXT(int arg0, java.nio.FloatBuffer arg1) {
        // Байткод инструкций: 11
        // Вызовы методов: org.lwjgl.system.Checks.check, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.opengl.EXTDirectStateAccess.nglMatrixMultTransposefEXT
        // Доступ к полям: org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static native void nglMatrixMultTransposedEXT(int arg0, long arg1);

    public static void glMatrixMultTransposedEXT(int arg0, java.nio.DoubleBuffer arg1) {
        // Байткод инструкций: 11
        // Вызовы методов: org.lwjgl.system.Checks.check, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.opengl.EXTDirectStateAccess.nglMatrixMultTransposedEXT
        // Доступ к полям: org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static native void nglNamedBufferDataEXT(int arg0, long arg1, long arg2, int arg3);

    public static void glNamedBufferDataEXT(int arg0, long arg1, int arg2) {
        // Байткод инструкций: 6
        // Вызовы методов: org.lwjgl.opengl.EXTDirectStateAccess.nglNamedBufferDataEXT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glNamedBufferDataEXT(int arg0, java.nio.ByteBuffer arg1, int arg2) {
        // Байткод инструкций: 9
        // Вызовы методов: java.nio.ByteBuffer.remaining, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.opengl.EXTDirectStateAccess.nglNamedBufferDataEXT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glNamedBufferDataEXT(int arg0, java.nio.ShortBuffer arg1, int arg2) {
        // Байткод инструкций: 11
        // Вызовы методов: java.nio.ShortBuffer.remaining, java.lang.Integer.toUnsignedLong, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.opengl.EXTDirectStateAccess.nglNamedBufferDataEXT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glNamedBufferDataEXT(int arg0, java.nio.IntBuffer arg1, int arg2) {
        // Байткод инструкций: 11
        // Вызовы методов: java.nio.IntBuffer.remaining, java.lang.Integer.toUnsignedLong, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.opengl.EXTDirectStateAccess.nglNamedBufferDataEXT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glNamedBufferDataEXT(int arg0, java.nio.FloatBuffer arg1, int arg2) {
        // Байткод инструкций: 11
        // Вызовы методов: java.nio.FloatBuffer.remaining, java.lang.Integer.toUnsignedLong, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.opengl.EXTDirectStateAccess.nglNamedBufferDataEXT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glNamedBufferDataEXT(int arg0, java.nio.DoubleBuffer arg1, int arg2) {
        // Байткод инструкций: 11
        // Вызовы методов: java.nio.DoubleBuffer.remaining, java.lang.Integer.toUnsignedLong, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.opengl.EXTDirectStateAccess.nglNamedBufferDataEXT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static native void nglNamedBufferSubDataEXT(int arg0, long arg1, long arg2, long arg3);

    public static void glNamedBufferSubDataEXT(int arg0, long arg1, java.nio.ByteBuffer arg2) {
        // Байткод инструкций: 9
        // Вызовы методов: java.nio.ByteBuffer.remaining, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.opengl.EXTDirectStateAccess.nglNamedBufferSubDataEXT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glNamedBufferSubDataEXT(int arg0, long arg1, java.nio.ShortBuffer arg2) {
        // Байткод инструкций: 11
        // Вызовы методов: java.nio.ShortBuffer.remaining, java.lang.Integer.toUnsignedLong, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.opengl.EXTDirectStateAccess.nglNamedBufferSubDataEXT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glNamedBufferSubDataEXT(int arg0, long arg1, java.nio.IntBuffer arg2) {
        // Байткод инструкций: 11
        // Вызовы методов: java.nio.IntBuffer.remaining, java.lang.Integer.toUnsignedLong, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.opengl.EXTDirectStateAccess.nglNamedBufferSubDataEXT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glNamedBufferSubDataEXT(int arg0, long arg1, java.nio.FloatBuffer arg2) {
        // Байткод инструкций: 11
        // Вызовы методов: java.nio.FloatBuffer.remaining, java.lang.Integer.toUnsignedLong, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.opengl.EXTDirectStateAccess.nglNamedBufferSubDataEXT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glNamedBufferSubDataEXT(int arg0, long arg1, java.nio.DoubleBuffer arg2) {
        // Байткод инструкций: 11
        // Вызовы методов: java.nio.DoubleBuffer.remaining, java.lang.Integer.toUnsignedLong, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.opengl.EXTDirectStateAccess.nglNamedBufferSubDataEXT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static native long nglMapNamedBufferEXT(int arg0, int arg1);

    public static java.nio.ByteBuffer glMapNamedBufferEXT(int arg0, int arg1) {
        // Байткод инструкций: 10
        // Числовые константы: 34660
        // Вызовы методов: org.lwjgl.opengl.EXTDirectStateAccess.nglMapNamedBufferEXT, org.lwjgl.opengl.EXTDirectStateAccess.glGetNamedBufferParameteriEXT, org.lwjgl.system.MemoryUtil.memByteBufferSafe
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.nio.ByteBuffer glMapNamedBufferEXT(int arg0, int arg1, java.nio.ByteBuffer arg2) {
        // Байткод инструкций: 13
        // Числовые константы: 34660
        // Вызовы методов: org.lwjgl.opengl.EXTDirectStateAccess.nglMapNamedBufferEXT, org.lwjgl.opengl.EXTDirectStateAccess.glGetNamedBufferParameteriEXT, org.lwjgl.system.APIUtil.apiGetMappedBuffer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.nio.ByteBuffer glMapNamedBufferEXT(int arg0, int arg1, long arg2, java.nio.ByteBuffer arg3) {
        // Байткод инструкций: 10
        // Вызовы методов: org.lwjgl.opengl.EXTDirectStateAccess.nglMapNamedBufferEXT, org.lwjgl.system.APIUtil.apiGetMappedBuffer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static native boolean glUnmapNamedBufferEXT(int arg0);

    public static native void nglGetNamedBufferParameterivEXT(int arg0, int arg1, long arg2);

    public static void glGetNamedBufferParameterivEXT(int arg0, int arg1, java.nio.IntBuffer arg2) {
        // Байткод инструкций: 12
        // Вызовы методов: org.lwjgl.system.Checks.check, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.opengl.EXTDirectStateAccess.nglGetNamedBufferParameterivEXT
        // Доступ к полям: org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static int glGetNamedBufferParameteriEXT(int arg0, int arg1) {
        // Байткод инструкций: 33
        // Вызовы методов: org.lwjgl.system.MemoryStack.stackGet, org.lwjgl.system.MemoryStack.getPointer, org.lwjgl.system.MemoryStack.callocInt, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.opengl.EXTDirectStateAccess.nglGetNamedBufferParameterivEXT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static native void nglGetNamedBufferSubDataEXT(int arg0, long arg1, long arg2, long arg3);

    public static void glGetNamedBufferSubDataEXT(int arg0, long arg1, java.nio.ByteBuffer arg2) {
        // Байткод инструкций: 9
        // Вызовы методов: java.nio.ByteBuffer.remaining, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.opengl.EXTDirectStateAccess.nglGetNamedBufferSubDataEXT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glGetNamedBufferSubDataEXT(int arg0, long arg1, java.nio.ShortBuffer arg2) {
        // Байткод инструкций: 11
        // Вызовы методов: java.nio.ShortBuffer.remaining, java.lang.Integer.toUnsignedLong, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.opengl.EXTDirectStateAccess.nglGetNamedBufferSubDataEXT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glGetNamedBufferSubDataEXT(int arg0, long arg1, java.nio.IntBuffer arg2) {
        // Байткод инструкций: 11
        // Вызовы методов: java.nio.IntBuffer.remaining, java.lang.Integer.toUnsignedLong, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.opengl.EXTDirectStateAccess.nglGetNamedBufferSubDataEXT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glGetNamedBufferSubDataEXT(int arg0, long arg1, java.nio.FloatBuffer arg2) {
        // Байткод инструкций: 11
        // Вызовы методов: java.nio.FloatBuffer.remaining, java.lang.Integer.toUnsignedLong, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.opengl.EXTDirectStateAccess.nglGetNamedBufferSubDataEXT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glGetNamedBufferSubDataEXT(int arg0, long arg1, java.nio.DoubleBuffer arg2) {
        // Байткод инструкций: 11
        // Вызовы методов: java.nio.DoubleBuffer.remaining, java.lang.Integer.toUnsignedLong, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.opengl.EXTDirectStateAccess.nglGetNamedBufferSubDataEXT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static native void glProgramUniform1fEXT(int arg0, int arg1, float arg2);

    public static native void glProgramUniform2fEXT(int arg0, int arg1, float arg2, float arg3);

    public static native void glProgramUniform3fEXT(int arg0, int arg1, float arg2, float arg3, float arg4);

    public static native void glProgramUniform4fEXT(int arg0, int arg1, float arg2, float arg3, float arg4, float arg5);

    public static native void glProgramUniform1iEXT(int arg0, int arg1, int arg2);

    public static native void glProgramUniform2iEXT(int arg0, int arg1, int arg2, int arg3);

    public static native void glProgramUniform3iEXT(int arg0, int arg1, int arg2, int arg3, int arg4);

    public static native void glProgramUniform4iEXT(int arg0, int arg1, int arg2, int arg3, int arg4, int arg5);

    public static native void nglProgramUniform1fvEXT(int arg0, int arg1, int arg2, long arg3);

    public static void glProgramUniform1fvEXT(int arg0, int arg1, java.nio.FloatBuffer arg2) {
        // Байткод инструкций: 8
        // Вызовы методов: java.nio.FloatBuffer.remaining, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.opengl.EXTDirectStateAccess.nglProgramUniform1fvEXT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static native void nglProgramUniform2fvEXT(int arg0, int arg1, int arg2, long arg3);

    public static void glProgramUniform2fvEXT(int arg0, int arg1, java.nio.FloatBuffer arg2) {
        // Байткод инструкций: 10
        // Вызовы методов: java.nio.FloatBuffer.remaining, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.opengl.EXTDirectStateAccess.nglProgramUniform2fvEXT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static native void nglProgramUniform3fvEXT(int arg0, int arg1, int arg2, long arg3);

    public static void glProgramUniform3fvEXT(int arg0, int arg1, java.nio.FloatBuffer arg2) {
        // Байткод инструкций: 10
        // Вызовы методов: java.nio.FloatBuffer.remaining, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.opengl.EXTDirectStateAccess.nglProgramUniform3fvEXT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static native void nglProgramUniform4fvEXT(int arg0, int arg1, int arg2, long arg3);

    public static void glProgramUniform4fvEXT(int arg0, int arg1, java.nio.FloatBuffer arg2) {
        // Байткод инструкций: 10
        // Вызовы методов: java.nio.FloatBuffer.remaining, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.opengl.EXTDirectStateAccess.nglProgramUniform4fvEXT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static native void nglProgramUniform1ivEXT(int arg0, int arg1, int arg2, long arg3);

    public static void glProgramUniform1ivEXT(int arg0, int arg1, java.nio.IntBuffer arg2) {
        // Байткод инструкций: 8
        // Вызовы методов: java.nio.IntBuffer.remaining, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.opengl.EXTDirectStateAccess.nglProgramUniform1ivEXT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static native void nglProgramUniform2ivEXT(int arg0, int arg1, int arg2, long arg3);

    public static void glProgramUniform2ivEXT(int arg0, int arg1, java.nio.IntBuffer arg2) {
        // Байткод инструкций: 10
        // Вызовы методов: java.nio.IntBuffer.remaining, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.opengl.EXTDirectStateAccess.nglProgramUniform2ivEXT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static native void nglProgramUniform3ivEXT(int arg0, int arg1, int arg2, long arg3);

    public static void glProgramUniform3ivEXT(int arg0, int arg1, java.nio.IntBuffer arg2) {
        // Байткод инструкций: 10
        // Вызовы методов: java.nio.IntBuffer.remaining, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.opengl.EXTDirectStateAccess.nglProgramUniform3ivEXT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static native void nglProgramUniform4ivEXT(int arg0, int arg1, int arg2, long arg3);

    public static void glProgramUniform4ivEXT(int arg0, int arg1, java.nio.IntBuffer arg2) {
        // Байткод инструкций: 10
        // Вызовы методов: java.nio.IntBuffer.remaining, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.opengl.EXTDirectStateAccess.nglProgramUniform4ivEXT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static native void nglProgramUniformMatrix2fvEXT(int arg0, int arg1, int arg2, boolean arg3, long arg4);

    public static void glProgramUniformMatrix2fvEXT(int arg0, int arg1, boolean arg2, java.nio.FloatBuffer arg3) {
        // Байткод инструкций: 11
        // Вызовы методов: java.nio.FloatBuffer.remaining, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.opengl.EXTDirectStateAccess.nglProgramUniformMatrix2fvEXT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static native void nglProgramUniformMatrix3fvEXT(int arg0, int arg1, int arg2, boolean arg3, long arg4);

    public static void glProgramUniformMatrix3fvEXT(int arg0, int arg1, boolean arg2, java.nio.FloatBuffer arg3) {
        // Байткод инструкций: 11
        // Вызовы методов: java.nio.FloatBuffer.remaining, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.opengl.EXTDirectStateAccess.nglProgramUniformMatrix3fvEXT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static native void nglProgramUniformMatrix4fvEXT(int arg0, int arg1, int arg2, boolean arg3, long arg4);

    public static void glProgramUniformMatrix4fvEXT(int arg0, int arg1, boolean arg2, java.nio.FloatBuffer arg3) {
        // Байткод инструкций: 11
        // Вызовы методов: java.nio.FloatBuffer.remaining, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.opengl.EXTDirectStateAccess.nglProgramUniformMatrix4fvEXT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static native void nglProgramUniformMatrix2x3fvEXT(int arg0, int arg1, int arg2, boolean arg3, long arg4);

    public static void glProgramUniformMatrix2x3fvEXT(int arg0, int arg1, boolean arg2, java.nio.FloatBuffer arg3) {
        // Байткод инструкций: 11
        // Вызовы методов: java.nio.FloatBuffer.remaining, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.opengl.EXTDirectStateAccess.nglProgramUniformMatrix2x3fvEXT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static native void nglProgramUniformMatrix3x2fvEXT(int arg0, int arg1, int arg2, boolean arg3, long arg4);

    public static void glProgramUniformMatrix3x2fvEXT(int arg0, int arg1, boolean arg2, java.nio.FloatBuffer arg3) {
        // Байткод инструкций: 11
        // Вызовы методов: java.nio.FloatBuffer.remaining, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.opengl.EXTDirectStateAccess.nglProgramUniformMatrix3x2fvEXT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static native void nglProgramUniformMatrix2x4fvEXT(int arg0, int arg1, int arg2, boolean arg3, long arg4);

    public static void glProgramUniformMatrix2x4fvEXT(int arg0, int arg1, boolean arg2, java.nio.FloatBuffer arg3) {
        // Байткод инструкций: 11
        // Вызовы методов: java.nio.FloatBuffer.remaining, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.opengl.EXTDirectStateAccess.nglProgramUniformMatrix2x4fvEXT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static native void nglProgramUniformMatrix4x2fvEXT(int arg0, int arg1, int arg2, boolean arg3, long arg4);

    public static void glProgramUniformMatrix4x2fvEXT(int arg0, int arg1, boolean arg2, java.nio.FloatBuffer arg3) {
        // Байткод инструкций: 11
        // Вызовы методов: java.nio.FloatBuffer.remaining, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.opengl.EXTDirectStateAccess.nglProgramUniformMatrix4x2fvEXT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static native void nglProgramUniformMatrix3x4fvEXT(int arg0, int arg1, int arg2, boolean arg3, long arg4);

    public static void glProgramUniformMatrix3x4fvEXT(int arg0, int arg1, boolean arg2, java.nio.FloatBuffer arg3) {
        // Байткод инструкций: 11
        // Вызовы методов: java.nio.FloatBuffer.remaining, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.opengl.EXTDirectStateAccess.nglProgramUniformMatrix3x4fvEXT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static native void nglProgramUniformMatrix4x3fvEXT(int arg0, int arg1, int arg2, boolean arg3, long arg4);

    public static void glProgramUniformMatrix4x3fvEXT(int arg0, int arg1, boolean arg2, java.nio.FloatBuffer arg3) {
        // Байткод инструкций: 11
        // Вызовы методов: java.nio.FloatBuffer.remaining, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.opengl.EXTDirectStateAccess.nglProgramUniformMatrix4x3fvEXT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static native void glTextureBufferEXT(int arg0, int arg1, int arg2, int arg3);

    public static native void glMultiTexBufferEXT(int arg0, int arg1, int arg2, int arg3);

    public static native void nglTextureParameterIivEXT(int arg0, int arg1, int arg2, long arg3);

    public static void glTextureParameterIivEXT(int arg0, int arg1, int arg2, java.nio.IntBuffer arg3) {
        // Байткод инструкций: 13
        // Вызовы методов: org.lwjgl.system.Checks.check, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.opengl.EXTDirectStateAccess.nglTextureParameterIivEXT
        // Доступ к полям: org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static native void nglTextureParameterIuivEXT(int arg0, int arg1, int arg2, long arg3);

    public static void glTextureParameterIuivEXT(int arg0, int arg1, int arg2, java.nio.IntBuffer arg3) {
        // Байткод инструкций: 13
        // Вызовы методов: org.lwjgl.system.Checks.check, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.opengl.EXTDirectStateAccess.nglTextureParameterIuivEXT
        // Доступ к полям: org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static native void nglGetTextureParameterIivEXT(int arg0, int arg1, int arg2, long arg3);

    public static void glGetTextureParameterIivEXT(int arg0, int arg1, int arg2, java.nio.IntBuffer arg3) {
        // Байткод инструкций: 13
        // Вызовы методов: org.lwjgl.system.Checks.check, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.opengl.EXTDirectStateAccess.nglGetTextureParameterIivEXT
        // Доступ к полям: org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static int glGetTextureParameterIiEXT(int arg0, int arg1, int arg2) {
        // Байткод инструкций: 34
        // Вызовы методов: org.lwjgl.system.MemoryStack.stackGet, org.lwjgl.system.MemoryStack.getPointer, org.lwjgl.system.MemoryStack.callocInt, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.opengl.EXTDirectStateAccess.nglGetTextureParameterIivEXT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static native void nglGetTextureParameterIuivEXT(int arg0, int arg1, int arg2, long arg3);

    public static void glGetTextureParameterIuivEXT(int arg0, int arg1, int arg2, java.nio.IntBuffer arg3) {
        // Байткод инструкций: 13
        // Вызовы методов: org.lwjgl.system.Checks.check, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.opengl.EXTDirectStateAccess.nglGetTextureParameterIuivEXT
        // Доступ к полям: org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static int glGetTextureParameterIuiEXT(int arg0, int arg1, int arg2) {
        // Байткод инструкций: 34
        // Вызовы методов: org.lwjgl.system.MemoryStack.stackGet, org.lwjgl.system.MemoryStack.getPointer, org.lwjgl.system.MemoryStack.callocInt, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.opengl.EXTDirectStateAccess.nglGetTextureParameterIuivEXT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static native void nglMultiTexParameterIivEXT(int arg0, int arg1, int arg2, long arg3);

    public static void glMultiTexParameterIivEXT(int arg0, int arg1, int arg2, java.nio.IntBuffer arg3) {
        // Байткод инструкций: 13
        // Вызовы методов: org.lwjgl.system.Checks.check, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.opengl.EXTDirectStateAccess.nglMultiTexParameterIivEXT
        // Доступ к полям: org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static native void nglMultiTexParameterIuivEXT(int arg0, int arg1, int arg2, long arg3);

    public static void glMultiTexParameterIuivEXT(int arg0, int arg1, int arg2, java.nio.IntBuffer arg3) {
        // Байткод инструкций: 13
        // Вызовы методов: org.lwjgl.system.Checks.check, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.opengl.EXTDirectStateAccess.nglMultiTexParameterIuivEXT
        // Доступ к полям: org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static native void nglGetMultiTexParameterIivEXT(int arg0, int arg1, int arg2, long arg3);

    public static void glGetMultiTexParameterIivEXT(int arg0, int arg1, int arg2, java.nio.IntBuffer arg3) {
        // Байткод инструкций: 13
        // Вызовы методов: org.lwjgl.system.Checks.check, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.opengl.EXTDirectStateAccess.nglGetMultiTexParameterIivEXT
        // Доступ к полям: org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static int glGetMultiTexParameterIiEXT(int arg0, int arg1, int arg2) {
        // Байткод инструкций: 34
        // Вызовы методов: org.lwjgl.system.MemoryStack.stackGet, org.lwjgl.system.MemoryStack.getPointer, org.lwjgl.system.MemoryStack.callocInt, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.opengl.EXTDirectStateAccess.nglGetMultiTexParameterIivEXT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static native void nglGetMultiTexParameterIuivEXT(int arg0, int arg1, int arg2, long arg3);

    public static void glGetMultiTexParameterIuivEXT(int arg0, int arg1, int arg2, java.nio.IntBuffer arg3) {
        // Байткод инструкций: 13
        // Вызовы методов: org.lwjgl.system.Checks.check, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.opengl.EXTDirectStateAccess.nglGetMultiTexParameterIuivEXT
        // Доступ к полям: org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static int glGetMultiTexParameterIuiEXT(int arg0, int arg1, int arg2) {
        // Байткод инструкций: 34
        // Вызовы методов: org.lwjgl.system.MemoryStack.stackGet, org.lwjgl.system.MemoryStack.getPointer, org.lwjgl.system.MemoryStack.callocInt, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.opengl.EXTDirectStateAccess.nglGetMultiTexParameterIuivEXT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static native void glProgramUniform1uiEXT(int arg0, int arg1, int arg2);

    public static native void glProgramUniform2uiEXT(int arg0, int arg1, int arg2, int arg3);

    public static native void glProgramUniform3uiEXT(int arg0, int arg1, int arg2, int arg3, int arg4);

    public static native void glProgramUniform4uiEXT(int arg0, int arg1, int arg2, int arg3, int arg4, int arg5);

    public static native void nglProgramUniform1uivEXT(int arg0, int arg1, int arg2, long arg3);

    public static void glProgramUniform1uivEXT(int arg0, int arg1, java.nio.IntBuffer arg2) {
        // Байткод инструкций: 8
        // Вызовы методов: java.nio.IntBuffer.remaining, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.opengl.EXTDirectStateAccess.nglProgramUniform1uivEXT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static native void nglProgramUniform2uivEXT(int arg0, int arg1, int arg2, long arg3);

    public static void glProgramUniform2uivEXT(int arg0, int arg1, java.nio.IntBuffer arg2) {
        // Байткод инструкций: 10
        // Вызовы методов: java.nio.IntBuffer.remaining, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.opengl.EXTDirectStateAccess.nglProgramUniform2uivEXT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static native void nglProgramUniform3uivEXT(int arg0, int arg1, int arg2, long arg3);

    public static void glProgramUniform3uivEXT(int arg0, int arg1, java.nio.IntBuffer arg2) {
        // Байткод инструкций: 10
        // Вызовы методов: java.nio.IntBuffer.remaining, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.opengl.EXTDirectStateAccess.nglProgramUniform3uivEXT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static native void nglProgramUniform4uivEXT(int arg0, int arg1, int arg2, long arg3);

    public static void glProgramUniform4uivEXT(int arg0, int arg1, java.nio.IntBuffer arg2) {
        // Байткод инструкций: 10
        // Вызовы методов: java.nio.IntBuffer.remaining, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.opengl.EXTDirectStateAccess.nglProgramUniform4uivEXT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static native void nglNamedProgramLocalParameters4fvEXT(int arg0, int arg1, int arg2, int arg3, long arg4);

    public static void glNamedProgramLocalParameters4fvEXT(int arg0, int arg1, int arg2, java.nio.FloatBuffer arg3) {
        // Байткод инструкций: 11
        // Вызовы методов: java.nio.FloatBuffer.remaining, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.opengl.EXTDirectStateAccess.nglNamedProgramLocalParameters4fvEXT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static native void glNamedProgramLocalParameterI4iEXT(int arg0, int arg1, int arg2, int arg3, int arg4, int arg5, int arg6);

    public static native void nglNamedProgramLocalParameterI4ivEXT(int arg0, int arg1, int arg2, long arg3);

    public static void glNamedProgramLocalParameterI4ivEXT(int arg0, int arg1, int arg2, java.nio.IntBuffer arg3) {
        // Байткод инструкций: 13
        // Вызовы методов: org.lwjgl.system.Checks.check, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.opengl.EXTDirectStateAccess.nglNamedProgramLocalParameterI4ivEXT
        // Доступ к полям: org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static native void nglNamedProgramLocalParametersI4ivEXT(int arg0, int arg1, int arg2, int arg3, long arg4);

    public static void glNamedProgramLocalParametersI4ivEXT(int arg0, int arg1, int arg2, java.nio.IntBuffer arg3) {
        // Байткод инструкций: 11
        // Вызовы методов: java.nio.IntBuffer.remaining, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.opengl.EXTDirectStateAccess.nglNamedProgramLocalParametersI4ivEXT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static native void glNamedProgramLocalParameterI4uiEXT(int arg0, int arg1, int arg2, int arg3, int arg4, int arg5, int arg6);

    public static native void nglNamedProgramLocalParameterI4uivEXT(int arg0, int arg1, int arg2, long arg3);

    public static void glNamedProgramLocalParameterI4uivEXT(int arg0, int arg1, int arg2, java.nio.IntBuffer arg3) {
        // Байткод инструкций: 13
        // Вызовы методов: org.lwjgl.system.Checks.check, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.opengl.EXTDirectStateAccess.nglNamedProgramLocalParameterI4uivEXT
        // Доступ к полям: org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static native void nglNamedProgramLocalParametersI4uivEXT(int arg0, int arg1, int arg2, int arg3, long arg4);

    public static void glNamedProgramLocalParametersI4uivEXT(int arg0, int arg1, int arg2, java.nio.IntBuffer arg3) {
        // Байткод инструкций: 11
        // Вызовы методов: java.nio.IntBuffer.remaining, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.opengl.EXTDirectStateAccess.nglNamedProgramLocalParametersI4uivEXT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static native void nglGetNamedProgramLocalParameterIivEXT(int arg0, int arg1, int arg2, long arg3);

    public static void glGetNamedProgramLocalParameterIivEXT(int arg0, int arg1, int arg2, java.nio.IntBuffer arg3) {
        // Байткод инструкций: 13
        // Вызовы методов: org.lwjgl.system.Checks.check, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.opengl.EXTDirectStateAccess.nglGetNamedProgramLocalParameterIivEXT
        // Доступ к полям: org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static native void nglGetNamedProgramLocalParameterIuivEXT(int arg0, int arg1, int arg2, long arg3);

    public static void glGetNamedProgramLocalParameterIuivEXT(int arg0, int arg1, int arg2, java.nio.IntBuffer arg3) {
        // Байткод инструкций: 13
        // Вызовы методов: org.lwjgl.system.Checks.check, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.opengl.EXTDirectStateAccess.nglGetNamedProgramLocalParameterIuivEXT
        // Доступ к полям: org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static native void glNamedRenderbufferStorageEXT(int arg0, int arg1, int arg2, int arg3);

    public static native void nglGetNamedRenderbufferParameterivEXT(int arg0, int arg1, long arg2);

    public static void glGetNamedRenderbufferParameterivEXT(int arg0, int arg1, java.nio.IntBuffer arg2) {
        // Байткод инструкций: 12
        // Вызовы методов: org.lwjgl.system.Checks.check, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.opengl.EXTDirectStateAccess.nglGetNamedRenderbufferParameterivEXT
        // Доступ к полям: org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static int glGetNamedRenderbufferParameteriEXT(int arg0, int arg1) {
        // Байткод инструкций: 33
        // Вызовы методов: org.lwjgl.system.MemoryStack.stackGet, org.lwjgl.system.MemoryStack.getPointer, org.lwjgl.system.MemoryStack.callocInt, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.opengl.EXTDirectStateAccess.nglGetNamedRenderbufferParameterivEXT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static native void glNamedRenderbufferStorageMultisampleEXT(int arg0, int arg1, int arg2, int arg3, int arg4);

    public static native void glNamedRenderbufferStorageMultisampleCoverageEXT(int arg0, int arg1, int arg2, int arg3, int arg4, int arg5);

    public static native int glCheckNamedFramebufferStatusEXT(int arg0, int arg1);

    public static native void glNamedFramebufferTexture1DEXT(int arg0, int arg1, int arg2, int arg3, int arg4);

    public static native void glNamedFramebufferTexture2DEXT(int arg0, int arg1, int arg2, int arg3, int arg4);

    public static native void glNamedFramebufferTexture3DEXT(int arg0, int arg1, int arg2, int arg3, int arg4, int arg5);

    public static native void glNamedFramebufferRenderbufferEXT(int arg0, int arg1, int arg2, int arg3);

    public static native void nglGetNamedFramebufferAttachmentParameterivEXT(int arg0, int arg1, int arg2, long arg3);

    public static void glGetNamedFramebufferAttachmentParameterivEXT(int arg0, int arg1, int arg2, java.nio.IntBuffer arg3) {
        // Байткод инструкций: 13
        // Вызовы методов: org.lwjgl.system.Checks.check, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.opengl.EXTDirectStateAccess.nglGetNamedFramebufferAttachmentParameterivEXT
        // Доступ к полям: org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static int glGetNamedFramebufferAttachmentParameteriEXT(int arg0, int arg1, int arg2) {
        // Байткод инструкций: 34
        // Вызовы методов: org.lwjgl.system.MemoryStack.stackGet, org.lwjgl.system.MemoryStack.getPointer, org.lwjgl.system.MemoryStack.callocInt, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.opengl.EXTDirectStateAccess.nglGetNamedFramebufferAttachmentParameterivEXT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static native void glGenerateTextureMipmapEXT(int arg0, int arg1);

    public static native void glGenerateMultiTexMipmapEXT(int arg0, int arg1);

    public static native void glFramebufferDrawBufferEXT(int arg0, int arg1);

    public static native void nglFramebufferDrawBuffersEXT(int arg0, int arg1, long arg2);

    public static void glFramebufferDrawBuffersEXT(int arg0, java.nio.IntBuffer arg1) {
        // Байткод инструкций: 7
        // Вызовы методов: java.nio.IntBuffer.remaining, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.opengl.EXTDirectStateAccess.nglFramebufferDrawBuffersEXT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static native void glFramebufferReadBufferEXT(int arg0, int arg1);

    public static native void nglGetFramebufferParameterivEXT(int arg0, int arg1, long arg2);

    public static void glGetFramebufferParameterivEXT(int arg0, int arg1, java.nio.IntBuffer arg2) {
        // Байткод инструкций: 12
        // Вызовы методов: org.lwjgl.system.Checks.check, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.opengl.EXTDirectStateAccess.nglGetFramebufferParameterivEXT
        // Доступ к полям: org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static int glGetFramebufferParameteriEXT(int arg0, int arg1) {
        // Байткод инструкций: 33
        // Вызовы методов: org.lwjgl.system.MemoryStack.stackGet, org.lwjgl.system.MemoryStack.getPointer, org.lwjgl.system.MemoryStack.callocInt, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.opengl.EXTDirectStateAccess.nglGetFramebufferParameterivEXT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static native void glNamedCopyBufferSubDataEXT(int arg0, int arg1, long arg2, long arg3, long arg4);

    public static native void glNamedFramebufferTextureEXT(int arg0, int arg1, int arg2, int arg3);

    public static native void glNamedFramebufferTextureLayerEXT(int arg0, int arg1, int arg2, int arg3, int arg4);

    public static native void glNamedFramebufferTextureFaceEXT(int arg0, int arg1, int arg2, int arg3, int arg4);

    public static native void glTextureRenderbufferEXT(int arg0, int arg1, int arg2);

    public static native void glMultiTexRenderbufferEXT(int arg0, int arg1, int arg2);

    public static native void glVertexArrayVertexOffsetEXT(int arg0, int arg1, int arg2, int arg3, int arg4, long arg5);

    public static native void glVertexArrayColorOffsetEXT(int arg0, int arg1, int arg2, int arg3, int arg4, long arg5);

    public static native void glVertexArrayEdgeFlagOffsetEXT(int arg0, int arg1, int arg2, long arg3);

    public static native void glVertexArrayIndexOffsetEXT(int arg0, int arg1, int arg2, int arg3, long arg4);

    public static native void glVertexArrayNormalOffsetEXT(int arg0, int arg1, int arg2, int arg3, long arg4);

    public static native void glVertexArrayTexCoordOffsetEXT(int arg0, int arg1, int arg2, int arg3, int arg4, long arg5);

    public static native void glVertexArrayMultiTexCoordOffsetEXT(int arg0, int arg1, int arg2, int arg3, int arg4, int arg5, long arg6);

    public static native void glVertexArrayFogCoordOffsetEXT(int arg0, int arg1, int arg2, int arg3, long arg4);

    public static native void glVertexArraySecondaryColorOffsetEXT(int arg0, int arg1, int arg2, int arg3, int arg4, long arg5);

    public static native void glVertexArrayVertexAttribOffsetEXT(int arg0, int arg1, int arg2, int arg3, int arg4, boolean arg5, int arg6, long arg7);

    public static native void glVertexArrayVertexAttribIOffsetEXT(int arg0, int arg1, int arg2, int arg3, int arg4, int arg5, long arg6);

    public static native void glEnableVertexArrayEXT(int arg0, int arg1);

    public static native void glDisableVertexArrayEXT(int arg0, int arg1);

    public static native void glEnableVertexArrayAttribEXT(int arg0, int arg1);

    public static native void glDisableVertexArrayAttribEXT(int arg0, int arg1);

    public static native void nglGetVertexArrayIntegervEXT(int arg0, int arg1, long arg2);

    public static void glGetVertexArrayIntegervEXT(int arg0, int arg1, java.nio.IntBuffer arg2) {
        // Байткод инструкций: 12
        // Вызовы методов: org.lwjgl.system.Checks.check, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.opengl.EXTDirectStateAccess.nglGetVertexArrayIntegervEXT
        // Доступ к полям: org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static int glGetVertexArrayIntegerEXT(int arg0, int arg1) {
        // Байткод инструкций: 33
        // Вызовы методов: org.lwjgl.system.MemoryStack.stackGet, org.lwjgl.system.MemoryStack.getPointer, org.lwjgl.system.MemoryStack.callocInt, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.opengl.EXTDirectStateAccess.nglGetVertexArrayIntegervEXT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static native void nglGetVertexArrayPointervEXT(int arg0, int arg1, long arg2);

    public static void glGetVertexArrayPointervEXT(int arg0, int arg1, org.lwjgl.PointerBuffer arg2) {
        // Байткод инструкций: 12
        // Вызовы методов: org.lwjgl.system.Checks.check, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.opengl.EXTDirectStateAccess.nglGetVertexArrayPointervEXT
        // Доступ к полям: org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static long glGetVertexArrayPointerEXT(int arg0, int arg1) {
        // Байткод инструкций: 33
        // Вызовы методов: org.lwjgl.system.MemoryStack.stackGet, org.lwjgl.system.MemoryStack.getPointer, org.lwjgl.system.MemoryStack.callocPointer, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.opengl.EXTDirectStateAccess.nglGetVertexArrayPointervEXT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public static native void nglGetVertexArrayIntegeri_vEXT(int arg0, int arg1, int arg2, long arg3);

    public static void glGetVertexArrayIntegeri_vEXT(int arg0, int arg1, int arg2, java.nio.IntBuffer arg3) {
        // Байткод инструкций: 13
        // Вызовы методов: org.lwjgl.system.Checks.check, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.opengl.EXTDirectStateAccess.nglGetVertexArrayIntegeri_vEXT
        // Доступ к полям: org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static int glGetVertexArrayIntegeriEXT(int arg0, int arg1, int arg2) {
        // Байткод инструкций: 34
        // Вызовы методов: org.lwjgl.system.MemoryStack.stackGet, org.lwjgl.system.MemoryStack.getPointer, org.lwjgl.system.MemoryStack.callocInt, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.opengl.EXTDirectStateAccess.nglGetVertexArrayIntegeri_vEXT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static native void nglGetVertexArrayPointeri_vEXT(int arg0, int arg1, int arg2, long arg3);

    public static void glGetVertexArrayPointeri_vEXT(int arg0, int arg1, int arg2, org.lwjgl.PointerBuffer arg3) {
        // Байткод инструкций: 13
        // Вызовы методов: org.lwjgl.system.Checks.check, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.opengl.EXTDirectStateAccess.nglGetVertexArrayPointeri_vEXT
        // Доступ к полям: org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static long glGetVertexArrayPointeriEXT(int arg0, int arg1, int arg2) {
        // Байткод инструкций: 34
        // Вызовы методов: org.lwjgl.system.MemoryStack.stackGet, org.lwjgl.system.MemoryStack.getPointer, org.lwjgl.system.MemoryStack.callocPointer, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.opengl.EXTDirectStateAccess.nglGetVertexArrayPointeri_vEXT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public static native long nglMapNamedBufferRangeEXT(int arg0, long arg1, long arg2, int arg3);

    public static java.nio.ByteBuffer glMapNamedBufferRangeEXT(int arg0, long arg1, long arg2, int arg3) {
        // Байткод инструкций: 11
        // Вызовы методов: org.lwjgl.opengl.EXTDirectStateAccess.nglMapNamedBufferRangeEXT, org.lwjgl.system.MemoryUtil.memByteBufferSafe
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.nio.ByteBuffer glMapNamedBufferRangeEXT(int arg0, long arg1, long arg2, int arg3, java.nio.ByteBuffer arg4) {
        // Байткод инструкций: 12
        // Вызовы методов: org.lwjgl.opengl.EXTDirectStateAccess.nglMapNamedBufferRangeEXT, org.lwjgl.system.APIUtil.apiGetMappedBuffer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static native void glFlushMappedNamedBufferRangeEXT(int arg0, long arg1, long arg2);

    public static void glMatrixLoadfEXT(int arg0, float[] arg1) {
        // Байткод инструкций: 17
        // Вызовы методов: org.lwjgl.opengl.GL.getICD, org.lwjgl.system.Checks.check, org.lwjgl.system.JNI.callPV
        // Доступ к полям: org.lwjgl.opengl.GLCapabilities.glMatrixLoadfEXT, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glMatrixLoaddEXT(int arg0, double[] arg1) {
        // Байткод инструкций: 17
        // Вызовы методов: org.lwjgl.opengl.GL.getICD, org.lwjgl.system.Checks.check, org.lwjgl.system.JNI.callPV
        // Доступ к полям: org.lwjgl.opengl.GLCapabilities.glMatrixLoaddEXT, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glMatrixMultfEXT(int arg0, float[] arg1) {
        // Байткод инструкций: 17
        // Вызовы методов: org.lwjgl.opengl.GL.getICD, org.lwjgl.system.Checks.check, org.lwjgl.system.JNI.callPV
        // Доступ к полям: org.lwjgl.opengl.GLCapabilities.glMatrixMultfEXT, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glMatrixMultdEXT(int arg0, double[] arg1) {
        // Байткод инструкций: 17
        // Вызовы методов: org.lwjgl.opengl.GL.getICD, org.lwjgl.system.Checks.check, org.lwjgl.system.JNI.callPV
        // Доступ к полям: org.lwjgl.opengl.GLCapabilities.glMatrixMultdEXT, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glTextureParameterivEXT(int arg0, int arg1, int arg2, int[] arg3) {
        // Байткод инструкций: 19
        // Вызовы методов: org.lwjgl.opengl.GL.getICD, org.lwjgl.system.Checks.check, org.lwjgl.system.JNI.callPV
        // Доступ к полям: org.lwjgl.opengl.GLCapabilities.glTextureParameterivEXT, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glTextureParameterfvEXT(int arg0, int arg1, int arg2, float[] arg3) {
        // Байткод инструкций: 19
        // Вызовы методов: org.lwjgl.opengl.GL.getICD, org.lwjgl.system.Checks.check, org.lwjgl.system.JNI.callPV
        // Доступ к полям: org.lwjgl.opengl.GLCapabilities.glTextureParameterfvEXT, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glTextureImage1DEXT(int arg0, int arg1, int arg2, int arg3, int arg4, int arg5, int arg6, int arg7, short[] arg8) {
        // Байткод инструкций: 21
        // Вызовы методов: org.lwjgl.opengl.GL.getICD, org.lwjgl.system.Checks.check, org.lwjgl.system.JNI.callPV
        // Доступ к полям: org.lwjgl.opengl.GLCapabilities.glTextureImage1DEXT, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glTextureImage1DEXT(int arg0, int arg1, int arg2, int arg3, int arg4, int arg5, int arg6, int arg7, int[] arg8) {
        // Байткод инструкций: 21
        // Вызовы методов: org.lwjgl.opengl.GL.getICD, org.lwjgl.system.Checks.check, org.lwjgl.system.JNI.callPV
        // Доступ к полям: org.lwjgl.opengl.GLCapabilities.glTextureImage1DEXT, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glTextureImage1DEXT(int arg0, int arg1, int arg2, int arg3, int arg4, int arg5, int arg6, int arg7, float[] arg8) {
        // Байткод инструкций: 21
        // Вызовы методов: org.lwjgl.opengl.GL.getICD, org.lwjgl.system.Checks.check, org.lwjgl.system.JNI.callPV
        // Доступ к полям: org.lwjgl.opengl.GLCapabilities.glTextureImage1DEXT, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glTextureImage1DEXT(int arg0, int arg1, int arg2, int arg3, int arg4, int arg5, int arg6, int arg7, double[] arg8) {
        // Байткод инструкций: 21
        // Вызовы методов: org.lwjgl.opengl.GL.getICD, org.lwjgl.system.Checks.check, org.lwjgl.system.JNI.callPV
        // Доступ к полям: org.lwjgl.opengl.GLCapabilities.glTextureImage1DEXT, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glTextureImage2DEXT(int arg0, int arg1, int arg2, int arg3, int arg4, int arg5, int arg6, int arg7, int arg8, short[] arg9) {
        // Байткод инструкций: 22
        // Вызовы методов: org.lwjgl.opengl.GL.getICD, org.lwjgl.system.Checks.check, org.lwjgl.system.JNI.callPV
        // Доступ к полям: org.lwjgl.opengl.GLCapabilities.glTextureImage2DEXT, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glTextureImage2DEXT(int arg0, int arg1, int arg2, int arg3, int arg4, int arg5, int arg6, int arg7, int arg8, int[] arg9) {
        // Байткод инструкций: 22
        // Вызовы методов: org.lwjgl.opengl.GL.getICD, org.lwjgl.system.Checks.check, org.lwjgl.system.JNI.callPV
        // Доступ к полям: org.lwjgl.opengl.GLCapabilities.glTextureImage2DEXT, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glTextureImage2DEXT(int arg0, int arg1, int arg2, int arg3, int arg4, int arg5, int arg6, int arg7, int arg8, float[] arg9) {
        // Байткод инструкций: 22
        // Вызовы методов: org.lwjgl.opengl.GL.getICD, org.lwjgl.system.Checks.check, org.lwjgl.system.JNI.callPV
        // Доступ к полям: org.lwjgl.opengl.GLCapabilities.glTextureImage2DEXT, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glTextureImage2DEXT(int arg0, int arg1, int arg2, int arg3, int arg4, int arg5, int arg6, int arg7, int arg8, double[] arg9) {
        // Байткод инструкций: 22
        // Вызовы методов: org.lwjgl.opengl.GL.getICD, org.lwjgl.system.Checks.check, org.lwjgl.system.JNI.callPV
        // Доступ к полям: org.lwjgl.opengl.GLCapabilities.glTextureImage2DEXT, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glTextureSubImage1DEXT(int arg0, int arg1, int arg2, int arg3, int arg4, int arg5, int arg6, short[] arg7) {
        // Байткод инструкций: 20
        // Вызовы методов: org.lwjgl.opengl.GL.getICD, org.lwjgl.system.Checks.check, org.lwjgl.system.JNI.callPV
        // Доступ к полям: org.lwjgl.opengl.GLCapabilities.glTextureSubImage1DEXT, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glTextureSubImage1DEXT(int arg0, int arg1, int arg2, int arg3, int arg4, int arg5, int arg6, int[] arg7) {
        // Байткод инструкций: 20
        // Вызовы методов: org.lwjgl.opengl.GL.getICD, org.lwjgl.system.Checks.check, org.lwjgl.system.JNI.callPV
        // Доступ к полям: org.lwjgl.opengl.GLCapabilities.glTextureSubImage1DEXT, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glTextureSubImage1DEXT(int arg0, int arg1, int arg2, int arg3, int arg4, int arg5, int arg6, float[] arg7) {
        // Байткод инструкций: 20
        // Вызовы методов: org.lwjgl.opengl.GL.getICD, org.lwjgl.system.Checks.check, org.lwjgl.system.JNI.callPV
        // Доступ к полям: org.lwjgl.opengl.GLCapabilities.glTextureSubImage1DEXT, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glTextureSubImage1DEXT(int arg0, int arg1, int arg2, int arg3, int arg4, int arg5, int arg6, double[] arg7) {
        // Байткод инструкций: 20
        // Вызовы методов: org.lwjgl.opengl.GL.getICD, org.lwjgl.system.Checks.check, org.lwjgl.system.JNI.callPV
        // Доступ к полям: org.lwjgl.opengl.GLCapabilities.glTextureSubImage1DEXT, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glTextureSubImage2DEXT(int arg0, int arg1, int arg2, int arg3, int arg4, int arg5, int arg6, int arg7, int arg8, short[] arg9) {
        // Байткод инструкций: 22
        // Вызовы методов: org.lwjgl.opengl.GL.getICD, org.lwjgl.system.Checks.check, org.lwjgl.system.JNI.callPV
        // Доступ к полям: org.lwjgl.opengl.GLCapabilities.glTextureSubImage2DEXT, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glTextureSubImage2DEXT(int arg0, int arg1, int arg2, int arg3, int arg4, int arg5, int arg6, int arg7, int arg8, int[] arg9) {
        // Байткод инструкций: 22
        // Вызовы методов: org.lwjgl.opengl.GL.getICD, org.lwjgl.system.Checks.check, org.lwjgl.system.JNI.callPV
        // Доступ к полям: org.lwjgl.opengl.GLCapabilities.glTextureSubImage2DEXT, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glTextureSubImage2DEXT(int arg0, int arg1, int arg2, int arg3, int arg4, int arg5, int arg6, int arg7, int arg8, float[] arg9) {
        // Байткод инструкций: 22
        // Вызовы методов: org.lwjgl.opengl.GL.getICD, org.lwjgl.system.Checks.check, org.lwjgl.system.JNI.callPV
        // Доступ к полям: org.lwjgl.opengl.GLCapabilities.glTextureSubImage2DEXT, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glTextureSubImage2DEXT(int arg0, int arg1, int arg2, int arg3, int arg4, int arg5, int arg6, int arg7, int arg8, double[] arg9) {
        // Байткод инструкций: 22
        // Вызовы методов: org.lwjgl.opengl.GL.getICD, org.lwjgl.system.Checks.check, org.lwjgl.system.JNI.callPV
        // Доступ к полям: org.lwjgl.opengl.GLCapabilities.glTextureSubImage2DEXT, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glGetTextureImageEXT(int arg0, int arg1, int arg2, int arg3, int arg4, short[] arg5) {
        // Байткод инструкций: 18
        // Вызовы методов: org.lwjgl.opengl.GL.getICD, org.lwjgl.system.Checks.check, org.lwjgl.system.JNI.callPV
        // Доступ к полям: org.lwjgl.opengl.GLCapabilities.glGetTextureImageEXT, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glGetTextureImageEXT(int arg0, int arg1, int arg2, int arg3, int arg4, int[] arg5) {
        // Байткод инструкций: 18
        // Вызовы методов: org.lwjgl.opengl.GL.getICD, org.lwjgl.system.Checks.check, org.lwjgl.system.JNI.callPV
        // Доступ к полям: org.lwjgl.opengl.GLCapabilities.glGetTextureImageEXT, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glGetTextureImageEXT(int arg0, int arg1, int arg2, int arg3, int arg4, float[] arg5) {
        // Байткод инструкций: 18
        // Вызовы методов: org.lwjgl.opengl.GL.getICD, org.lwjgl.system.Checks.check, org.lwjgl.system.JNI.callPV
        // Доступ к полям: org.lwjgl.opengl.GLCapabilities.glGetTextureImageEXT, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glGetTextureImageEXT(int arg0, int arg1, int arg2, int arg3, int arg4, double[] arg5) {
        // Байткод инструкций: 18
        // Вызовы методов: org.lwjgl.opengl.GL.getICD, org.lwjgl.system.Checks.check, org.lwjgl.system.JNI.callPV
        // Доступ к полям: org.lwjgl.opengl.GLCapabilities.glGetTextureImageEXT, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glGetTextureParameterfvEXT(int arg0, int arg1, int arg2, float[] arg3) {
        // Байткод инструкций: 19
        // Вызовы методов: org.lwjgl.opengl.GL.getICD, org.lwjgl.system.Checks.check, org.lwjgl.system.JNI.callPV
        // Доступ к полям: org.lwjgl.opengl.GLCapabilities.glGetTextureParameterfvEXT, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glGetTextureParameterivEXT(int arg0, int arg1, int arg2, int[] arg3) {
        // Байткод инструкций: 19
        // Вызовы методов: org.lwjgl.opengl.GL.getICD, org.lwjgl.system.Checks.check, org.lwjgl.system.JNI.callPV
        // Доступ к полям: org.lwjgl.opengl.GLCapabilities.glGetTextureParameterivEXT, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glGetTextureLevelParameterfvEXT(int arg0, int arg1, int arg2, int arg3, float[] arg4) {
        // Байткод инструкций: 20
        // Вызовы методов: org.lwjgl.opengl.GL.getICD, org.lwjgl.system.Checks.check, org.lwjgl.system.JNI.callPV
        // Доступ к полям: org.lwjgl.opengl.GLCapabilities.glGetTextureLevelParameterfvEXT, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glGetTextureLevelParameterivEXT(int arg0, int arg1, int arg2, int arg3, int[] arg4) {
        // Байткод инструкций: 20
        // Вызовы методов: org.lwjgl.opengl.GL.getICD, org.lwjgl.system.Checks.check, org.lwjgl.system.JNI.callPV
        // Доступ к полям: org.lwjgl.opengl.GLCapabilities.glGetTextureLevelParameterivEXT, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glTextureImage3DEXT(int arg0, int arg1, int arg2, int arg3, int arg4, int arg5, int arg6, int arg7, int arg8, int arg9, short[] arg10) {
        // Байткод инструкций: 23
        // Вызовы методов: org.lwjgl.opengl.GL.getICD, org.lwjgl.system.Checks.check, org.lwjgl.system.JNI.callPV
        // Доступ к полям: org.lwjgl.opengl.GLCapabilities.glTextureImage3DEXT, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glTextureImage3DEXT(int arg0, int arg1, int arg2, int arg3, int arg4, int arg5, int arg6, int arg7, int arg8, int arg9, int[] arg10) {
        // Байткод инструкций: 23
        // Вызовы методов: org.lwjgl.opengl.GL.getICD, org.lwjgl.system.Checks.check, org.lwjgl.system.JNI.callPV
        // Доступ к полям: org.lwjgl.opengl.GLCapabilities.glTextureImage3DEXT, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glTextureImage3DEXT(int arg0, int arg1, int arg2, int arg3, int arg4, int arg5, int arg6, int arg7, int arg8, int arg9, float[] arg10) {
        // Байткод инструкций: 23
        // Вызовы методов: org.lwjgl.opengl.GL.getICD, org.lwjgl.system.Checks.check, org.lwjgl.system.JNI.callPV
        // Доступ к полям: org.lwjgl.opengl.GLCapabilities.glTextureImage3DEXT, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glTextureImage3DEXT(int arg0, int arg1, int arg2, int arg3, int arg4, int arg5, int arg6, int arg7, int arg8, int arg9, double[] arg10) {
        // Байткод инструкций: 23
        // Вызовы методов: org.lwjgl.opengl.GL.getICD, org.lwjgl.system.Checks.check, org.lwjgl.system.JNI.callPV
        // Доступ к полям: org.lwjgl.opengl.GLCapabilities.glTextureImage3DEXT, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glTextureSubImage3DEXT(int arg0, int arg1, int arg2, int arg3, int arg4, int arg5, int arg6, int arg7, int arg8, int arg9, int arg10, short[] arg11) {
        // Байткод инструкций: 24
        // Вызовы методов: org.lwjgl.opengl.GL.getICD, org.lwjgl.system.Checks.check, org.lwjgl.system.JNI.callPV
        // Доступ к полям: org.lwjgl.opengl.GLCapabilities.glTextureSubImage3DEXT, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glTextureSubImage3DEXT(int arg0, int arg1, int arg2, int arg3, int arg4, int arg5, int arg6, int arg7, int arg8, int arg9, int arg10, int[] arg11) {
        // Байткод инструкций: 24
        // Вызовы методов: org.lwjgl.opengl.GL.getICD, org.lwjgl.system.Checks.check, org.lwjgl.system.JNI.callPV
        // Доступ к полям: org.lwjgl.opengl.GLCapabilities.glTextureSubImage3DEXT, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glTextureSubImage3DEXT(int arg0, int arg1, int arg2, int arg3, int arg4, int arg5, int arg6, int arg7, int arg8, int arg9, int arg10, float[] arg11) {
        // Байткод инструкций: 24
        // Вызовы методов: org.lwjgl.opengl.GL.getICD, org.lwjgl.system.Checks.check, org.lwjgl.system.JNI.callPV
        // Доступ к полям: org.lwjgl.opengl.GLCapabilities.glTextureSubImage3DEXT, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glTextureSubImage3DEXT(int arg0, int arg1, int arg2, int arg3, int arg4, int arg5, int arg6, int arg7, int arg8, int arg9, int arg10, double[] arg11) {
        // Байткод инструкций: 24
        // Вызовы методов: org.lwjgl.opengl.GL.getICD, org.lwjgl.system.Checks.check, org.lwjgl.system.JNI.callPV
        // Доступ к полям: org.lwjgl.opengl.GLCapabilities.glTextureSubImage3DEXT, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glMultiTexCoordPointerEXT(int arg0, int arg1, int arg2, int arg3, short[] arg4) {
        // Байткод инструкций: 17
        // Вызовы методов: org.lwjgl.opengl.GL.getICD, org.lwjgl.system.Checks.check, org.lwjgl.system.JNI.callPV
        // Доступ к полям: org.lwjgl.opengl.GLCapabilities.glMultiTexCoordPointerEXT, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glMultiTexCoordPointerEXT(int arg0, int arg1, int arg2, int arg3, int[] arg4) {
        // Байткод инструкций: 17
        // Вызовы методов: org.lwjgl.opengl.GL.getICD, org.lwjgl.system.Checks.check, org.lwjgl.system.JNI.callPV
        // Доступ к полям: org.lwjgl.opengl.GLCapabilities.glMultiTexCoordPointerEXT, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glMultiTexCoordPointerEXT(int arg0, int arg1, int arg2, int arg3, float[] arg4) {
        // Байткод инструкций: 17
        // Вызовы методов: org.lwjgl.opengl.GL.getICD, org.lwjgl.system.Checks.check, org.lwjgl.system.JNI.callPV
        // Доступ к полям: org.lwjgl.opengl.GLCapabilities.glMultiTexCoordPointerEXT, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glMultiTexEnvfvEXT(int arg0, int arg1, int arg2, float[] arg3) {
        // Байткод инструкций: 19
        // Вызовы методов: org.lwjgl.opengl.GL.getICD, org.lwjgl.system.Checks.check, org.lwjgl.system.JNI.callPV
        // Доступ к полям: org.lwjgl.opengl.GLCapabilities.glMultiTexEnvfvEXT, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glMultiTexEnvivEXT(int arg0, int arg1, int arg2, int[] arg3) {
        // Байткод инструкций: 19
        // Вызовы методов: org.lwjgl.opengl.GL.getICD, org.lwjgl.system.Checks.check, org.lwjgl.system.JNI.callPV
        // Доступ к полям: org.lwjgl.opengl.GLCapabilities.glMultiTexEnvivEXT, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glMultiTexGendvEXT(int arg0, int arg1, int arg2, double[] arg3) {
        // Байткод инструкций: 19
        // Вызовы методов: org.lwjgl.opengl.GL.getICD, org.lwjgl.system.Checks.check, org.lwjgl.system.JNI.callPV
        // Доступ к полям: org.lwjgl.opengl.GLCapabilities.glMultiTexGendvEXT, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glMultiTexGenfvEXT(int arg0, int arg1, int arg2, float[] arg3) {
        // Байткод инструкций: 19
        // Вызовы методов: org.lwjgl.opengl.GL.getICD, org.lwjgl.system.Checks.check, org.lwjgl.system.JNI.callPV
        // Доступ к полям: org.lwjgl.opengl.GLCapabilities.glMultiTexGenfvEXT, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glMultiTexGenivEXT(int arg0, int arg1, int arg2, int[] arg3) {
        // Байткод инструкций: 19
        // Вызовы методов: org.lwjgl.opengl.GL.getICD, org.lwjgl.system.Checks.check, org.lwjgl.system.JNI.callPV
        // Доступ к полям: org.lwjgl.opengl.GLCapabilities.glMultiTexGenivEXT, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glGetMultiTexEnvfvEXT(int arg0, int arg1, int arg2, float[] arg3) {
        // Байткод инструкций: 19
        // Вызовы методов: org.lwjgl.opengl.GL.getICD, org.lwjgl.system.Checks.check, org.lwjgl.system.JNI.callPV
        // Доступ к полям: org.lwjgl.opengl.GLCapabilities.glGetMultiTexEnvfvEXT, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glGetMultiTexEnvivEXT(int arg0, int arg1, int arg2, int[] arg3) {
        // Байткод инструкций: 19
        // Вызовы методов: org.lwjgl.opengl.GL.getICD, org.lwjgl.system.Checks.check, org.lwjgl.system.JNI.callPV
        // Доступ к полям: org.lwjgl.opengl.GLCapabilities.glGetMultiTexEnvivEXT, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glGetMultiTexGendvEXT(int arg0, int arg1, int arg2, double[] arg3) {
        // Байткод инструкций: 19
        // Вызовы методов: org.lwjgl.opengl.GL.getICD, org.lwjgl.system.Checks.check, org.lwjgl.system.JNI.callPV
        // Доступ к полям: org.lwjgl.opengl.GLCapabilities.glGetMultiTexGendvEXT, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glGetMultiTexGenfvEXT(int arg0, int arg1, int arg2, float[] arg3) {
        // Байткод инструкций: 19
        // Вызовы методов: org.lwjgl.opengl.GL.getICD, org.lwjgl.system.Checks.check, org.lwjgl.system.JNI.callPV
        // Доступ к полям: org.lwjgl.opengl.GLCapabilities.glGetMultiTexGenfvEXT, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glGetMultiTexGenivEXT(int arg0, int arg1, int arg2, int[] arg3) {
        // Байткод инструкций: 19
        // Вызовы методов: org.lwjgl.opengl.GL.getICD, org.lwjgl.system.Checks.check, org.lwjgl.system.JNI.callPV
        // Доступ к полям: org.lwjgl.opengl.GLCapabilities.glGetMultiTexGenivEXT, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glMultiTexParameterivEXT(int arg0, int arg1, int arg2, int[] arg3) {
        // Байткод инструкций: 19
        // Вызовы методов: org.lwjgl.opengl.GL.getICD, org.lwjgl.system.Checks.check, org.lwjgl.system.JNI.callPV
        // Доступ к полям: org.lwjgl.opengl.GLCapabilities.glMultiTexParameterivEXT, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glMultiTexParameterfvEXT(int arg0, int arg1, int arg2, float[] arg3) {
        // Байткод инструкций: 19
        // Вызовы методов: org.lwjgl.opengl.GL.getICD, org.lwjgl.system.Checks.check, org.lwjgl.system.JNI.callPV
        // Доступ к полям: org.lwjgl.opengl.GLCapabilities.glMultiTexParameterfvEXT, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glMultiTexImage1DEXT(int arg0, int arg1, int arg2, int arg3, int arg4, int arg5, int arg6, int arg7, short[] arg8) {
        // Байткод инструкций: 21
        // Вызовы методов: org.lwjgl.opengl.GL.getICD, org.lwjgl.system.Checks.check, org.lwjgl.system.JNI.callPV
        // Доступ к полям: org.lwjgl.opengl.GLCapabilities.glMultiTexImage1DEXT, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glMultiTexImage1DEXT(int arg0, int arg1, int arg2, int arg3, int arg4, int arg5, int arg6, int arg7, int[] arg8) {
        // Байткод инструкций: 21
        // Вызовы методов: org.lwjgl.opengl.GL.getICD, org.lwjgl.system.Checks.check, org.lwjgl.system.JNI.callPV
        // Доступ к полям: org.lwjgl.opengl.GLCapabilities.glMultiTexImage1DEXT, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glMultiTexImage1DEXT(int arg0, int arg1, int arg2, int arg3, int arg4, int arg5, int arg6, int arg7, float[] arg8) {
        // Байткод инструкций: 21
        // Вызовы методов: org.lwjgl.opengl.GL.getICD, org.lwjgl.system.Checks.check, org.lwjgl.system.JNI.callPV
        // Доступ к полям: org.lwjgl.opengl.GLCapabilities.glMultiTexImage1DEXT, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glMultiTexImage1DEXT(int arg0, int arg1, int arg2, int arg3, int arg4, int arg5, int arg6, int arg7, double[] arg8) {
        // Байткод инструкций: 21
        // Вызовы методов: org.lwjgl.opengl.GL.getICD, org.lwjgl.system.Checks.check, org.lwjgl.system.JNI.callPV
        // Доступ к полям: org.lwjgl.opengl.GLCapabilities.glMultiTexImage1DEXT, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glMultiTexImage2DEXT(int arg0, int arg1, int arg2, int arg3, int arg4, int arg5, int arg6, int arg7, int arg8, short[] arg9) {
        // Байткод инструкций: 22
        // Вызовы методов: org.lwjgl.opengl.GL.getICD, org.lwjgl.system.Checks.check, org.lwjgl.system.JNI.callPV
        // Доступ к полям: org.lwjgl.opengl.GLCapabilities.glMultiTexImage2DEXT, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glMultiTexImage2DEXT(int arg0, int arg1, int arg2, int arg3, int arg4, int arg5, int arg6, int arg7, int arg8, int[] arg9) {
        // Байткод инструкций: 22
        // Вызовы методов: org.lwjgl.opengl.GL.getICD, org.lwjgl.system.Checks.check, org.lwjgl.system.JNI.callPV
        // Доступ к полям: org.lwjgl.opengl.GLCapabilities.glMultiTexImage2DEXT, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glMultiTexImage2DEXT(int arg0, int arg1, int arg2, int arg3, int arg4, int arg5, int arg6, int arg7, int arg8, float[] arg9) {
        // Байткод инструкций: 22
        // Вызовы методов: org.lwjgl.opengl.GL.getICD, org.lwjgl.system.Checks.check, org.lwjgl.system.JNI.callPV
        // Доступ к полям: org.lwjgl.opengl.GLCapabilities.glMultiTexImage2DEXT, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glMultiTexImage2DEXT(int arg0, int arg1, int arg2, int arg3, int arg4, int arg5, int arg6, int arg7, int arg8, double[] arg9) {
        // Байткод инструкций: 22
        // Вызовы методов: org.lwjgl.opengl.GL.getICD, org.lwjgl.system.Checks.check, org.lwjgl.system.JNI.callPV
        // Доступ к полям: org.lwjgl.opengl.GLCapabilities.glMultiTexImage2DEXT, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glMultiTexSubImage1DEXT(int arg0, int arg1, int arg2, int arg3, int arg4, int arg5, int arg6, short[] arg7) {
        // Байткод инструкций: 20
        // Вызовы методов: org.lwjgl.opengl.GL.getICD, org.lwjgl.system.Checks.check, org.lwjgl.system.JNI.callPV
        // Доступ к полям: org.lwjgl.opengl.GLCapabilities.glMultiTexSubImage1DEXT, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glMultiTexSubImage1DEXT(int arg0, int arg1, int arg2, int arg3, int arg4, int arg5, int arg6, int[] arg7) {
        // Байткод инструкций: 20
        // Вызовы методов: org.lwjgl.opengl.GL.getICD, org.lwjgl.system.Checks.check, org.lwjgl.system.JNI.callPV
        // Доступ к полям: org.lwjgl.opengl.GLCapabilities.glMultiTexSubImage1DEXT, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glMultiTexSubImage1DEXT(int arg0, int arg1, int arg2, int arg3, int arg4, int arg5, int arg6, float[] arg7) {
        // Байткод инструкций: 20
        // Вызовы методов: org.lwjgl.opengl.GL.getICD, org.lwjgl.system.Checks.check, org.lwjgl.system.JNI.callPV
        // Доступ к полям: org.lwjgl.opengl.GLCapabilities.glMultiTexSubImage1DEXT, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glMultiTexSubImage1DEXT(int arg0, int arg1, int arg2, int arg3, int arg4, int arg5, int arg6, double[] arg7) {
        // Байткод инструкций: 20
        // Вызовы методов: org.lwjgl.opengl.GL.getICD, org.lwjgl.system.Checks.check, org.lwjgl.system.JNI.callPV
        // Доступ к полям: org.lwjgl.opengl.GLCapabilities.glMultiTexSubImage1DEXT, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glMultiTexSubImage2DEXT(int arg0, int arg1, int arg2, int arg3, int arg4, int arg5, int arg6, int arg7, int arg8, short[] arg9) {
        // Байткод инструкций: 22
        // Вызовы методов: org.lwjgl.opengl.GL.getICD, org.lwjgl.system.Checks.check, org.lwjgl.system.JNI.callPV
        // Доступ к полям: org.lwjgl.opengl.GLCapabilities.glMultiTexSubImage2DEXT, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glMultiTexSubImage2DEXT(int arg0, int arg1, int arg2, int arg3, int arg4, int arg5, int arg6, int arg7, int arg8, int[] arg9) {
        // Байткод инструкций: 22
        // Вызовы методов: org.lwjgl.opengl.GL.getICD, org.lwjgl.system.Checks.check, org.lwjgl.system.JNI.callPV
        // Доступ к полям: org.lwjgl.opengl.GLCapabilities.glMultiTexSubImage2DEXT, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glMultiTexSubImage2DEXT(int arg0, int arg1, int arg2, int arg3, int arg4, int arg5, int arg6, int arg7, int arg8, float[] arg9) {
        // Байткод инструкций: 22
        // Вызовы методов: org.lwjgl.opengl.GL.getICD, org.lwjgl.system.Checks.check, org.lwjgl.system.JNI.callPV
        // Доступ к полям: org.lwjgl.opengl.GLCapabilities.glMultiTexSubImage2DEXT, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glMultiTexSubImage2DEXT(int arg0, int arg1, int arg2, int arg3, int arg4, int arg5, int arg6, int arg7, int arg8, double[] arg9) {
        // Байткод инструкций: 22
        // Вызовы методов: org.lwjgl.opengl.GL.getICD, org.lwjgl.system.Checks.check, org.lwjgl.system.JNI.callPV
        // Доступ к полям: org.lwjgl.opengl.GLCapabilities.glMultiTexSubImage2DEXT, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glGetMultiTexImageEXT(int arg0, int arg1, int arg2, int arg3, int arg4, short[] arg5) {
        // Байткод инструкций: 18
        // Вызовы методов: org.lwjgl.opengl.GL.getICD, org.lwjgl.system.Checks.check, org.lwjgl.system.JNI.callPV
        // Доступ к полям: org.lwjgl.opengl.GLCapabilities.glGetMultiTexImageEXT, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glGetMultiTexImageEXT(int arg0, int arg1, int arg2, int arg3, int arg4, int[] arg5) {
        // Байткод инструкций: 18
        // Вызовы методов: org.lwjgl.opengl.GL.getICD, org.lwjgl.system.Checks.check, org.lwjgl.system.JNI.callPV
        // Доступ к полям: org.lwjgl.opengl.GLCapabilities.glGetMultiTexImageEXT, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glGetMultiTexImageEXT(int arg0, int arg1, int arg2, int arg3, int arg4, float[] arg5) {
        // Байткод инструкций: 18
        // Вызовы методов: org.lwjgl.opengl.GL.getICD, org.lwjgl.system.Checks.check, org.lwjgl.system.JNI.callPV
        // Доступ к полям: org.lwjgl.opengl.GLCapabilities.glGetMultiTexImageEXT, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glGetMultiTexImageEXT(int arg0, int arg1, int arg2, int arg3, int arg4, double[] arg5) {
        // Байткод инструкций: 18
        // Вызовы методов: org.lwjgl.opengl.GL.getICD, org.lwjgl.system.Checks.check, org.lwjgl.system.JNI.callPV
        // Доступ к полям: org.lwjgl.opengl.GLCapabilities.glGetMultiTexImageEXT, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glGetMultiTexParameterfvEXT(int arg0, int arg1, int arg2, float[] arg3) {
        // Байткод инструкций: 19
        // Вызовы методов: org.lwjgl.opengl.GL.getICD, org.lwjgl.system.Checks.check, org.lwjgl.system.JNI.callPV
        // Доступ к полям: org.lwjgl.opengl.GLCapabilities.glGetMultiTexParameterfvEXT, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glGetMultiTexParameterivEXT(int arg0, int arg1, int arg2, int[] arg3) {
        // Байткод инструкций: 19
        // Вызовы методов: org.lwjgl.opengl.GL.getICD, org.lwjgl.system.Checks.check, org.lwjgl.system.JNI.callPV
        // Доступ к полям: org.lwjgl.opengl.GLCapabilities.glGetMultiTexParameterivEXT, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glGetMultiTexLevelParameterfvEXT(int arg0, int arg1, int arg2, int arg3, float[] arg4) {
        // Байткод инструкций: 20
        // Вызовы методов: org.lwjgl.opengl.GL.getICD, org.lwjgl.system.Checks.check, org.lwjgl.system.JNI.callPV
        // Доступ к полям: org.lwjgl.opengl.GLCapabilities.glGetMultiTexLevelParameterfvEXT, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glGetMultiTexLevelParameterivEXT(int arg0, int arg1, int arg2, int arg3, int[] arg4) {
        // Байткод инструкций: 20
        // Вызовы методов: org.lwjgl.opengl.GL.getICD, org.lwjgl.system.Checks.check, org.lwjgl.system.JNI.callPV
        // Доступ к полям: org.lwjgl.opengl.GLCapabilities.glGetMultiTexLevelParameterivEXT, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glMultiTexImage3DEXT(int arg0, int arg1, int arg2, int arg3, int arg4, int arg5, int arg6, int arg7, int arg8, int arg9, short[] arg10) {
        // Байткод инструкций: 23
        // Вызовы методов: org.lwjgl.opengl.GL.getICD, org.lwjgl.system.Checks.check, org.lwjgl.system.JNI.callPV
        // Доступ к полям: org.lwjgl.opengl.GLCapabilities.glMultiTexImage3DEXT, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glMultiTexImage3DEXT(int arg0, int arg1, int arg2, int arg3, int arg4, int arg5, int arg6, int arg7, int arg8, int arg9, int[] arg10) {
        // Байткод инструкций: 23
        // Вызовы методов: org.lwjgl.opengl.GL.getICD, org.lwjgl.system.Checks.check, org.lwjgl.system.JNI.callPV
        // Доступ к полям: org.lwjgl.opengl.GLCapabilities.glMultiTexImage3DEXT, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glMultiTexImage3DEXT(int arg0, int arg1, int arg2, int arg3, int arg4, int arg5, int arg6, int arg7, int arg8, int arg9, float[] arg10) {
        // Байткод инструкций: 23
        // Вызовы методов: org.lwjgl.opengl.GL.getICD, org.lwjgl.system.Checks.check, org.lwjgl.system.JNI.callPV
        // Доступ к полям: org.lwjgl.opengl.GLCapabilities.glMultiTexImage3DEXT, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glMultiTexImage3DEXT(int arg0, int arg1, int arg2, int arg3, int arg4, int arg5, int arg6, int arg7, int arg8, int arg9, double[] arg10) {
        // Байткод инструкций: 23
        // Вызовы методов: org.lwjgl.opengl.GL.getICD, org.lwjgl.system.Checks.check, org.lwjgl.system.JNI.callPV
        // Доступ к полям: org.lwjgl.opengl.GLCapabilities.glMultiTexImage3DEXT, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glMultiTexSubImage3DEXT(int arg0, int arg1, int arg2, int arg3, int arg4, int arg5, int arg6, int arg7, int arg8, int arg9, int arg10, short[] arg11) {
        // Байткод инструкций: 24
        // Вызовы методов: org.lwjgl.opengl.GL.getICD, org.lwjgl.system.Checks.check, org.lwjgl.system.JNI.callPV
        // Доступ к полям: org.lwjgl.opengl.GLCapabilities.glMultiTexSubImage3DEXT, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glMultiTexSubImage3DEXT(int arg0, int arg1, int arg2, int arg3, int arg4, int arg5, int arg6, int arg7, int arg8, int arg9, int arg10, int[] arg11) {
        // Байткод инструкций: 24
        // Вызовы методов: org.lwjgl.opengl.GL.getICD, org.lwjgl.system.Checks.check, org.lwjgl.system.JNI.callPV
        // Доступ к полям: org.lwjgl.opengl.GLCapabilities.glMultiTexSubImage3DEXT, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glMultiTexSubImage3DEXT(int arg0, int arg1, int arg2, int arg3, int arg4, int arg5, int arg6, int arg7, int arg8, int arg9, int arg10, float[] arg11) {
        // Байткод инструкций: 24
        // Вызовы методов: org.lwjgl.opengl.GL.getICD, org.lwjgl.system.Checks.check, org.lwjgl.system.JNI.callPV
        // Доступ к полям: org.lwjgl.opengl.GLCapabilities.glMultiTexSubImage3DEXT, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glMultiTexSubImage3DEXT(int arg0, int arg1, int arg2, int arg3, int arg4, int arg5, int arg6, int arg7, int arg8, int arg9, int arg10, double[] arg11) {
        // Байткод инструкций: 24
        // Вызовы методов: org.lwjgl.opengl.GL.getICD, org.lwjgl.system.Checks.check, org.lwjgl.system.JNI.callPV
        // Доступ к полям: org.lwjgl.opengl.GLCapabilities.glMultiTexSubImage3DEXT, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glGetFloatIndexedvEXT(int arg0, int arg1, float[] arg2) {
        // Байткод инструкций: 18
        // Вызовы методов: org.lwjgl.opengl.GL.getICD, org.lwjgl.system.Checks.check, org.lwjgl.system.JNI.callPV
        // Доступ к полям: org.lwjgl.opengl.GLCapabilities.glGetFloatIndexedvEXT, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glGetDoubleIndexedvEXT(int arg0, int arg1, double[] arg2) {
        // Байткод инструкций: 18
        // Вызовы методов: org.lwjgl.opengl.GL.getICD, org.lwjgl.system.Checks.check, org.lwjgl.system.JNI.callPV
        // Доступ к полям: org.lwjgl.opengl.GLCapabilities.glGetDoubleIndexedvEXT, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glGetFloati_vEXT(int arg0, int arg1, float[] arg2) {
        // Байткод инструкций: 18
        // Вызовы методов: org.lwjgl.opengl.GL.getICD, org.lwjgl.system.Checks.check, org.lwjgl.system.JNI.callPV
        // Доступ к полям: org.lwjgl.opengl.GLCapabilities.glGetFloati_vEXT, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glGetDoublei_vEXT(int arg0, int arg1, double[] arg2) {
        // Байткод инструкций: 18
        // Вызовы методов: org.lwjgl.opengl.GL.getICD, org.lwjgl.system.Checks.check, org.lwjgl.system.JNI.callPV
        // Доступ к полям: org.lwjgl.opengl.GLCapabilities.glGetDoublei_vEXT, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glGetIntegerIndexedvEXT(int arg0, int arg1, int[] arg2) {
        // Байткод инструкций: 5
        // Вызовы методов: org.lwjgl.opengl.EXTDrawBuffers2.glGetIntegerIndexedvEXT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glNamedProgramLocalParameter4dvEXT(int arg0, int arg1, int arg2, double[] arg3) {
        // Байткод инструкций: 19
        // Вызовы методов: org.lwjgl.opengl.GL.getICD, org.lwjgl.system.Checks.check, org.lwjgl.system.JNI.callPV
        // Доступ к полям: org.lwjgl.opengl.GLCapabilities.glNamedProgramLocalParameter4dvEXT, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glNamedProgramLocalParameter4fvEXT(int arg0, int arg1, int arg2, float[] arg3) {
        // Байткод инструкций: 19
        // Вызовы методов: org.lwjgl.opengl.GL.getICD, org.lwjgl.system.Checks.check, org.lwjgl.system.JNI.callPV
        // Доступ к полям: org.lwjgl.opengl.GLCapabilities.glNamedProgramLocalParameter4fvEXT, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glGetNamedProgramLocalParameterdvEXT(int arg0, int arg1, int arg2, double[] arg3) {
        // Байткод инструкций: 19
        // Вызовы методов: org.lwjgl.opengl.GL.getICD, org.lwjgl.system.Checks.check, org.lwjgl.system.JNI.callPV
        // Доступ к полям: org.lwjgl.opengl.GLCapabilities.glGetNamedProgramLocalParameterdvEXT, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glGetNamedProgramLocalParameterfvEXT(int arg0, int arg1, int arg2, float[] arg3) {
        // Байткод инструкций: 19
        // Вызовы методов: org.lwjgl.opengl.GL.getICD, org.lwjgl.system.Checks.check, org.lwjgl.system.JNI.callPV
        // Доступ к полям: org.lwjgl.opengl.GLCapabilities.glGetNamedProgramLocalParameterfvEXT, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glGetNamedProgramivEXT(int arg0, int arg1, int arg2, int[] arg3) {
        // Байткод инструкций: 19
        // Вызовы методов: org.lwjgl.opengl.GL.getICD, org.lwjgl.system.Checks.check, org.lwjgl.system.JNI.callPV
        // Доступ к полям: org.lwjgl.opengl.GLCapabilities.glGetNamedProgramivEXT, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glMatrixLoadTransposefEXT(int arg0, float[] arg1) {
        // Байткод инструкций: 17
        // Вызовы методов: org.lwjgl.opengl.GL.getICD, org.lwjgl.system.Checks.check, org.lwjgl.system.JNI.callPV
        // Доступ к полям: org.lwjgl.opengl.GLCapabilities.glMatrixLoadTransposefEXT, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glMatrixLoadTransposedEXT(int arg0, double[] arg1) {
        // Байткод инструкций: 17
        // Вызовы методов: org.lwjgl.opengl.GL.getICD, org.lwjgl.system.Checks.check, org.lwjgl.system.JNI.callPV
        // Доступ к полям: org.lwjgl.opengl.GLCapabilities.glMatrixLoadTransposedEXT, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glMatrixMultTransposefEXT(int arg0, float[] arg1) {
        // Байткод инструкций: 17
        // Вызовы методов: org.lwjgl.opengl.GL.getICD, org.lwjgl.system.Checks.check, org.lwjgl.system.JNI.callPV
        // Доступ к полям: org.lwjgl.opengl.GLCapabilities.glMatrixMultTransposefEXT, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glMatrixMultTransposedEXT(int arg0, double[] arg1) {
        // Байткод инструкций: 17
        // Вызовы методов: org.lwjgl.opengl.GL.getICD, org.lwjgl.system.Checks.check, org.lwjgl.system.JNI.callPV
        // Доступ к полям: org.lwjgl.opengl.GLCapabilities.glMatrixMultTransposedEXT, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glNamedBufferDataEXT(int arg0, short[] arg1, int arg2) {
        // Байткод инструкций: 20
        // Вызовы методов: org.lwjgl.opengl.GL.getICD, org.lwjgl.system.Checks.check, java.lang.Integer.toUnsignedLong, org.lwjgl.system.JNI.callPPV
        // Доступ к полям: org.lwjgl.opengl.GLCapabilities.glNamedBufferDataEXT, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glNamedBufferDataEXT(int arg0, int[] arg1, int arg2) {
        // Байткод инструкций: 20
        // Вызовы методов: org.lwjgl.opengl.GL.getICD, org.lwjgl.system.Checks.check, java.lang.Integer.toUnsignedLong, org.lwjgl.system.JNI.callPPV
        // Доступ к полям: org.lwjgl.opengl.GLCapabilities.glNamedBufferDataEXT, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glNamedBufferDataEXT(int arg0, float[] arg1, int arg2) {
        // Байткод инструкций: 20
        // Вызовы методов: org.lwjgl.opengl.GL.getICD, org.lwjgl.system.Checks.check, java.lang.Integer.toUnsignedLong, org.lwjgl.system.JNI.callPPV
        // Доступ к полям: org.lwjgl.opengl.GLCapabilities.glNamedBufferDataEXT, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glNamedBufferDataEXT(int arg0, double[] arg1, int arg2) {
        // Байткод инструкций: 20
        // Вызовы методов: org.lwjgl.opengl.GL.getICD, org.lwjgl.system.Checks.check, java.lang.Integer.toUnsignedLong, org.lwjgl.system.JNI.callPPV
        // Доступ к полям: org.lwjgl.opengl.GLCapabilities.glNamedBufferDataEXT, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glNamedBufferSubDataEXT(int arg0, long arg1, short[] arg2) {
        // Байткод инструкций: 20
        // Вызовы методов: org.lwjgl.opengl.GL.getICD, org.lwjgl.system.Checks.check, java.lang.Integer.toUnsignedLong, org.lwjgl.system.JNI.callPPPV
        // Доступ к полям: org.lwjgl.opengl.GLCapabilities.glNamedBufferSubDataEXT, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glNamedBufferSubDataEXT(int arg0, long arg1, int[] arg2) {
        // Байткод инструкций: 20
        // Вызовы методов: org.lwjgl.opengl.GL.getICD, org.lwjgl.system.Checks.check, java.lang.Integer.toUnsignedLong, org.lwjgl.system.JNI.callPPPV
        // Доступ к полям: org.lwjgl.opengl.GLCapabilities.glNamedBufferSubDataEXT, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glNamedBufferSubDataEXT(int arg0, long arg1, float[] arg2) {
        // Байткод инструкций: 20
        // Вызовы методов: org.lwjgl.opengl.GL.getICD, org.lwjgl.system.Checks.check, java.lang.Integer.toUnsignedLong, org.lwjgl.system.JNI.callPPPV
        // Доступ к полям: org.lwjgl.opengl.GLCapabilities.glNamedBufferSubDataEXT, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glNamedBufferSubDataEXT(int arg0, long arg1, double[] arg2) {
        // Байткод инструкций: 20
        // Вызовы методов: org.lwjgl.opengl.GL.getICD, org.lwjgl.system.Checks.check, java.lang.Integer.toUnsignedLong, org.lwjgl.system.JNI.callPPPV
        // Доступ к полям: org.lwjgl.opengl.GLCapabilities.glNamedBufferSubDataEXT, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glGetNamedBufferParameterivEXT(int arg0, int arg1, int[] arg2) {
        // Байткод инструкций: 18
        // Вызовы методов: org.lwjgl.opengl.GL.getICD, org.lwjgl.system.Checks.check, org.lwjgl.system.JNI.callPV
        // Доступ к полям: org.lwjgl.opengl.GLCapabilities.glGetNamedBufferParameterivEXT, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glGetNamedBufferSubDataEXT(int arg0, long arg1, short[] arg2) {
        // Байткод инструкций: 20
        // Вызовы методов: org.lwjgl.opengl.GL.getICD, org.lwjgl.system.Checks.check, java.lang.Integer.toUnsignedLong, org.lwjgl.system.JNI.callPPPV
        // Доступ к полям: org.lwjgl.opengl.GLCapabilities.glGetNamedBufferSubDataEXT, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glGetNamedBufferSubDataEXT(int arg0, long arg1, int[] arg2) {
        // Байткод инструкций: 20
        // Вызовы методов: org.lwjgl.opengl.GL.getICD, org.lwjgl.system.Checks.check, java.lang.Integer.toUnsignedLong, org.lwjgl.system.JNI.callPPPV
        // Доступ к полям: org.lwjgl.opengl.GLCapabilities.glGetNamedBufferSubDataEXT, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glGetNamedBufferSubDataEXT(int arg0, long arg1, float[] arg2) {
        // Байткод инструкций: 20
        // Вызовы методов: org.lwjgl.opengl.GL.getICD, org.lwjgl.system.Checks.check, java.lang.Integer.toUnsignedLong, org.lwjgl.system.JNI.callPPPV
        // Доступ к полям: org.lwjgl.opengl.GLCapabilities.glGetNamedBufferSubDataEXT, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glGetNamedBufferSubDataEXT(int arg0, long arg1, double[] arg2) {
        // Байткод инструкций: 20
        // Вызовы методов: org.lwjgl.opengl.GL.getICD, org.lwjgl.system.Checks.check, java.lang.Integer.toUnsignedLong, org.lwjgl.system.JNI.callPPPV
        // Доступ к полям: org.lwjgl.opengl.GLCapabilities.glGetNamedBufferSubDataEXT, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glProgramUniform1fvEXT(int arg0, int arg1, float[] arg2) {
        // Байткод инструкций: 17
        // Вызовы методов: org.lwjgl.opengl.GL.getICD, org.lwjgl.system.Checks.check, org.lwjgl.system.JNI.callPV
        // Доступ к полям: org.lwjgl.opengl.GLCapabilities.glProgramUniform1fvEXT, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glProgramUniform2fvEXT(int arg0, int arg1, float[] arg2) {
        // Байткод инструкций: 19
        // Вызовы методов: org.lwjgl.opengl.GL.getICD, org.lwjgl.system.Checks.check, org.lwjgl.system.JNI.callPV
        // Доступ к полям: org.lwjgl.opengl.GLCapabilities.glProgramUniform2fvEXT, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glProgramUniform3fvEXT(int arg0, int arg1, float[] arg2) {
        // Байткод инструкций: 19
        // Вызовы методов: org.lwjgl.opengl.GL.getICD, org.lwjgl.system.Checks.check, org.lwjgl.system.JNI.callPV
        // Доступ к полям: org.lwjgl.opengl.GLCapabilities.glProgramUniform3fvEXT, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glProgramUniform4fvEXT(int arg0, int arg1, float[] arg2) {
        // Байткод инструкций: 19
        // Вызовы методов: org.lwjgl.opengl.GL.getICD, org.lwjgl.system.Checks.check, org.lwjgl.system.JNI.callPV
        // Доступ к полям: org.lwjgl.opengl.GLCapabilities.glProgramUniform4fvEXT, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glProgramUniform1ivEXT(int arg0, int arg1, int[] arg2) {
        // Байткод инструкций: 17
        // Вызовы методов: org.lwjgl.opengl.GL.getICD, org.lwjgl.system.Checks.check, org.lwjgl.system.JNI.callPV
        // Доступ к полям: org.lwjgl.opengl.GLCapabilities.glProgramUniform1ivEXT, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glProgramUniform2ivEXT(int arg0, int arg1, int[] arg2) {
        // Байткод инструкций: 19
        // Вызовы методов: org.lwjgl.opengl.GL.getICD, org.lwjgl.system.Checks.check, org.lwjgl.system.JNI.callPV
        // Доступ к полям: org.lwjgl.opengl.GLCapabilities.glProgramUniform2ivEXT, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glProgramUniform3ivEXT(int arg0, int arg1, int[] arg2) {
        // Байткод инструкций: 19
        // Вызовы методов: org.lwjgl.opengl.GL.getICD, org.lwjgl.system.Checks.check, org.lwjgl.system.JNI.callPV
        // Доступ к полям: org.lwjgl.opengl.GLCapabilities.glProgramUniform3ivEXT, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glProgramUniform4ivEXT(int arg0, int arg1, int[] arg2) {
        // Байткод инструкций: 19
        // Вызовы методов: org.lwjgl.opengl.GL.getICD, org.lwjgl.system.Checks.check, org.lwjgl.system.JNI.callPV
        // Доступ к полям: org.lwjgl.opengl.GLCapabilities.glProgramUniform4ivEXT, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glProgramUniformMatrix2fvEXT(int arg0, int arg1, boolean arg2, float[] arg3) {
        // Байткод инструкций: 20
        // Вызовы методов: org.lwjgl.opengl.GL.getICD, org.lwjgl.system.Checks.check, org.lwjgl.system.JNI.callPV
        // Доступ к полям: org.lwjgl.opengl.GLCapabilities.glProgramUniformMatrix2fvEXT, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glProgramUniformMatrix3fvEXT(int arg0, int arg1, boolean arg2, float[] arg3) {
        // Байткод инструкций: 20
        // Вызовы методов: org.lwjgl.opengl.GL.getICD, org.lwjgl.system.Checks.check, org.lwjgl.system.JNI.callPV
        // Доступ к полям: org.lwjgl.opengl.GLCapabilities.glProgramUniformMatrix3fvEXT, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glProgramUniformMatrix4fvEXT(int arg0, int arg1, boolean arg2, float[] arg3) {
        // Байткод инструкций: 20
        // Вызовы методов: org.lwjgl.opengl.GL.getICD, org.lwjgl.system.Checks.check, org.lwjgl.system.JNI.callPV
        // Доступ к полям: org.lwjgl.opengl.GLCapabilities.glProgramUniformMatrix4fvEXT, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glProgramUniformMatrix2x3fvEXT(int arg0, int arg1, boolean arg2, float[] arg3) {
        // Байткод инструкций: 20
        // Вызовы методов: org.lwjgl.opengl.GL.getICD, org.lwjgl.system.Checks.check, org.lwjgl.system.JNI.callPV
        // Доступ к полям: org.lwjgl.opengl.GLCapabilities.glProgramUniformMatrix2x3fvEXT, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glProgramUniformMatrix3x2fvEXT(int arg0, int arg1, boolean arg2, float[] arg3) {
        // Байткод инструкций: 20
        // Вызовы методов: org.lwjgl.opengl.GL.getICD, org.lwjgl.system.Checks.check, org.lwjgl.system.JNI.callPV
        // Доступ к полям: org.lwjgl.opengl.GLCapabilities.glProgramUniformMatrix3x2fvEXT, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glProgramUniformMatrix2x4fvEXT(int arg0, int arg1, boolean arg2, float[] arg3) {
        // Байткод инструкций: 20
        // Вызовы методов: org.lwjgl.opengl.GL.getICD, org.lwjgl.system.Checks.check, org.lwjgl.system.JNI.callPV
        // Доступ к полям: org.lwjgl.opengl.GLCapabilities.glProgramUniformMatrix2x4fvEXT, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glProgramUniformMatrix4x2fvEXT(int arg0, int arg1, boolean arg2, float[] arg3) {
        // Байткод инструкций: 20
        // Вызовы методов: org.lwjgl.opengl.GL.getICD, org.lwjgl.system.Checks.check, org.lwjgl.system.JNI.callPV
        // Доступ к полям: org.lwjgl.opengl.GLCapabilities.glProgramUniformMatrix4x2fvEXT, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glProgramUniformMatrix3x4fvEXT(int arg0, int arg1, boolean arg2, float[] arg3) {
        // Байткод инструкций: 20
        // Вызовы методов: org.lwjgl.opengl.GL.getICD, org.lwjgl.system.Checks.check, org.lwjgl.system.JNI.callPV
        // Доступ к полям: org.lwjgl.opengl.GLCapabilities.glProgramUniformMatrix3x4fvEXT, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glProgramUniformMatrix4x3fvEXT(int arg0, int arg1, boolean arg2, float[] arg3) {
        // Байткод инструкций: 20
        // Вызовы методов: org.lwjgl.opengl.GL.getICD, org.lwjgl.system.Checks.check, org.lwjgl.system.JNI.callPV
        // Доступ к полям: org.lwjgl.opengl.GLCapabilities.glProgramUniformMatrix4x3fvEXT, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glTextureParameterIivEXT(int arg0, int arg1, int arg2, int[] arg3) {
        // Байткод инструкций: 19
        // Вызовы методов: org.lwjgl.opengl.GL.getICD, org.lwjgl.system.Checks.check, org.lwjgl.system.JNI.callPV
        // Доступ к полям: org.lwjgl.opengl.GLCapabilities.glTextureParameterIivEXT, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glTextureParameterIuivEXT(int arg0, int arg1, int arg2, int[] arg3) {
        // Байткод инструкций: 19
        // Вызовы методов: org.lwjgl.opengl.GL.getICD, org.lwjgl.system.Checks.check, org.lwjgl.system.JNI.callPV
        // Доступ к полям: org.lwjgl.opengl.GLCapabilities.glTextureParameterIuivEXT, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glGetTextureParameterIivEXT(int arg0, int arg1, int arg2, int[] arg3) {
        // Байткод инструкций: 19
        // Вызовы методов: org.lwjgl.opengl.GL.getICD, org.lwjgl.system.Checks.check, org.lwjgl.system.JNI.callPV
        // Доступ к полям: org.lwjgl.opengl.GLCapabilities.glGetTextureParameterIivEXT, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glGetTextureParameterIuivEXT(int arg0, int arg1, int arg2, int[] arg3) {
        // Байткод инструкций: 19
        // Вызовы методов: org.lwjgl.opengl.GL.getICD, org.lwjgl.system.Checks.check, org.lwjgl.system.JNI.callPV
        // Доступ к полям: org.lwjgl.opengl.GLCapabilities.glGetTextureParameterIuivEXT, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glMultiTexParameterIivEXT(int arg0, int arg1, int arg2, int[] arg3) {
        // Байткод инструкций: 19
        // Вызовы методов: org.lwjgl.opengl.GL.getICD, org.lwjgl.system.Checks.check, org.lwjgl.system.JNI.callPV
        // Доступ к полям: org.lwjgl.opengl.GLCapabilities.glMultiTexParameterIivEXT, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glMultiTexParameterIuivEXT(int arg0, int arg1, int arg2, int[] arg3) {
        // Байткод инструкций: 19
        // Вызовы методов: org.lwjgl.opengl.GL.getICD, org.lwjgl.system.Checks.check, org.lwjgl.system.JNI.callPV
        // Доступ к полям: org.lwjgl.opengl.GLCapabilities.glMultiTexParameterIuivEXT, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glGetMultiTexParameterIivEXT(int arg0, int arg1, int arg2, int[] arg3) {
        // Байткод инструкций: 19
        // Вызовы методов: org.lwjgl.opengl.GL.getICD, org.lwjgl.system.Checks.check, org.lwjgl.system.JNI.callPV
        // Доступ к полям: org.lwjgl.opengl.GLCapabilities.glGetMultiTexParameterIivEXT, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glGetMultiTexParameterIuivEXT(int arg0, int arg1, int arg2, int[] arg3) {
        // Байткод инструкций: 19
        // Вызовы методов: org.lwjgl.opengl.GL.getICD, org.lwjgl.system.Checks.check, org.lwjgl.system.JNI.callPV
        // Доступ к полям: org.lwjgl.opengl.GLCapabilities.glGetMultiTexParameterIuivEXT, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glProgramUniform1uivEXT(int arg0, int arg1, int[] arg2) {
        // Байткод инструкций: 17
        // Вызовы методов: org.lwjgl.opengl.GL.getICD, org.lwjgl.system.Checks.check, org.lwjgl.system.JNI.callPV
        // Доступ к полям: org.lwjgl.opengl.GLCapabilities.glProgramUniform1uivEXT, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glProgramUniform2uivEXT(int arg0, int arg1, int[] arg2) {
        // Байткод инструкций: 19
        // Вызовы методов: org.lwjgl.opengl.GL.getICD, org.lwjgl.system.Checks.check, org.lwjgl.system.JNI.callPV
        // Доступ к полям: org.lwjgl.opengl.GLCapabilities.glProgramUniform2uivEXT, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glProgramUniform3uivEXT(int arg0, int arg1, int[] arg2) {
        // Байткод инструкций: 19
        // Вызовы методов: org.lwjgl.opengl.GL.getICD, org.lwjgl.system.Checks.check, org.lwjgl.system.JNI.callPV
        // Доступ к полям: org.lwjgl.opengl.GLCapabilities.glProgramUniform3uivEXT, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glProgramUniform4uivEXT(int arg0, int arg1, int[] arg2) {
        // Байткод инструкций: 19
        // Вызовы методов: org.lwjgl.opengl.GL.getICD, org.lwjgl.system.Checks.check, org.lwjgl.system.JNI.callPV
        // Доступ к полям: org.lwjgl.opengl.GLCapabilities.glProgramUniform4uivEXT, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glNamedProgramLocalParameters4fvEXT(int arg0, int arg1, int arg2, float[] arg3) {
        // Байткод инструкций: 20
        // Вызовы методов: org.lwjgl.opengl.GL.getICD, org.lwjgl.system.Checks.check, org.lwjgl.system.JNI.callPV
        // Доступ к полям: org.lwjgl.opengl.GLCapabilities.glNamedProgramLocalParameters4fvEXT, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glNamedProgramLocalParameterI4ivEXT(int arg0, int arg1, int arg2, int[] arg3) {
        // Байткод инструкций: 19
        // Вызовы методов: org.lwjgl.opengl.GL.getICD, org.lwjgl.system.Checks.check, org.lwjgl.system.JNI.callPV
        // Доступ к полям: org.lwjgl.opengl.GLCapabilities.glNamedProgramLocalParameterI4ivEXT, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glNamedProgramLocalParametersI4ivEXT(int arg0, int arg1, int arg2, int[] arg3) {
        // Байткод инструкций: 20
        // Вызовы методов: org.lwjgl.opengl.GL.getICD, org.lwjgl.system.Checks.check, org.lwjgl.system.JNI.callPV
        // Доступ к полям: org.lwjgl.opengl.GLCapabilities.glNamedProgramLocalParametersI4ivEXT, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glNamedProgramLocalParameterI4uivEXT(int arg0, int arg1, int arg2, int[] arg3) {
        // Байткод инструкций: 19
        // Вызовы методов: org.lwjgl.opengl.GL.getICD, org.lwjgl.system.Checks.check, org.lwjgl.system.JNI.callPV
        // Доступ к полям: org.lwjgl.opengl.GLCapabilities.glNamedProgramLocalParameterI4uivEXT, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glNamedProgramLocalParametersI4uivEXT(int arg0, int arg1, int arg2, int[] arg3) {
        // Байткод инструкций: 20
        // Вызовы методов: org.lwjgl.opengl.GL.getICD, org.lwjgl.system.Checks.check, org.lwjgl.system.JNI.callPV
        // Доступ к полям: org.lwjgl.opengl.GLCapabilities.glNamedProgramLocalParametersI4uivEXT, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glGetNamedProgramLocalParameterIivEXT(int arg0, int arg1, int arg2, int[] arg3) {
        // Байткод инструкций: 19
        // Вызовы методов: org.lwjgl.opengl.GL.getICD, org.lwjgl.system.Checks.check, org.lwjgl.system.JNI.callPV
        // Доступ к полям: org.lwjgl.opengl.GLCapabilities.glGetNamedProgramLocalParameterIivEXT, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glGetNamedProgramLocalParameterIuivEXT(int arg0, int arg1, int arg2, int[] arg3) {
        // Байткод инструкций: 19
        // Вызовы методов: org.lwjgl.opengl.GL.getICD, org.lwjgl.system.Checks.check, org.lwjgl.system.JNI.callPV
        // Доступ к полям: org.lwjgl.opengl.GLCapabilities.glGetNamedProgramLocalParameterIuivEXT, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glGetNamedRenderbufferParameterivEXT(int arg0, int arg1, int[] arg2) {
        // Байткод инструкций: 18
        // Вызовы методов: org.lwjgl.opengl.GL.getICD, org.lwjgl.system.Checks.check, org.lwjgl.system.JNI.callPV
        // Доступ к полям: org.lwjgl.opengl.GLCapabilities.glGetNamedRenderbufferParameterivEXT, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glGetNamedFramebufferAttachmentParameterivEXT(int arg0, int arg1, int arg2, int[] arg3) {
        // Байткод инструкций: 19
        // Вызовы методов: org.lwjgl.opengl.GL.getICD, org.lwjgl.system.Checks.check, org.lwjgl.system.JNI.callPV
        // Доступ к полям: org.lwjgl.opengl.GLCapabilities.glGetNamedFramebufferAttachmentParameterivEXT, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glFramebufferDrawBuffersEXT(int arg0, int[] arg1) {
        // Байткод инструкций: 16
        // Вызовы методов: org.lwjgl.opengl.GL.getICD, org.lwjgl.system.Checks.check, org.lwjgl.system.JNI.callPV
        // Доступ к полям: org.lwjgl.opengl.GLCapabilities.glFramebufferDrawBuffersEXT, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glGetFramebufferParameterivEXT(int arg0, int arg1, int[] arg2) {
        // Байткод инструкций: 18
        // Вызовы методов: org.lwjgl.opengl.GL.getICD, org.lwjgl.system.Checks.check, org.lwjgl.system.JNI.callPV
        // Доступ к полям: org.lwjgl.opengl.GLCapabilities.glGetFramebufferParameterivEXT, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glGetVertexArrayIntegervEXT(int arg0, int arg1, int[] arg2) {
        // Байткод инструкций: 18
        // Вызовы методов: org.lwjgl.opengl.GL.getICD, org.lwjgl.system.Checks.check, org.lwjgl.system.JNI.callPV
        // Доступ к полям: org.lwjgl.opengl.GLCapabilities.glGetVertexArrayIntegervEXT, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glGetVertexArrayIntegeri_vEXT(int arg0, int arg1, int arg2, int[] arg3) {
        // Байткод инструкций: 19
        // Вызовы методов: org.lwjgl.opengl.GL.getICD, org.lwjgl.system.Checks.check, org.lwjgl.system.JNI.callPV
        // Доступ к полям: org.lwjgl.opengl.GLCapabilities.glGetVertexArrayIntegeri_vEXT, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
