package org.lwjgl.stb;

// Декомпилировано с демаппингом из: org/lwjgl/stb/STBDXT.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public class STBDXT {

    // ========== ПОЛЯ ==========
    public static final int STB_DXT_NORMAL = 0;
    public static final int STB_DXT_DITHER = 1;
    public static final int STB_DXT_HIGHQUAL = 2;

    // ========== МЕТОДЫ ==========

    protected STBDXT() {
        // Байткод инструкций: 6
        // Вызовы методов: java.lang.Object.<init>, java.lang.UnsupportedOperationException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static native void nstb_compress_dxt_block(long arg0, long arg1, int arg2, int arg3);

    public static void stb_compress_dxt_block(java.nio.ByteBuffer arg0, java.nio.ByteBuffer arg1, boolean arg2, int arg3) {
        // Байткод инструкций: 29
        // Вызовы методов: org.lwjgl.system.Checks.check, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.stb.STBDXT.nstb_compress_dxt_block
        // Доступ к полям: org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static native void nstb_compress_bc4_block(long arg0, long arg1);

    public static void stb_compress_bc4_block(java.nio.ByteBuffer arg0, java.nio.ByteBuffer arg1) {
        // Байткод инструкций: 15
        // Вызовы методов: org.lwjgl.system.Checks.check, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.stb.STBDXT.nstb_compress_bc4_block
        // Доступ к полям: org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static native void nstb_compress_bc5_block(long arg0, long arg1);

    public static void stb_compress_bc5_block(java.nio.ByteBuffer arg0, java.nio.ByteBuffer arg1) {
        // Байткод инструкций: 15
        // Вызовы методов: org.lwjgl.system.Checks.check, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.stb.STBDXT.nstb_compress_bc5_block
        // Доступ к полям: org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
