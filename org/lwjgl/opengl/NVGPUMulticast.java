package org.lwjgl.opengl;

// Декомпилировано с демаппингом из: org/lwjgl/opengl/NVGPUMulticast.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public class NVGPUMulticast {

    // ========== ПОЛЯ ==========
    public static final int GL_PER_GPU_STORAGE_BIT_NV = 2048;
    public static final int GL_MULTICAST_GPUS_NV = 37562;
    public static final int GL_RENDER_GPU_MASK_NV = 38232;
    public static final int GL_PER_GPU_STORAGE_NV = 38216;
    public static final int GL_MULTICAST_PROGRAMMABLE_SAMPLE_LOCATION_NV = 38217;

    // ========== МЕТОДЫ ==========

    protected NVGPUMulticast() {
        // Байткод инструкций: 6
        // Вызовы методов: java.lang.Object.<init>, java.lang.UnsupportedOperationException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static boolean isAvailable(org.lwjgl.opengl.GLCapabilities arg0) {
        // Байткод инструкций: 64
        // Вызовы методов: org.lwjgl.system.Checks.checkFunctions и другие...
        // Доступ к полям: org.lwjgl.opengl.GLCapabilities.glRenderGpuMaskNV, org.lwjgl.opengl.GLCapabilities.glMulticastBufferSubDataNV, org.lwjgl.opengl.GLCapabilities.glMulticastCopyBufferSubDataNV, org.lwjgl.opengl.GLCapabilities.glMulticastCopyImageSubDataNV, org.lwjgl.opengl.GLCapabilities.glMulticastBlitFramebufferNV
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static native void glRenderGpuMaskNV(int arg0);

    public static native void nglMulticastBufferSubDataNV(int arg0, int arg1, long arg2, long arg3, long arg4);

    public static void glMulticastBufferSubDataNV(int arg0, int arg1, long arg2, java.nio.ByteBuffer arg3) {
        // Байткод инструкций: 10
        // Вызовы методов: java.nio.ByteBuffer.remaining, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.opengl.NVGPUMulticast.nglMulticastBufferSubDataNV
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glMulticastBufferSubDataNV(int arg0, int arg1, long arg2, java.nio.ShortBuffer arg3) {
        // Байткод инструкций: 12
        // Вызовы методов: java.nio.ShortBuffer.remaining, java.lang.Integer.toUnsignedLong, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.opengl.NVGPUMulticast.nglMulticastBufferSubDataNV
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glMulticastBufferSubDataNV(int arg0, int arg1, long arg2, java.nio.IntBuffer arg3) {
        // Байткод инструкций: 12
        // Вызовы методов: java.nio.IntBuffer.remaining, java.lang.Integer.toUnsignedLong, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.opengl.NVGPUMulticast.nglMulticastBufferSubDataNV
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glMulticastBufferSubDataNV(int arg0, int arg1, long arg2, java.nio.FloatBuffer arg3) {
        // Байткод инструкций: 12
        // Вызовы методов: java.nio.FloatBuffer.remaining, java.lang.Integer.toUnsignedLong, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.opengl.NVGPUMulticast.nglMulticastBufferSubDataNV
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glMulticastBufferSubDataNV(int arg0, int arg1, long arg2, java.nio.DoubleBuffer arg3) {
        // Байткод инструкций: 12
        // Вызовы методов: java.nio.DoubleBuffer.remaining, java.lang.Integer.toUnsignedLong, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.opengl.NVGPUMulticast.nglMulticastBufferSubDataNV
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static native void glMulticastCopyBufferSubDataNV(int arg0, int arg1, int arg2, int arg3, long arg4, long arg5, long arg6);

    public static native void glMulticastCopyImageSubDataNV(int arg0, int arg1, int arg2, int arg3, int arg4, int arg5, int arg6, int arg7, int arg8, int arg9, int arg10, int arg11, int arg12, int arg13, int arg14, int arg15, int arg16);

    public static native void glMulticastBlitFramebufferNV(int arg0, int arg1, int arg2, int arg3, int arg4, int arg5, int arg6, int arg7, int arg8, int arg9, int arg10, int arg11);

    public static native void nglMulticastFramebufferSampleLocationsfvNV(int arg0, int arg1, int arg2, int arg3, long arg4);

    public static void glMulticastFramebufferSampleLocationsfvNV(int arg0, int arg1, int arg2, java.nio.FloatBuffer arg3) {
        // Байткод инструкций: 11
        // Вызовы методов: java.nio.FloatBuffer.remaining, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.opengl.NVGPUMulticast.nglMulticastFramebufferSampleLocationsfvNV
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static native void glMulticastBarrierNV();

    public static native void glMulticastWaitSyncNV(int arg0, int arg1);

    public static native void nglMulticastGetQueryObjectivNV(int arg0, int arg1, int arg2, long arg3);

    public static void glMulticastGetQueryObjectivNV(int arg0, int arg1, int arg2, java.nio.IntBuffer arg3) {
        // Байткод инструкций: 13
        // Вызовы методов: org.lwjgl.system.Checks.check, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.opengl.NVGPUMulticast.nglMulticastGetQueryObjectivNV
        // Доступ к полям: org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static int glMulticastGetQueryObjectiNV(int arg0, int arg1, int arg2) {
        // Байткод инструкций: 34
        // Вызовы методов: org.lwjgl.system.MemoryStack.stackGet, org.lwjgl.system.MemoryStack.getPointer, org.lwjgl.system.MemoryStack.callocInt, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.opengl.NVGPUMulticast.nglMulticastGetQueryObjectivNV
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static native void nglMulticastGetQueryObjectuivNV(int arg0, int arg1, int arg2, long arg3);

    public static void glMulticastGetQueryObjectuivNV(int arg0, int arg1, int arg2, java.nio.IntBuffer arg3) {
        // Байткод инструкций: 13
        // Вызовы методов: org.lwjgl.system.Checks.check, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.opengl.NVGPUMulticast.nglMulticastGetQueryObjectuivNV
        // Доступ к полям: org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static int glMulticastGetQueryObjectuiNV(int arg0, int arg1, int arg2) {
        // Байткод инструкций: 34
        // Вызовы методов: org.lwjgl.system.MemoryStack.stackGet, org.lwjgl.system.MemoryStack.getPointer, org.lwjgl.system.MemoryStack.callocInt, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.opengl.NVGPUMulticast.nglMulticastGetQueryObjectuivNV
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static native void nglMulticastGetQueryObjecti64vNV(int arg0, int arg1, int arg2, long arg3);

    public static void glMulticastGetQueryObjecti64vNV(int arg0, int arg1, int arg2, java.nio.LongBuffer arg3) {
        // Байткод инструкций: 13
        // Вызовы методов: org.lwjgl.system.Checks.check, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.opengl.NVGPUMulticast.nglMulticastGetQueryObjecti64vNV
        // Доступ к полям: org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static long glMulticastGetQueryObjecti64NV(int arg0, int arg1, int arg2) {
        // Байткод инструкций: 34
        // Вызовы методов: org.lwjgl.system.MemoryStack.stackGet, org.lwjgl.system.MemoryStack.getPointer, org.lwjgl.system.MemoryStack.callocLong, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.opengl.NVGPUMulticast.nglMulticastGetQueryObjecti64vNV
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public static native void nglMulticastGetQueryObjectui64vNV(int arg0, int arg1, int arg2, long arg3);

    public static void glMulticastGetQueryObjectui64vNV(int arg0, int arg1, int arg2, java.nio.LongBuffer arg3) {
        // Байткод инструкций: 13
        // Вызовы методов: org.lwjgl.system.Checks.check, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.opengl.NVGPUMulticast.nglMulticastGetQueryObjectui64vNV
        // Доступ к полям: org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static long glMulticastGetQueryObjectui64NV(int arg0, int arg1, int arg2) {
        // Байткод инструкций: 34
        // Вызовы методов: org.lwjgl.system.MemoryStack.stackGet, org.lwjgl.system.MemoryStack.getPointer, org.lwjgl.system.MemoryStack.callocLong, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.opengl.NVGPUMulticast.nglMulticastGetQueryObjectui64vNV
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public static void glMulticastBufferSubDataNV(int arg0, int arg1, long arg2, short[] arg3) {
        // Байткод инструкций: 21
        // Вызовы методов: org.lwjgl.opengl.GL.getICD, org.lwjgl.system.Checks.check, java.lang.Integer.toUnsignedLong, org.lwjgl.system.JNI.callPPPV
        // Доступ к полям: org.lwjgl.opengl.GLCapabilities.glMulticastBufferSubDataNV, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glMulticastBufferSubDataNV(int arg0, int arg1, long arg2, int[] arg3) {
        // Байткод инструкций: 21
        // Вызовы методов: org.lwjgl.opengl.GL.getICD, org.lwjgl.system.Checks.check, java.lang.Integer.toUnsignedLong, org.lwjgl.system.JNI.callPPPV
        // Доступ к полям: org.lwjgl.opengl.GLCapabilities.glMulticastBufferSubDataNV, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glMulticastBufferSubDataNV(int arg0, int arg1, long arg2, float[] arg3) {
        // Байткод инструкций: 21
        // Вызовы методов: org.lwjgl.opengl.GL.getICD, org.lwjgl.system.Checks.check, java.lang.Integer.toUnsignedLong, org.lwjgl.system.JNI.callPPPV
        // Доступ к полям: org.lwjgl.opengl.GLCapabilities.glMulticastBufferSubDataNV, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glMulticastBufferSubDataNV(int arg0, int arg1, long arg2, double[] arg3) {
        // Байткод инструкций: 21
        // Вызовы методов: org.lwjgl.opengl.GL.getICD, org.lwjgl.system.Checks.check, java.lang.Integer.toUnsignedLong, org.lwjgl.system.JNI.callPPPV
        // Доступ к полям: org.lwjgl.opengl.GLCapabilities.glMulticastBufferSubDataNV, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glMulticastFramebufferSampleLocationsfvNV(int arg0, int arg1, int arg2, float[] arg3) {
        // Байткод инструкций: 20
        // Вызовы методов: org.lwjgl.opengl.GL.getICD, org.lwjgl.system.Checks.check, org.lwjgl.system.JNI.callPV
        // Доступ к полям: org.lwjgl.opengl.GLCapabilities.glMulticastFramebufferSampleLocationsfvNV, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glMulticastGetQueryObjectivNV(int arg0, int arg1, int arg2, int[] arg3) {
        // Байткод инструкций: 19
        // Вызовы методов: org.lwjgl.opengl.GL.getICD, org.lwjgl.system.Checks.check, org.lwjgl.system.JNI.callPV
        // Доступ к полям: org.lwjgl.opengl.GLCapabilities.glMulticastGetQueryObjectivNV, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glMulticastGetQueryObjectuivNV(int arg0, int arg1, int arg2, int[] arg3) {
        // Байткод инструкций: 19
        // Вызовы методов: org.lwjgl.opengl.GL.getICD, org.lwjgl.system.Checks.check, org.lwjgl.system.JNI.callPV
        // Доступ к полям: org.lwjgl.opengl.GLCapabilities.glMulticastGetQueryObjectuivNV, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glMulticastGetQueryObjecti64vNV(int arg0, int arg1, int arg2, long[] arg3) {
        // Байткод инструкций: 19
        // Вызовы методов: org.lwjgl.opengl.GL.getICD, org.lwjgl.system.Checks.check, org.lwjgl.system.JNI.callPV
        // Доступ к полям: org.lwjgl.opengl.GLCapabilities.glMulticastGetQueryObjecti64vNV, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glMulticastGetQueryObjectui64vNV(int arg0, int arg1, int arg2, long[] arg3) {
        // Байткод инструкций: 19
        // Вызовы методов: org.lwjgl.opengl.GL.getICD, org.lwjgl.system.Checks.check, org.lwjgl.system.JNI.callPV
        // Доступ к полям: org.lwjgl.opengl.GLCapabilities.glMulticastGetQueryObjectui64vNV, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
