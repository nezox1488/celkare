package org.lwjgl.opengl;

// Декомпилировано с демаппингом из: org/lwjgl/opengl/WGLNVDXInterop.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public class WGLNVDXInterop {

    // ========== ПОЛЯ ==========
    public static final int WGL_ACCESS_READ_ONLY_NV = 0;
    public static final int WGL_ACCESS_READ_WRITE_NV = 1;
    public static final int WGL_ACCESS_WRITE_DISCARD_NV = 2;

    // ========== МЕТОДЫ ==========

    protected WGLNVDXInterop() {
        // Байткод инструкций: 6
        // Вызовы методов: java.lang.Object.<init>, java.lang.UnsupportedOperationException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static boolean isAvailable(org.lwjgl.opengl.WGLCapabilities arg0) {
        // Байткод инструкций: 44
        // Вызовы методов: org.lwjgl.system.Checks.checkFunctions
        // Доступ к полям: org.lwjgl.opengl.WGLCapabilities.wglDXSetResourceShareHandleNV, org.lwjgl.opengl.WGLCapabilities.wglDXOpenDeviceNV, org.lwjgl.opengl.WGLCapabilities.wglDXCloseDeviceNV, org.lwjgl.opengl.WGLCapabilities.wglDXRegisterObjectNV, org.lwjgl.opengl.WGLCapabilities.wglDXUnregisterObjectNV
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static boolean wglDXSetResourceShareHandleNV(long arg0, long arg1) {
        // Байткод инструкций: 26
        // Вызовы методов: org.lwjgl.opengl.GL.getCapabilitiesWGL, org.lwjgl.system.Checks.check, org.lwjgl.system.JNI.callPPI
        // Доступ к полям: org.lwjgl.opengl.WGLCapabilities.wglDXSetResourceShareHandleNV, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static long wglDXOpenDeviceNV(long arg0) {
        // Байткод инструкций: 16
        // Вызовы методов: org.lwjgl.opengl.GL.getCapabilitiesWGL, org.lwjgl.system.Checks.check, org.lwjgl.system.JNI.callPP
        // Доступ к полям: org.lwjgl.opengl.WGLCapabilities.wglDXOpenDeviceNV, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public static boolean wglDXCloseDeviceNV(long arg0) {
        // Байткод инструкций: 22
        // Вызовы методов: org.lwjgl.opengl.GL.getCapabilitiesWGL, org.lwjgl.system.Checks.check, org.lwjgl.system.JNI.callPI
        // Доступ к полям: org.lwjgl.opengl.WGLCapabilities.wglDXCloseDeviceNV, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static long wglDXRegisterObjectNV(long arg0, long arg1, int arg2, int arg3, int arg4) {
        // Байткод инструкций: 23
        // Вызовы методов: org.lwjgl.opengl.GL.getCapabilitiesWGL, org.lwjgl.system.Checks.check, org.lwjgl.system.JNI.callPPP
        // Доступ к полям: org.lwjgl.opengl.WGLCapabilities.wglDXRegisterObjectNV, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public static boolean wglDXUnregisterObjectNV(long arg0, long arg1) {
        // Байткод инструкций: 26
        // Вызовы методов: org.lwjgl.opengl.GL.getCapabilitiesWGL, org.lwjgl.system.Checks.check, org.lwjgl.system.JNI.callPPI
        // Доступ к полям: org.lwjgl.opengl.WGLCapabilities.wglDXUnregisterObjectNV, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static boolean wglDXObjectAccessNV(long arg0, int arg1) {
        // Байткод инструкций: 23
        // Вызовы методов: org.lwjgl.opengl.GL.getCapabilitiesWGL, org.lwjgl.system.Checks.check, org.lwjgl.system.JNI.callPI
        // Доступ к полям: org.lwjgl.opengl.WGLCapabilities.wglDXObjectAccessNV, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static int nwglDXLockObjectsNV(long arg0, int arg1, long arg2) {
        // Байткод инструкций: 18
        // Вызовы методов: org.lwjgl.opengl.GL.getCapabilitiesWGL, org.lwjgl.system.Checks.check, org.lwjgl.system.JNI.callPPI
        // Доступ к полям: org.lwjgl.opengl.WGLCapabilities.wglDXLockObjectsNV, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static boolean wglDXLockObjectsNV(long arg0, org.lwjgl.PointerBuffer arg1) {
        // Байткод инструкций: 13
        // Вызовы методов: org.lwjgl.PointerBuffer.remaining, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.opengl.WGLNVDXInterop.nwglDXLockObjectsNV
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static int nwglDXUnlockObjectsNV(long arg0, int arg1, long arg2) {
        // Байткод инструкций: 18
        // Вызовы методов: org.lwjgl.opengl.GL.getCapabilitiesWGL, org.lwjgl.system.Checks.check, org.lwjgl.system.JNI.callPPI
        // Доступ к полям: org.lwjgl.opengl.WGLCapabilities.wglDXUnlockObjectsNV, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static boolean wglDXUnlockObjectsNV(long arg0, org.lwjgl.PointerBuffer arg1) {
        // Байткод инструкций: 13
        // Вызовы методов: org.lwjgl.PointerBuffer.remaining, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.opengl.WGLNVDXInterop.nwglDXUnlockObjectsNV
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

}
