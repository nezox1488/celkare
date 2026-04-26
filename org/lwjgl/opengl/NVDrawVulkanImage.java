package org.lwjgl.opengl;

// Декомпилировано с демаппингом из: org/lwjgl/opengl/NVDrawVulkanImage.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public class NVDrawVulkanImage {

    // ========== МЕТОДЫ ==========

    protected NVDrawVulkanImage() {
        // Байткод инструкций: 6
        // Вызовы методов: java.lang.Object.<init>, java.lang.UnsupportedOperationException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static boolean isAvailable(org.lwjgl.opengl.GLCapabilities arg0) {
        // Байткод инструкций: 29
        // Вызовы методов: org.lwjgl.system.Checks.checkFunctions
        // Доступ к полям: org.lwjgl.opengl.GLCapabilities.glDrawVkImageNV, org.lwjgl.opengl.GLCapabilities.glGetVkProcAddrNV, org.lwjgl.opengl.GLCapabilities.glWaitVkSemaphoreNV, org.lwjgl.opengl.GLCapabilities.glSignalVkSemaphoreNV, org.lwjgl.opengl.GLCapabilities.glSignalVkFenceNV
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static native void glDrawVkImageNV(long arg0, int arg1, float arg2, float arg3, float arg4, float arg5, float arg6, float arg7, float arg8, float arg9, float arg10);

    public static native long nglGetVkProcAddrNV(long arg0);

    public static long glGetVkProcAddrNV(java.nio.ByteBuffer arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: org.lwjgl.system.Checks.checkNT1, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.opengl.NVDrawVulkanImage.nglGetVkProcAddrNV
        // Доступ к полям: org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public static long glGetVkProcAddrNV(java.lang.CharSequence arg0) {
        // Байткод инструкций: 31
        // Вызовы методов: org.lwjgl.system.MemoryStack.stackGet, org.lwjgl.system.MemoryStack.getPointer, org.lwjgl.system.MemoryStack.nASCII, org.lwjgl.system.MemoryStack.getPointerAddress, org.lwjgl.opengl.NVDrawVulkanImage.nglGetVkProcAddrNV
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public static native void glWaitVkSemaphoreNV(long arg0);

    public static native void glSignalVkSemaphoreNV(long arg0);

    public static native void glSignalVkFenceNV(long arg0);

}
