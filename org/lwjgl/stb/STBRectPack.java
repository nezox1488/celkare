package org.lwjgl.stb;

// Декомпилировано с демаппингом из: org/lwjgl/stb/STBRectPack.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public class STBRectPack {

    // ========== ПОЛЯ ==========
    public static final int STBRP_HEURISTIC_Skyline_default = 0;
    public static final int STBRP_HEURISTIC_Skyline_BL_sortHeight = 0;
    public static final int STBRP_HEURISTIC_Skyline_BF_sortHeight = 1;

    // ========== МЕТОДЫ ==========

    protected STBRectPack() {
        // Байткод инструкций: 6
        // Вызовы методов: java.lang.Object.<init>, java.lang.UnsupportedOperationException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static native int nstbrp_pack_rects(long arg0, long arg1, int arg2);

    public static int stbrp_pack_rects(org.lwjgl.stb.STBRPContext arg0, org.lwjgl.stb.STBRPRect$Buffer arg1) {
        // Байткод инструкций: 8
        // Вызовы методов: org.lwjgl.stb.STBRPContext.address, org.lwjgl.stb.STBRPRect$Buffer.address, org.lwjgl.stb.STBRPRect$Buffer.remaining, org.lwjgl.stb.STBRectPack.nstbrp_pack_rects
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static native void nstbrp_init_target(long arg0, int arg1, int arg2, long arg3, int arg4);

    public static void stbrp_init_target(org.lwjgl.stb.STBRPContext arg0, int arg1, int arg2, org.lwjgl.stb.STBRPNode$Buffer arg3) {
        // Байткод инструкций: 10
        // Вызовы методов: org.lwjgl.stb.STBRPContext.address, org.lwjgl.stb.STBRPNode$Buffer.address, org.lwjgl.stb.STBRPNode$Buffer.remaining, org.lwjgl.stb.STBRectPack.nstbrp_init_target
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static native void nstbrp_setup_allow_out_of_mem(long arg0, int arg1);

    public static void stbrp_setup_allow_out_of_mem(org.lwjgl.stb.STBRPContext arg0, boolean arg1) {
        // Байткод инструкций: 11
        // Вызовы методов: org.lwjgl.stb.STBRPContext.address, org.lwjgl.stb.STBRectPack.nstbrp_setup_allow_out_of_mem
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static native void nstbrp_setup_heuristic(long arg0, int arg1);

    public static void stbrp_setup_heuristic(org.lwjgl.stb.STBRPContext arg0, int arg1) {
        // Байткод инструкций: 5
        // Вызовы методов: org.lwjgl.stb.STBRPContext.address, org.lwjgl.stb.STBRectPack.nstbrp_setup_heuristic
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
