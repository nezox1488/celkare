package org.lwjgl.opengl;

// Декомпилировано с демаппингом из: org/lwjgl/opengl/ARBTextureCompression.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public class ARBTextureCompression {

    // ========== ПОЛЯ ==========
    public static final int GL_COMPRESSED_ALPHA_ARB = 34025;
    public static final int GL_COMPRESSED_LUMINANCE_ARB = 34026;
    public static final int GL_COMPRESSED_LUMINANCE_ALPHA_ARB = 34027;
    public static final int GL_COMPRESSED_INTENSITY_ARB = 34028;
    public static final int GL_COMPRESSED_RGB_ARB = 34029;
    public static final int GL_COMPRESSED_RGBA_ARB = 34030;
    public static final int GL_TEXTURE_COMPRESSION_HINT_ARB = 34031;
    public static final int GL_TEXTURE_COMPRESSED_IMAGE_SIZE_ARB = 34464;
    public static final int GL_TEXTURE_COMPRESSED_ARB = 34465;
    public static final int GL_NUM_COMPRESSED_TEXTURE_FORMATS_ARB = 34466;
    public static final int GL_COMPRESSED_TEXTURE_FORMATS_ARB = 34467;

    // ========== МЕТОДЫ ==========

    protected ARBTextureCompression() {
        // Байткод инструкций: 6
        // Вызовы методов: java.lang.Object.<init>, java.lang.UnsupportedOperationException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static boolean isAvailable(org.lwjgl.opengl.GLCapabilities arg0) {
        // Байткод инструкций: 39
        // Вызовы методов: org.lwjgl.system.Checks.checkFunctions
        // Доступ к полям: org.lwjgl.opengl.GLCapabilities.glCompressedTexImage3DARB, org.lwjgl.opengl.GLCapabilities.glCompressedTexImage2DARB, org.lwjgl.opengl.GLCapabilities.glCompressedTexImage1DARB, org.lwjgl.opengl.GLCapabilities.glCompressedTexSubImage3DARB, org.lwjgl.opengl.GLCapabilities.glCompressedTexSubImage2DARB
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static native void nglCompressedTexImage3DARB(int arg0, int arg1, int arg2, int arg3, int arg4, int arg5, int arg6, int arg7, long arg8);

    public static void glCompressedTexImage3DARB(int arg0, int arg1, int arg2, int arg3, int arg4, int arg5, int arg6, int arg7, long arg8) {
        // Байткод инструкций: 11
        // Вызовы методов: org.lwjgl.opengl.ARBTextureCompression.nglCompressedTexImage3DARB
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glCompressedTexImage3DARB(int arg0, int arg1, int arg2, int arg3, int arg4, int arg5, java.nio.ByteBuffer arg6) {
        // Байткод инструкций: 13
        // Вызовы методов: java.nio.ByteBuffer.remaining, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.opengl.ARBTextureCompression.nglCompressedTexImage3DARB
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static native void nglCompressedTexImage2DARB(int arg0, int arg1, int arg2, int arg3, int arg4, int arg5, int arg6, long arg7);

    public static void glCompressedTexImage2DARB(int arg0, int arg1, int arg2, int arg3, int arg4, int arg5, int arg6, long arg7) {
        // Байткод инструкций: 10
        // Вызовы методов: org.lwjgl.opengl.ARBTextureCompression.nglCompressedTexImage2DARB
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glCompressedTexImage2DARB(int arg0, int arg1, int arg2, int arg3, int arg4, java.nio.ByteBuffer arg5) {
        // Байткод инструкций: 12
        // Вызовы методов: java.nio.ByteBuffer.remaining, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.opengl.ARBTextureCompression.nglCompressedTexImage2DARB
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static native void nglCompressedTexImage1DARB(int arg0, int arg1, int arg2, int arg3, int arg4, int arg5, long arg6);

    public static void glCompressedTexImage1DARB(int arg0, int arg1, int arg2, int arg3, int arg4, int arg5, long arg6) {
        // Байткод инструкций: 9
        // Вызовы методов: org.lwjgl.opengl.ARBTextureCompression.nglCompressedTexImage1DARB
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glCompressedTexImage1DARB(int arg0, int arg1, int arg2, int arg3, java.nio.ByteBuffer arg4) {
        // Байткод инструкций: 11
        // Вызовы методов: java.nio.ByteBuffer.remaining, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.opengl.ARBTextureCompression.nglCompressedTexImage1DARB
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static native void nglCompressedTexSubImage3DARB(int arg0, int arg1, int arg2, int arg3, int arg4, int arg5, int arg6, int arg7, int arg8, int arg9, long arg10);

    public static void glCompressedTexSubImage3DARB(int arg0, int arg1, int arg2, int arg3, int arg4, int arg5, int arg6, int arg7, int arg8, int arg9, long arg10) {
        // Байткод инструкций: 13
        // Вызовы методов: org.lwjgl.opengl.ARBTextureCompression.nglCompressedTexSubImage3DARB
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glCompressedTexSubImage3DARB(int arg0, int arg1, int arg2, int arg3, int arg4, int arg5, int arg6, int arg7, int arg8, java.nio.ByteBuffer arg9) {
        // Байткод инструкций: 15
        // Вызовы методов: java.nio.ByteBuffer.remaining, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.opengl.ARBTextureCompression.nglCompressedTexSubImage3DARB
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static native void nglCompressedTexSubImage2DARB(int arg0, int arg1, int arg2, int arg3, int arg4, int arg5, int arg6, int arg7, long arg8);

    public static void glCompressedTexSubImage2DARB(int arg0, int arg1, int arg2, int arg3, int arg4, int arg5, int arg6, int arg7, long arg8) {
        // Байткод инструкций: 11
        // Вызовы методов: org.lwjgl.opengl.ARBTextureCompression.nglCompressedTexSubImage2DARB
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glCompressedTexSubImage2DARB(int arg0, int arg1, int arg2, int arg3, int arg4, int arg5, int arg6, java.nio.ByteBuffer arg7) {
        // Байткод инструкций: 13
        // Вызовы методов: java.nio.ByteBuffer.remaining, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.opengl.ARBTextureCompression.nglCompressedTexSubImage2DARB
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static native void nglCompressedTexSubImage1DARB(int arg0, int arg1, int arg2, int arg3, int arg4, int arg5, long arg6);

    public static void glCompressedTexSubImage1DARB(int arg0, int arg1, int arg2, int arg3, int arg4, int arg5, long arg6) {
        // Байткод инструкций: 9
        // Вызовы методов: org.lwjgl.opengl.ARBTextureCompression.nglCompressedTexSubImage1DARB
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glCompressedTexSubImage1DARB(int arg0, int arg1, int arg2, int arg3, int arg4, java.nio.ByteBuffer arg5) {
        // Байткод инструкций: 11
        // Вызовы методов: java.nio.ByteBuffer.remaining, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.opengl.ARBTextureCompression.nglCompressedTexSubImage1DARB
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static native void nglGetCompressedTexImageARB(int arg0, int arg1, long arg2);

    public static void glGetCompressedTexImageARB(int arg0, int arg1, java.nio.ByteBuffer arg2) {
        // Байткод инструкций: 17
        // Числовые константы: 34464
        // Вызовы методов: org.lwjgl.opengl.GL11.glGetTexLevelParameteri, org.lwjgl.system.Checks.check, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.opengl.ARBTextureCompression.nglGetCompressedTexImageARB
        // Доступ к полям: org.lwjgl.system.Checks.CHECKS, org.lwjgl.system.Checks.DEBUG
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glGetCompressedTexImageARB(int arg0, int arg1, long arg2) {
        // Байткод инструкций: 5
        // Вызовы методов: org.lwjgl.opengl.ARBTextureCompression.nglGetCompressedTexImageARB
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
