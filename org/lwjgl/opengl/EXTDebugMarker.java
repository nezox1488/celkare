package org.lwjgl.opengl;

// Декомпилировано с демаппингом из: org/lwjgl/opengl/EXTDebugMarker.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public class EXTDebugMarker {

    // ========== МЕТОДЫ ==========

    protected EXTDebugMarker() {
        // Байткод инструкций: 6
        // Вызовы методов: java.lang.Object.<init>, java.lang.UnsupportedOperationException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static boolean isAvailable(org.lwjgl.opengl.GLCapabilities arg0) {
        // Байткод инструкций: 19
        // Вызовы методов: org.lwjgl.system.Checks.checkFunctions
        // Доступ к полям: org.lwjgl.opengl.GLCapabilities.glInsertEventMarkerEXT, org.lwjgl.opengl.GLCapabilities.glPushGroupMarkerEXT, org.lwjgl.opengl.GLCapabilities.glPopGroupMarkerEXT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static native void nglInsertEventMarkerEXT(int arg0, long arg1);

    public static void glInsertEventMarkerEXT(java.nio.ByteBuffer arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: java.nio.ByteBuffer.remaining, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.opengl.EXTDebugMarker.nglInsertEventMarkerEXT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glInsertEventMarkerEXT(java.lang.CharSequence arg0) {
        // Байткод инструкций: 32
        // Вызовы методов: org.lwjgl.system.MemoryStack.stackGet, org.lwjgl.system.MemoryStack.getPointer, org.lwjgl.system.MemoryStack.nUTF8, org.lwjgl.system.MemoryStack.getPointerAddress, org.lwjgl.opengl.EXTDebugMarker.nglInsertEventMarkerEXT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static native void nglPushGroupMarkerEXT(int arg0, long arg1);

    public static void glPushGroupMarkerEXT(java.nio.ByteBuffer arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: java.nio.ByteBuffer.remaining, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.opengl.EXTDebugMarker.nglPushGroupMarkerEXT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glPushGroupMarkerEXT(java.lang.CharSequence arg0) {
        // Байткод инструкций: 32
        // Вызовы методов: org.lwjgl.system.MemoryStack.stackGet, org.lwjgl.system.MemoryStack.getPointer, org.lwjgl.system.MemoryStack.nUTF8, org.lwjgl.system.MemoryStack.getPointerAddress, org.lwjgl.opengl.EXTDebugMarker.nglPushGroupMarkerEXT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static native void glPopGroupMarkerEXT();

}
