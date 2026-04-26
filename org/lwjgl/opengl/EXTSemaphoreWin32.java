package org.lwjgl.opengl;

// Декомпилировано с демаппингом из: org/lwjgl/opengl/EXTSemaphoreWin32.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public class EXTSemaphoreWin32 {

    // ========== ПОЛЯ ==========
    public static final int GL_HANDLE_TYPE_OPAQUE_WIN32_EXT = 38279;
    public static final int GL_HANDLE_TYPE_OPAQUE_WIN32_KMT_EXT = 38280;
    public static final int GL_DEVICE_LUID_EXT = 38297;
    public static final int GL_DEVICE_NODE_MASK_EXT = 38298;
    public static final int GL_LUID_SIZE_EXT = 8;
    public static final int GL_HANDLE_TYPE_D3D12_FENCE_EXT = 38292;
    public static final int GL_D3D12_FENCE_VALUE_EXT = 38293;

    // ========== МЕТОДЫ ==========

    protected EXTSemaphoreWin32() {
        // Байткод инструкций: 6
        // Вызовы методов: java.lang.Object.<init>, java.lang.UnsupportedOperationException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static boolean isAvailable(org.lwjgl.opengl.GLCapabilities arg0) {
        // Байткод инструкций: 14
        // Вызовы методов: org.lwjgl.system.Checks.checkFunctions
        // Доступ к полям: org.lwjgl.opengl.GLCapabilities.glImportSemaphoreWin32HandleEXT, org.lwjgl.opengl.GLCapabilities.glImportSemaphoreWin32NameEXT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static native void nglImportSemaphoreWin32HandleEXT(int arg0, int arg1, long arg2);

    public static void glImportSemaphoreWin32HandleEXT(int arg0, int arg1, long arg2) {
        // Байткод инструкций: 11
        // Вызовы методов: org.lwjgl.system.Checks.check, org.lwjgl.opengl.EXTSemaphoreWin32.nglImportSemaphoreWin32HandleEXT
        // Доступ к полям: org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static native void nglImportSemaphoreWin32NameEXT(int arg0, int arg1, long arg2);

    public static void glImportSemaphoreWin32NameEXT(int arg0, int arg1, long arg2) {
        // Байткод инструкций: 11
        // Вызовы методов: org.lwjgl.system.Checks.check, org.lwjgl.opengl.EXTSemaphoreWin32.nglImportSemaphoreWin32NameEXT
        // Доступ к полям: org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
