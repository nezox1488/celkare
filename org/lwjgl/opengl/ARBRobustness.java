package org.lwjgl.opengl;

// Декомпилировано с демаппингом из: org/lwjgl/opengl/ARBRobustness.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public class ARBRobustness {

    // ========== ПОЛЯ ==========
    public static final int GL_GUILTY_CONTEXT_RESET_ARB = 33363;
    public static final int GL_INNOCENT_CONTEXT_RESET_ARB = 33364;
    public static final int GL_UNKNOWN_CONTEXT_RESET_ARB = 33365;
    public static final int GL_RESET_NOTIFICATION_STRATEGY_ARB = 33366;
    public static final int GL_LOSE_CONTEXT_ON_RESET_ARB = 33362;
    public static final int GL_NO_RESET_NOTIFICATION_ARB = 33377;
    public static final int GL_CONTEXT_FLAG_ROBUST_ACCESS_BIT_ARB = 4;

    // ========== МЕТОДЫ ==========

    protected ARBRobustness() {
        // Байткод инструкций: 6
        // Вызовы методов: java.lang.Object.<init>, java.lang.UnsupportedOperationException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static boolean isAvailable(org.lwjgl.opengl.GLCapabilities arg0, java.util.Set arg1) {
        // Байткод инструкций: 272
        // Строковые константы: "GL_ARB_imaging", "GL_ARB_imaging", "GL_ARB_imaging" и еще 7
        // Числовые константы: -1, -1, -1, -1, -1 и еще 12
        // Вызовы методов: java.util.Set.contains, org.lwjgl.system.Checks.checkFunctions и другие...
        // Доступ к полям: org.lwjgl.opengl.GLCapabilities.glGetGraphicsResetStatusARB, org.lwjgl.opengl.GLCapabilities.glGetMapdv, org.lwjgl.opengl.GLCapabilities.glGetnMapdvARB, org.lwjgl.opengl.GLCapabilities.glGetMapfv, org.lwjgl.opengl.GLCapabilities.glGetnMapfvARB
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static native int glGetGraphicsResetStatusARB();

    public static native void nglGetnMapdvARB(int arg0, int arg1, int arg2, long arg3);

    public static void glGetnMapdvARB(int arg0, int arg1, java.nio.DoubleBuffer arg2) {
        // Байткод инструкций: 8
        // Вызовы методов: java.nio.DoubleBuffer.remaining, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.opengl.ARBRobustness.nglGetnMapdvARB
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static double glGetnMapdARB(int arg0, int arg1) {
        // Байткод инструкций: 34
        // Вызовы методов: org.lwjgl.system.MemoryStack.stackGet, org.lwjgl.system.MemoryStack.getPointer, org.lwjgl.system.MemoryStack.callocDouble, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.opengl.ARBRobustness.nglGetnMapdvARB
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public static native void nglGetnMapfvARB(int arg0, int arg1, int arg2, long arg3);

    public static void glGetnMapfvARB(int arg0, int arg1, java.nio.FloatBuffer arg2) {
        // Байткод инструкций: 8
        // Вызовы методов: java.nio.FloatBuffer.remaining, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.opengl.ARBRobustness.nglGetnMapfvARB
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static float glGetnMapfARB(int arg0, int arg1) {
        // Байткод инструкций: 34
        // Вызовы методов: org.lwjgl.system.MemoryStack.stackGet, org.lwjgl.system.MemoryStack.getPointer, org.lwjgl.system.MemoryStack.callocFloat, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.opengl.ARBRobustness.nglGetnMapfvARB
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public static native void nglGetnMapivARB(int arg0, int arg1, int arg2, long arg3);

    public static void glGetnMapivARB(int arg0, int arg1, java.nio.IntBuffer arg2) {
        // Байткод инструкций: 8
        // Вызовы методов: java.nio.IntBuffer.remaining, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.opengl.ARBRobustness.nglGetnMapivARB
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static int glGetnMapiARB(int arg0, int arg1) {
        // Байткод инструкций: 34
        // Вызовы методов: org.lwjgl.system.MemoryStack.stackGet, org.lwjgl.system.MemoryStack.getPointer, org.lwjgl.system.MemoryStack.callocInt, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.opengl.ARBRobustness.nglGetnMapivARB
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static native void nglGetnPixelMapfvARB(int arg0, int arg1, long arg2);

    public static void glGetnPixelMapfvARB(int arg0, java.nio.FloatBuffer arg1) {
        // Байткод инструкций: 7
        // Вызовы методов: java.nio.FloatBuffer.remaining, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.opengl.ARBRobustness.nglGetnPixelMapfvARB
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static native void nglGetnPixelMapuivARB(int arg0, int arg1, long arg2);

    public static void glGetnPixelMapuivARB(int arg0, java.nio.IntBuffer arg1) {
        // Байткод инструкций: 7
        // Вызовы методов: java.nio.IntBuffer.remaining, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.opengl.ARBRobustness.nglGetnPixelMapuivARB
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static native void nglGetnPixelMapusvARB(int arg0, int arg1, long arg2);

    public static void glGetnPixelMapusvARB(int arg0, java.nio.ShortBuffer arg1) {
        // Байткод инструкций: 7
        // Вызовы методов: java.nio.ShortBuffer.remaining, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.opengl.ARBRobustness.nglGetnPixelMapusvARB
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static native void nglGetnPolygonStippleARB(int arg0, long arg1);

    public static void glGetnPolygonStippleARB(int arg0, long arg1) {
        // Байткод инструкций: 4
        // Вызовы методов: org.lwjgl.opengl.ARBRobustness.nglGetnPolygonStippleARB
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glGetnPolygonStippleARB(java.nio.ByteBuffer arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: java.nio.ByteBuffer.remaining, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.opengl.ARBRobustness.nglGetnPolygonStippleARB
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static native void nglGetnTexImageARB(int arg0, int arg1, int arg2, int arg3, int arg4, long arg5);

    public static void glGetnTexImageARB(int arg0, int arg1, int arg2, int arg3, int arg4, long arg5) {
        // Байткод инструкций: 8
        // Вызовы методов: org.lwjgl.opengl.ARBRobustness.nglGetnTexImageARB
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glGetnTexImageARB(int arg0, int arg1, int arg2, int arg3, java.nio.ByteBuffer arg4) {
        // Байткод инструкций: 10
        // Вызовы методов: java.nio.ByteBuffer.remaining, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.opengl.ARBRobustness.nglGetnTexImageARB
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glGetnTexImageARB(int arg0, int arg1, int arg2, int arg3, java.nio.ShortBuffer arg4) {
        // Байткод инструкций: 12
        // Вызовы методов: java.nio.ShortBuffer.remaining, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.opengl.ARBRobustness.nglGetnTexImageARB
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glGetnTexImageARB(int arg0, int arg1, int arg2, int arg3, java.nio.IntBuffer arg4) {
        // Байткод инструкций: 12
        // Вызовы методов: java.nio.IntBuffer.remaining, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.opengl.ARBRobustness.nglGetnTexImageARB
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glGetnTexImageARB(int arg0, int arg1, int arg2, int arg3, java.nio.FloatBuffer arg4) {
        // Байткод инструкций: 12
        // Вызовы методов: java.nio.FloatBuffer.remaining, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.opengl.ARBRobustness.nglGetnTexImageARB
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glGetnTexImageARB(int arg0, int arg1, int arg2, int arg3, java.nio.DoubleBuffer arg4) {
        // Байткод инструкций: 12
        // Вызовы методов: java.nio.DoubleBuffer.remaining, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.opengl.ARBRobustness.nglGetnTexImageARB
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static native void nglReadnPixelsARB(int arg0, int arg1, int arg2, int arg3, int arg4, int arg5, int arg6, long arg7);

    public static void glReadnPixelsARB(int arg0, int arg1, int arg2, int arg3, int arg4, int arg5, int arg6, long arg7) {
        // Байткод инструкций: 10
        // Вызовы методов: org.lwjgl.opengl.ARBRobustness.nglReadnPixelsARB
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glReadnPixelsARB(int arg0, int arg1, int arg2, int arg3, int arg4, int arg5, java.nio.ByteBuffer arg6) {
        // Байткод инструкций: 12
        // Вызовы методов: java.nio.ByteBuffer.remaining, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.opengl.ARBRobustness.nglReadnPixelsARB
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glReadnPixelsARB(int arg0, int arg1, int arg2, int arg3, int arg4, int arg5, java.nio.ShortBuffer arg6) {
        // Байткод инструкций: 14
        // Вызовы методов: java.nio.ShortBuffer.remaining, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.opengl.ARBRobustness.nglReadnPixelsARB
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glReadnPixelsARB(int arg0, int arg1, int arg2, int arg3, int arg4, int arg5, java.nio.IntBuffer arg6) {
        // Байткод инструкций: 14
        // Вызовы методов: java.nio.IntBuffer.remaining, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.opengl.ARBRobustness.nglReadnPixelsARB
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glReadnPixelsARB(int arg0, int arg1, int arg2, int arg3, int arg4, int arg5, java.nio.FloatBuffer arg6) {
        // Байткод инструкций: 14
        // Вызовы методов: java.nio.FloatBuffer.remaining, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.opengl.ARBRobustness.nglReadnPixelsARB
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static native void nglGetnColorTableARB(int arg0, int arg1, int arg2, int arg3, long arg4);

    public static void glGetnColorTableARB(int arg0, int arg1, int arg2, int arg3, long arg4) {
        // Байткод инструкций: 7
        // Вызовы методов: org.lwjgl.opengl.ARBRobustness.nglGetnColorTableARB
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glGetnColorTableARB(int arg0, int arg1, int arg2, java.nio.ByteBuffer arg3) {
        // Байткод инструкций: 9
        // Вызовы методов: java.nio.ByteBuffer.remaining, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.opengl.ARBRobustness.nglGetnColorTableARB
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glGetnColorTableARB(int arg0, int arg1, int arg2, java.nio.ShortBuffer arg3) {
        // Байткод инструкций: 11
        // Вызовы методов: java.nio.ShortBuffer.remaining, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.opengl.ARBRobustness.nglGetnColorTableARB
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glGetnColorTableARB(int arg0, int arg1, int arg2, java.nio.IntBuffer arg3) {
        // Байткод инструкций: 11
        // Вызовы методов: java.nio.IntBuffer.remaining, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.opengl.ARBRobustness.nglGetnColorTableARB
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glGetnColorTableARB(int arg0, int arg1, int arg2, java.nio.FloatBuffer arg3) {
        // Байткод инструкций: 11
        // Вызовы методов: java.nio.FloatBuffer.remaining, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.opengl.ARBRobustness.nglGetnColorTableARB
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static native void nglGetnConvolutionFilterARB(int arg0, int arg1, int arg2, int arg3, long arg4);

    public static void glGetnConvolutionFilterARB(int arg0, int arg1, int arg2, int arg3, long arg4) {
        // Байткод инструкций: 7
        // Вызовы методов: org.lwjgl.opengl.ARBRobustness.nglGetnConvolutionFilterARB
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glGetnConvolutionFilterARB(int arg0, int arg1, int arg2, java.nio.ByteBuffer arg3) {
        // Байткод инструкций: 9
        // Вызовы методов: java.nio.ByteBuffer.remaining, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.opengl.ARBRobustness.nglGetnConvolutionFilterARB
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static native void nglGetnSeparableFilterARB(int arg0, int arg1, int arg2, int arg3, long arg4, int arg5, long arg6, long arg7);

    public static void glGetnSeparableFilterARB(int arg0, int arg1, int arg2, int arg3, long arg4, int arg5, long arg6, java.nio.ByteBuffer arg7) {
        // Байткод инструкций: 11
        // Вызовы методов: org.lwjgl.system.MemoryUtil.memAddressSafe, org.lwjgl.opengl.ARBRobustness.nglGetnSeparableFilterARB
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glGetnSeparableFilterARB(int arg0, int arg1, int arg2, java.nio.ByteBuffer arg3, java.nio.ByteBuffer arg4, java.nio.ByteBuffer arg5) {
        // Байткод инструкций: 15
        // Вызовы методов: java.nio.ByteBuffer.remaining, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.system.MemoryUtil.memAddressSafe, org.lwjgl.opengl.ARBRobustness.nglGetnSeparableFilterARB
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static native void nglGetnHistogramARB(int arg0, boolean arg1, int arg2, int arg3, int arg4, long arg5);

    public static void glGetnHistogramARB(int arg0, boolean arg1, int arg2, int arg3, int arg4, long arg5) {
        // Байткод инструкций: 8
        // Вызовы методов: org.lwjgl.opengl.ARBRobustness.nglGetnHistogramARB
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glGetnHistogramARB(int arg0, boolean arg1, int arg2, int arg3, java.nio.ByteBuffer arg4) {
        // Байткод инструкций: 10
        // Вызовы методов: java.nio.ByteBuffer.remaining, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.opengl.ARBRobustness.nglGetnHistogramARB
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static native void nglGetnMinmaxARB(int arg0, boolean arg1, int arg2, int arg3, int arg4, long arg5);

    public static void glGetnMinmaxARB(int arg0, boolean arg1, int arg2, int arg3, int arg4, long arg5) {
        // Байткод инструкций: 8
        // Вызовы методов: org.lwjgl.opengl.ARBRobustness.nglGetnMinmaxARB
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glGetnMinmaxARB(int arg0, boolean arg1, int arg2, int arg3, java.nio.ByteBuffer arg4) {
        // Байткод инструкций: 10
        // Вызовы методов: java.nio.ByteBuffer.remaining, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.opengl.ARBRobustness.nglGetnMinmaxARB
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static native void nglGetnCompressedTexImageARB(int arg0, int arg1, int arg2, long arg3);

    public static void glGetnCompressedTexImageARB(int arg0, int arg1, int arg2, long arg3) {
        // Байткод инструкций: 6
        // Вызовы методов: org.lwjgl.opengl.ARBRobustness.nglGetnCompressedTexImageARB
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glGetnCompressedTexImageARB(int arg0, int arg1, java.nio.ByteBuffer arg2) {
        // Байткод инструкций: 19
        // Числовые константы: 34464
        // Вызовы методов: org.lwjgl.opengl.GL11.glGetTexLevelParameteri, org.lwjgl.system.Checks.check, java.nio.ByteBuffer.remaining, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.opengl.ARBRobustness.nglGetnCompressedTexImageARB
        // Доступ к полям: org.lwjgl.system.Checks.CHECKS, org.lwjgl.system.Checks.DEBUG
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static native void nglGetnUniformfvARB(int arg0, int arg1, int arg2, long arg3);

    public static void glGetnUniformfvARB(int arg0, int arg1, java.nio.FloatBuffer arg2) {
        // Байткод инструкций: 8
        // Вызовы методов: java.nio.FloatBuffer.remaining, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.opengl.ARBRobustness.nglGetnUniformfvARB
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static float glGetnUniformfARB(int arg0, int arg1) {
        // Байткод инструкций: 34
        // Вызовы методов: org.lwjgl.system.MemoryStack.stackGet, org.lwjgl.system.MemoryStack.getPointer, org.lwjgl.system.MemoryStack.callocFloat, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.opengl.ARBRobustness.nglGetnUniformfvARB
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public static native void nglGetnUniformivARB(int arg0, int arg1, int arg2, long arg3);

    public static void glGetnUniformivARB(int arg0, int arg1, java.nio.IntBuffer arg2) {
        // Байткод инструкций: 8
        // Вызовы методов: java.nio.IntBuffer.remaining, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.opengl.ARBRobustness.nglGetnUniformivARB
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static int glGetnUniformiARB(int arg0, int arg1) {
        // Байткод инструкций: 34
        // Вызовы методов: org.lwjgl.system.MemoryStack.stackGet, org.lwjgl.system.MemoryStack.getPointer, org.lwjgl.system.MemoryStack.callocInt, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.opengl.ARBRobustness.nglGetnUniformivARB
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static native void nglGetnUniformuivARB(int arg0, int arg1, int arg2, long arg3);

    public static void glGetnUniformuivARB(int arg0, int arg1, java.nio.IntBuffer arg2) {
        // Байткод инструкций: 8
        // Вызовы методов: java.nio.IntBuffer.remaining, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.opengl.ARBRobustness.nglGetnUniformuivARB
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static int glGetnUniformuiARB(int arg0, int arg1) {
        // Байткод инструкций: 34
        // Вызовы методов: org.lwjgl.system.MemoryStack.stackGet, org.lwjgl.system.MemoryStack.getPointer, org.lwjgl.system.MemoryStack.callocInt, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.opengl.ARBRobustness.nglGetnUniformuivARB
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static native void nglGetnUniformdvARB(int arg0, int arg1, int arg2, long arg3);

    public static void glGetnUniformdvARB(int arg0, int arg1, java.nio.DoubleBuffer arg2) {
        // Байткод инструкций: 8
        // Вызовы методов: java.nio.DoubleBuffer.remaining, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.opengl.ARBRobustness.nglGetnUniformdvARB
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static double glGetnUniformdARB(int arg0, int arg1) {
        // Байткод инструкций: 34
        // Вызовы методов: org.lwjgl.system.MemoryStack.stackGet, org.lwjgl.system.MemoryStack.getPointer, org.lwjgl.system.MemoryStack.callocDouble, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.opengl.ARBRobustness.nglGetnUniformdvARB
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public static void glGetnMapdvARB(int arg0, int arg1, double[] arg2) {
        // Байткод инструкций: 17
        // Вызовы методов: org.lwjgl.opengl.GL.getICD, org.lwjgl.system.Checks.check, org.lwjgl.system.JNI.callPV
        // Доступ к полям: org.lwjgl.opengl.GLCapabilities.glGetnMapdvARB, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glGetnMapfvARB(int arg0, int arg1, float[] arg2) {
        // Байткод инструкций: 17
        // Вызовы методов: org.lwjgl.opengl.GL.getICD, org.lwjgl.system.Checks.check, org.lwjgl.system.JNI.callPV
        // Доступ к полям: org.lwjgl.opengl.GLCapabilities.glGetnMapfvARB, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glGetnMapivARB(int arg0, int arg1, int[] arg2) {
        // Байткод инструкций: 17
        // Вызовы методов: org.lwjgl.opengl.GL.getICD, org.lwjgl.system.Checks.check, org.lwjgl.system.JNI.callPV
        // Доступ к полям: org.lwjgl.opengl.GLCapabilities.glGetnMapivARB, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glGetnPixelMapfvARB(int arg0, float[] arg1) {
        // Байткод инструкций: 16
        // Вызовы методов: org.lwjgl.opengl.GL.getICD, org.lwjgl.system.Checks.check, org.lwjgl.system.JNI.callPV
        // Доступ к полям: org.lwjgl.opengl.GLCapabilities.glGetnPixelMapfvARB, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glGetnPixelMapuivARB(int arg0, int[] arg1) {
        // Байткод инструкций: 16
        // Вызовы методов: org.lwjgl.opengl.GL.getICD, org.lwjgl.system.Checks.check, org.lwjgl.system.JNI.callPV
        // Доступ к полям: org.lwjgl.opengl.GLCapabilities.glGetnPixelMapuivARB, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glGetnPixelMapusvARB(int arg0, short[] arg1) {
        // Байткод инструкций: 16
        // Вызовы методов: org.lwjgl.opengl.GL.getICD, org.lwjgl.system.Checks.check, org.lwjgl.system.JNI.callPV
        // Доступ к полям: org.lwjgl.opengl.GLCapabilities.glGetnPixelMapusvARB, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glGetnTexImageARB(int arg0, int arg1, int arg2, int arg3, short[] arg4) {
        // Байткод инструкций: 21
        // Вызовы методов: org.lwjgl.opengl.GL.getICD, org.lwjgl.system.Checks.check, org.lwjgl.system.JNI.callPV
        // Доступ к полям: org.lwjgl.opengl.GLCapabilities.glGetnTexImageARB, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glGetnTexImageARB(int arg0, int arg1, int arg2, int arg3, int[] arg4) {
        // Байткод инструкций: 21
        // Вызовы методов: org.lwjgl.opengl.GL.getICD, org.lwjgl.system.Checks.check, org.lwjgl.system.JNI.callPV
        // Доступ к полям: org.lwjgl.opengl.GLCapabilities.glGetnTexImageARB, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glGetnTexImageARB(int arg0, int arg1, int arg2, int arg3, float[] arg4) {
        // Байткод инструкций: 21
        // Вызовы методов: org.lwjgl.opengl.GL.getICD, org.lwjgl.system.Checks.check, org.lwjgl.system.JNI.callPV
        // Доступ к полям: org.lwjgl.opengl.GLCapabilities.glGetnTexImageARB, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glGetnTexImageARB(int arg0, int arg1, int arg2, int arg3, double[] arg4) {
        // Байткод инструкций: 21
        // Вызовы методов: org.lwjgl.opengl.GL.getICD, org.lwjgl.system.Checks.check, org.lwjgl.system.JNI.callPV
        // Доступ к полям: org.lwjgl.opengl.GLCapabilities.glGetnTexImageARB, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glReadnPixelsARB(int arg0, int arg1, int arg2, int arg3, int arg4, int arg5, short[] arg6) {
        // Байткод инструкций: 23
        // Вызовы методов: org.lwjgl.opengl.GL.getICD, org.lwjgl.system.Checks.check, org.lwjgl.system.JNI.callPV
        // Доступ к полям: org.lwjgl.opengl.GLCapabilities.glReadnPixelsARB, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glReadnPixelsARB(int arg0, int arg1, int arg2, int arg3, int arg4, int arg5, int[] arg6) {
        // Байткод инструкций: 23
        // Вызовы методов: org.lwjgl.opengl.GL.getICD, org.lwjgl.system.Checks.check, org.lwjgl.system.JNI.callPV
        // Доступ к полям: org.lwjgl.opengl.GLCapabilities.glReadnPixelsARB, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glReadnPixelsARB(int arg0, int arg1, int arg2, int arg3, int arg4, int arg5, float[] arg6) {
        // Байткод инструкций: 23
        // Вызовы методов: org.lwjgl.opengl.GL.getICD, org.lwjgl.system.Checks.check, org.lwjgl.system.JNI.callPV
        // Доступ к полям: org.lwjgl.opengl.GLCapabilities.glReadnPixelsARB, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glGetnColorTableARB(int arg0, int arg1, int arg2, short[] arg3) {
        // Байткод инструкций: 20
        // Вызовы методов: org.lwjgl.opengl.GL.getICD, org.lwjgl.system.Checks.check, org.lwjgl.system.JNI.callPV
        // Доступ к полям: org.lwjgl.opengl.GLCapabilities.glGetnColorTableARB, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glGetnColorTableARB(int arg0, int arg1, int arg2, int[] arg3) {
        // Байткод инструкций: 20
        // Вызовы методов: org.lwjgl.opengl.GL.getICD, org.lwjgl.system.Checks.check, org.lwjgl.system.JNI.callPV
        // Доступ к полям: org.lwjgl.opengl.GLCapabilities.glGetnColorTableARB, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glGetnColorTableARB(int arg0, int arg1, int arg2, float[] arg3) {
        // Байткод инструкций: 20
        // Вызовы методов: org.lwjgl.opengl.GL.getICD, org.lwjgl.system.Checks.check, org.lwjgl.system.JNI.callPV
        // Доступ к полям: org.lwjgl.opengl.GLCapabilities.glGetnColorTableARB, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glGetnUniformfvARB(int arg0, int arg1, float[] arg2) {
        // Байткод инструкций: 17
        // Вызовы методов: org.lwjgl.opengl.GL.getICD, org.lwjgl.system.Checks.check, org.lwjgl.system.JNI.callPV
        // Доступ к полям: org.lwjgl.opengl.GLCapabilities.glGetnUniformfvARB, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glGetnUniformivARB(int arg0, int arg1, int[] arg2) {
        // Байткод инструкций: 17
        // Вызовы методов: org.lwjgl.opengl.GL.getICD, org.lwjgl.system.Checks.check, org.lwjgl.system.JNI.callPV
        // Доступ к полям: org.lwjgl.opengl.GLCapabilities.glGetnUniformivARB, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glGetnUniformuivARB(int arg0, int arg1, int[] arg2) {
        // Байткод инструкций: 17
        // Вызовы методов: org.lwjgl.opengl.GL.getICD, org.lwjgl.system.Checks.check, org.lwjgl.system.JNI.callPV
        // Доступ к полям: org.lwjgl.opengl.GLCapabilities.glGetnUniformuivARB, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glGetnUniformdvARB(int arg0, int arg1, double[] arg2) {
        // Байткод инструкций: 17
        // Вызовы методов: org.lwjgl.opengl.GL.getICD, org.lwjgl.system.Checks.check, org.lwjgl.system.JNI.callPV
        // Доступ к полям: org.lwjgl.opengl.GLCapabilities.glGetnUniformdvARB, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
