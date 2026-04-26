package org.lwjgl.opengl;

// Декомпилировано с демаппингом из: org/lwjgl/opengl/AMDPerformanceMonitor.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public class AMDPerformanceMonitor {

    // ========== ПОЛЯ ==========
    public static final int GL_COUNTER_TYPE_AMD = 35776;
    public static final int GL_COUNTER_RANGE_AMD = 35777;
    public static final int GL_UNSIGNED_INT64_AMD = 35778;
    public static final int GL_PERCENTAGE_AMD = 35779;
    public static final int GL_PERFMON_RESULT_AVAILABLE_AMD = 35780;
    public static final int GL_PERFMON_RESULT_SIZE_AMD = 35781;
    public static final int GL_PERFMON_RESULT_AMD = 35782;

    // ========== МЕТОДЫ ==========

    protected AMDPerformanceMonitor() {
        // Байткод инструкций: 6
        // Вызовы методов: java.lang.Object.<init>, java.lang.UnsupportedOperationException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static boolean isAvailable(org.lwjgl.opengl.GLCapabilities arg0) {
        // Байткод инструкций: 59
        // Вызовы методов: org.lwjgl.system.Checks.checkFunctions и другие...
        // Доступ к полям: org.lwjgl.opengl.GLCapabilities.glGetPerfMonitorGroupsAMD, org.lwjgl.opengl.GLCapabilities.glGetPerfMonitorCountersAMD, org.lwjgl.opengl.GLCapabilities.glGetPerfMonitorGroupStringAMD, org.lwjgl.opengl.GLCapabilities.glGetPerfMonitorCounterStringAMD, org.lwjgl.opengl.GLCapabilities.glGetPerfMonitorCounterInfoAMD
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static native void nglGetPerfMonitorGroupsAMD(long arg0, int arg1, long arg2);

    public static void glGetPerfMonitorGroupsAMD(java.nio.IntBuffer arg0, java.nio.IntBuffer arg1) {
        // Байткод инструкций: 14
        // Вызовы методов: org.lwjgl.system.Checks.checkSafe, org.lwjgl.system.MemoryUtil.memAddressSafe, org.lwjgl.system.Checks.remainingSafe, org.lwjgl.opengl.AMDPerformanceMonitor.nglGetPerfMonitorGroupsAMD
        // Доступ к полям: org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static native void nglGetPerfMonitorCountersAMD(int arg0, long arg1, long arg2, int arg3, long arg4);

    public static void glGetPerfMonitorCountersAMD(int arg0, java.nio.IntBuffer arg1, java.nio.IntBuffer arg2, java.nio.IntBuffer arg3) {
        // Байткод инструкций: 20
        // Вызовы методов: org.lwjgl.system.Checks.check, org.lwjgl.system.MemoryUtil.memAddress, java.nio.IntBuffer.remaining, org.lwjgl.opengl.AMDPerformanceMonitor.nglGetPerfMonitorCountersAMD
        // Доступ к полям: org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static native void nglGetPerfMonitorGroupStringAMD(int arg0, int arg1, long arg2, long arg3);

    public static void glGetPerfMonitorGroupStringAMD(int arg0, java.nio.IntBuffer arg1, java.nio.ByteBuffer arg2) {
        // Байткод инструкций: 15
        // Вызовы методов: org.lwjgl.system.Checks.check, java.nio.ByteBuffer.remaining, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.opengl.AMDPerformanceMonitor.nglGetPerfMonitorGroupStringAMD
        // Доступ к полям: org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static native void nglGetPerfMonitorCounterStringAMD(int arg0, int arg1, int arg2, long arg3, long arg4);

    public static void glGetPerfMonitorCounterStringAMD(int arg0, int arg1, java.nio.IntBuffer arg2, java.nio.ByteBuffer arg3) {
        // Байткод инструкций: 16
        // Вызовы методов: org.lwjgl.system.Checks.checkSafe, org.lwjgl.system.Checks.remainingSafe, org.lwjgl.system.MemoryUtil.memAddressSafe, org.lwjgl.opengl.AMDPerformanceMonitor.nglGetPerfMonitorCounterStringAMD
        // Доступ к полям: org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static native void nglGetPerfMonitorCounterInfoAMD(int arg0, int arg1, int arg2, long arg3);

    public static void glGetPerfMonitorCounterInfoAMD(int arg0, int arg1, int arg2, java.nio.ByteBuffer arg3) {
        // Байткод инструкций: 13
        // Вызовы методов: org.lwjgl.system.Checks.check, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.opengl.AMDPerformanceMonitor.nglGetPerfMonitorCounterInfoAMD
        // Доступ к полям: org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glGetPerfMonitorCounterInfoAMD(int arg0, int arg1, int arg2, java.nio.IntBuffer arg3) {
        // Байткод инструкций: 13
        // Вызовы методов: org.lwjgl.system.Checks.check, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.opengl.AMDPerformanceMonitor.nglGetPerfMonitorCounterInfoAMD
        // Доступ к полям: org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glGetPerfMonitorCounterInfoAMD(int arg0, int arg1, int arg2, java.nio.FloatBuffer arg3) {
        // Байткод инструкций: 13
        // Вызовы методов: org.lwjgl.system.Checks.check, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.opengl.AMDPerformanceMonitor.nglGetPerfMonitorCounterInfoAMD
        // Доступ к полям: org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static native void nglGenPerfMonitorsAMD(int arg0, long arg1);

    public static void glGenPerfMonitorsAMD(java.nio.IntBuffer arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: java.nio.IntBuffer.remaining, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.opengl.AMDPerformanceMonitor.nglGenPerfMonitorsAMD
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static int glGenPerfMonitorsAMD() {
        // Байткод инструкций: 32
        // Вызовы методов: org.lwjgl.system.MemoryStack.stackGet, org.lwjgl.system.MemoryStack.getPointer, org.lwjgl.system.MemoryStack.callocInt, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.opengl.AMDPerformanceMonitor.nglGenPerfMonitorsAMD
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static native void nglDeletePerfMonitorsAMD(int arg0, long arg1);

    public static void glDeletePerfMonitorsAMD(java.nio.IntBuffer arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: java.nio.IntBuffer.remaining, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.opengl.AMDPerformanceMonitor.nglDeletePerfMonitorsAMD
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glDeletePerfMonitorsAMD(int arg0) {
        // Байткод инструкций: 29
        // Вызовы методов: org.lwjgl.system.MemoryStack.stackGet, org.lwjgl.system.MemoryStack.getPointer, org.lwjgl.system.MemoryStack.ints, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.opengl.AMDPerformanceMonitor.nglDeletePerfMonitorsAMD
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static native void nglSelectPerfMonitorCountersAMD(int arg0, boolean arg1, int arg2, int arg3, long arg4);

    public static void glSelectPerfMonitorCountersAMD(int arg0, boolean arg1, int arg2, java.nio.IntBuffer arg3) {
        // Байткод инструкций: 9
        // Вызовы методов: java.nio.IntBuffer.remaining, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.opengl.AMDPerformanceMonitor.nglSelectPerfMonitorCountersAMD
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static native void glBeginPerfMonitorAMD(int arg0);

    public static native void glEndPerfMonitorAMD(int arg0);

    public static native void nglGetPerfMonitorCounterDataAMD(int arg0, int arg1, int arg2, long arg3, long arg4);

    public static void glGetPerfMonitorCounterDataAMD(int arg0, int arg1, java.nio.IntBuffer arg2, java.nio.IntBuffer arg3) {
        // Байткод инструкций: 16
        // Вызовы методов: org.lwjgl.system.Checks.checkSafe, java.nio.IntBuffer.remaining, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.system.MemoryUtil.memAddressSafe, org.lwjgl.opengl.AMDPerformanceMonitor.nglGetPerfMonitorCounterDataAMD
        // Доступ к полям: org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glGetPerfMonitorGroupsAMD(int[] arg0, int[] arg1) {
        // Байткод инструкций: 19
        // Вызовы методов: org.lwjgl.opengl.GL.getICD, org.lwjgl.system.Checks.check, org.lwjgl.system.Checks.checkSafe, org.lwjgl.system.Checks.lengthSafe, org.lwjgl.system.JNI.callPPV
        // Доступ к полям: org.lwjgl.opengl.GLCapabilities.glGetPerfMonitorGroupsAMD, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glGetPerfMonitorCountersAMD(int arg0, int[] arg1, int[] arg2, int[] arg3) {
        // Байткод инструкций: 24
        // Вызовы методов: org.lwjgl.opengl.GL.getICD, org.lwjgl.system.Checks.check, org.lwjgl.system.JNI.callPPPV
        // Доступ к полям: org.lwjgl.opengl.GLCapabilities.glGetPerfMonitorCountersAMD, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glGetPerfMonitorGroupStringAMD(int arg0, int[] arg1, java.nio.ByteBuffer arg2) {
        // Байткод инструкций: 21
        // Вызовы методов: org.lwjgl.opengl.GL.getICD, org.lwjgl.system.Checks.check, java.nio.ByteBuffer.remaining, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.system.JNI.callPPV
        // Доступ к полям: org.lwjgl.opengl.GLCapabilities.glGetPerfMonitorGroupStringAMD, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glGetPerfMonitorCounterStringAMD(int arg0, int arg1, int[] arg2, java.nio.ByteBuffer arg3) {
        // Байткод инструкций: 22
        // Вызовы методов: org.lwjgl.opengl.GL.getICD, org.lwjgl.system.Checks.check, org.lwjgl.system.Checks.checkSafe, org.lwjgl.system.Checks.remainingSafe, org.lwjgl.system.MemoryUtil.memAddressSafe
        // Доступ к полям: org.lwjgl.opengl.GLCapabilities.glGetPerfMonitorCounterStringAMD, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glGetPerfMonitorCounterInfoAMD(int arg0, int arg1, int arg2, int[] arg3) {
        // Байткод инструкций: 19
        // Вызовы методов: org.lwjgl.opengl.GL.getICD, org.lwjgl.system.Checks.check, org.lwjgl.system.JNI.callPV
        // Доступ к полям: org.lwjgl.opengl.GLCapabilities.glGetPerfMonitorCounterInfoAMD, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glGetPerfMonitorCounterInfoAMD(int arg0, int arg1, int arg2, float[] arg3) {
        // Байткод инструкций: 19
        // Вызовы методов: org.lwjgl.opengl.GL.getICD, org.lwjgl.system.Checks.check, org.lwjgl.system.JNI.callPV
        // Доступ к полям: org.lwjgl.opengl.GLCapabilities.glGetPerfMonitorCounterInfoAMD, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glGenPerfMonitorsAMD(int[] arg0) {
        // Байткод инструкций: 15
        // Вызовы методов: org.lwjgl.opengl.GL.getICD, org.lwjgl.system.Checks.check, org.lwjgl.system.JNI.callPV
        // Доступ к полям: org.lwjgl.opengl.GLCapabilities.glGenPerfMonitorsAMD, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glDeletePerfMonitorsAMD(int[] arg0) {
        // Байткод инструкций: 15
        // Вызовы методов: org.lwjgl.opengl.GL.getICD, org.lwjgl.system.Checks.check, org.lwjgl.system.JNI.callPV
        // Доступ к полям: org.lwjgl.opengl.GLCapabilities.glDeletePerfMonitorsAMD, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glSelectPerfMonitorCountersAMD(int arg0, boolean arg1, int arg2, int[] arg3) {
        // Байткод инструкций: 18
        // Вызовы методов: org.lwjgl.opengl.GL.getICD, org.lwjgl.system.Checks.check, org.lwjgl.system.JNI.callPV
        // Доступ к полям: org.lwjgl.opengl.GLCapabilities.glSelectPerfMonitorCountersAMD, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glGetPerfMonitorCounterDataAMD(int arg0, int arg1, int[] arg2, int[] arg3) {
        // Байткод инструкций: 21
        // Вызовы методов: org.lwjgl.opengl.GL.getICD, org.lwjgl.system.Checks.check, org.lwjgl.system.Checks.checkSafe, org.lwjgl.system.JNI.callPPV
        // Доступ к полям: org.lwjgl.opengl.GLCapabilities.glGetPerfMonitorCounterDataAMD, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
