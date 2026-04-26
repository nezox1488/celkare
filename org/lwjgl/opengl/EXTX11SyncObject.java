package org.lwjgl.opengl;

// Декомпилировано с демаппингом из: org/lwjgl/opengl/EXTX11SyncObject.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public class EXTX11SyncObject {

    // ========== ПОЛЯ ==========
    public static final int GL_SYNC_X11_FENCE_EXT = 37089;

    // ========== МЕТОДЫ ==========

    protected EXTX11SyncObject() {
        // Байткод инструкций: 6
        // Вызовы методов: java.lang.Object.<init>, java.lang.UnsupportedOperationException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static boolean isAvailable(org.lwjgl.opengl.GLCapabilities arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: org.lwjgl.system.Checks.checkFunctions
        // Доступ к полям: org.lwjgl.opengl.GLCapabilities.glImportSyncEXT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static native long glImportSyncEXT(int arg0, long arg1, int arg2);

}
