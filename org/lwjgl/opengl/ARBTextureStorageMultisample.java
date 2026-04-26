package org.lwjgl.opengl;

// Декомпилировано с демаппингом из: org/lwjgl/opengl/ARBTextureStorageMultisample.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public class ARBTextureStorageMultisample {

    // ========== МЕТОДЫ ==========

    protected ARBTextureStorageMultisample() {
        // Байткод инструкций: 6
        // Вызовы методов: java.lang.Object.<init>, java.lang.UnsupportedOperationException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static boolean isAvailable(org.lwjgl.opengl.GLCapabilities arg0, java.util.Set arg1) {
        // Байткод инструкций: 40
        // Строковые константы: "GL_EXT_direct_state_access", "GL_EXT_direct_state_access"
        // Числовые константы: -1, -1
        // Вызовы методов: java.util.Set.contains, org.lwjgl.system.Checks.checkFunctions
        // Доступ к полям: org.lwjgl.opengl.GLCapabilities.glTexStorage2DMultisample, org.lwjgl.opengl.GLCapabilities.glTexStorage3DMultisample, org.lwjgl.opengl.GLCapabilities.glTextureStorage2DMultisampleEXT, org.lwjgl.opengl.GLCapabilities.glTextureStorage3DMultisampleEXT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static void glTexStorage2DMultisample(int arg0, int arg1, int arg2, int arg3, int arg4, boolean arg5) {
        // Байткод инструкций: 8
        // Вызовы методов: org.lwjgl.opengl.GL43C.glTexStorage2DMultisample
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glTexStorage3DMultisample(int arg0, int arg1, int arg2, int arg3, int arg4, int arg5, boolean arg6) {
        // Байткод инструкций: 9
        // Вызовы методов: org.lwjgl.opengl.GL43C.glTexStorage3DMultisample
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static native void glTextureStorage2DMultisampleEXT(int arg0, int arg1, int arg2, int arg3, int arg4, int arg5, boolean arg6);

    public static native void glTextureStorage3DMultisampleEXT(int arg0, int arg1, int arg2, int arg3, int arg4, int arg5, int arg6, boolean arg7);

}
