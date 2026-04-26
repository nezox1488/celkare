package org.lwjgl.opengl;

// Декомпилировано с демаппингом из: org/lwjgl/opengl/WGLNVGPUAffinity.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public class WGLNVGPUAffinity {

    // ========== ПОЛЯ ==========
    public static final int ERROR_INCOMPATIBLE_AFFINITY_MASKS_NV = 8400;
    public static final int ERROR_MISSING_AFFINITY_MASK_NV = 8401;

    // ========== МЕТОДЫ ==========

    protected WGLNVGPUAffinity() {
        // Байткод инструкций: 6
        // Вызовы методов: java.lang.Object.<init>, java.lang.UnsupportedOperationException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static boolean isAvailable(org.lwjgl.opengl.WGLCapabilities arg0) {
        // Байткод инструкций: 29
        // Вызовы методов: org.lwjgl.system.Checks.checkFunctions
        // Доступ к полям: org.lwjgl.opengl.WGLCapabilities.wglEnumGpusNV, org.lwjgl.opengl.WGLCapabilities.wglEnumGpuDevicesNV, org.lwjgl.opengl.WGLCapabilities.wglCreateAffinityDCNV, org.lwjgl.opengl.WGLCapabilities.wglEnumGpusFromAffinityDCNV, org.lwjgl.opengl.WGLCapabilities.wglDeleteDCNV
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static int nwglEnumGpusNV(int arg0, long arg1) {
        // Байткод инструкций: 14
        // Вызовы методов: org.lwjgl.opengl.GL.getCapabilitiesWGL, org.lwjgl.system.Checks.check, org.lwjgl.system.JNI.callPI
        // Доступ к полям: org.lwjgl.opengl.WGLCapabilities.wglEnumGpusNV, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static boolean wglEnumGpusNV(int arg0, org.lwjgl.PointerBuffer arg1) {
        // Байткод инструкций: 17
        // Вызовы методов: org.lwjgl.system.Checks.check, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.opengl.WGLNVGPUAffinity.nwglEnumGpusNV
        // Доступ к полям: org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static int nwglEnumGpuDevicesNV(long arg0, int arg1, long arg2) {
        // Байткод инструкций: 18
        // Вызовы методов: org.lwjgl.opengl.GL.getCapabilitiesWGL, org.lwjgl.system.Checks.check, org.lwjgl.system.JNI.callPPI
        // Доступ к полям: org.lwjgl.opengl.WGLCapabilities.wglEnumGpuDevicesNV, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static boolean wglEnumGpuDevicesNV(long arg0, int arg1, org.lwjgl.opengl.GPU_DEVICE arg2) {
        // Байткод инструкций: 12
        // Вызовы методов: org.lwjgl.opengl.GPU_DEVICE.address, org.lwjgl.opengl.WGLNVGPUAffinity.nwglEnumGpuDevicesNV
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static long nwglCreateAffinityDCNV(long arg0) {
        // Байткод инструкций: 13
        // Вызовы методов: org.lwjgl.opengl.GL.getCapabilitiesWGL, org.lwjgl.system.Checks.check, org.lwjgl.system.JNI.callPP
        // Доступ к полям: org.lwjgl.opengl.WGLCapabilities.wglCreateAffinityDCNV, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public static long wglCreateAffinityDCNV(org.lwjgl.PointerBuffer arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: org.lwjgl.system.Checks.checkNT, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.opengl.WGLNVGPUAffinity.nwglCreateAffinityDCNV
        // Доступ к полям: org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public static int nwglEnumGpusFromAffinityDCNV(long arg0, int arg1, long arg2) {
        // Байткод инструкций: 18
        // Вызовы методов: org.lwjgl.opengl.GL.getCapabilitiesWGL, org.lwjgl.system.Checks.check, org.lwjgl.system.JNI.callPPI
        // Доступ к полям: org.lwjgl.opengl.WGLCapabilities.wglEnumGpusFromAffinityDCNV, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static boolean wglEnumGpusFromAffinityDCNV(long arg0, int arg1, org.lwjgl.PointerBuffer arg2) {
        // Байткод инструкций: 18
        // Вызовы методов: org.lwjgl.system.Checks.check, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.opengl.WGLNVGPUAffinity.nwglEnumGpusFromAffinityDCNV
        // Доступ к полям: org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static boolean wglDeleteDCNV(long arg0) {
        // Байткод инструкций: 22
        // Вызовы методов: org.lwjgl.opengl.GL.getCapabilitiesWGL, org.lwjgl.system.Checks.check, org.lwjgl.system.JNI.callPI
        // Доступ к полям: org.lwjgl.opengl.WGLCapabilities.wglDeleteDCNV, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

}
