package org.lwjgl.opengl;

// Декомпилировано с демаппингом из: org/lwjgl/opengl/ARBTextureStorage.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public class ARBTextureStorage {

    // ========== ПОЛЯ ==========
    public static final int GL_TEXTURE_IMMUTABLE_FORMAT = 37167;

    // ========== МЕТОДЫ ==========

    protected ARBTextureStorage() {
        // Байткод инструкций: 6
        // Вызовы методов: java.lang.Object.<init>, java.lang.UnsupportedOperationException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static boolean isAvailable(org.lwjgl.opengl.GLCapabilities arg0, java.util.Set arg1) {
        // Байткод инструкций: 58
        // Строковые константы: "GL_EXT_direct_state_access", "GL_EXT_direct_state_access", "GL_EXT_direct_state_access"
        // Числовые константы: -1, -1, -1
        // Вызовы методов: java.util.Set.contains, org.lwjgl.system.Checks.checkFunctions и другие...
        // Доступ к полям: org.lwjgl.opengl.GLCapabilities.glTexStorage1D, org.lwjgl.opengl.GLCapabilities.glTexStorage2D, org.lwjgl.opengl.GLCapabilities.glTexStorage3D, org.lwjgl.opengl.GLCapabilities.glTextureStorage1DEXT, org.lwjgl.opengl.GLCapabilities.glTextureStorage2DEXT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static void glTexStorage1D(int arg0, int arg1, int arg2, int arg3) {
        // Байткод инструкций: 6
        // Вызовы методов: org.lwjgl.opengl.GL42C.glTexStorage1D
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glTexStorage2D(int arg0, int arg1, int arg2, int arg3, int arg4) {
        // Байткод инструкций: 7
        // Вызовы методов: org.lwjgl.opengl.GL42C.glTexStorage2D
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glTexStorage3D(int arg0, int arg1, int arg2, int arg3, int arg4, int arg5) {
        // Байткод инструкций: 8
        // Вызовы методов: org.lwjgl.opengl.GL42C.glTexStorage3D
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static native void glTextureStorage1DEXT(int arg0, int arg1, int arg2, int arg3, int arg4);

    public static native void glTextureStorage2DEXT(int arg0, int arg1, int arg2, int arg3, int arg4, int arg5);

    public static native void glTextureStorage3DEXT(int arg0, int arg1, int arg2, int arg3, int arg4, int arg5, int arg6);

}
