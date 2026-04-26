package org.lwjgl.opengl;

// Декомпилировано с демаппингом из: org/lwjgl/opengl/ARBCLEvent.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public class ARBCLEvent {

    // ========== ПОЛЯ ==========
    public static final int GL_SYNC_CL_EVENT_ARB = 33344;
    public static final int GL_SYNC_CL_EVENT_COMPLETE_ARB = 33345;

    // ========== МЕТОДЫ ==========

    protected ARBCLEvent() {
        // Байткод инструкций: 6
        // Вызовы методов: java.lang.Object.<init>, java.lang.UnsupportedOperationException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static boolean isAvailable(org.lwjgl.opengl.GLCapabilities arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: org.lwjgl.system.Checks.checkFunctions
        // Доступ к полям: org.lwjgl.opengl.GLCapabilities.glCreateSyncFromCLeventARB
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static native long nglCreateSyncFromCLeventARB(long arg0, long arg1, int arg2);

    public static long glCreateSyncFromCLeventARB(long arg0, long arg1, int arg2) {
        // Байткод инструкций: 14
        // Вызовы методов: org.lwjgl.system.Checks.check, org.lwjgl.opengl.ARBCLEvent.nglCreateSyncFromCLeventARB
        // Доступ к полям: org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

}
