package org.lwjgl.opengl;

// Декомпилировано с демаппингом из: org/lwjgl/opengl/ARBShadingLanguageInclude.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public class ARBShadingLanguageInclude {

    // ========== ПОЛЯ ==========
    public static final int GL_SHADER_INCLUDE_ARB = 36270;
    public static final int GL_NAMED_STRING_LENGTH_ARB = 36329;
    public static final int GL_NAMED_STRING_TYPE_ARB = 36330;

    // ========== МЕТОДЫ ==========

    protected ARBShadingLanguageInclude() {
        // Байткод инструкций: 6
        // Вызовы методов: java.lang.Object.<init>, java.lang.UnsupportedOperationException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static boolean isAvailable(org.lwjgl.opengl.GLCapabilities arg0) {
        // Байткод инструкций: 34
        // Вызовы методов: org.lwjgl.system.Checks.checkFunctions
        // Доступ к полям: org.lwjgl.opengl.GLCapabilities.glNamedStringARB, org.lwjgl.opengl.GLCapabilities.glDeleteNamedStringARB, org.lwjgl.opengl.GLCapabilities.glCompileShaderIncludeARB, org.lwjgl.opengl.GLCapabilities.glIsNamedStringARB, org.lwjgl.opengl.GLCapabilities.glGetNamedStringARB
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static native void nglNamedStringARB(int arg0, int arg1, long arg2, int arg3, long arg4);

    public static void glNamedStringARB(int arg0, java.nio.ByteBuffer arg1, java.nio.ByteBuffer arg2) {
        // Байткод инструкций: 11
        // Вызовы методов: java.nio.ByteBuffer.remaining, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.opengl.ARBShadingLanguageInclude.nglNamedStringARB
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glNamedStringARB(int arg0, java.lang.CharSequence arg1, java.lang.CharSequence arg2) {
        // Байткод инструкций: 43
        // Вызовы методов: org.lwjgl.system.MemoryStack.stackGet, org.lwjgl.system.MemoryStack.getPointer, org.lwjgl.system.MemoryStack.nASCII, org.lwjgl.system.MemoryStack.getPointerAddress, org.lwjgl.system.MemoryStack.nUTF8
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static native void nglDeleteNamedStringARB(int arg0, long arg1);

    public static void glDeleteNamedStringARB(java.nio.ByteBuffer arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: java.nio.ByteBuffer.remaining, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.opengl.ARBShadingLanguageInclude.nglDeleteNamedStringARB
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glDeleteNamedStringARB(java.lang.CharSequence arg0) {
        // Байткод инструкций: 32
        // Вызовы методов: org.lwjgl.system.MemoryStack.stackGet, org.lwjgl.system.MemoryStack.getPointer, org.lwjgl.system.MemoryStack.nASCII, org.lwjgl.system.MemoryStack.getPointerAddress, org.lwjgl.opengl.ARBShadingLanguageInclude.nglDeleteNamedStringARB
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static native void nglCompileShaderIncludeARB(int arg0, int arg1, long arg2, long arg3);

    public static void glCompileShaderIncludeARB(int arg0, org.lwjgl.PointerBuffer arg1, java.nio.IntBuffer arg2) {
        // Байткод инструкций: 16
        // Вызовы методов: org.lwjgl.PointerBuffer.remaining, org.lwjgl.system.Checks.checkSafe, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.system.MemoryUtil.memAddressSafe, org.lwjgl.opengl.ARBShadingLanguageInclude.nglCompileShaderIncludeARB
        // Доступ к полям: org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static native boolean nglIsNamedStringARB(int arg0, long arg1);

    public static boolean glIsNamedStringARB(java.nio.ByteBuffer arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: java.nio.ByteBuffer.remaining, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.opengl.ARBShadingLanguageInclude.nglIsNamedStringARB
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static boolean glIsNamedStringARB(java.lang.CharSequence arg0) {
        // Байткод инструкций: 32
        // Вызовы методов: org.lwjgl.system.MemoryStack.stackGet, org.lwjgl.system.MemoryStack.getPointer, org.lwjgl.system.MemoryStack.nASCII, org.lwjgl.system.MemoryStack.getPointerAddress, org.lwjgl.opengl.ARBShadingLanguageInclude.nglIsNamedStringARB
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static native void nglGetNamedStringARB(int arg0, long arg1, int arg2, long arg3, long arg4);

    public static void glGetNamedStringARB(java.nio.ByteBuffer arg0, java.nio.IntBuffer arg1, java.nio.ByteBuffer arg2) {
        // Байткод инструкций: 18
        // Вызовы методов: org.lwjgl.system.Checks.checkSafe, java.nio.ByteBuffer.remaining, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.system.MemoryUtil.memAddressSafe, org.lwjgl.opengl.ARBShadingLanguageInclude.nglGetNamedStringARB
        // Доступ к полям: org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glGetNamedStringARB(java.lang.CharSequence arg0, java.nio.IntBuffer arg1, java.nio.ByteBuffer arg2) {
        // Байткод инструкций: 44
        // Вызовы методов: org.lwjgl.system.Checks.checkSafe, org.lwjgl.system.MemoryStack.stackGet, org.lwjgl.system.MemoryStack.getPointer, org.lwjgl.system.MemoryStack.nASCII, org.lwjgl.system.MemoryStack.getPointerAddress
        // Доступ к полям: org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static java.lang.String glGetNamedStringARB(java.lang.CharSequence arg0, int arg1) {
        // Байткод инструкций: 50
        // Вызовы методов: org.lwjgl.system.MemoryStack.stackGet, org.lwjgl.system.MemoryStack.getPointer, org.lwjgl.system.MemoryStack.nASCII, org.lwjgl.system.MemoryStack.getPointerAddress, org.lwjgl.system.MemoryStack.ints
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.lang.String glGetNamedStringARB(java.lang.CharSequence arg0) {
        // Байткод инструкций: 6
        // Числовые константы: 36329
        // Вызовы методов: org.lwjgl.opengl.ARBShadingLanguageInclude.glGetNamedStringiARB, org.lwjgl.opengl.ARBShadingLanguageInclude.glGetNamedStringARB
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static native void nglGetNamedStringivARB(int arg0, long arg1, int arg2, long arg3);

    public static void glGetNamedStringivARB(java.nio.ByteBuffer arg0, int arg1, java.nio.IntBuffer arg2) {
        // Байткод инструкций: 15
        // Вызовы методов: org.lwjgl.system.Checks.check, java.nio.ByteBuffer.remaining, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.opengl.ARBShadingLanguageInclude.nglGetNamedStringivARB
        // Доступ к полям: org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glGetNamedStringivARB(java.lang.CharSequence arg0, int arg1, java.nio.IntBuffer arg2) {
        // Байткод инструкций: 41
        // Вызовы методов: org.lwjgl.system.Checks.check, org.lwjgl.system.MemoryStack.stackGet, org.lwjgl.system.MemoryStack.getPointer, org.lwjgl.system.MemoryStack.nASCII, org.lwjgl.system.MemoryStack.getPointerAddress
        // Доступ к полям: org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static int glGetNamedStringiARB(java.lang.CharSequence arg0, int arg1) {
        // Байткод инструкций: 42
        // Вызовы методов: org.lwjgl.system.MemoryStack.stackGet, org.lwjgl.system.MemoryStack.getPointer, org.lwjgl.system.MemoryStack.nASCII, org.lwjgl.system.MemoryStack.getPointerAddress, org.lwjgl.system.MemoryStack.callocInt
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static void glCompileShaderIncludeARB(int arg0, org.lwjgl.PointerBuffer arg1, int[] arg2) {
        // Байткод инструкций: 22
        // Вызовы методов: org.lwjgl.opengl.GL.getICD, org.lwjgl.system.Checks.check, org.lwjgl.PointerBuffer.remaining, org.lwjgl.system.Checks.checkSafe, org.lwjgl.system.MemoryUtil.memAddress
        // Доступ к полям: org.lwjgl.opengl.GLCapabilities.glCompileShaderIncludeARB, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glGetNamedStringARB(java.nio.ByteBuffer arg0, int[] arg1, java.nio.ByteBuffer arg2) {
        // Байткод инструкций: 24
        // Вызовы методов: org.lwjgl.opengl.GL.getICD, org.lwjgl.system.Checks.check, org.lwjgl.system.Checks.checkSafe, java.nio.ByteBuffer.remaining, org.lwjgl.system.MemoryUtil.memAddress
        // Доступ к полям: org.lwjgl.opengl.GLCapabilities.glGetNamedStringARB, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glGetNamedStringARB(java.lang.CharSequence arg0, int[] arg1, java.nio.ByteBuffer arg2) {
        // Байткод инструкций: 50
        // Вызовы методов: org.lwjgl.opengl.GL.getICD, org.lwjgl.system.Checks.check, org.lwjgl.system.Checks.checkSafe, org.lwjgl.system.MemoryStack.stackGet, org.lwjgl.system.MemoryStack.getPointer
        // Доступ к полям: org.lwjgl.opengl.GLCapabilities.glGetNamedStringARB, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glGetNamedStringivARB(java.nio.ByteBuffer arg0, int arg1, int[] arg2) {
        // Байткод инструкций: 21
        // Вызовы методов: org.lwjgl.opengl.GL.getICD, org.lwjgl.system.Checks.check, java.nio.ByteBuffer.remaining, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.system.JNI.callPPV
        // Доступ к полям: org.lwjgl.opengl.GLCapabilities.glGetNamedStringivARB, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glGetNamedStringivARB(java.lang.CharSequence arg0, int arg1, int[] arg2) {
        // Байткод инструкций: 47
        // Вызовы методов: org.lwjgl.opengl.GL.getICD, org.lwjgl.system.Checks.check, org.lwjgl.system.MemoryStack.stackGet, org.lwjgl.system.MemoryStack.getPointer, org.lwjgl.system.MemoryStack.nASCII
        // Доступ к полям: org.lwjgl.opengl.GLCapabilities.glGetNamedStringivARB, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
