package org.lwjgl.opengl;

// Декомпилировано с демаппингом из: org/lwjgl/opengl/EXTTransformFeedback.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public class EXTTransformFeedback {

    // ========== ПОЛЯ ==========
    public static final int GL_TRANSFORM_FEEDBACK_BUFFER_EXT = 35982;
    public static final int GL_TRANSFORM_FEEDBACK_BUFFER_START_EXT = 35972;
    public static final int GL_TRANSFORM_FEEDBACK_BUFFER_SIZE_EXT = 35973;
    public static final int GL_TRANSFORM_FEEDBACK_BUFFER_BINDING_EXT = 35983;
    public static final int GL_INTERLEAVED_ATTRIBS_EXT = 35980;
    public static final int GL_SEPARATE_ATTRIBS_EXT = 35981;
    public static final int GL_PRIMITIVES_GENERATED_EXT = 35975;
    public static final int GL_TRANSFORM_FEEDBACK_PRIMITIVES_WRITTEN_EXT = 35976;
    public static final int GL_RASTERIZER_DISCARD_EXT = 35977;
    public static final int GL_MAX_TRANSFORM_FEEDBACK_INTERLEAVED_COMPONENTS_EXT = 35978;
    public static final int GL_MAX_TRANSFORM_FEEDBACK_SEPARATE_ATTRIBS_EXT = 35979;
    public static final int GL_MAX_TRANSFORM_FEEDBACK_SEPARATE_COMPONENTS_EXT = 35968;
    public static final int GL_TRANSFORM_FEEDBACK_VARYINGS_EXT = 35971;
    public static final int GL_TRANSFORM_FEEDBACK_BUFFER_MODE_EXT = 35967;
    public static final int GL_TRANSFORM_FEEDBACK_VARYING_MAX_LENGTH_EXT = 35958;

    // ========== МЕТОДЫ ==========

    protected EXTTransformFeedback() {
        // Байткод инструкций: 6
        // Вызовы методов: java.lang.Object.<init>, java.lang.UnsupportedOperationException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static boolean isAvailable(org.lwjgl.opengl.GLCapabilities arg0) {
        // Байткод инструкций: 49
        // Вызовы методов: org.lwjgl.system.Checks.checkFunctions
        // Доступ к полям: org.lwjgl.opengl.GLCapabilities.glBindBufferRangeEXT, org.lwjgl.opengl.GLCapabilities.glBindBufferOffsetEXT, org.lwjgl.opengl.GLCapabilities.glBindBufferBaseEXT, org.lwjgl.opengl.GLCapabilities.glBeginTransformFeedbackEXT, org.lwjgl.opengl.GLCapabilities.glEndTransformFeedbackEXT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static native void glBindBufferRangeEXT(int arg0, int arg1, int arg2, long arg3, long arg4);

    public static native void glBindBufferOffsetEXT(int arg0, int arg1, int arg2, long arg3);

    public static native void glBindBufferBaseEXT(int arg0, int arg1, int arg2);

    public static native void glBeginTransformFeedbackEXT(int arg0);

    public static native void glEndTransformFeedbackEXT();

    public static native void nglTransformFeedbackVaryingsEXT(int arg0, int arg1, long arg2, int arg3);

    public static void glTransformFeedbackVaryingsEXT(int arg0, org.lwjgl.PointerBuffer arg1, int arg2) {
        // Байткод инструкций: 8
        // Вызовы методов: org.lwjgl.PointerBuffer.remaining, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.opengl.EXTTransformFeedback.nglTransformFeedbackVaryingsEXT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glTransformFeedbackVaryingsEXT(int arg0, java.lang.CharSequence[] arg1, int arg2) {
        // Байткод инструкций: 36
        // Вызовы методов: org.lwjgl.system.MemoryStack.stackGet, org.lwjgl.system.MemoryStack.getPointer, org.lwjgl.system.APIUtil.apiArray, org.lwjgl.opengl.EXTTransformFeedback.nglTransformFeedbackVaryingsEXT, org.lwjgl.system.APIUtil.apiArrayFree
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glTransformFeedbackVaryingsEXT(int arg0, java.lang.CharSequence arg1, int arg2) {
        // Байткод инструкций: 39
        // Вызовы методов: org.lwjgl.system.MemoryStack.stackGet, org.lwjgl.system.MemoryStack.getPointer, org.lwjgl.system.APIUtil.apiArray, org.lwjgl.opengl.EXTTransformFeedback.nglTransformFeedbackVaryingsEXT, org.lwjgl.system.APIUtil.apiArrayFree
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static native void nglGetTransformFeedbackVaryingEXT(int arg0, int arg1, int arg2, long arg3, long arg4, long arg5, long arg6);

    public static void glGetTransformFeedbackVaryingEXT(int arg0, int arg1, java.nio.IntBuffer arg2, java.nio.IntBuffer arg3, java.nio.IntBuffer arg4, java.nio.ByteBuffer arg5) {
        // Байткод инструкций: 26
        // Вызовы методов: org.lwjgl.system.Checks.checkSafe, org.lwjgl.system.Checks.check, java.nio.ByteBuffer.remaining, org.lwjgl.system.MemoryUtil.memAddressSafe, org.lwjgl.system.MemoryUtil.memAddress
        // Доступ к полям: org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static java.lang.String glGetTransformFeedbackVaryingEXT(int arg0, int arg1, int arg2, java.nio.IntBuffer arg3, java.nio.IntBuffer arg4) {
        // Байткод инструкций: 55
        // Вызовы методов: org.lwjgl.system.Checks.check, org.lwjgl.system.MemoryStack.stackGet, org.lwjgl.system.MemoryStack.getPointer, org.lwjgl.system.MemoryStack.ints, org.lwjgl.system.MemoryStack.malloc и другие...
        // Доступ к полям: org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.lang.String glGetTransformFeedbackVaryingEXT(int arg0, int arg1, java.nio.IntBuffer arg2, java.nio.IntBuffer arg3) {
        // Байткод инструкций: 18
        // Числовые константы: 35958, 35958
        // Вызовы методов: org.lwjgl.opengl.GL.getCapabilities, org.lwjgl.opengl.GL20.glGetProgrami, org.lwjgl.opengl.ARBShaderObjects.glGetObjectParameteriARB, org.lwjgl.opengl.EXTTransformFeedback.glGetTransformFeedbackVaryingEXT
        // Доступ к полям: org.lwjgl.opengl.GLCapabilities.OpenGL20
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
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

    public static void glGetTransformFeedbackVaryingEXT(int arg0, int arg1, int[] arg2, int[] arg3, int[] arg4, java.nio.ByteBuffer arg5) {
        // Байткод инструкций: 30
        // Вызовы методов: org.lwjgl.opengl.GL.getICD, org.lwjgl.system.Checks.check, org.lwjgl.system.Checks.checkSafe, java.nio.ByteBuffer.remaining, org.lwjgl.system.MemoryUtil.memAddress
        // Доступ к полям: org.lwjgl.opengl.GLCapabilities.glGetTransformFeedbackVaryingEXT, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glGetIntegerIndexedvEXT(int arg0, int arg1, int[] arg2) {
        // Байткод инструкций: 5
        // Вызовы методов: org.lwjgl.opengl.EXTDrawBuffers2.glGetIntegerIndexedvEXT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
