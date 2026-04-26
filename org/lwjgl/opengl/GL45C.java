package org.lwjgl.opengl;

// Декомпилировано с демаппингом из: org/lwjgl/opengl/GL45C.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public class GL45C extends org.lwjgl.opengl.GL44C {

    // ========== ПОЛЯ ==========
    public static final int GL_NEGATIVE_ONE_TO_ONE = 37726;
    public static final int GL_ZERO_TO_ONE = 37727;
    public static final int GL_CLIP_ORIGIN = 37724;
    public static final int GL_CLIP_DEPTH_MODE = 37725;
    public static final int GL_QUERY_WAIT_INVERTED = 36375;
    public static final int GL_QUERY_NO_WAIT_INVERTED = 36376;
    public static final int GL_QUERY_BY_REGION_WAIT_INVERTED = 36377;
    public static final int GL_QUERY_BY_REGION_NO_WAIT_INVERTED = 36378;
    public static final int GL_MAX_CULL_DISTANCES = 33529;
    public static final int GL_MAX_COMBINED_CLIP_AND_CULL_DISTANCES = 33530;
    public static final int GL_TEXTURE_TARGET = 4102;
    public static final int GL_QUERY_TARGET = 33514;
    public static final int GL_CONTEXT_RELEASE_BEHAVIOR = 33531;
    public static final int GL_CONTEXT_RELEASE_BEHAVIOR_FLUSH = 33532;
    public static final int GL_GUILTY_CONTEXT_RESET = 33363;
    public static final int GL_INNOCENT_CONTEXT_RESET = 33364;
    public static final int GL_UNKNOWN_CONTEXT_RESET = 33365;
    public static final int GL_RESET_NOTIFICATION_STRATEGY = 33366;
    public static final int GL_LOSE_CONTEXT_ON_RESET = 33362;
    public static final int GL_NO_RESET_NOTIFICATION = 33377;
    public static final int GL_CONTEXT_FLAG_ROBUST_ACCESS_BIT = 4;
    public static final int GL_CONTEXT_LOST = 1287;

    // ========== МЕТОДЫ ==========

    protected GL45C() {
        // Байткод инструкций: 6
        // Вызовы методов: org.lwjgl.opengl.GL44C.<init>, java.lang.UnsupportedOperationException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static native void glClipControl(int arg0, int arg1);

    public static native void nglCreateTransformFeedbacks(int arg0, long arg1);

    public static void glCreateTransformFeedbacks(java.nio.IntBuffer arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: java.nio.IntBuffer.remaining, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.opengl.GL45C.nglCreateTransformFeedbacks
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static int glCreateTransformFeedbacks() {
        // Байткод инструкций: 32
        // Вызовы методов: org.lwjgl.system.MemoryStack.stackGet, org.lwjgl.system.MemoryStack.getPointer, org.lwjgl.system.MemoryStack.callocInt, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.opengl.GL45C.nglCreateTransformFeedbacks
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static native void glTransformFeedbackBufferBase(int arg0, int arg1, int arg2);

    public static native void glTransformFeedbackBufferRange(int arg0, int arg1, int arg2, long arg3, long arg4);

    public static native void nglGetTransformFeedbackiv(int arg0, int arg1, long arg2);

    public static void glGetTransformFeedbackiv(int arg0, int arg1, java.nio.IntBuffer arg2) {
        // Байткод инструкций: 12
        // Вызовы методов: org.lwjgl.system.Checks.check, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.opengl.GL45C.nglGetTransformFeedbackiv
        // Доступ к полям: org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static int glGetTransformFeedbacki(int arg0, int arg1) {
        // Байткод инструкций: 33
        // Вызовы методов: org.lwjgl.system.MemoryStack.stackGet, org.lwjgl.system.MemoryStack.getPointer, org.lwjgl.system.MemoryStack.callocInt, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.opengl.GL45C.nglGetTransformFeedbackiv
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static native void nglGetTransformFeedbacki_v(int arg0, int arg1, int arg2, long arg3);

    public static void glGetTransformFeedbacki_v(int arg0, int arg1, int arg2, java.nio.IntBuffer arg3) {
        // Байткод инструкций: 13
        // Вызовы методов: org.lwjgl.system.Checks.check, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.opengl.GL45C.nglGetTransformFeedbacki_v
        // Доступ к полям: org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static int glGetTransformFeedbacki(int arg0, int arg1, int arg2) {
        // Байткод инструкций: 34
        // Вызовы методов: org.lwjgl.system.MemoryStack.stackGet, org.lwjgl.system.MemoryStack.getPointer, org.lwjgl.system.MemoryStack.callocInt, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.opengl.GL45C.nglGetTransformFeedbacki_v
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static native void nglGetTransformFeedbacki64_v(int arg0, int arg1, int arg2, long arg3);

    public static void glGetTransformFeedbacki64_v(int arg0, int arg1, int arg2, java.nio.LongBuffer arg3) {
        // Байткод инструкций: 13
        // Вызовы методов: org.lwjgl.system.Checks.check, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.opengl.GL45C.nglGetTransformFeedbacki64_v
        // Доступ к полям: org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static long glGetTransformFeedbacki64(int arg0, int arg1, int arg2) {
        // Байткод инструкций: 34
        // Вызовы методов: org.lwjgl.system.MemoryStack.stackGet, org.lwjgl.system.MemoryStack.getPointer, org.lwjgl.system.MemoryStack.callocLong, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.opengl.GL45C.nglGetTransformFeedbacki64_v
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public static native void nglCreateBuffers(int arg0, long arg1);

    public static void glCreateBuffers(java.nio.IntBuffer arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: java.nio.IntBuffer.remaining, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.opengl.GL45C.nglCreateBuffers
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static int glCreateBuffers() {
        // Байткод инструкций: 32
        // Вызовы методов: org.lwjgl.system.MemoryStack.stackGet, org.lwjgl.system.MemoryStack.getPointer, org.lwjgl.system.MemoryStack.callocInt, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.opengl.GL45C.nglCreateBuffers
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static native void nglNamedBufferStorage(int arg0, long arg1, long arg2, int arg3);

    public static void glNamedBufferStorage(int arg0, long arg1, int arg2) {
        // Байткод инструкций: 6
        // Вызовы методов: org.lwjgl.opengl.GL45C.nglNamedBufferStorage
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glNamedBufferStorage(int arg0, java.nio.ByteBuffer arg1, int arg2) {
        // Байткод инструкций: 9
        // Вызовы методов: java.nio.ByteBuffer.remaining, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.opengl.GL45C.nglNamedBufferStorage
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glNamedBufferStorage(int arg0, java.nio.ShortBuffer arg1, int arg2) {
        // Байткод инструкций: 11
        // Вызовы методов: java.nio.ShortBuffer.remaining, java.lang.Integer.toUnsignedLong, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.opengl.GL45C.nglNamedBufferStorage
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glNamedBufferStorage(int arg0, java.nio.IntBuffer arg1, int arg2) {
        // Байткод инструкций: 11
        // Вызовы методов: java.nio.IntBuffer.remaining, java.lang.Integer.toUnsignedLong, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.opengl.GL45C.nglNamedBufferStorage
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glNamedBufferStorage(int arg0, java.nio.FloatBuffer arg1, int arg2) {
        // Байткод инструкций: 11
        // Вызовы методов: java.nio.FloatBuffer.remaining, java.lang.Integer.toUnsignedLong, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.opengl.GL45C.nglNamedBufferStorage
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glNamedBufferStorage(int arg0, java.nio.DoubleBuffer arg1, int arg2) {
        // Байткод инструкций: 11
        // Вызовы методов: java.nio.DoubleBuffer.remaining, java.lang.Integer.toUnsignedLong, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.opengl.GL45C.nglNamedBufferStorage
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static native void nglNamedBufferData(int arg0, long arg1, long arg2, int arg3);

    public static void glNamedBufferData(int arg0, long arg1, int arg2) {
        // Байткод инструкций: 6
        // Вызовы методов: org.lwjgl.opengl.GL45C.nglNamedBufferData
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glNamedBufferData(int arg0, java.nio.ByteBuffer arg1, int arg2) {
        // Байткод инструкций: 9
        // Вызовы методов: java.nio.ByteBuffer.remaining, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.opengl.GL45C.nglNamedBufferData
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glNamedBufferData(int arg0, java.nio.ShortBuffer arg1, int arg2) {
        // Байткод инструкций: 11
        // Вызовы методов: java.nio.ShortBuffer.remaining, java.lang.Integer.toUnsignedLong, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.opengl.GL45C.nglNamedBufferData
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glNamedBufferData(int arg0, java.nio.IntBuffer arg1, int arg2) {
        // Байткод инструкций: 11
        // Вызовы методов: java.nio.IntBuffer.remaining, java.lang.Integer.toUnsignedLong, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.opengl.GL45C.nglNamedBufferData
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glNamedBufferData(int arg0, java.nio.LongBuffer arg1, int arg2) {
        // Байткод инструкций: 11
        // Вызовы методов: java.nio.LongBuffer.remaining, java.lang.Integer.toUnsignedLong, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.opengl.GL45C.nglNamedBufferData
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glNamedBufferData(int arg0, java.nio.FloatBuffer arg1, int arg2) {
        // Байткод инструкций: 11
        // Вызовы методов: java.nio.FloatBuffer.remaining, java.lang.Integer.toUnsignedLong, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.opengl.GL45C.nglNamedBufferData
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glNamedBufferData(int arg0, java.nio.DoubleBuffer arg1, int arg2) {
        // Байткод инструкций: 11
        // Вызовы методов: java.nio.DoubleBuffer.remaining, java.lang.Integer.toUnsignedLong, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.opengl.GL45C.nglNamedBufferData
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static native void nglNamedBufferSubData(int arg0, long arg1, long arg2, long arg3);

    public static void glNamedBufferSubData(int arg0, long arg1, java.nio.ByteBuffer arg2) {
        // Байткод инструкций: 9
        // Вызовы методов: java.nio.ByteBuffer.remaining, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.opengl.GL45C.nglNamedBufferSubData
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glNamedBufferSubData(int arg0, long arg1, java.nio.ShortBuffer arg2) {
        // Байткод инструкций: 11
        // Вызовы методов: java.nio.ShortBuffer.remaining, java.lang.Integer.toUnsignedLong, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.opengl.GL45C.nglNamedBufferSubData
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glNamedBufferSubData(int arg0, long arg1, java.nio.IntBuffer arg2) {
        // Байткод инструкций: 11
        // Вызовы методов: java.nio.IntBuffer.remaining, java.lang.Integer.toUnsignedLong, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.opengl.GL45C.nglNamedBufferSubData
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glNamedBufferSubData(int arg0, long arg1, java.nio.LongBuffer arg2) {
        // Байткод инструкций: 11
        // Вызовы методов: java.nio.LongBuffer.remaining, java.lang.Integer.toUnsignedLong, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.opengl.GL45C.nglNamedBufferSubData
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glNamedBufferSubData(int arg0, long arg1, java.nio.FloatBuffer arg2) {
        // Байткод инструкций: 11
        // Вызовы методов: java.nio.FloatBuffer.remaining, java.lang.Integer.toUnsignedLong, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.opengl.GL45C.nglNamedBufferSubData
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glNamedBufferSubData(int arg0, long arg1, java.nio.DoubleBuffer arg2) {
        // Байткод инструкций: 11
        // Вызовы методов: java.nio.DoubleBuffer.remaining, java.lang.Integer.toUnsignedLong, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.opengl.GL45C.nglNamedBufferSubData
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static native void glCopyNamedBufferSubData(int arg0, int arg1, long arg2, long arg3, long arg4);

    public static native void nglClearNamedBufferData(int arg0, int arg1, int arg2, int arg3, long arg4);

    public static void glClearNamedBufferData(int arg0, int arg1, int arg2, int arg3, java.nio.ByteBuffer arg4) {
        // Байткод инструкций: 8
        // Вызовы методов: org.lwjgl.system.MemoryUtil.memAddressSafe, org.lwjgl.opengl.GL45C.nglClearNamedBufferData
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glClearNamedBufferData(int arg0, int arg1, int arg2, int arg3, java.nio.ShortBuffer arg4) {
        // Байткод инструкций: 8
        // Вызовы методов: org.lwjgl.system.MemoryUtil.memAddressSafe, org.lwjgl.opengl.GL45C.nglClearNamedBufferData
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glClearNamedBufferData(int arg0, int arg1, int arg2, int arg3, java.nio.IntBuffer arg4) {
        // Байткод инструкций: 8
        // Вызовы методов: org.lwjgl.system.MemoryUtil.memAddressSafe, org.lwjgl.opengl.GL45C.nglClearNamedBufferData
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glClearNamedBufferData(int arg0, int arg1, int arg2, int arg3, java.nio.FloatBuffer arg4) {
        // Байткод инструкций: 8
        // Вызовы методов: org.lwjgl.system.MemoryUtil.memAddressSafe, org.lwjgl.opengl.GL45C.nglClearNamedBufferData
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static native void nglClearNamedBufferSubData(int arg0, int arg1, long arg2, long arg3, int arg4, int arg5, long arg6);

    public static void glClearNamedBufferSubData(int arg0, int arg1, long arg2, long arg3, int arg4, int arg5, java.nio.ByteBuffer arg6) {
        // Байткод инструкций: 10
        // Вызовы методов: org.lwjgl.system.MemoryUtil.memAddressSafe, org.lwjgl.opengl.GL45C.nglClearNamedBufferSubData
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glClearNamedBufferSubData(int arg0, int arg1, long arg2, long arg3, int arg4, int arg5, java.nio.ShortBuffer arg6) {
        // Байткод инструкций: 10
        // Вызовы методов: org.lwjgl.system.MemoryUtil.memAddressSafe, org.lwjgl.opengl.GL45C.nglClearNamedBufferSubData
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glClearNamedBufferSubData(int arg0, int arg1, long arg2, long arg3, int arg4, int arg5, java.nio.IntBuffer arg6) {
        // Байткод инструкций: 10
        // Вызовы методов: org.lwjgl.system.MemoryUtil.memAddressSafe, org.lwjgl.opengl.GL45C.nglClearNamedBufferSubData
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glClearNamedBufferSubData(int arg0, int arg1, long arg2, long arg3, int arg4, int arg5, java.nio.FloatBuffer arg6) {
        // Байткод инструкций: 10
        // Вызовы методов: org.lwjgl.system.MemoryUtil.memAddressSafe, org.lwjgl.opengl.GL45C.nglClearNamedBufferSubData
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static native long nglMapNamedBuffer(int arg0, int arg1);

    public static java.nio.ByteBuffer glMapNamedBuffer(int arg0, int arg1) {
        // Байткод инструкций: 10
        // Числовые константы: 34660
        // Вызовы методов: org.lwjgl.opengl.GL45C.nglMapNamedBuffer, org.lwjgl.opengl.GL45C.glGetNamedBufferParameteri, org.lwjgl.system.MemoryUtil.memByteBufferSafe
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.nio.ByteBuffer glMapNamedBuffer(int arg0, int arg1, java.nio.ByteBuffer arg2) {
        // Байткод инструкций: 13
        // Числовые константы: 34660
        // Вызовы методов: org.lwjgl.opengl.GL45C.nglMapNamedBuffer, org.lwjgl.opengl.GL45C.glGetNamedBufferParameteri, org.lwjgl.system.APIUtil.apiGetMappedBuffer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.nio.ByteBuffer glMapNamedBuffer(int arg0, int arg1, long arg2, java.nio.ByteBuffer arg3) {
        // Байткод инструкций: 10
        // Вызовы методов: org.lwjgl.opengl.GL45C.nglMapNamedBuffer, org.lwjgl.system.APIUtil.apiGetMappedBuffer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static native long nglMapNamedBufferRange(int arg0, long arg1, long arg2, int arg3);

    public static java.nio.ByteBuffer glMapNamedBufferRange(int arg0, long arg1, long arg2, int arg3) {
        // Байткод инструкций: 11
        // Вызовы методов: org.lwjgl.opengl.GL45C.nglMapNamedBufferRange, org.lwjgl.system.MemoryUtil.memByteBufferSafe
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.nio.ByteBuffer glMapNamedBufferRange(int arg0, long arg1, long arg2, int arg3, java.nio.ByteBuffer arg4) {
        // Байткод инструкций: 12
        // Вызовы методов: org.lwjgl.opengl.GL45C.nglMapNamedBufferRange, org.lwjgl.system.APIUtil.apiGetMappedBuffer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static native boolean glUnmapNamedBuffer(int arg0);

    public static native void glFlushMappedNamedBufferRange(int arg0, long arg1, long arg2);

    public static native void nglGetNamedBufferParameteriv(int arg0, int arg1, long arg2);

    public static void glGetNamedBufferParameteriv(int arg0, int arg1, java.nio.IntBuffer arg2) {
        // Байткод инструкций: 12
        // Вызовы методов: org.lwjgl.system.Checks.check, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.opengl.GL45C.nglGetNamedBufferParameteriv
        // Доступ к полям: org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static int glGetNamedBufferParameteri(int arg0, int arg1) {
        // Байткод инструкций: 33
        // Вызовы методов: org.lwjgl.system.MemoryStack.stackGet, org.lwjgl.system.MemoryStack.getPointer, org.lwjgl.system.MemoryStack.callocInt, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.opengl.GL45C.nglGetNamedBufferParameteriv
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static native void nglGetNamedBufferParameteri64v(int arg0, int arg1, long arg2);

    public static void glGetNamedBufferParameteri64v(int arg0, int arg1, java.nio.LongBuffer arg2) {
        // Байткод инструкций: 12
        // Вызовы методов: org.lwjgl.system.Checks.check, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.opengl.GL45C.nglGetNamedBufferParameteri64v
        // Доступ к полям: org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static long glGetNamedBufferParameteri64(int arg0, int arg1) {
        // Байткод инструкций: 33
        // Вызовы методов: org.lwjgl.system.MemoryStack.stackGet, org.lwjgl.system.MemoryStack.getPointer, org.lwjgl.system.MemoryStack.callocLong, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.opengl.GL45C.nglGetNamedBufferParameteri64v
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public static native void nglGetNamedBufferPointerv(int arg0, int arg1, long arg2);

    public static void glGetNamedBufferPointerv(int arg0, int arg1, org.lwjgl.PointerBuffer arg2) {
        // Байткод инструкций: 12
        // Вызовы методов: org.lwjgl.system.Checks.check, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.opengl.GL45C.nglGetNamedBufferPointerv
        // Доступ к полям: org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static long glGetNamedBufferPointer(int arg0, int arg1) {
        // Байткод инструкций: 33
        // Вызовы методов: org.lwjgl.system.MemoryStack.stackGet, org.lwjgl.system.MemoryStack.getPointer, org.lwjgl.system.MemoryStack.callocPointer, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.opengl.GL45C.nglGetNamedBufferPointerv
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public static native void nglGetNamedBufferSubData(int arg0, long arg1, long arg2, long arg3);

    public static void glGetNamedBufferSubData(int arg0, long arg1, java.nio.ByteBuffer arg2) {
        // Байткод инструкций: 9
        // Вызовы методов: java.nio.ByteBuffer.remaining, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.opengl.GL45C.nglGetNamedBufferSubData
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glGetNamedBufferSubData(int arg0, long arg1, java.nio.ShortBuffer arg2) {
        // Байткод инструкций: 11
        // Вызовы методов: java.nio.ShortBuffer.remaining, java.lang.Integer.toUnsignedLong, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.opengl.GL45C.nglGetNamedBufferSubData
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glGetNamedBufferSubData(int arg0, long arg1, java.nio.IntBuffer arg2) {
        // Байткод инструкций: 11
        // Вызовы методов: java.nio.IntBuffer.remaining, java.lang.Integer.toUnsignedLong, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.opengl.GL45C.nglGetNamedBufferSubData
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glGetNamedBufferSubData(int arg0, long arg1, java.nio.LongBuffer arg2) {
        // Байткод инструкций: 11
        // Вызовы методов: java.nio.LongBuffer.remaining, java.lang.Integer.toUnsignedLong, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.opengl.GL45C.nglGetNamedBufferSubData
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glGetNamedBufferSubData(int arg0, long arg1, java.nio.FloatBuffer arg2) {
        // Байткод инструкций: 11
        // Вызовы методов: java.nio.FloatBuffer.remaining, java.lang.Integer.toUnsignedLong, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.opengl.GL45C.nglGetNamedBufferSubData
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glGetNamedBufferSubData(int arg0, long arg1, java.nio.DoubleBuffer arg2) {
        // Байткод инструкций: 11
        // Вызовы методов: java.nio.DoubleBuffer.remaining, java.lang.Integer.toUnsignedLong, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.opengl.GL45C.nglGetNamedBufferSubData
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static native void nglCreateFramebuffers(int arg0, long arg1);

    public static void glCreateFramebuffers(java.nio.IntBuffer arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: java.nio.IntBuffer.remaining, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.opengl.GL45C.nglCreateFramebuffers
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static int glCreateFramebuffers() {
        // Байткод инструкций: 32
        // Вызовы методов: org.lwjgl.system.MemoryStack.stackGet, org.lwjgl.system.MemoryStack.getPointer, org.lwjgl.system.MemoryStack.callocInt, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.opengl.GL45C.nglCreateFramebuffers
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static native void glNamedFramebufferRenderbuffer(int arg0, int arg1, int arg2, int arg3);

    public static native void glNamedFramebufferParameteri(int arg0, int arg1, int arg2);

    public static native void glNamedFramebufferTexture(int arg0, int arg1, int arg2, int arg3);

    public static native void glNamedFramebufferTextureLayer(int arg0, int arg1, int arg2, int arg3, int arg4);

    public static native void glNamedFramebufferDrawBuffer(int arg0, int arg1);

    public static native void nglNamedFramebufferDrawBuffers(int arg0, int arg1, long arg2);

    public static void glNamedFramebufferDrawBuffers(int arg0, java.nio.IntBuffer arg1) {
        // Байткод инструкций: 7
        // Вызовы методов: java.nio.IntBuffer.remaining, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.opengl.GL45C.nglNamedFramebufferDrawBuffers
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glNamedFramebufferDrawBuffers(int arg0, int arg1) {
        // Байткод инструкций: 30
        // Вызовы методов: org.lwjgl.system.MemoryStack.stackGet, org.lwjgl.system.MemoryStack.getPointer, org.lwjgl.system.MemoryStack.ints, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.opengl.GL45C.nglNamedFramebufferDrawBuffers
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static native void glNamedFramebufferReadBuffer(int arg0, int arg1);

    public static native void nglInvalidateNamedFramebufferData(int arg0, int arg1, long arg2);

    public static void glInvalidateNamedFramebufferData(int arg0, java.nio.IntBuffer arg1) {
        // Байткод инструкций: 7
        // Вызовы методов: java.nio.IntBuffer.remaining, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.opengl.GL45C.nglInvalidateNamedFramebufferData
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glInvalidateNamedFramebufferData(int arg0, int arg1) {
        // Байткод инструкций: 30
        // Вызовы методов: org.lwjgl.system.MemoryStack.stackGet, org.lwjgl.system.MemoryStack.getPointer, org.lwjgl.system.MemoryStack.ints, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.opengl.GL45C.nglInvalidateNamedFramebufferData
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static native void nglInvalidateNamedFramebufferSubData(int arg0, int arg1, long arg2, int arg3, int arg4, int arg5, int arg6);

    public static void glInvalidateNamedFramebufferSubData(int arg0, java.nio.IntBuffer arg1, int arg2, int arg3, int arg4, int arg5) {
        // Байткод инструкций: 11
        // Вызовы методов: java.nio.IntBuffer.remaining, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.opengl.GL45C.nglInvalidateNamedFramebufferSubData
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glInvalidateNamedFramebufferSubData(int arg0, int arg1, int arg2, int arg3, int arg4, int arg5) {
        // Байткод инструкций: 34
        // Вызовы методов: org.lwjgl.system.MemoryStack.stackGet, org.lwjgl.system.MemoryStack.getPointer, org.lwjgl.system.MemoryStack.ints, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.opengl.GL45C.nglInvalidateNamedFramebufferSubData
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static native void nglClearNamedFramebufferiv(int arg0, int arg1, int arg2, long arg3);

    public static void glClearNamedFramebufferiv(int arg0, int arg1, int arg2, java.nio.IntBuffer arg3) {
        // Байткод инструкций: 13
        // Вызовы методов: org.lwjgl.system.Checks.check, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.opengl.GL45C.nglClearNamedFramebufferiv
        // Доступ к полям: org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static native void nglClearNamedFramebufferuiv(int arg0, int arg1, int arg2, long arg3);

    public static void glClearNamedFramebufferuiv(int arg0, int arg1, int arg2, java.nio.IntBuffer arg3) {
        // Байткод инструкций: 13
        // Вызовы методов: org.lwjgl.system.Checks.check, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.opengl.GL45C.nglClearNamedFramebufferuiv
        // Доступ к полям: org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static native void nglClearNamedFramebufferfv(int arg0, int arg1, int arg2, long arg3);

    public static void glClearNamedFramebufferfv(int arg0, int arg1, int arg2, java.nio.FloatBuffer arg3) {
        // Байткод инструкций: 13
        // Вызовы методов: org.lwjgl.system.Checks.check, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.opengl.GL45C.nglClearNamedFramebufferfv
        // Доступ к полям: org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static native void glClearNamedFramebufferfi(int arg0, int arg1, int arg2, float arg3, int arg4);

    public static native void glBlitNamedFramebuffer(int arg0, int arg1, int arg2, int arg3, int arg4, int arg5, int arg6, int arg7, int arg8, int arg9, int arg10, int arg11);

    public static native int glCheckNamedFramebufferStatus(int arg0, int arg1);

    public static native void nglGetNamedFramebufferParameteriv(int arg0, int arg1, long arg2);

    public static void glGetNamedFramebufferParameteriv(int arg0, int arg1, java.nio.IntBuffer arg2) {
        // Байткод инструкций: 12
        // Вызовы методов: org.lwjgl.system.Checks.check, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.opengl.GL45C.nglGetNamedFramebufferParameteriv
        // Доступ к полям: org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static int glGetNamedFramebufferParameteri(int arg0, int arg1) {
        // Байткод инструкций: 33
        // Вызовы методов: org.lwjgl.system.MemoryStack.stackGet, org.lwjgl.system.MemoryStack.getPointer, org.lwjgl.system.MemoryStack.callocInt, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.opengl.GL45C.nglGetNamedFramebufferParameteriv
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static native void nglGetNamedFramebufferAttachmentParameteriv(int arg0, int arg1, int arg2, long arg3);

    public static void glGetNamedFramebufferAttachmentParameteriv(int arg0, int arg1, int arg2, java.nio.IntBuffer arg3) {
        // Байткод инструкций: 13
        // Вызовы методов: org.lwjgl.system.Checks.check, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.opengl.GL45C.nglGetNamedFramebufferAttachmentParameteriv
        // Доступ к полям: org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static int glGetNamedFramebufferAttachmentParameteri(int arg0, int arg1, int arg2) {
        // Байткод инструкций: 34
        // Вызовы методов: org.lwjgl.system.MemoryStack.stackGet, org.lwjgl.system.MemoryStack.getPointer, org.lwjgl.system.MemoryStack.callocInt, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.opengl.GL45C.nglGetNamedFramebufferAttachmentParameteriv
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static native void nglCreateRenderbuffers(int arg0, long arg1);

    public static void glCreateRenderbuffers(java.nio.IntBuffer arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: java.nio.IntBuffer.remaining, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.opengl.GL45C.nglCreateRenderbuffers
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static int glCreateRenderbuffers() {
        // Байткод инструкций: 32
        // Вызовы методов: org.lwjgl.system.MemoryStack.stackGet, org.lwjgl.system.MemoryStack.getPointer, org.lwjgl.system.MemoryStack.callocInt, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.opengl.GL45C.nglCreateRenderbuffers
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static native void glNamedRenderbufferStorage(int arg0, int arg1, int arg2, int arg3);

    public static native void glNamedRenderbufferStorageMultisample(int arg0, int arg1, int arg2, int arg3, int arg4);

    public static native void nglGetNamedRenderbufferParameteriv(int arg0, int arg1, long arg2);

    public static void glGetNamedRenderbufferParameteriv(int arg0, int arg1, java.nio.IntBuffer arg2) {
        // Байткод инструкций: 12
        // Вызовы методов: org.lwjgl.system.Checks.check, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.opengl.GL45C.nglGetNamedRenderbufferParameteriv
        // Доступ к полям: org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static int glGetNamedRenderbufferParameteri(int arg0, int arg1) {
        // Байткод инструкций: 33
        // Вызовы методов: org.lwjgl.system.MemoryStack.stackGet, org.lwjgl.system.MemoryStack.getPointer, org.lwjgl.system.MemoryStack.callocInt, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.opengl.GL45C.nglGetNamedRenderbufferParameteriv
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static native void nglCreateTextures(int arg0, int arg1, long arg2);

    public static void glCreateTextures(int arg0, java.nio.IntBuffer arg1) {
        // Байткод инструкций: 7
        // Вызовы методов: java.nio.IntBuffer.remaining, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.opengl.GL45C.nglCreateTextures
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static int glCreateTextures(int arg0) {
        // Байткод инструкций: 33
        // Вызовы методов: org.lwjgl.system.MemoryStack.stackGet, org.lwjgl.system.MemoryStack.getPointer, org.lwjgl.system.MemoryStack.callocInt, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.opengl.GL45C.nglCreateTextures
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static native void glTextureBuffer(int arg0, int arg1, int arg2);

    public static native void glTextureBufferRange(int arg0, int arg1, int arg2, long arg3, long arg4);

    public static native void glTextureStorage1D(int arg0, int arg1, int arg2, int arg3);

    public static native void glTextureStorage2D(int arg0, int arg1, int arg2, int arg3, int arg4);

    public static native void glTextureStorage3D(int arg0, int arg1, int arg2, int arg3, int arg4, int arg5);

    public static native void glTextureStorage2DMultisample(int arg0, int arg1, int arg2, int arg3, int arg4, boolean arg5);

    public static native void glTextureStorage3DMultisample(int arg0, int arg1, int arg2, int arg3, int arg4, int arg5, boolean arg6);

    public static native void nglTextureSubImage1D(int arg0, int arg1, int arg2, int arg3, int arg4, int arg5, long arg6);

    public static void glTextureSubImage1D(int arg0, int arg1, int arg2, int arg3, int arg4, int arg5, java.nio.ByteBuffer arg6) {
        // Байткод инструкций: 10
        // Вызовы методов: org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.opengl.GL45C.nglTextureSubImage1D
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glTextureSubImage1D(int arg0, int arg1, int arg2, int arg3, int arg4, int arg5, long arg6) {
        // Байткод инструкций: 9
        // Вызовы методов: org.lwjgl.opengl.GL45C.nglTextureSubImage1D
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glTextureSubImage1D(int arg0, int arg1, int arg2, int arg3, int arg4, int arg5, java.nio.ShortBuffer arg6) {
        // Байткод инструкций: 10
        // Вызовы методов: org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.opengl.GL45C.nglTextureSubImage1D
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glTextureSubImage1D(int arg0, int arg1, int arg2, int arg3, int arg4, int arg5, java.nio.IntBuffer arg6) {
        // Байткод инструкций: 10
        // Вызовы методов: org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.opengl.GL45C.nglTextureSubImage1D
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glTextureSubImage1D(int arg0, int arg1, int arg2, int arg3, int arg4, int arg5, java.nio.FloatBuffer arg6) {
        // Байткод инструкций: 10
        // Вызовы методов: org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.opengl.GL45C.nglTextureSubImage1D
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glTextureSubImage1D(int arg0, int arg1, int arg2, int arg3, int arg4, int arg5, java.nio.DoubleBuffer arg6) {
        // Байткод инструкций: 10
        // Вызовы методов: org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.opengl.GL45C.nglTextureSubImage1D
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static native void nglTextureSubImage2D(int arg0, int arg1, int arg2, int arg3, int arg4, int arg5, int arg6, int arg7, long arg8);

    public static void glTextureSubImage2D(int arg0, int arg1, int arg2, int arg3, int arg4, int arg5, int arg6, int arg7, java.nio.ByteBuffer arg8) {
        // Байткод инструкций: 12
        // Вызовы методов: org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.opengl.GL45C.nglTextureSubImage2D
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glTextureSubImage2D(int arg0, int arg1, int arg2, int arg3, int arg4, int arg5, int arg6, int arg7, long arg8) {
        // Байткод инструкций: 11
        // Вызовы методов: org.lwjgl.opengl.GL45C.nglTextureSubImage2D
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glTextureSubImage2D(int arg0, int arg1, int arg2, int arg3, int arg4, int arg5, int arg6, int arg7, java.nio.ShortBuffer arg8) {
        // Байткод инструкций: 12
        // Вызовы методов: org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.opengl.GL45C.nglTextureSubImage2D
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glTextureSubImage2D(int arg0, int arg1, int arg2, int arg3, int arg4, int arg5, int arg6, int arg7, java.nio.IntBuffer arg8) {
        // Байткод инструкций: 12
        // Вызовы методов: org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.opengl.GL45C.nglTextureSubImage2D
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glTextureSubImage2D(int arg0, int arg1, int arg2, int arg3, int arg4, int arg5, int arg6, int arg7, java.nio.FloatBuffer arg8) {
        // Байткод инструкций: 12
        // Вызовы методов: org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.opengl.GL45C.nglTextureSubImage2D
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glTextureSubImage2D(int arg0, int arg1, int arg2, int arg3, int arg4, int arg5, int arg6, int arg7, java.nio.DoubleBuffer arg8) {
        // Байткод инструкций: 12
        // Вызовы методов: org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.opengl.GL45C.nglTextureSubImage2D
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static native void nglTextureSubImage3D(int arg0, int arg1, int arg2, int arg3, int arg4, int arg5, int arg6, int arg7, int arg8, int arg9, long arg10);

    public static void glTextureSubImage3D(int arg0, int arg1, int arg2, int arg3, int arg4, int arg5, int arg6, int arg7, int arg8, int arg9, java.nio.ByteBuffer arg10) {
        // Байткод инструкций: 14
        // Вызовы методов: org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.opengl.GL45C.nglTextureSubImage3D
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glTextureSubImage3D(int arg0, int arg1, int arg2, int arg3, int arg4, int arg5, int arg6, int arg7, int arg8, int arg9, long arg10) {
        // Байткод инструкций: 13
        // Вызовы методов: org.lwjgl.opengl.GL45C.nglTextureSubImage3D
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glTextureSubImage3D(int arg0, int arg1, int arg2, int arg3, int arg4, int arg5, int arg6, int arg7, int arg8, int arg9, java.nio.ShortBuffer arg10) {
        // Байткод инструкций: 14
        // Вызовы методов: org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.opengl.GL45C.nglTextureSubImage3D
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glTextureSubImage3D(int arg0, int arg1, int arg2, int arg3, int arg4, int arg5, int arg6, int arg7, int arg8, int arg9, java.nio.IntBuffer arg10) {
        // Байткод инструкций: 14
        // Вызовы методов: org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.opengl.GL45C.nglTextureSubImage3D
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glTextureSubImage3D(int arg0, int arg1, int arg2, int arg3, int arg4, int arg5, int arg6, int arg7, int arg8, int arg9, java.nio.FloatBuffer arg10) {
        // Байткод инструкций: 14
        // Вызовы методов: org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.opengl.GL45C.nglTextureSubImage3D
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glTextureSubImage3D(int arg0, int arg1, int arg2, int arg3, int arg4, int arg5, int arg6, int arg7, int arg8, int arg9, java.nio.DoubleBuffer arg10) {
        // Байткод инструкций: 14
        // Вызовы методов: org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.opengl.GL45C.nglTextureSubImage3D
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static native void nglCompressedTextureSubImage1D(int arg0, int arg1, int arg2, int arg3, int arg4, int arg5, long arg6);

    public static void glCompressedTextureSubImage1D(int arg0, int arg1, int arg2, int arg3, int arg4, int arg5, long arg6) {
        // Байткод инструкций: 9
        // Вызовы методов: org.lwjgl.opengl.GL45C.nglCompressedTextureSubImage1D
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glCompressedTextureSubImage1D(int arg0, int arg1, int arg2, int arg3, int arg4, java.nio.ByteBuffer arg5) {
        // Байткод инструкций: 11
        // Вызовы методов: java.nio.ByteBuffer.remaining, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.opengl.GL45C.nglCompressedTextureSubImage1D
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static native void nglCompressedTextureSubImage2D(int arg0, int arg1, int arg2, int arg3, int arg4, int arg5, int arg6, int arg7, long arg8);

    public static void glCompressedTextureSubImage2D(int arg0, int arg1, int arg2, int arg3, int arg4, int arg5, int arg6, int arg7, long arg8) {
        // Байткод инструкций: 11
        // Вызовы методов: org.lwjgl.opengl.GL45C.nglCompressedTextureSubImage2D
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glCompressedTextureSubImage2D(int arg0, int arg1, int arg2, int arg3, int arg4, int arg5, int arg6, java.nio.ByteBuffer arg7) {
        // Байткод инструкций: 13
        // Вызовы методов: java.nio.ByteBuffer.remaining, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.opengl.GL45C.nglCompressedTextureSubImage2D
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static native void nglCompressedTextureSubImage3D(int arg0, int arg1, int arg2, int arg3, int arg4, int arg5, int arg6, int arg7, int arg8, int arg9, long arg10);

    public static void glCompressedTextureSubImage3D(int arg0, int arg1, int arg2, int arg3, int arg4, int arg5, int arg6, int arg7, int arg8, int arg9, long arg10) {
        // Байткод инструкций: 13
        // Вызовы методов: org.lwjgl.opengl.GL45C.nglCompressedTextureSubImage3D
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glCompressedTextureSubImage3D(int arg0, int arg1, int arg2, int arg3, int arg4, int arg5, int arg6, int arg7, int arg8, java.nio.ByteBuffer arg9) {
        // Байткод инструкций: 15
        // Вызовы методов: java.nio.ByteBuffer.remaining, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.opengl.GL45C.nglCompressedTextureSubImage3D
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static native void glCopyTextureSubImage1D(int arg0, int arg1, int arg2, int arg3, int arg4, int arg5);

    public static native void glCopyTextureSubImage2D(int arg0, int arg1, int arg2, int arg3, int arg4, int arg5, int arg6, int arg7);

    public static native void glCopyTextureSubImage3D(int arg0, int arg1, int arg2, int arg3, int arg4, int arg5, int arg6, int arg7, int arg8);

    public static native void glTextureParameterf(int arg0, int arg1, float arg2);

    public static native void nglTextureParameterfv(int arg0, int arg1, long arg2);

    public static void glTextureParameterfv(int arg0, int arg1, java.nio.FloatBuffer arg2) {
        // Байткод инструкций: 12
        // Вызовы методов: org.lwjgl.system.Checks.check, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.opengl.GL45C.nglTextureParameterfv
        // Доступ к полям: org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static native void glTextureParameteri(int arg0, int arg1, int arg2);

    public static native void nglTextureParameterIiv(int arg0, int arg1, long arg2);

    public static void glTextureParameterIiv(int arg0, int arg1, java.nio.IntBuffer arg2) {
        // Байткод инструкций: 12
        // Вызовы методов: org.lwjgl.system.Checks.check, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.opengl.GL45C.nglTextureParameterIiv
        // Доступ к полям: org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glTextureParameterIi(int arg0, int arg1, int arg2) {
        // Байткод инструкций: 30
        // Вызовы методов: org.lwjgl.system.MemoryStack.stackGet, org.lwjgl.system.MemoryStack.getPointer, org.lwjgl.system.MemoryStack.ints, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.opengl.GL45C.nglTextureParameterIiv
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static native void nglTextureParameterIuiv(int arg0, int arg1, long arg2);

    public static void glTextureParameterIuiv(int arg0, int arg1, java.nio.IntBuffer arg2) {
        // Байткод инструкций: 12
        // Вызовы методов: org.lwjgl.system.Checks.check, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.opengl.GL45C.nglTextureParameterIuiv
        // Доступ к полям: org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glTextureParameterIui(int arg0, int arg1, int arg2) {
        // Байткод инструкций: 30
        // Вызовы методов: org.lwjgl.system.MemoryStack.stackGet, org.lwjgl.system.MemoryStack.getPointer, org.lwjgl.system.MemoryStack.ints, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.opengl.GL45C.nglTextureParameterIuiv
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static native void nglTextureParameteriv(int arg0, int arg1, long arg2);

    public static void glTextureParameteriv(int arg0, int arg1, java.nio.IntBuffer arg2) {
        // Байткод инструкций: 12
        // Вызовы методов: org.lwjgl.system.Checks.check, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.opengl.GL45C.nglTextureParameteriv
        // Доступ к полям: org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static native void glGenerateTextureMipmap(int arg0);

    public static native void glBindTextureUnit(int arg0, int arg1);

    public static native void nglGetTextureImage(int arg0, int arg1, int arg2, int arg3, int arg4, long arg5);

    public static void glGetTextureImage(int arg0, int arg1, int arg2, int arg3, int arg4, long arg5) {
        // Байткод инструкций: 8
        // Вызовы методов: org.lwjgl.opengl.GL45C.nglGetTextureImage
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glGetTextureImage(int arg0, int arg1, int arg2, int arg3, java.nio.ByteBuffer arg4) {
        // Байткод инструкций: 10
        // Вызовы методов: java.nio.ByteBuffer.remaining, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.opengl.GL45C.nglGetTextureImage
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glGetTextureImage(int arg0, int arg1, int arg2, int arg3, java.nio.ShortBuffer arg4) {
        // Байткод инструкций: 12
        // Вызовы методов: java.nio.ShortBuffer.remaining, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.opengl.GL45C.nglGetTextureImage
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glGetTextureImage(int arg0, int arg1, int arg2, int arg3, java.nio.IntBuffer arg4) {
        // Байткод инструкций: 12
        // Вызовы методов: java.nio.IntBuffer.remaining, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.opengl.GL45C.nglGetTextureImage
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glGetTextureImage(int arg0, int arg1, int arg2, int arg3, java.nio.FloatBuffer arg4) {
        // Байткод инструкций: 12
        // Вызовы методов: java.nio.FloatBuffer.remaining, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.opengl.GL45C.nglGetTextureImage
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glGetTextureImage(int arg0, int arg1, int arg2, int arg3, java.nio.DoubleBuffer arg4) {
        // Байткод инструкций: 12
        // Вызовы методов: java.nio.DoubleBuffer.remaining, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.opengl.GL45C.nglGetTextureImage
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static native void nglGetCompressedTextureImage(int arg0, int arg1, int arg2, long arg3);

    public static void glGetCompressedTextureImage(int arg0, int arg1, int arg2, long arg3) {
        // Байткод инструкций: 6
        // Вызовы методов: org.lwjgl.opengl.GL45C.nglGetCompressedTextureImage
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glGetCompressedTextureImage(int arg0, int arg1, java.nio.ByteBuffer arg2) {
        // Байткод инструкций: 19
        // Числовые константы: 34464
        // Вызовы методов: org.lwjgl.opengl.GL45C.glGetTextureLevelParameteri, org.lwjgl.system.Checks.check, java.nio.ByteBuffer.remaining, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.opengl.GL45C.nglGetCompressedTextureImage
        // Доступ к полям: org.lwjgl.system.Checks.CHECKS, org.lwjgl.system.Checks.DEBUG
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static native void nglGetTextureLevelParameterfv(int arg0, int arg1, int arg2, long arg3);

    public static void glGetTextureLevelParameterfv(int arg0, int arg1, int arg2, java.nio.FloatBuffer arg3) {
        // Байткод инструкций: 13
        // Вызовы методов: org.lwjgl.system.Checks.check, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.opengl.GL45C.nglGetTextureLevelParameterfv
        // Доступ к полям: org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static float glGetTextureLevelParameterf(int arg0, int arg1, int arg2) {
        // Байткод инструкций: 34
        // Вызовы методов: org.lwjgl.system.MemoryStack.stackGet, org.lwjgl.system.MemoryStack.getPointer, org.lwjgl.system.MemoryStack.callocFloat, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.opengl.GL45C.nglGetTextureLevelParameterfv
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public static native void nglGetTextureLevelParameteriv(int arg0, int arg1, int arg2, long arg3);

    public static void glGetTextureLevelParameteriv(int arg0, int arg1, int arg2, java.nio.IntBuffer arg3) {
        // Байткод инструкций: 13
        // Вызовы методов: org.lwjgl.system.Checks.check, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.opengl.GL45C.nglGetTextureLevelParameteriv
        // Доступ к полям: org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static int glGetTextureLevelParameteri(int arg0, int arg1, int arg2) {
        // Байткод инструкций: 34
        // Вызовы методов: org.lwjgl.system.MemoryStack.stackGet, org.lwjgl.system.MemoryStack.getPointer, org.lwjgl.system.MemoryStack.callocInt, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.opengl.GL45C.nglGetTextureLevelParameteriv
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static native void nglGetTextureParameterfv(int arg0, int arg1, long arg2);

    public static void glGetTextureParameterfv(int arg0, int arg1, java.nio.FloatBuffer arg2) {
        // Байткод инструкций: 12
        // Вызовы методов: org.lwjgl.system.Checks.check, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.opengl.GL45C.nglGetTextureParameterfv
        // Доступ к полям: org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static float glGetTextureParameterf(int arg0, int arg1) {
        // Байткод инструкций: 33
        // Вызовы методов: org.lwjgl.system.MemoryStack.stackGet, org.lwjgl.system.MemoryStack.getPointer, org.lwjgl.system.MemoryStack.callocFloat, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.opengl.GL45C.nglGetTextureParameterfv
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public static native void nglGetTextureParameterIiv(int arg0, int arg1, long arg2);

    public static void glGetTextureParameterIiv(int arg0, int arg1, java.nio.IntBuffer arg2) {
        // Байткод инструкций: 12
        // Вызовы методов: org.lwjgl.system.Checks.check, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.opengl.GL45C.nglGetTextureParameterIiv
        // Доступ к полям: org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static int glGetTextureParameterIi(int arg0, int arg1) {
        // Байткод инструкций: 33
        // Вызовы методов: org.lwjgl.system.MemoryStack.stackGet, org.lwjgl.system.MemoryStack.getPointer, org.lwjgl.system.MemoryStack.callocInt, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.opengl.GL45C.nglGetTextureParameterIiv
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static native void nglGetTextureParameterIuiv(int arg0, int arg1, long arg2);

    public static void glGetTextureParameterIuiv(int arg0, int arg1, java.nio.IntBuffer arg2) {
        // Байткод инструкций: 12
        // Вызовы методов: org.lwjgl.system.Checks.check, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.opengl.GL45C.nglGetTextureParameterIuiv
        // Доступ к полям: org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static int glGetTextureParameterIui(int arg0, int arg1) {
        // Байткод инструкций: 33
        // Вызовы методов: org.lwjgl.system.MemoryStack.stackGet, org.lwjgl.system.MemoryStack.getPointer, org.lwjgl.system.MemoryStack.callocInt, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.opengl.GL45C.nglGetTextureParameterIuiv
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static native void nglGetTextureParameteriv(int arg0, int arg1, long arg2);

    public static void glGetTextureParameteriv(int arg0, int arg1, java.nio.IntBuffer arg2) {
        // Байткод инструкций: 12
        // Вызовы методов: org.lwjgl.system.Checks.check, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.opengl.GL45C.nglGetTextureParameteriv
        // Доступ к полям: org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static int glGetTextureParameteri(int arg0, int arg1) {
        // Байткод инструкций: 33
        // Вызовы методов: org.lwjgl.system.MemoryStack.stackGet, org.lwjgl.system.MemoryStack.getPointer, org.lwjgl.system.MemoryStack.callocInt, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.opengl.GL45C.nglGetTextureParameteriv
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static native void nglCreateVertexArrays(int arg0, long arg1);

    public static void glCreateVertexArrays(java.nio.IntBuffer arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: java.nio.IntBuffer.remaining, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.opengl.GL45C.nglCreateVertexArrays
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static int glCreateVertexArrays() {
        // Байткод инструкций: 32
        // Вызовы методов: org.lwjgl.system.MemoryStack.stackGet, org.lwjgl.system.MemoryStack.getPointer, org.lwjgl.system.MemoryStack.callocInt, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.opengl.GL45C.nglCreateVertexArrays
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static native void glDisableVertexArrayAttrib(int arg0, int arg1);

    public static native void glEnableVertexArrayAttrib(int arg0, int arg1);

    public static native void glVertexArrayElementBuffer(int arg0, int arg1);

    public static native void glVertexArrayVertexBuffer(int arg0, int arg1, int arg2, long arg3, int arg4);

    public static native void nglVertexArrayVertexBuffers(int arg0, int arg1, int arg2, long arg3, long arg4, long arg5);

    public static void glVertexArrayVertexBuffers(int arg0, int arg1, java.nio.IntBuffer arg2, org.lwjgl.PointerBuffer arg3, java.nio.IntBuffer arg4) {
        // Байткод инструкций: 23
        // Вызовы методов: org.lwjgl.system.Checks.remainingSafe, org.lwjgl.system.Checks.checkSafe, org.lwjgl.system.MemoryUtil.memAddressSafe, org.lwjgl.opengl.GL45C.nglVertexArrayVertexBuffers
        // Доступ к полям: org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static native void glVertexArrayAttribFormat(int arg0, int arg1, int arg2, int arg3, boolean arg4, int arg5);

    public static native void glVertexArrayAttribIFormat(int arg0, int arg1, int arg2, int arg3, int arg4);

    public static native void glVertexArrayAttribLFormat(int arg0, int arg1, int arg2, int arg3, int arg4);

    public static native void glVertexArrayAttribBinding(int arg0, int arg1, int arg2);

    public static native void glVertexArrayBindingDivisor(int arg0, int arg1, int arg2);

    public static native void nglGetVertexArrayiv(int arg0, int arg1, long arg2);

    public static void glGetVertexArrayiv(int arg0, int arg1, java.nio.IntBuffer arg2) {
        // Байткод инструкций: 12
        // Вызовы методов: org.lwjgl.system.Checks.check, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.opengl.GL45C.nglGetVertexArrayiv
        // Доступ к полям: org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static int glGetVertexArrayi(int arg0, int arg1) {
        // Байткод инструкций: 33
        // Вызовы методов: org.lwjgl.system.MemoryStack.stackGet, org.lwjgl.system.MemoryStack.getPointer, org.lwjgl.system.MemoryStack.callocInt, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.opengl.GL45C.nglGetVertexArrayiv
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static native void nglGetVertexArrayIndexediv(int arg0, int arg1, int arg2, long arg3);

    public static void glGetVertexArrayIndexediv(int arg0, int arg1, int arg2, java.nio.IntBuffer arg3) {
        // Байткод инструкций: 13
        // Вызовы методов: org.lwjgl.system.Checks.check, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.opengl.GL45C.nglGetVertexArrayIndexediv
        // Доступ к полям: org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static int glGetVertexArrayIndexedi(int arg0, int arg1, int arg2) {
        // Байткод инструкций: 34
        // Вызовы методов: org.lwjgl.system.MemoryStack.stackGet, org.lwjgl.system.MemoryStack.getPointer, org.lwjgl.system.MemoryStack.callocInt, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.opengl.GL45C.nglGetVertexArrayIndexediv
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static native void nglGetVertexArrayIndexed64iv(int arg0, int arg1, int arg2, long arg3);

    public static void glGetVertexArrayIndexed64iv(int arg0, int arg1, int arg2, java.nio.LongBuffer arg3) {
        // Байткод инструкций: 13
        // Вызовы методов: org.lwjgl.system.Checks.check, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.opengl.GL45C.nglGetVertexArrayIndexed64iv
        // Доступ к полям: org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static long glGetVertexArrayIndexed64i(int arg0, int arg1, int arg2) {
        // Байткод инструкций: 34
        // Вызовы методов: org.lwjgl.system.MemoryStack.stackGet, org.lwjgl.system.MemoryStack.getPointer, org.lwjgl.system.MemoryStack.callocLong, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.opengl.GL45C.nglGetVertexArrayIndexed64iv
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public static native void nglCreateSamplers(int arg0, long arg1);

    public static void glCreateSamplers(java.nio.IntBuffer arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: java.nio.IntBuffer.remaining, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.opengl.GL45C.nglCreateSamplers
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static int glCreateSamplers() {
        // Байткод инструкций: 32
        // Вызовы методов: org.lwjgl.system.MemoryStack.stackGet, org.lwjgl.system.MemoryStack.getPointer, org.lwjgl.system.MemoryStack.callocInt, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.opengl.GL45C.nglCreateSamplers
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static native void nglCreateProgramPipelines(int arg0, long arg1);

    public static void glCreateProgramPipelines(java.nio.IntBuffer arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: java.nio.IntBuffer.remaining, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.opengl.GL45C.nglCreateProgramPipelines
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static int glCreateProgramPipelines() {
        // Байткод инструкций: 32
        // Вызовы методов: org.lwjgl.system.MemoryStack.stackGet, org.lwjgl.system.MemoryStack.getPointer, org.lwjgl.system.MemoryStack.callocInt, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.opengl.GL45C.nglCreateProgramPipelines
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static native void nglCreateQueries(int arg0, int arg1, long arg2);

    public static void glCreateQueries(int arg0, java.nio.IntBuffer arg1) {
        // Байткод инструкций: 7
        // Вызовы методов: java.nio.IntBuffer.remaining, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.opengl.GL45C.nglCreateQueries
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static int glCreateQueries(int arg0) {
        // Байткод инструкций: 33
        // Вызовы методов: org.lwjgl.system.MemoryStack.stackGet, org.lwjgl.system.MemoryStack.getPointer, org.lwjgl.system.MemoryStack.callocInt, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.opengl.GL45C.nglCreateQueries
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static native void glGetQueryBufferObjectiv(int arg0, int arg1, int arg2, long arg3);

    public static native void glGetQueryBufferObjectuiv(int arg0, int arg1, int arg2, long arg3);

    public static native void glGetQueryBufferObjecti64v(int arg0, int arg1, int arg2, long arg3);

    public static native void glGetQueryBufferObjectui64v(int arg0, int arg1, int arg2, long arg3);

    public static native void glMemoryBarrierByRegion(int arg0);

    public static native void nglGetTextureSubImage(int arg0, int arg1, int arg2, int arg3, int arg4, int arg5, int arg6, int arg7, int arg8, int arg9, int arg10, long arg11);

    public static void glGetTextureSubImage(int arg0, int arg1, int arg2, int arg3, int arg4, int arg5, int arg6, int arg7, int arg8, int arg9, int arg10, long arg11) {
        // Байткод инструкций: 14
        // Вызовы методов: org.lwjgl.opengl.GL45C.nglGetTextureSubImage
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glGetTextureSubImage(int arg0, int arg1, int arg2, int arg3, int arg4, int arg5, int arg6, int arg7, int arg8, int arg9, java.nio.ByteBuffer arg10) {
        // Байткод инструкций: 16
        // Вызовы методов: java.nio.ByteBuffer.remaining, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.opengl.GL45C.nglGetTextureSubImage
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glGetTextureSubImage(int arg0, int arg1, int arg2, int arg3, int arg4, int arg5, int arg6, int arg7, int arg8, int arg9, java.nio.ShortBuffer arg10) {
        // Байткод инструкций: 18
        // Вызовы методов: java.nio.ShortBuffer.remaining, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.opengl.GL45C.nglGetTextureSubImage
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glGetTextureSubImage(int arg0, int arg1, int arg2, int arg3, int arg4, int arg5, int arg6, int arg7, int arg8, int arg9, java.nio.IntBuffer arg10) {
        // Байткод инструкций: 18
        // Вызовы методов: java.nio.IntBuffer.remaining, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.opengl.GL45C.nglGetTextureSubImage
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glGetTextureSubImage(int arg0, int arg1, int arg2, int arg3, int arg4, int arg5, int arg6, int arg7, int arg8, int arg9, java.nio.FloatBuffer arg10) {
        // Байткод инструкций: 18
        // Вызовы методов: java.nio.FloatBuffer.remaining, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.opengl.GL45C.nglGetTextureSubImage
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glGetTextureSubImage(int arg0, int arg1, int arg2, int arg3, int arg4, int arg5, int arg6, int arg7, int arg8, int arg9, java.nio.DoubleBuffer arg10) {
        // Байткод инструкций: 18
        // Вызовы методов: java.nio.DoubleBuffer.remaining, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.opengl.GL45C.nglGetTextureSubImage
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static native void nglGetCompressedTextureSubImage(int arg0, int arg1, int arg2, int arg3, int arg4, int arg5, int arg6, int arg7, int arg8, long arg9);

    public static void glGetCompressedTextureSubImage(int arg0, int arg1, int arg2, int arg3, int arg4, int arg5, int arg6, int arg7, int arg8, long arg9) {
        // Байткод инструкций: 12
        // Вызовы методов: org.lwjgl.opengl.GL45C.nglGetCompressedTextureSubImage
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glGetCompressedTextureSubImage(int arg0, int arg1, int arg2, int arg3, int arg4, int arg5, int arg6, int arg7, java.nio.ByteBuffer arg8) {
        // Байткод инструкций: 14
        // Вызовы методов: java.nio.ByteBuffer.remaining, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.opengl.GL45C.nglGetCompressedTextureSubImage
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glGetCompressedTextureSubImage(int arg0, int arg1, int arg2, int arg3, int arg4, int arg5, int arg6, int arg7, java.nio.ShortBuffer arg8) {
        // Байткод инструкций: 16
        // Вызовы методов: java.nio.ShortBuffer.remaining, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.opengl.GL45C.nglGetCompressedTextureSubImage
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glGetCompressedTextureSubImage(int arg0, int arg1, int arg2, int arg3, int arg4, int arg5, int arg6, int arg7, java.nio.IntBuffer arg8) {
        // Байткод инструкций: 16
        // Вызовы методов: java.nio.IntBuffer.remaining, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.opengl.GL45C.nglGetCompressedTextureSubImage
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glGetCompressedTextureSubImage(int arg0, int arg1, int arg2, int arg3, int arg4, int arg5, int arg6, int arg7, java.nio.FloatBuffer arg8) {
        // Байткод инструкций: 16
        // Вызовы методов: java.nio.FloatBuffer.remaining, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.opengl.GL45C.nglGetCompressedTextureSubImage
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glGetCompressedTextureSubImage(int arg0, int arg1, int arg2, int arg3, int arg4, int arg5, int arg6, int arg7, java.nio.DoubleBuffer arg8) {
        // Байткод инструкций: 16
        // Вызовы методов: java.nio.DoubleBuffer.remaining, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.opengl.GL45C.nglGetCompressedTextureSubImage
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static native void glTextureBarrier();

    public static native int glGetGraphicsResetStatus();

    public static native void nglGetnTexImage(int arg0, int arg1, int arg2, int arg3, int arg4, long arg5);

    public static void glGetnTexImage(int arg0, int arg1, int arg2, int arg3, int arg4, long arg5) {
        // Байткод инструкций: 8
        // Вызовы методов: org.lwjgl.opengl.GL45C.nglGetnTexImage
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glGetnTexImage(int arg0, int arg1, int arg2, int arg3, java.nio.ByteBuffer arg4) {
        // Байткод инструкций: 10
        // Вызовы методов: java.nio.ByteBuffer.remaining, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.opengl.GL45C.nglGetnTexImage
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glGetnTexImage(int arg0, int arg1, int arg2, int arg3, java.nio.ShortBuffer arg4) {
        // Байткод инструкций: 12
        // Вызовы методов: java.nio.ShortBuffer.remaining, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.opengl.GL45C.nglGetnTexImage
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glGetnTexImage(int arg0, int arg1, int arg2, int arg3, java.nio.IntBuffer arg4) {
        // Байткод инструкций: 12
        // Вызовы методов: java.nio.IntBuffer.remaining, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.opengl.GL45C.nglGetnTexImage
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glGetnTexImage(int arg0, int arg1, int arg2, int arg3, java.nio.FloatBuffer arg4) {
        // Байткод инструкций: 12
        // Вызовы методов: java.nio.FloatBuffer.remaining, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.opengl.GL45C.nglGetnTexImage
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glGetnTexImage(int arg0, int arg1, int arg2, int arg3, java.nio.DoubleBuffer arg4) {
        // Байткод инструкций: 12
        // Вызовы методов: java.nio.DoubleBuffer.remaining, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.opengl.GL45C.nglGetnTexImage
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static native void nglReadnPixels(int arg0, int arg1, int arg2, int arg3, int arg4, int arg5, int arg6, long arg7);

    public static void glReadnPixels(int arg0, int arg1, int arg2, int arg3, int arg4, int arg5, int arg6, long arg7) {
        // Байткод инструкций: 10
        // Вызовы методов: org.lwjgl.opengl.GL45C.nglReadnPixels
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glReadnPixels(int arg0, int arg1, int arg2, int arg3, int arg4, int arg5, java.nio.ByteBuffer arg6) {
        // Байткод инструкций: 12
        // Вызовы методов: java.nio.ByteBuffer.remaining, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.opengl.GL45C.nglReadnPixels
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glReadnPixels(int arg0, int arg1, int arg2, int arg3, int arg4, int arg5, java.nio.ShortBuffer arg6) {
        // Байткод инструкций: 14
        // Вызовы методов: java.nio.ShortBuffer.remaining, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.opengl.GL45C.nglReadnPixels
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glReadnPixels(int arg0, int arg1, int arg2, int arg3, int arg4, int arg5, java.nio.IntBuffer arg6) {
        // Байткод инструкций: 14
        // Вызовы методов: java.nio.IntBuffer.remaining, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.opengl.GL45C.nglReadnPixels
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glReadnPixels(int arg0, int arg1, int arg2, int arg3, int arg4, int arg5, java.nio.FloatBuffer arg6) {
        // Байткод инструкций: 14
        // Вызовы методов: java.nio.FloatBuffer.remaining, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.opengl.GL45C.nglReadnPixels
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static native void nglGetnCompressedTexImage(int arg0, int arg1, int arg2, long arg3);

    public static void glGetnCompressedTexImage(int arg0, int arg1, int arg2, long arg3) {
        // Байткод инструкций: 6
        // Вызовы методов: org.lwjgl.opengl.GL45C.nglGetnCompressedTexImage
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glGetnCompressedTexImage(int arg0, int arg1, java.nio.ByteBuffer arg2) {
        // Байткод инструкций: 19
        // Числовые константы: 34464
        // Вызовы методов: org.lwjgl.opengl.GL11.glGetTexLevelParameteri, org.lwjgl.system.Checks.check, java.nio.ByteBuffer.remaining, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.opengl.GL45C.nglGetnCompressedTexImage
        // Доступ к полям: org.lwjgl.system.Checks.CHECKS, org.lwjgl.system.Checks.DEBUG
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static native void nglGetnUniformfv(int arg0, int arg1, int arg2, long arg3);

    public static void glGetnUniformfv(int arg0, int arg1, java.nio.FloatBuffer arg2) {
        // Байткод инструкций: 8
        // Вызовы методов: java.nio.FloatBuffer.remaining, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.opengl.GL45C.nglGetnUniformfv
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static float glGetnUniformf(int arg0, int arg1) {
        // Байткод инструкций: 34
        // Вызовы методов: org.lwjgl.system.MemoryStack.stackGet, org.lwjgl.system.MemoryStack.getPointer, org.lwjgl.system.MemoryStack.callocFloat, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.opengl.GL45C.nglGetnUniformfv
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public static native void nglGetnUniformdv(int arg0, int arg1, int arg2, long arg3);

    public static void glGetnUniformdv(int arg0, int arg1, java.nio.DoubleBuffer arg2) {
        // Байткод инструкций: 8
        // Вызовы методов: java.nio.DoubleBuffer.remaining, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.opengl.GL45C.nglGetnUniformdv
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static double glGetnUniformd(int arg0, int arg1) {
        // Байткод инструкций: 34
        // Вызовы методов: org.lwjgl.system.MemoryStack.stackGet, org.lwjgl.system.MemoryStack.getPointer, org.lwjgl.system.MemoryStack.callocDouble, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.opengl.GL45C.nglGetnUniformdv
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public static native void nglGetnUniformiv(int arg0, int arg1, int arg2, long arg3);

    public static void glGetnUniformiv(int arg0, int arg1, java.nio.FloatBuffer arg2) {
        // Байткод инструкций: 8
        // Вызовы методов: java.nio.FloatBuffer.remaining, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.opengl.GL45C.nglGetnUniformiv
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static float glGetnUniformi(int arg0, int arg1) {
        // Байткод инструкций: 34
        // Вызовы методов: org.lwjgl.system.MemoryStack.stackGet, org.lwjgl.system.MemoryStack.getPointer, org.lwjgl.system.MemoryStack.callocFloat, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.opengl.GL45C.nglGetnUniformiv
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public static native void nglGetnUniformuiv(int arg0, int arg1, int arg2, long arg3);

    public static void glGetnUniformuiv(int arg0, int arg1, java.nio.FloatBuffer arg2) {
        // Байткод инструкций: 8
        // Вызовы методов: java.nio.FloatBuffer.remaining, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.opengl.GL45C.nglGetnUniformuiv
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static float glGetnUniformui(int arg0, int arg1) {
        // Байткод инструкций: 34
        // Вызовы методов: org.lwjgl.system.MemoryStack.stackGet, org.lwjgl.system.MemoryStack.getPointer, org.lwjgl.system.MemoryStack.callocFloat, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.opengl.GL45C.nglGetnUniformuiv
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public static void glCreateTransformFeedbacks(int[] arg0) {
        // Байткод инструкций: 15
        // Вызовы методов: org.lwjgl.opengl.GL.getICD, org.lwjgl.system.Checks.check, org.lwjgl.system.JNI.callPV
        // Доступ к полям: org.lwjgl.opengl.GLCapabilities.glCreateTransformFeedbacks, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glGetTransformFeedbackiv(int arg0, int arg1, int[] arg2) {
        // Байткод инструкций: 18
        // Вызовы методов: org.lwjgl.opengl.GL.getICD, org.lwjgl.system.Checks.check, org.lwjgl.system.JNI.callPV
        // Доступ к полям: org.lwjgl.opengl.GLCapabilities.glGetTransformFeedbackiv, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glGetTransformFeedbacki_v(int arg0, int arg1, int arg2, int[] arg3) {
        // Байткод инструкций: 19
        // Вызовы методов: org.lwjgl.opengl.GL.getICD, org.lwjgl.system.Checks.check, org.lwjgl.system.JNI.callPV
        // Доступ к полям: org.lwjgl.opengl.GLCapabilities.glGetTransformFeedbacki_v, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glGetTransformFeedbacki64_v(int arg0, int arg1, int arg2, long[] arg3) {
        // Байткод инструкций: 19
        // Вызовы методов: org.lwjgl.opengl.GL.getICD, org.lwjgl.system.Checks.check, org.lwjgl.system.JNI.callPV
        // Доступ к полям: org.lwjgl.opengl.GLCapabilities.glGetTransformFeedbacki64_v, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glCreateBuffers(int[] arg0) {
        // Байткод инструкций: 15
        // Вызовы методов: org.lwjgl.opengl.GL.getICD, org.lwjgl.system.Checks.check, org.lwjgl.system.JNI.callPV
        // Доступ к полям: org.lwjgl.opengl.GLCapabilities.glCreateBuffers, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glNamedBufferStorage(int arg0, short[] arg1, int arg2) {
        // Байткод инструкций: 20
        // Вызовы методов: org.lwjgl.opengl.GL.getICD, org.lwjgl.system.Checks.check, java.lang.Integer.toUnsignedLong, org.lwjgl.system.JNI.callPPV
        // Доступ к полям: org.lwjgl.opengl.GLCapabilities.glNamedBufferStorage, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glNamedBufferStorage(int arg0, int[] arg1, int arg2) {
        // Байткод инструкций: 20
        // Вызовы методов: org.lwjgl.opengl.GL.getICD, org.lwjgl.system.Checks.check, java.lang.Integer.toUnsignedLong, org.lwjgl.system.JNI.callPPV
        // Доступ к полям: org.lwjgl.opengl.GLCapabilities.glNamedBufferStorage, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glNamedBufferStorage(int arg0, float[] arg1, int arg2) {
        // Байткод инструкций: 20
        // Вызовы методов: org.lwjgl.opengl.GL.getICD, org.lwjgl.system.Checks.check, java.lang.Integer.toUnsignedLong, org.lwjgl.system.JNI.callPPV
        // Доступ к полям: org.lwjgl.opengl.GLCapabilities.glNamedBufferStorage, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glNamedBufferStorage(int arg0, double[] arg1, int arg2) {
        // Байткод инструкций: 20
        // Вызовы методов: org.lwjgl.opengl.GL.getICD, org.lwjgl.system.Checks.check, java.lang.Integer.toUnsignedLong, org.lwjgl.system.JNI.callPPV
        // Доступ к полям: org.lwjgl.opengl.GLCapabilities.glNamedBufferStorage, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glNamedBufferData(int arg0, short[] arg1, int arg2) {
        // Байткод инструкций: 20
        // Вызовы методов: org.lwjgl.opengl.GL.getICD, org.lwjgl.system.Checks.check, java.lang.Integer.toUnsignedLong, org.lwjgl.system.JNI.callPPV
        // Доступ к полям: org.lwjgl.opengl.GLCapabilities.glNamedBufferData, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glNamedBufferData(int arg0, int[] arg1, int arg2) {
        // Байткод инструкций: 20
        // Вызовы методов: org.lwjgl.opengl.GL.getICD, org.lwjgl.system.Checks.check, java.lang.Integer.toUnsignedLong, org.lwjgl.system.JNI.callPPV
        // Доступ к полям: org.lwjgl.opengl.GLCapabilities.glNamedBufferData, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glNamedBufferData(int arg0, long[] arg1, int arg2) {
        // Байткод инструкций: 20
        // Вызовы методов: org.lwjgl.opengl.GL.getICD, org.lwjgl.system.Checks.check, java.lang.Integer.toUnsignedLong, org.lwjgl.system.JNI.callPPV
        // Доступ к полям: org.lwjgl.opengl.GLCapabilities.glNamedBufferData, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glNamedBufferData(int arg0, float[] arg1, int arg2) {
        // Байткод инструкций: 20
        // Вызовы методов: org.lwjgl.opengl.GL.getICD, org.lwjgl.system.Checks.check, java.lang.Integer.toUnsignedLong, org.lwjgl.system.JNI.callPPV
        // Доступ к полям: org.lwjgl.opengl.GLCapabilities.glNamedBufferData, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glNamedBufferData(int arg0, double[] arg1, int arg2) {
        // Байткод инструкций: 20
        // Вызовы методов: org.lwjgl.opengl.GL.getICD, org.lwjgl.system.Checks.check, java.lang.Integer.toUnsignedLong, org.lwjgl.system.JNI.callPPV
        // Доступ к полям: org.lwjgl.opengl.GLCapabilities.glNamedBufferData, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glNamedBufferSubData(int arg0, long arg1, short[] arg2) {
        // Байткод инструкций: 20
        // Вызовы методов: org.lwjgl.opengl.GL.getICD, org.lwjgl.system.Checks.check, java.lang.Integer.toUnsignedLong, org.lwjgl.system.JNI.callPPPV
        // Доступ к полям: org.lwjgl.opengl.GLCapabilities.glNamedBufferSubData, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glNamedBufferSubData(int arg0, long arg1, int[] arg2) {
        // Байткод инструкций: 20
        // Вызовы методов: org.lwjgl.opengl.GL.getICD, org.lwjgl.system.Checks.check, java.lang.Integer.toUnsignedLong, org.lwjgl.system.JNI.callPPPV
        // Доступ к полям: org.lwjgl.opengl.GLCapabilities.glNamedBufferSubData, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glNamedBufferSubData(int arg0, long arg1, long[] arg2) {
        // Байткод инструкций: 20
        // Вызовы методов: org.lwjgl.opengl.GL.getICD, org.lwjgl.system.Checks.check, java.lang.Integer.toUnsignedLong, org.lwjgl.system.JNI.callPPPV
        // Доступ к полям: org.lwjgl.opengl.GLCapabilities.glNamedBufferSubData, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glNamedBufferSubData(int arg0, long arg1, float[] arg2) {
        // Байткод инструкций: 20
        // Вызовы методов: org.lwjgl.opengl.GL.getICD, org.lwjgl.system.Checks.check, java.lang.Integer.toUnsignedLong, org.lwjgl.system.JNI.callPPPV
        // Доступ к полям: org.lwjgl.opengl.GLCapabilities.glNamedBufferSubData, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glNamedBufferSubData(int arg0, long arg1, double[] arg2) {
        // Байткод инструкций: 20
        // Вызовы методов: org.lwjgl.opengl.GL.getICD, org.lwjgl.system.Checks.check, java.lang.Integer.toUnsignedLong, org.lwjgl.system.JNI.callPPPV
        // Доступ к полям: org.lwjgl.opengl.GLCapabilities.glNamedBufferSubData, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glClearNamedBufferData(int arg0, int arg1, int arg2, int arg3, short[] arg4) {
        // Байткод инструкций: 17
        // Вызовы методов: org.lwjgl.opengl.GL.getICD, org.lwjgl.system.Checks.check, org.lwjgl.system.JNI.callPV
        // Доступ к полям: org.lwjgl.opengl.GLCapabilities.glClearNamedBufferData, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glClearNamedBufferData(int arg0, int arg1, int arg2, int arg3, int[] arg4) {
        // Байткод инструкций: 17
        // Вызовы методов: org.lwjgl.opengl.GL.getICD, org.lwjgl.system.Checks.check, org.lwjgl.system.JNI.callPV
        // Доступ к полям: org.lwjgl.opengl.GLCapabilities.glClearNamedBufferData, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glClearNamedBufferData(int arg0, int arg1, int arg2, int arg3, float[] arg4) {
        // Байткод инструкций: 17
        // Вызовы методов: org.lwjgl.opengl.GL.getICD, org.lwjgl.system.Checks.check, org.lwjgl.system.JNI.callPV
        // Доступ к полям: org.lwjgl.opengl.GLCapabilities.glClearNamedBufferData, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glClearNamedBufferSubData(int arg0, int arg1, long arg2, long arg3, int arg4, int arg5, short[] arg6) {
        // Байткод инструкций: 19
        // Вызовы методов: org.lwjgl.opengl.GL.getICD, org.lwjgl.system.Checks.check, org.lwjgl.system.JNI.callPPPV
        // Доступ к полям: org.lwjgl.opengl.GLCapabilities.glClearNamedBufferSubData, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glClearNamedBufferSubData(int arg0, int arg1, long arg2, long arg3, int arg4, int arg5, int[] arg6) {
        // Байткод инструкций: 19
        // Вызовы методов: org.lwjgl.opengl.GL.getICD, org.lwjgl.system.Checks.check, org.lwjgl.system.JNI.callPPPV
        // Доступ к полям: org.lwjgl.opengl.GLCapabilities.glClearNamedBufferSubData, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glClearNamedBufferSubData(int arg0, int arg1, long arg2, long arg3, int arg4, int arg5, float[] arg6) {
        // Байткод инструкций: 19
        // Вызовы методов: org.lwjgl.opengl.GL.getICD, org.lwjgl.system.Checks.check, org.lwjgl.system.JNI.callPPPV
        // Доступ к полям: org.lwjgl.opengl.GLCapabilities.glClearNamedBufferSubData, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glGetNamedBufferParameteriv(int arg0, int arg1, int[] arg2) {
        // Байткод инструкций: 18
        // Вызовы методов: org.lwjgl.opengl.GL.getICD, org.lwjgl.system.Checks.check, org.lwjgl.system.JNI.callPV
        // Доступ к полям: org.lwjgl.opengl.GLCapabilities.glGetNamedBufferParameteriv, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glGetNamedBufferParameteri64v(int arg0, int arg1, long[] arg2) {
        // Байткод инструкций: 18
        // Вызовы методов: org.lwjgl.opengl.GL.getICD, org.lwjgl.system.Checks.check, org.lwjgl.system.JNI.callPV
        // Доступ к полям: org.lwjgl.opengl.GLCapabilities.glGetNamedBufferParameteri64v, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glGetNamedBufferSubData(int arg0, long arg1, short[] arg2) {
        // Байткод инструкций: 20
        // Вызовы методов: org.lwjgl.opengl.GL.getICD, org.lwjgl.system.Checks.check, java.lang.Integer.toUnsignedLong, org.lwjgl.system.JNI.callPPPV
        // Доступ к полям: org.lwjgl.opengl.GLCapabilities.glGetNamedBufferSubData, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glGetNamedBufferSubData(int arg0, long arg1, int[] arg2) {
        // Байткод инструкций: 20
        // Вызовы методов: org.lwjgl.opengl.GL.getICD, org.lwjgl.system.Checks.check, java.lang.Integer.toUnsignedLong, org.lwjgl.system.JNI.callPPPV
        // Доступ к полям: org.lwjgl.opengl.GLCapabilities.glGetNamedBufferSubData, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glGetNamedBufferSubData(int arg0, long arg1, long[] arg2) {
        // Байткод инструкций: 20
        // Вызовы методов: org.lwjgl.opengl.GL.getICD, org.lwjgl.system.Checks.check, java.lang.Integer.toUnsignedLong, org.lwjgl.system.JNI.callPPPV
        // Доступ к полям: org.lwjgl.opengl.GLCapabilities.glGetNamedBufferSubData, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glGetNamedBufferSubData(int arg0, long arg1, float[] arg2) {
        // Байткод инструкций: 20
        // Вызовы методов: org.lwjgl.opengl.GL.getICD, org.lwjgl.system.Checks.check, java.lang.Integer.toUnsignedLong, org.lwjgl.system.JNI.callPPPV
        // Доступ к полям: org.lwjgl.opengl.GLCapabilities.glGetNamedBufferSubData, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glGetNamedBufferSubData(int arg0, long arg1, double[] arg2) {
        // Байткод инструкций: 20
        // Вызовы методов: org.lwjgl.opengl.GL.getICD, org.lwjgl.system.Checks.check, java.lang.Integer.toUnsignedLong, org.lwjgl.system.JNI.callPPPV
        // Доступ к полям: org.lwjgl.opengl.GLCapabilities.glGetNamedBufferSubData, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glCreateFramebuffers(int[] arg0) {
        // Байткод инструкций: 15
        // Вызовы методов: org.lwjgl.opengl.GL.getICD, org.lwjgl.system.Checks.check, org.lwjgl.system.JNI.callPV
        // Доступ к полям: org.lwjgl.opengl.GLCapabilities.glCreateFramebuffers, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glNamedFramebufferDrawBuffers(int arg0, int[] arg1) {
        // Байткод инструкций: 16
        // Вызовы методов: org.lwjgl.opengl.GL.getICD, org.lwjgl.system.Checks.check, org.lwjgl.system.JNI.callPV
        // Доступ к полям: org.lwjgl.opengl.GLCapabilities.glNamedFramebufferDrawBuffers, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glInvalidateNamedFramebufferData(int arg0, int[] arg1) {
        // Байткод инструкций: 16
        // Вызовы методов: org.lwjgl.opengl.GL.getICD, org.lwjgl.system.Checks.check, org.lwjgl.system.JNI.callPV
        // Доступ к полям: org.lwjgl.opengl.GLCapabilities.glInvalidateNamedFramebufferData, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glInvalidateNamedFramebufferSubData(int arg0, int[] arg1, int arg2, int arg3, int arg4, int arg5) {
        // Байткод инструкций: 20
        // Вызовы методов: org.lwjgl.opengl.GL.getICD, org.lwjgl.system.Checks.check, org.lwjgl.system.JNI.callPV
        // Доступ к полям: org.lwjgl.opengl.GLCapabilities.glInvalidateNamedFramebufferSubData, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glClearNamedFramebufferiv(int arg0, int arg1, int arg2, int[] arg3) {
        // Байткод инструкций: 19
        // Вызовы методов: org.lwjgl.opengl.GL.getICD, org.lwjgl.system.Checks.check, org.lwjgl.system.JNI.callPV
        // Доступ к полям: org.lwjgl.opengl.GLCapabilities.glClearNamedFramebufferiv, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glClearNamedFramebufferuiv(int arg0, int arg1, int arg2, int[] arg3) {
        // Байткод инструкций: 19
        // Вызовы методов: org.lwjgl.opengl.GL.getICD, org.lwjgl.system.Checks.check, org.lwjgl.system.JNI.callPV
        // Доступ к полям: org.lwjgl.opengl.GLCapabilities.glClearNamedFramebufferuiv, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glClearNamedFramebufferfv(int arg0, int arg1, int arg2, float[] arg3) {
        // Байткод инструкций: 19
        // Вызовы методов: org.lwjgl.opengl.GL.getICD, org.lwjgl.system.Checks.check, org.lwjgl.system.JNI.callPV
        // Доступ к полям: org.lwjgl.opengl.GLCapabilities.glClearNamedFramebufferfv, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glGetNamedFramebufferParameteriv(int arg0, int arg1, int[] arg2) {
        // Байткод инструкций: 18
        // Вызовы методов: org.lwjgl.opengl.GL.getICD, org.lwjgl.system.Checks.check, org.lwjgl.system.JNI.callPV
        // Доступ к полям: org.lwjgl.opengl.GLCapabilities.glGetNamedFramebufferParameteriv, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glGetNamedFramebufferAttachmentParameteriv(int arg0, int arg1, int arg2, int[] arg3) {
        // Байткод инструкций: 19
        // Вызовы методов: org.lwjgl.opengl.GL.getICD, org.lwjgl.system.Checks.check, org.lwjgl.system.JNI.callPV
        // Доступ к полям: org.lwjgl.opengl.GLCapabilities.glGetNamedFramebufferAttachmentParameteriv, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glCreateRenderbuffers(int[] arg0) {
        // Байткод инструкций: 15
        // Вызовы методов: org.lwjgl.opengl.GL.getICD, org.lwjgl.system.Checks.check, org.lwjgl.system.JNI.callPV
        // Доступ к полям: org.lwjgl.opengl.GLCapabilities.glCreateRenderbuffers, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glGetNamedRenderbufferParameteriv(int arg0, int arg1, int[] arg2) {
        // Байткод инструкций: 18
        // Вызовы методов: org.lwjgl.opengl.GL.getICD, org.lwjgl.system.Checks.check, org.lwjgl.system.JNI.callPV
        // Доступ к полям: org.lwjgl.opengl.GLCapabilities.glGetNamedRenderbufferParameteriv, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glCreateTextures(int arg0, int[] arg1) {
        // Байткод инструкций: 16
        // Вызовы методов: org.lwjgl.opengl.GL.getICD, org.lwjgl.system.Checks.check, org.lwjgl.system.JNI.callPV
        // Доступ к полям: org.lwjgl.opengl.GLCapabilities.glCreateTextures, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glTextureSubImage1D(int arg0, int arg1, int arg2, int arg3, int arg4, int arg5, short[] arg6) {
        // Байткод инструкций: 19
        // Вызовы методов: org.lwjgl.opengl.GL.getICD, org.lwjgl.system.Checks.check, org.lwjgl.system.JNI.callPV
        // Доступ к полям: org.lwjgl.opengl.GLCapabilities.glTextureSubImage1D, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glTextureSubImage1D(int arg0, int arg1, int arg2, int arg3, int arg4, int arg5, int[] arg6) {
        // Байткод инструкций: 19
        // Вызовы методов: org.lwjgl.opengl.GL.getICD, org.lwjgl.system.Checks.check, org.lwjgl.system.JNI.callPV
        // Доступ к полям: org.lwjgl.opengl.GLCapabilities.glTextureSubImage1D, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glTextureSubImage1D(int arg0, int arg1, int arg2, int arg3, int arg4, int arg5, float[] arg6) {
        // Байткод инструкций: 19
        // Вызовы методов: org.lwjgl.opengl.GL.getICD, org.lwjgl.system.Checks.check, org.lwjgl.system.JNI.callPV
        // Доступ к полям: org.lwjgl.opengl.GLCapabilities.glTextureSubImage1D, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glTextureSubImage1D(int arg0, int arg1, int arg2, int arg3, int arg4, int arg5, double[] arg6) {
        // Байткод инструкций: 19
        // Вызовы методов: org.lwjgl.opengl.GL.getICD, org.lwjgl.system.Checks.check, org.lwjgl.system.JNI.callPV
        // Доступ к полям: org.lwjgl.opengl.GLCapabilities.glTextureSubImage1D, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glTextureSubImage2D(int arg0, int arg1, int arg2, int arg3, int arg4, int arg5, int arg6, int arg7, short[] arg8) {
        // Байткод инструкций: 21
        // Вызовы методов: org.lwjgl.opengl.GL.getICD, org.lwjgl.system.Checks.check, org.lwjgl.system.JNI.callPV
        // Доступ к полям: org.lwjgl.opengl.GLCapabilities.glTextureSubImage2D, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glTextureSubImage2D(int arg0, int arg1, int arg2, int arg3, int arg4, int arg5, int arg6, int arg7, int[] arg8) {
        // Байткод инструкций: 21
        // Вызовы методов: org.lwjgl.opengl.GL.getICD, org.lwjgl.system.Checks.check, org.lwjgl.system.JNI.callPV
        // Доступ к полям: org.lwjgl.opengl.GLCapabilities.glTextureSubImage2D, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glTextureSubImage2D(int arg0, int arg1, int arg2, int arg3, int arg4, int arg5, int arg6, int arg7, float[] arg8) {
        // Байткод инструкций: 21
        // Вызовы методов: org.lwjgl.opengl.GL.getICD, org.lwjgl.system.Checks.check, org.lwjgl.system.JNI.callPV
        // Доступ к полям: org.lwjgl.opengl.GLCapabilities.glTextureSubImage2D, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glTextureSubImage2D(int arg0, int arg1, int arg2, int arg3, int arg4, int arg5, int arg6, int arg7, double[] arg8) {
        // Байткод инструкций: 21
        // Вызовы методов: org.lwjgl.opengl.GL.getICD, org.lwjgl.system.Checks.check, org.lwjgl.system.JNI.callPV
        // Доступ к полям: org.lwjgl.opengl.GLCapabilities.glTextureSubImage2D, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glTextureSubImage3D(int arg0, int arg1, int arg2, int arg3, int arg4, int arg5, int arg6, int arg7, int arg8, int arg9, short[] arg10) {
        // Байткод инструкций: 23
        // Вызовы методов: org.lwjgl.opengl.GL.getICD, org.lwjgl.system.Checks.check, org.lwjgl.system.JNI.callPV
        // Доступ к полям: org.lwjgl.opengl.GLCapabilities.glTextureSubImage3D, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glTextureSubImage3D(int arg0, int arg1, int arg2, int arg3, int arg4, int arg5, int arg6, int arg7, int arg8, int arg9, int[] arg10) {
        // Байткод инструкций: 23
        // Вызовы методов: org.lwjgl.opengl.GL.getICD, org.lwjgl.system.Checks.check, org.lwjgl.system.JNI.callPV
        // Доступ к полям: org.lwjgl.opengl.GLCapabilities.glTextureSubImage3D, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glTextureSubImage3D(int arg0, int arg1, int arg2, int arg3, int arg4, int arg5, int arg6, int arg7, int arg8, int arg9, float[] arg10) {
        // Байткод инструкций: 23
        // Вызовы методов: org.lwjgl.opengl.GL.getICD, org.lwjgl.system.Checks.check, org.lwjgl.system.JNI.callPV
        // Доступ к полям: org.lwjgl.opengl.GLCapabilities.glTextureSubImage3D, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glTextureSubImage3D(int arg0, int arg1, int arg2, int arg3, int arg4, int arg5, int arg6, int arg7, int arg8, int arg9, double[] arg10) {
        // Байткод инструкций: 23
        // Вызовы методов: org.lwjgl.opengl.GL.getICD, org.lwjgl.system.Checks.check, org.lwjgl.system.JNI.callPV
        // Доступ к полям: org.lwjgl.opengl.GLCapabilities.glTextureSubImage3D, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glTextureParameterfv(int arg0, int arg1, float[] arg2) {
        // Байткод инструкций: 18
        // Вызовы методов: org.lwjgl.opengl.GL.getICD, org.lwjgl.system.Checks.check, org.lwjgl.system.JNI.callPV
        // Доступ к полям: org.lwjgl.opengl.GLCapabilities.glTextureParameterfv, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glTextureParameterIiv(int arg0, int arg1, int[] arg2) {
        // Байткод инструкций: 18
        // Вызовы методов: org.lwjgl.opengl.GL.getICD, org.lwjgl.system.Checks.check, org.lwjgl.system.JNI.callPV
        // Доступ к полям: org.lwjgl.opengl.GLCapabilities.glTextureParameterIiv, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glTextureParameterIuiv(int arg0, int arg1, int[] arg2) {
        // Байткод инструкций: 18
        // Вызовы методов: org.lwjgl.opengl.GL.getICD, org.lwjgl.system.Checks.check, org.lwjgl.system.JNI.callPV
        // Доступ к полям: org.lwjgl.opengl.GLCapabilities.glTextureParameterIuiv, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glTextureParameteriv(int arg0, int arg1, int[] arg2) {
        // Байткод инструкций: 18
        // Вызовы методов: org.lwjgl.opengl.GL.getICD, org.lwjgl.system.Checks.check, org.lwjgl.system.JNI.callPV
        // Доступ к полям: org.lwjgl.opengl.GLCapabilities.glTextureParameteriv, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glGetTextureImage(int arg0, int arg1, int arg2, int arg3, short[] arg4) {
        // Байткод инструкций: 21
        // Вызовы методов: org.lwjgl.opengl.GL.getICD, org.lwjgl.system.Checks.check, org.lwjgl.system.JNI.callPV
        // Доступ к полям: org.lwjgl.opengl.GLCapabilities.glGetTextureImage, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glGetTextureImage(int arg0, int arg1, int arg2, int arg3, int[] arg4) {
        // Байткод инструкций: 21
        // Вызовы методов: org.lwjgl.opengl.GL.getICD, org.lwjgl.system.Checks.check, org.lwjgl.system.JNI.callPV
        // Доступ к полям: org.lwjgl.opengl.GLCapabilities.glGetTextureImage, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glGetTextureImage(int arg0, int arg1, int arg2, int arg3, float[] arg4) {
        // Байткод инструкций: 21
        // Вызовы методов: org.lwjgl.opengl.GL.getICD, org.lwjgl.system.Checks.check, org.lwjgl.system.JNI.callPV
        // Доступ к полям: org.lwjgl.opengl.GLCapabilities.glGetTextureImage, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glGetTextureImage(int arg0, int arg1, int arg2, int arg3, double[] arg4) {
        // Байткод инструкций: 21
        // Вызовы методов: org.lwjgl.opengl.GL.getICD, org.lwjgl.system.Checks.check, org.lwjgl.system.JNI.callPV
        // Доступ к полям: org.lwjgl.opengl.GLCapabilities.glGetTextureImage, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glGetTextureLevelParameterfv(int arg0, int arg1, int arg2, float[] arg3) {
        // Байткод инструкций: 19
        // Вызовы методов: org.lwjgl.opengl.GL.getICD, org.lwjgl.system.Checks.check, org.lwjgl.system.JNI.callPV
        // Доступ к полям: org.lwjgl.opengl.GLCapabilities.glGetTextureLevelParameterfv, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glGetTextureLevelParameteriv(int arg0, int arg1, int arg2, int[] arg3) {
        // Байткод инструкций: 19
        // Вызовы методов: org.lwjgl.opengl.GL.getICD, org.lwjgl.system.Checks.check, org.lwjgl.system.JNI.callPV
        // Доступ к полям: org.lwjgl.opengl.GLCapabilities.glGetTextureLevelParameteriv, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glGetTextureParameterfv(int arg0, int arg1, float[] arg2) {
        // Байткод инструкций: 18
        // Вызовы методов: org.lwjgl.opengl.GL.getICD, org.lwjgl.system.Checks.check, org.lwjgl.system.JNI.callPV
        // Доступ к полям: org.lwjgl.opengl.GLCapabilities.glGetTextureParameterfv, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glGetTextureParameterIiv(int arg0, int arg1, int[] arg2) {
        // Байткод инструкций: 18
        // Вызовы методов: org.lwjgl.opengl.GL.getICD, org.lwjgl.system.Checks.check, org.lwjgl.system.JNI.callPV
        // Доступ к полям: org.lwjgl.opengl.GLCapabilities.glGetTextureParameterIiv, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glGetTextureParameterIuiv(int arg0, int arg1, int[] arg2) {
        // Байткод инструкций: 18
        // Вызовы методов: org.lwjgl.opengl.GL.getICD, org.lwjgl.system.Checks.check, org.lwjgl.system.JNI.callPV
        // Доступ к полям: org.lwjgl.opengl.GLCapabilities.glGetTextureParameterIuiv, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glGetTextureParameteriv(int arg0, int arg1, int[] arg2) {
        // Байткод инструкций: 18
        // Вызовы методов: org.lwjgl.opengl.GL.getICD, org.lwjgl.system.Checks.check, org.lwjgl.system.JNI.callPV
        // Доступ к полям: org.lwjgl.opengl.GLCapabilities.glGetTextureParameteriv, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glCreateVertexArrays(int[] arg0) {
        // Байткод инструкций: 15
        // Вызовы методов: org.lwjgl.opengl.GL.getICD, org.lwjgl.system.Checks.check, org.lwjgl.system.JNI.callPV
        // Доступ к полям: org.lwjgl.opengl.GLCapabilities.glCreateVertexArrays, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glVertexArrayVertexBuffers(int arg0, int arg1, int[] arg2, org.lwjgl.PointerBuffer arg3, int[] arg4) {
        // Байткод инструкций: 28
        // Вызовы методов: org.lwjgl.opengl.GL.getICD, org.lwjgl.system.Checks.check, org.lwjgl.system.Checks.lengthSafe, org.lwjgl.system.Checks.checkSafe, org.lwjgl.system.MemoryUtil.memAddressSafe
        // Доступ к полям: org.lwjgl.opengl.GLCapabilities.glVertexArrayVertexBuffers, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glGetVertexArrayiv(int arg0, int arg1, int[] arg2) {
        // Байткод инструкций: 18
        // Вызовы методов: org.lwjgl.opengl.GL.getICD, org.lwjgl.system.Checks.check, org.lwjgl.system.JNI.callPV
        // Доступ к полям: org.lwjgl.opengl.GLCapabilities.glGetVertexArrayiv, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glGetVertexArrayIndexediv(int arg0, int arg1, int arg2, int[] arg3) {
        // Байткод инструкций: 19
        // Вызовы методов: org.lwjgl.opengl.GL.getICD, org.lwjgl.system.Checks.check, org.lwjgl.system.JNI.callPV
        // Доступ к полям: org.lwjgl.opengl.GLCapabilities.glGetVertexArrayIndexediv, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glGetVertexArrayIndexed64iv(int arg0, int arg1, int arg2, long[] arg3) {
        // Байткод инструкций: 19
        // Вызовы методов: org.lwjgl.opengl.GL.getICD, org.lwjgl.system.Checks.check, org.lwjgl.system.JNI.callPV
        // Доступ к полям: org.lwjgl.opengl.GLCapabilities.glGetVertexArrayIndexed64iv, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glCreateSamplers(int[] arg0) {
        // Байткод инструкций: 15
        // Вызовы методов: org.lwjgl.opengl.GL.getICD, org.lwjgl.system.Checks.check, org.lwjgl.system.JNI.callPV
        // Доступ к полям: org.lwjgl.opengl.GLCapabilities.glCreateSamplers, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glCreateProgramPipelines(int[] arg0) {
        // Байткод инструкций: 15
        // Вызовы методов: org.lwjgl.opengl.GL.getICD, org.lwjgl.system.Checks.check, org.lwjgl.system.JNI.callPV
        // Доступ к полям: org.lwjgl.opengl.GLCapabilities.glCreateProgramPipelines, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glCreateQueries(int arg0, int[] arg1) {
        // Байткод инструкций: 16
        // Вызовы методов: org.lwjgl.opengl.GL.getICD, org.lwjgl.system.Checks.check, org.lwjgl.system.JNI.callPV
        // Доступ к полям: org.lwjgl.opengl.GLCapabilities.glCreateQueries, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glGetTextureSubImage(int arg0, int arg1, int arg2, int arg3, int arg4, int arg5, int arg6, int arg7, int arg8, int arg9, short[] arg10) {
        // Байткод инструкций: 27
        // Вызовы методов: org.lwjgl.opengl.GL.getICD, org.lwjgl.system.Checks.check, org.lwjgl.system.JNI.callPV
        // Доступ к полям: org.lwjgl.opengl.GLCapabilities.glGetTextureSubImage, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glGetTextureSubImage(int arg0, int arg1, int arg2, int arg3, int arg4, int arg5, int arg6, int arg7, int arg8, int arg9, int[] arg10) {
        // Байткод инструкций: 27
        // Вызовы методов: org.lwjgl.opengl.GL.getICD, org.lwjgl.system.Checks.check, org.lwjgl.system.JNI.callPV
        // Доступ к полям: org.lwjgl.opengl.GLCapabilities.glGetTextureSubImage, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glGetTextureSubImage(int arg0, int arg1, int arg2, int arg3, int arg4, int arg5, int arg6, int arg7, int arg8, int arg9, float[] arg10) {
        // Байткод инструкций: 27
        // Вызовы методов: org.lwjgl.opengl.GL.getICD, org.lwjgl.system.Checks.check, org.lwjgl.system.JNI.callPV
        // Доступ к полям: org.lwjgl.opengl.GLCapabilities.glGetTextureSubImage, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glGetTextureSubImage(int arg0, int arg1, int arg2, int arg3, int arg4, int arg5, int arg6, int arg7, int arg8, int arg9, double[] arg10) {
        // Байткод инструкций: 27
        // Вызовы методов: org.lwjgl.opengl.GL.getICD, org.lwjgl.system.Checks.check, org.lwjgl.system.JNI.callPV
        // Доступ к полям: org.lwjgl.opengl.GLCapabilities.glGetTextureSubImage, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glGetCompressedTextureSubImage(int arg0, int arg1, int arg2, int arg3, int arg4, int arg5, int arg6, int arg7, short[] arg8) {
        // Байткод инструкций: 25
        // Вызовы методов: org.lwjgl.opengl.GL.getICD, org.lwjgl.system.Checks.check, org.lwjgl.system.JNI.callPV
        // Доступ к полям: org.lwjgl.opengl.GLCapabilities.glGetCompressedTextureSubImage, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glGetCompressedTextureSubImage(int arg0, int arg1, int arg2, int arg3, int arg4, int arg5, int arg6, int arg7, int[] arg8) {
        // Байткод инструкций: 25
        // Вызовы методов: org.lwjgl.opengl.GL.getICD, org.lwjgl.system.Checks.check, org.lwjgl.system.JNI.callPV
        // Доступ к полям: org.lwjgl.opengl.GLCapabilities.glGetCompressedTextureSubImage, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glGetCompressedTextureSubImage(int arg0, int arg1, int arg2, int arg3, int arg4, int arg5, int arg6, int arg7, float[] arg8) {
        // Байткод инструкций: 25
        // Вызовы методов: org.lwjgl.opengl.GL.getICD, org.lwjgl.system.Checks.check, org.lwjgl.system.JNI.callPV
        // Доступ к полям: org.lwjgl.opengl.GLCapabilities.glGetCompressedTextureSubImage, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glGetCompressedTextureSubImage(int arg0, int arg1, int arg2, int arg3, int arg4, int arg5, int arg6, int arg7, double[] arg8) {
        // Байткод инструкций: 25
        // Вызовы методов: org.lwjgl.opengl.GL.getICD, org.lwjgl.system.Checks.check, org.lwjgl.system.JNI.callPV
        // Доступ к полям: org.lwjgl.opengl.GLCapabilities.glGetCompressedTextureSubImage, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glGetnTexImage(int arg0, int arg1, int arg2, int arg3, short[] arg4) {
        // Байткод инструкций: 21
        // Вызовы методов: org.lwjgl.opengl.GL.getICD, org.lwjgl.system.Checks.check, org.lwjgl.system.JNI.callPV
        // Доступ к полям: org.lwjgl.opengl.GLCapabilities.glGetnTexImage, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glGetnTexImage(int arg0, int arg1, int arg2, int arg3, int[] arg4) {
        // Байткод инструкций: 21
        // Вызовы методов: org.lwjgl.opengl.GL.getICD, org.lwjgl.system.Checks.check, org.lwjgl.system.JNI.callPV
        // Доступ к полям: org.lwjgl.opengl.GLCapabilities.glGetnTexImage, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glGetnTexImage(int arg0, int arg1, int arg2, int arg3, float[] arg4) {
        // Байткод инструкций: 21
        // Вызовы методов: org.lwjgl.opengl.GL.getICD, org.lwjgl.system.Checks.check, org.lwjgl.system.JNI.callPV
        // Доступ к полям: org.lwjgl.opengl.GLCapabilities.glGetnTexImage, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glGetnTexImage(int arg0, int arg1, int arg2, int arg3, double[] arg4) {
        // Байткод инструкций: 21
        // Вызовы методов: org.lwjgl.opengl.GL.getICD, org.lwjgl.system.Checks.check, org.lwjgl.system.JNI.callPV
        // Доступ к полям: org.lwjgl.opengl.GLCapabilities.glGetnTexImage, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glReadnPixels(int arg0, int arg1, int arg2, int arg3, int arg4, int arg5, short[] arg6) {
        // Байткод инструкций: 23
        // Вызовы методов: org.lwjgl.opengl.GL.getICD, org.lwjgl.system.Checks.check, org.lwjgl.system.JNI.callPV
        // Доступ к полям: org.lwjgl.opengl.GLCapabilities.glReadnPixels, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glReadnPixels(int arg0, int arg1, int arg2, int arg3, int arg4, int arg5, int[] arg6) {
        // Байткод инструкций: 23
        // Вызовы методов: org.lwjgl.opengl.GL.getICD, org.lwjgl.system.Checks.check, org.lwjgl.system.JNI.callPV
        // Доступ к полям: org.lwjgl.opengl.GLCapabilities.glReadnPixels, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glReadnPixels(int arg0, int arg1, int arg2, int arg3, int arg4, int arg5, float[] arg6) {
        // Байткод инструкций: 23
        // Вызовы методов: org.lwjgl.opengl.GL.getICD, org.lwjgl.system.Checks.check, org.lwjgl.system.JNI.callPV
        // Доступ к полям: org.lwjgl.opengl.GLCapabilities.glReadnPixels, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glGetnUniformfv(int arg0, int arg1, float[] arg2) {
        // Байткод инструкций: 17
        // Вызовы методов: org.lwjgl.opengl.GL.getICD, org.lwjgl.system.Checks.check, org.lwjgl.system.JNI.callPV
        // Доступ к полям: org.lwjgl.opengl.GLCapabilities.glGetnUniformfv, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glGetnUniformdv(int arg0, int arg1, double[] arg2) {
        // Байткод инструкций: 17
        // Вызовы методов: org.lwjgl.opengl.GL.getICD, org.lwjgl.system.Checks.check, org.lwjgl.system.JNI.callPV
        // Доступ к полям: org.lwjgl.opengl.GLCapabilities.glGetnUniformdv, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glGetnUniformiv(int arg0, int arg1, float[] arg2) {
        // Байткод инструкций: 17
        // Вызовы методов: org.lwjgl.opengl.GL.getICD, org.lwjgl.system.Checks.check, org.lwjgl.system.JNI.callPV
        // Доступ к полям: org.lwjgl.opengl.GLCapabilities.glGetnUniformiv, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glGetnUniformuiv(int arg0, int arg1, float[] arg2) {
        // Байткод инструкций: 17
        // Вызовы методов: org.lwjgl.opengl.GL.getICD, org.lwjgl.system.Checks.check, org.lwjgl.system.JNI.callPV
        // Доступ к полям: org.lwjgl.opengl.GLCapabilities.glGetnUniformuiv, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
