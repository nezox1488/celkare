package org.lwjgl.opengl;

// Декомпилировано с демаппингом из: org/lwjgl/opengl/ARBSync.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public class ARBSync {

    // ========== ПОЛЯ ==========
    public static final int GL_MAX_SERVER_WAIT_TIMEOUT = 37137;
    public static final int GL_OBJECT_TYPE = 37138;
    public static final int GL_SYNC_CONDITION = 37139;
    public static final int GL_SYNC_STATUS = 37140;
    public static final int GL_SYNC_FLAGS = 37141;
    public static final int GL_SYNC_FENCE = 37142;
    public static final int GL_SYNC_GPU_COMMANDS_COMPLETE = 37143;
    public static final int GL_UNSIGNALED = 37144;
    public static final int GL_SIGNALED = 37145;
    public static final int GL_SYNC_FLUSH_COMMANDS_BIT = 1;
    public static final long GL_TIMEOUT_IGNORED = -1;
    public static final int GL_ALREADY_SIGNALED = 37146;
    public static final int GL_TIMEOUT_EXPIRED = 37147;
    public static final int GL_CONDITION_SATISFIED = 37148;
    public static final int GL_WAIT_FAILED = 37149;

    // ========== МЕТОДЫ ==========

    protected ARBSync() {
        // Байткод инструкций: 6
        // Вызовы методов: java.lang.Object.<init>, java.lang.UnsupportedOperationException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static boolean isAvailable(org.lwjgl.opengl.GLCapabilities arg0) {
        // Байткод инструкций: 39
        // Вызовы методов: org.lwjgl.system.Checks.checkFunctions
        // Доступ к полям: org.lwjgl.opengl.GLCapabilities.glFenceSync, org.lwjgl.opengl.GLCapabilities.glIsSync, org.lwjgl.opengl.GLCapabilities.glDeleteSync, org.lwjgl.opengl.GLCapabilities.glClientWaitSync, org.lwjgl.opengl.GLCapabilities.glWaitSync
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static long glFenceSync(int arg0, int arg1) {
        // Байткод инструкций: 4
        // Вызовы методов: org.lwjgl.opengl.GL32C.glFenceSync
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public static boolean nglIsSync(long arg0) {
        // Байткод инструкций: 3
        // Вызовы методов: org.lwjgl.opengl.GL32C.nglIsSync
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static boolean glIsSync(long arg0) {
        // Байткод инструкций: 3
        // Вызовы методов: org.lwjgl.opengl.GL32C.glIsSync
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static void nglDeleteSync(long arg0) {
        // Байткод инструкций: 3
        // Вызовы методов: org.lwjgl.opengl.GL32C.nglDeleteSync
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glDeleteSync(long arg0) {
        // Байткод инструкций: 3
        // Вызовы методов: org.lwjgl.opengl.GL32C.glDeleteSync
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static int nglClientWaitSync(long arg0, int arg1, long arg2) {
        // Байткод инструкций: 5
        // Вызовы методов: org.lwjgl.opengl.GL32C.nglClientWaitSync
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static int glClientWaitSync(long arg0, int arg1, long arg2) {
        // Байткод инструкций: 5
        // Вызовы методов: org.lwjgl.opengl.GL32C.glClientWaitSync
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static void nglWaitSync(long arg0, int arg1, long arg2) {
        // Байткод инструкций: 5
        // Вызовы методов: org.lwjgl.opengl.GL32C.nglWaitSync
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glWaitSync(long arg0, int arg1, long arg2) {
        // Байткод инструкций: 5
        // Вызовы методов: org.lwjgl.opengl.GL32C.glWaitSync
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void nglGetInteger64v(int arg0, long arg1) {
        // Байткод инструкций: 4
        // Вызовы методов: org.lwjgl.opengl.GL32C.nglGetInteger64v
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glGetInteger64v(int arg0, java.nio.LongBuffer arg1) {
        // Байткод инструкций: 4
        // Вызовы методов: org.lwjgl.opengl.GL32C.glGetInteger64v
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static long glGetInteger64(int arg0) {
        // Байткод инструкций: 3
        // Вызовы методов: org.lwjgl.opengl.GL32C.glGetInteger64
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public static void nglGetSynciv(long arg0, int arg1, int arg2, long arg3, long arg4) {
        // Байткод инструкций: 7
        // Вызовы методов: org.lwjgl.opengl.GL32C.nglGetSynciv
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glGetSynciv(long arg0, int arg1, java.nio.IntBuffer arg2, java.nio.IntBuffer arg3) {
        // Байткод инструкций: 6
        // Вызовы методов: org.lwjgl.opengl.GL32C.glGetSynciv
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static int glGetSynci(long arg0, int arg1, java.nio.IntBuffer arg2) {
        // Байткод инструкций: 5
        // Вызовы методов: org.lwjgl.opengl.GL32C.glGetSynci
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static void glGetInteger64v(int arg0, long[] arg1) {
        // Байткод инструкций: 4
        // Вызовы методов: org.lwjgl.opengl.GL32C.glGetInteger64v
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glGetSynciv(long arg0, int arg1, int[] arg2, int[] arg3) {
        // Байткод инструкций: 6
        // Вызовы методов: org.lwjgl.opengl.GL32C.glGetSynciv
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
