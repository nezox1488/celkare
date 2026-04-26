package org.lwjgl.stb;

// Декомпилировано с демаппингом из: org/lwjgl/stb/STBPerlin.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public class STBPerlin {

    // ========== МЕТОДЫ ==========

    protected STBPerlin() {
        // Байткод инструкций: 6
        // Вызовы методов: java.lang.Object.<init>, java.lang.UnsupportedOperationException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static native float stb_perlin_noise3(float arg0, float arg1, float arg2, int arg3, int arg4, int arg5);

    public static native float stb_perlin_noise3_seed(float arg0, float arg1, float arg2, int arg3, int arg4, int arg5, int arg6);

    public static native float stb_perlin_ridge_noise3(float arg0, float arg1, float arg2, float arg3, float arg4, float arg5, int arg6);

    public static native float stb_perlin_fbm_noise3(float arg0, float arg1, float arg2, float arg3, float arg4, int arg5);

    public static native float stb_perlin_turbulence_noise3(float arg0, float arg1, float arg2, float arg3, float arg4, int arg5);

}
