package org.lwjgl.opengl;

// Декомпилировано с демаппингом из: org/lwjgl/opengl/GL44C.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public class GL44C extends org.lwjgl.opengl.GL43C {

    // ========== ПОЛЯ ==========
    public static final int GL_MAX_VERTEX_ATTRIB_STRIDE = 33509;
    public static final int GL_PRIMITIVE_RESTART_FOR_PATCHES_SUPPORTED = 33313;
    public static final int GL_TEXTURE_BUFFER_BINDING = 35882;
    public static final int GL_MAP_PERSISTENT_BIT = 64;
    public static final int GL_MAP_COHERENT_BIT = 128;
    public static final int GL_DYNAMIC_STORAGE_BIT = 256;
    public static final int GL_CLIENT_STORAGE_BIT = 512;
    public static final int GL_BUFFER_IMMUTABLE_STORAGE = 33311;
    public static final int GL_BUFFER_STORAGE_FLAGS = 33312;
    public static final int GL_CLIENT_MAPPED_BUFFER_BARRIER_BIT = 16384;
    public static final int GL_CLEAR_TEXTURE = 37733;
    public static final int GL_LOCATION_COMPONENT = 37706;
    public static final int GL_TRANSFORM_FEEDBACK_BUFFER_INDEX = 37707;
    public static final int GL_TRANSFORM_FEEDBACK_BUFFER_STRIDE = 37708;
    public static final int GL_QUERY_RESULT_NO_WAIT = 37268;
    public static final int GL_QUERY_BUFFER = 37266;
    public static final int GL_QUERY_BUFFER_BINDING = 37267;
    public static final int GL_QUERY_BUFFER_BARRIER_BIT = 32768;
    public static final int GL_MIRROR_CLAMP_TO_EDGE = 34627;

    // ========== МЕТОДЫ ==========

    protected GL44C() {
        // Байткод инструкций: 6
        // Вызовы методов: org.lwjgl.opengl.GL43C.<init>, java.lang.UnsupportedOperationException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static native void nglBufferStorage(int arg0, long arg1, long arg2, int arg3);

    public static void glBufferStorage(int arg0, long arg1, int arg2) {
        // Байткод инструкций: 6
        // Вызовы методов: org.lwjgl.opengl.GL44C.nglBufferStorage
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glBufferStorage(int arg0, java.nio.ByteBuffer arg1, int arg2) {
        // Байткод инструкций: 9
        // Вызовы методов: java.nio.ByteBuffer.remaining, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.opengl.GL44C.nglBufferStorage
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glBufferStorage(int arg0, java.nio.ShortBuffer arg1, int arg2) {
        // Байткод инструкций: 11
        // Вызовы методов: java.nio.ShortBuffer.remaining, java.lang.Integer.toUnsignedLong, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.opengl.GL44C.nglBufferStorage
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glBufferStorage(int arg0, java.nio.IntBuffer arg1, int arg2) {
        // Байткод инструкций: 11
        // Вызовы методов: java.nio.IntBuffer.remaining, java.lang.Integer.toUnsignedLong, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.opengl.GL44C.nglBufferStorage
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glBufferStorage(int arg0, java.nio.FloatBuffer arg1, int arg2) {
        // Байткод инструкций: 11
        // Вызовы методов: java.nio.FloatBuffer.remaining, java.lang.Integer.toUnsignedLong, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.opengl.GL44C.nglBufferStorage
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glBufferStorage(int arg0, java.nio.DoubleBuffer arg1, int arg2) {
        // Байткод инструкций: 11
        // Вызовы методов: java.nio.DoubleBuffer.remaining, java.lang.Integer.toUnsignedLong, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.opengl.GL44C.nglBufferStorage
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static native void nglClearTexSubImage(int arg0, int arg1, int arg2, int arg3, int arg4, int arg5, int arg6, int arg7, int arg8, int arg9, long arg10);

    public static void glClearTexSubImage(int arg0, int arg1, int arg2, int arg3, int arg4, int arg5, int arg6, int arg7, int arg8, int arg9, java.nio.ByteBuffer arg10) {
        // Байткод инструкций: 14
        // Вызовы методов: org.lwjgl.system.MemoryUtil.memAddressSafe, org.lwjgl.opengl.GL44C.nglClearTexSubImage
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glClearTexSubImage(int arg0, int arg1, int arg2, int arg3, int arg4, int arg5, int arg6, int arg7, int arg8, int arg9, java.nio.ShortBuffer arg10) {
        // Байткод инструкций: 14
        // Вызовы методов: org.lwjgl.system.MemoryUtil.memAddressSafe, org.lwjgl.opengl.GL44C.nglClearTexSubImage
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glClearTexSubImage(int arg0, int arg1, int arg2, int arg3, int arg4, int arg5, int arg6, int arg7, int arg8, int arg9, java.nio.IntBuffer arg10) {
        // Байткод инструкций: 14
        // Вызовы методов: org.lwjgl.system.MemoryUtil.memAddressSafe, org.lwjgl.opengl.GL44C.nglClearTexSubImage
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glClearTexSubImage(int arg0, int arg1, int arg2, int arg3, int arg4, int arg5, int arg6, int arg7, int arg8, int arg9, java.nio.FloatBuffer arg10) {
        // Байткод инструкций: 14
        // Вызовы методов: org.lwjgl.system.MemoryUtil.memAddressSafe, org.lwjgl.opengl.GL44C.nglClearTexSubImage
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glClearTexSubImage(int arg0, int arg1, int arg2, int arg3, int arg4, int arg5, int arg6, int arg7, int arg8, int arg9, java.nio.DoubleBuffer arg10) {
        // Байткод инструкций: 14
        // Вызовы методов: org.lwjgl.system.MemoryUtil.memAddressSafe, org.lwjgl.opengl.GL44C.nglClearTexSubImage
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static native void nglClearTexImage(int arg0, int arg1, int arg2, int arg3, long arg4);

    public static void glClearTexImage(int arg0, int arg1, int arg2, int arg3, java.nio.ByteBuffer arg4) {
        // Байткод инструкций: 8
        // Вызовы методов: org.lwjgl.system.MemoryUtil.memAddressSafe, org.lwjgl.opengl.GL44C.nglClearTexImage
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glClearTexImage(int arg0, int arg1, int arg2, int arg3, java.nio.ShortBuffer arg4) {
        // Байткод инструкций: 8
        // Вызовы методов: org.lwjgl.system.MemoryUtil.memAddressSafe, org.lwjgl.opengl.GL44C.nglClearTexImage
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glClearTexImage(int arg0, int arg1, int arg2, int arg3, java.nio.IntBuffer arg4) {
        // Байткод инструкций: 8
        // Вызовы методов: org.lwjgl.system.MemoryUtil.memAddressSafe, org.lwjgl.opengl.GL44C.nglClearTexImage
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glClearTexImage(int arg0, int arg1, int arg2, int arg3, java.nio.FloatBuffer arg4) {
        // Байткод инструкций: 8
        // Вызовы методов: org.lwjgl.system.MemoryUtil.memAddressSafe, org.lwjgl.opengl.GL44C.nglClearTexImage
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glClearTexImage(int arg0, int arg1, int arg2, int arg3, java.nio.DoubleBuffer arg4) {
        // Байткод инструкций: 8
        // Вызовы методов: org.lwjgl.system.MemoryUtil.memAddressSafe, org.lwjgl.opengl.GL44C.nglClearTexImage
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static native void nglBindBuffersBase(int arg0, int arg1, int arg2, long arg3);

    public static void glBindBuffersBase(int arg0, int arg1, java.nio.IntBuffer arg2) {
        // Байткод инструкций: 8
        // Вызовы методов: org.lwjgl.system.Checks.remainingSafe, org.lwjgl.system.MemoryUtil.memAddressSafe, org.lwjgl.opengl.GL44C.nglBindBuffersBase
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static native void nglBindBuffersRange(int arg0, int arg1, int arg2, long arg3, long arg4, long arg5);

    public static void glBindBuffersRange(int arg0, int arg1, java.nio.IntBuffer arg2, org.lwjgl.PointerBuffer arg3, org.lwjgl.PointerBuffer arg4) {
        // Байткод инструкций: 23
        // Вызовы методов: org.lwjgl.system.Checks.remainingSafe, org.lwjgl.system.Checks.checkSafe, org.lwjgl.system.MemoryUtil.memAddressSafe, org.lwjgl.opengl.GL44C.nglBindBuffersRange
        // Доступ к полям: org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static native void nglBindTextures(int arg0, int arg1, long arg2);

    public static void glBindTextures(int arg0, java.nio.IntBuffer arg1) {
        // Байткод инструкций: 7
        // Вызовы методов: org.lwjgl.system.Checks.remainingSafe, org.lwjgl.system.MemoryUtil.memAddressSafe, org.lwjgl.opengl.GL44C.nglBindTextures
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static native void nglBindSamplers(int arg0, int arg1, long arg2);

    public static void glBindSamplers(int arg0, java.nio.IntBuffer arg1) {
        // Байткод инструкций: 7
        // Вызовы методов: org.lwjgl.system.Checks.remainingSafe, org.lwjgl.system.MemoryUtil.memAddressSafe, org.lwjgl.opengl.GL44C.nglBindSamplers
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static native void nglBindImageTextures(int arg0, int arg1, long arg2);

    public static void glBindImageTextures(int arg0, java.nio.IntBuffer arg1) {
        // Байткод инструкций: 7
        // Вызовы методов: org.lwjgl.system.Checks.remainingSafe, org.lwjgl.system.MemoryUtil.memAddressSafe, org.lwjgl.opengl.GL44C.nglBindImageTextures
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static native void nglBindVertexBuffers(int arg0, int arg1, long arg2, long arg3, long arg4);

    public static void glBindVertexBuffers(int arg0, java.nio.IntBuffer arg1, org.lwjgl.PointerBuffer arg2, java.nio.IntBuffer arg3) {
        // Байткод инструкций: 22
        // Вызовы методов: org.lwjgl.system.Checks.remainingSafe, org.lwjgl.system.Checks.checkSafe, org.lwjgl.system.MemoryUtil.memAddressSafe, org.lwjgl.opengl.GL44C.nglBindVertexBuffers
        // Доступ к полям: org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glBufferStorage(int arg0, short[] arg1, int arg2) {
        // Байткод инструкций: 20
        // Вызовы методов: org.lwjgl.opengl.GL.getICD, org.lwjgl.system.Checks.check, java.lang.Integer.toUnsignedLong, org.lwjgl.system.JNI.callPPV
        // Доступ к полям: org.lwjgl.opengl.GLCapabilities.glBufferStorage, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glBufferStorage(int arg0, int[] arg1, int arg2) {
        // Байткод инструкций: 20
        // Вызовы методов: org.lwjgl.opengl.GL.getICD, org.lwjgl.system.Checks.check, java.lang.Integer.toUnsignedLong, org.lwjgl.system.JNI.callPPV
        // Доступ к полям: org.lwjgl.opengl.GLCapabilities.glBufferStorage, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glBufferStorage(int arg0, float[] arg1, int arg2) {
        // Байткод инструкций: 20
        // Вызовы методов: org.lwjgl.opengl.GL.getICD, org.lwjgl.system.Checks.check, java.lang.Integer.toUnsignedLong, org.lwjgl.system.JNI.callPPV
        // Доступ к полям: org.lwjgl.opengl.GLCapabilities.glBufferStorage, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glBufferStorage(int arg0, double[] arg1, int arg2) {
        // Байткод инструкций: 20
        // Вызовы методов: org.lwjgl.opengl.GL.getICD, org.lwjgl.system.Checks.check, java.lang.Integer.toUnsignedLong, org.lwjgl.system.JNI.callPPV
        // Доступ к полям: org.lwjgl.opengl.GLCapabilities.glBufferStorage, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glClearTexSubImage(int arg0, int arg1, int arg2, int arg3, int arg4, int arg5, int arg6, int arg7, int arg8, int arg9, short[] arg10) {
        // Байткод инструкций: 23
        // Вызовы методов: org.lwjgl.opengl.GL.getICD, org.lwjgl.system.Checks.check, org.lwjgl.system.JNI.callPV
        // Доступ к полям: org.lwjgl.opengl.GLCapabilities.glClearTexSubImage, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glClearTexSubImage(int arg0, int arg1, int arg2, int arg3, int arg4, int arg5, int arg6, int arg7, int arg8, int arg9, int[] arg10) {
        // Байткод инструкций: 23
        // Вызовы методов: org.lwjgl.opengl.GL.getICD, org.lwjgl.system.Checks.check, org.lwjgl.system.JNI.callPV
        // Доступ к полям: org.lwjgl.opengl.GLCapabilities.glClearTexSubImage, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glClearTexSubImage(int arg0, int arg1, int arg2, int arg3, int arg4, int arg5, int arg6, int arg7, int arg8, int arg9, float[] arg10) {
        // Байткод инструкций: 23
        // Вызовы методов: org.lwjgl.opengl.GL.getICD, org.lwjgl.system.Checks.check, org.lwjgl.system.JNI.callPV
        // Доступ к полям: org.lwjgl.opengl.GLCapabilities.glClearTexSubImage, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glClearTexSubImage(int arg0, int arg1, int arg2, int arg3, int arg4, int arg5, int arg6, int arg7, int arg8, int arg9, double[] arg10) {
        // Байткод инструкций: 23
        // Вызовы методов: org.lwjgl.opengl.GL.getICD, org.lwjgl.system.Checks.check, org.lwjgl.system.JNI.callPV
        // Доступ к полям: org.lwjgl.opengl.GLCapabilities.glClearTexSubImage, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glClearTexImage(int arg0, int arg1, int arg2, int arg3, short[] arg4) {
        // Байткод инструкций: 17
        // Вызовы методов: org.lwjgl.opengl.GL.getICD, org.lwjgl.system.Checks.check, org.lwjgl.system.JNI.callPV
        // Доступ к полям: org.lwjgl.opengl.GLCapabilities.glClearTexImage, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glClearTexImage(int arg0, int arg1, int arg2, int arg3, int[] arg4) {
        // Байткод инструкций: 17
        // Вызовы методов: org.lwjgl.opengl.GL.getICD, org.lwjgl.system.Checks.check, org.lwjgl.system.JNI.callPV
        // Доступ к полям: org.lwjgl.opengl.GLCapabilities.glClearTexImage, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glClearTexImage(int arg0, int arg1, int arg2, int arg3, float[] arg4) {
        // Байткод инструкций: 17
        // Вызовы методов: org.lwjgl.opengl.GL.getICD, org.lwjgl.system.Checks.check, org.lwjgl.system.JNI.callPV
        // Доступ к полям: org.lwjgl.opengl.GLCapabilities.glClearTexImage, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glClearTexImage(int arg0, int arg1, int arg2, int arg3, double[] arg4) {
        // Байткод инструкций: 17
        // Вызовы методов: org.lwjgl.opengl.GL.getICD, org.lwjgl.system.Checks.check, org.lwjgl.system.JNI.callPV
        // Доступ к полям: org.lwjgl.opengl.GLCapabilities.glClearTexImage, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glBindBuffersBase(int arg0, int arg1, int[] arg2) {
        // Байткод инструкций: 17
        // Вызовы методов: org.lwjgl.opengl.GL.getICD, org.lwjgl.system.Checks.check, org.lwjgl.system.Checks.lengthSafe, org.lwjgl.system.JNI.callPV
        // Доступ к полям: org.lwjgl.opengl.GLCapabilities.glBindBuffersBase, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glBindBuffersRange(int arg0, int arg1, int[] arg2, org.lwjgl.PointerBuffer arg3, org.lwjgl.PointerBuffer arg4) {
        // Байткод инструкций: 29
        // Вызовы методов: org.lwjgl.opengl.GL.getICD, org.lwjgl.system.Checks.check, org.lwjgl.system.Checks.lengthSafe, org.lwjgl.system.Checks.checkSafe, org.lwjgl.system.MemoryUtil.memAddressSafe
        // Доступ к полям: org.lwjgl.opengl.GLCapabilities.glBindBuffersRange, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glBindTextures(int arg0, int[] arg1) {
        // Байткод инструкций: 16
        // Вызовы методов: org.lwjgl.opengl.GL.getICD, org.lwjgl.system.Checks.check, org.lwjgl.system.Checks.lengthSafe, org.lwjgl.system.JNI.callPV
        // Доступ к полям: org.lwjgl.opengl.GLCapabilities.glBindTextures, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glBindSamplers(int arg0, int[] arg1) {
        // Байткод инструкций: 16
        // Вызовы методов: org.lwjgl.opengl.GL.getICD, org.lwjgl.system.Checks.check, org.lwjgl.system.Checks.lengthSafe, org.lwjgl.system.JNI.callPV
        // Доступ к полям: org.lwjgl.opengl.GLCapabilities.glBindSamplers, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glBindImageTextures(int arg0, int[] arg1) {
        // Байткод инструкций: 16
        // Вызовы методов: org.lwjgl.opengl.GL.getICD, org.lwjgl.system.Checks.check, org.lwjgl.system.Checks.lengthSafe, org.lwjgl.system.JNI.callPV
        // Доступ к полям: org.lwjgl.opengl.GLCapabilities.glBindImageTextures, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glBindVertexBuffers(int arg0, int[] arg1, org.lwjgl.PointerBuffer arg2, int[] arg3) {
        // Байткод инструкций: 27
        // Вызовы методов: org.lwjgl.opengl.GL.getICD, org.lwjgl.system.Checks.check, org.lwjgl.system.Checks.lengthSafe, org.lwjgl.system.Checks.checkSafe, org.lwjgl.system.MemoryUtil.memAddressSafe
        // Доступ к полям: org.lwjgl.opengl.GLCapabilities.glBindVertexBuffers, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
