package org.lwjgl.opengl;

// Декомпилировано с демаппингом из: org/lwjgl/opengl/EXTWin32KeyedMutex.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public class EXTWin32KeyedMutex {

    // ========== МЕТОДЫ ==========

    protected EXTWin32KeyedMutex() {
        // Байткод инструкций: 6
        // Вызовы методов: java.lang.Object.<init>, java.lang.UnsupportedOperationException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static boolean isAvailable(org.lwjgl.opengl.GLCapabilities arg0) {
        // Байткод инструкций: 14
        // Вызовы методов: org.lwjgl.system.Checks.checkFunctions
        // Доступ к полям: org.lwjgl.opengl.GLCapabilities.glAcquireKeyedMutexWin32EXT, org.lwjgl.opengl.GLCapabilities.glReleaseKeyedMutexWin32EXT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static native boolean glAcquireKeyedMutexWin32EXT(int arg0, long arg1, int arg2);

    public static native boolean glReleaseKeyedMutexWin32EXT(int arg0, long arg1);

}
