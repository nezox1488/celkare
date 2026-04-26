package org.lwjgl.stb;

// Декомпилировано с демаппингом из: org/lwjgl/stb/STBImageResize.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public class STBImageResize {

    // ========== ПОЛЯ ==========
    public static final int STBIR_ALPHA_CHANNEL_NONE = -1;
    public static final int STBIR_FLAG_ALPHA_PREMULTIPLIED = -1;
    public static final int STBIR_FLAG_ALPHA_USES_COLORSPACE = -1;
    public static final int STBIR_EDGE_CLAMP = 1;
    public static final int STBIR_EDGE_REFLECT = 2;
    public static final int STBIR_EDGE_WRAP = 3;
    public static final int STBIR_EDGE_ZERO = 4;
    public static final int STBIR_FILTER_DEFAULT = 0;
    public static final int STBIR_FILTER_BOX = 1;
    public static final int STBIR_FILTER_TRIANGLE = 2;
    public static final int STBIR_FILTER_CUBICBSPLINE = 3;
    public static final int STBIR_FILTER_CATMULLROM = 4;
    public static final int STBIR_FILTER_MITCHELL = 5;
    public static final int STBIR_COLORSPACE_LINEAR = 0;
    public static final int STBIR_COLORSPACE_SRGB = 1;
    public static final int STBIR_TYPE_UINT8 = 0;
    public static final int STBIR_TYPE_UINT16 = 1;
    public static final int STBIR_TYPE_UINT32 = 2;
    public static final int STBIR_TYPE_FLOAT = 3;

    // ========== МЕТОДЫ ==========

    protected STBImageResize() {
        // Байткод инструкций: 6
        // Вызовы методов: java.lang.Object.<init>, java.lang.UnsupportedOperationException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static native int nstbir_resize_uint8(long arg0, int arg1, int arg2, int arg3, long arg4, int arg5, int arg6, int arg7, int arg8);

    public static boolean stbir_resize_uint8(java.nio.ByteBuffer arg0, int arg1, int arg2, int arg3, java.nio.ByteBuffer arg4, int arg5, int arg6, int arg7, int arg8) {
        // Байткод инструкций: 48
        // Вызовы методов: org.lwjgl.system.Checks.check, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.stb.STBImageResize.nstbir_resize_uint8
        // Доступ к полям: org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static native int nstbir_resize_float(long arg0, int arg1, int arg2, int arg3, long arg4, int arg5, int arg6, int arg7, int arg8);

    public static boolean stbir_resize_float(java.nio.FloatBuffer arg0, int arg1, int arg2, int arg3, java.nio.FloatBuffer arg4, int arg5, int arg6, int arg7, int arg8) {
        // Байткод инструкций: 52
        // Вызовы методов: org.lwjgl.system.Checks.check, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.stb.STBImageResize.nstbir_resize_float и другие...
        // Доступ к полям: org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static native int nstbir_resize_uint8_srgb(long arg0, int arg1, int arg2, int arg3, long arg4, int arg5, int arg6, int arg7, int arg8, int arg9, int arg10);

    public static boolean stbir_resize_uint8_srgb(java.nio.ByteBuffer arg0, int arg1, int arg2, int arg3, java.nio.ByteBuffer arg4, int arg5, int arg6, int arg7, int arg8, int arg9, int arg10) {
        // Байткод инструкций: 50
        // Вызовы методов: org.lwjgl.system.Checks.check, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.stb.STBImageResize.nstbir_resize_uint8_srgb
        // Доступ к полям: org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static native int nstbir_resize_uint8_srgb_edgemode(long arg0, int arg1, int arg2, int arg3, long arg4, int arg5, int arg6, int arg7, int arg8, int arg9, int arg10, int arg11);

    public static boolean stbir_resize_uint8_srgb_edgemode(java.nio.ByteBuffer arg0, int arg1, int arg2, int arg3, java.nio.ByteBuffer arg4, int arg5, int arg6, int arg7, int arg8, int arg9, int arg10, int arg11) {
        // Байткод инструкций: 51
        // Вызовы методов: org.lwjgl.system.Checks.check, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.stb.STBImageResize.nstbir_resize_uint8_srgb_edgemode и другие...
        // Доступ к полям: org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static native int nstbir_resize_uint8_generic(long arg0, int arg1, int arg2, int arg3, long arg4, int arg5, int arg6, int arg7, int arg8, int arg9, int arg10, int arg11, int arg12, int arg13, long arg14);

    public static boolean stbir_resize_uint8_generic(java.nio.ByteBuffer arg0, int arg1, int arg2, int arg3, java.nio.ByteBuffer arg4, int arg5, int arg6, int arg7, int arg8, int arg9, int arg10, int arg11, int arg12, int arg13, long arg14) {
        // Байткод инструкций: 57
        // Вызовы методов: org.lwjgl.system.Checks.check, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.stb.STBImageResize.nstbir_resize_uint8_generic и другие...
        // Доступ к полям: org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static boolean stbir_resize_uint8_generic(java.nio.ByteBuffer arg0, int arg1, int arg2, int arg3, java.nio.ByteBuffer arg4, int arg5, int arg6, int arg7, int arg8, int arg9, int arg10, int arg11, int arg12, int arg13) {
        // Байткод инструкций: 54
        // Вызовы методов: org.lwjgl.system.Checks.check, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.stb.STBImageResize.nstbir_resize_uint8_generic и другие...
        // Доступ к полям: org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static native int nstbir_resize_uint16_generic(long arg0, int arg1, int arg2, int arg3, long arg4, int arg5, int arg6, int arg7, int arg8, int arg9, int arg10, int arg11, int arg12, int arg13, long arg14);

    public static boolean stbir_resize_uint16_generic(java.nio.ShortBuffer arg0, int arg1, int arg2, int arg3, java.nio.ShortBuffer arg4, int arg5, int arg6, int arg7, int arg8, int arg9, int arg10, int arg11, int arg12, int arg13, long arg14) {
        // Байткод инструкций: 61
        // Вызовы методов: org.lwjgl.system.Checks.check, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.stb.STBImageResize.nstbir_resize_uint16_generic и другие...
        // Доступ к полям: org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static boolean stbir_resize_uint16_generic(java.nio.ShortBuffer arg0, int arg1, int arg2, int arg3, java.nio.ShortBuffer arg4, int arg5, int arg6, int arg7, int arg8, int arg9, int arg10, int arg11, int arg12, int arg13) {
        // Байткод инструкций: 58
        // Вызовы методов: org.lwjgl.system.Checks.check, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.stb.STBImageResize.nstbir_resize_uint16_generic и другие...
        // Доступ к полям: org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static native int nstbir_resize_float_generic(long arg0, int arg1, int arg2, int arg3, long arg4, int arg5, int arg6, int arg7, int arg8, int arg9, int arg10, int arg11, int arg12, int arg13, long arg14);

    public static boolean stbir_resize_float_generic(java.nio.FloatBuffer arg0, int arg1, int arg2, int arg3, java.nio.FloatBuffer arg4, int arg5, int arg6, int arg7, int arg8, int arg9, int arg10, int arg11, int arg12, int arg13, long arg14) {
        // Байткод инструкций: 61
        // Вызовы методов: org.lwjgl.system.Checks.check, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.stb.STBImageResize.nstbir_resize_float_generic и другие...
        // Доступ к полям: org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static boolean stbir_resize_float_generic(java.nio.FloatBuffer arg0, int arg1, int arg2, int arg3, java.nio.FloatBuffer arg4, int arg5, int arg6, int arg7, int arg8, int arg9, int arg10, int arg11, int arg12, int arg13) {
        // Байткод инструкций: 58
        // Вызовы методов: org.lwjgl.system.Checks.check, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.stb.STBImageResize.nstbir_resize_float_generic и другие...
        // Доступ к полям: org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static native int nstbir_resize(long arg0, int arg1, int arg2, int arg3, long arg4, int arg5, int arg6, int arg7, int arg8, int arg9, int arg10, int arg11, int arg12, int arg13, int arg14, int arg15, int arg16, long arg17);

    public static boolean stbir_resize(java.nio.ByteBuffer arg0, int arg1, int arg2, int arg3, java.nio.ByteBuffer arg4, int arg5, int arg6, int arg7, int arg8, int arg9, int arg10, int arg11, int arg12, int arg13, int arg14, int arg15, int arg16, long arg17) {
        // Байткод инструкций: 66
        // Вызовы методов: org.lwjgl.stb.STBImageResize.getTypeShift, org.lwjgl.system.Checks.check, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.stb.STBImageResize.nstbir_resize и другие...
        // Доступ к полям: org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static boolean stbir_resize(java.nio.ByteBuffer arg0, int arg1, int arg2, int arg3, java.nio.ByteBuffer arg4, int arg5, int arg6, int arg7, int arg8, int arg9, int arg10, int arg11, int arg12, int arg13, int arg14, int arg15, int arg16) {
        // Байткод инструкций: 63
        // Вызовы методов: org.lwjgl.stb.STBImageResize.getTypeShift, org.lwjgl.system.Checks.check, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.stb.STBImageResize.nstbir_resize и другие...
        // Доступ к полям: org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static native int nstbir_resize_subpixel(long arg0, int arg1, int arg2, int arg3, long arg4, int arg5, int arg6, int arg7, int arg8, int arg9, int arg10, int arg11, int arg12, int arg13, int arg14, int arg15, int arg16, long arg17, float arg18, float arg19, float arg20, float arg21);

    public static boolean stbir_resize_subpixel(java.nio.ByteBuffer arg0, int arg1, int arg2, int arg3, java.nio.ByteBuffer arg4, int arg5, int arg6, int arg7, int arg8, int arg9, int arg10, int arg11, int arg12, int arg13, int arg14, int arg15, int arg16, long arg17, float arg18, float arg19, float arg20, float arg21) {
        // Байткод инструкций: 70
        // Вызовы методов: org.lwjgl.stb.STBImageResize.getTypeShift, org.lwjgl.system.Checks.check, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.stb.STBImageResize.nstbir_resize_subpixel и другие...
        // Доступ к полям: org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static boolean stbir_resize_subpixel(java.nio.ByteBuffer arg0, int arg1, int arg2, int arg3, java.nio.ByteBuffer arg4, int arg5, int arg6, int arg7, int arg8, int arg9, int arg10, int arg11, int arg12, int arg13, int arg14, int arg15, int arg16, float arg17, float arg18, float arg19, float arg20) {
        // Байткод инструкций: 67
        // Вызовы методов: org.lwjgl.stb.STBImageResize.getTypeShift, org.lwjgl.system.Checks.check, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.stb.STBImageResize.nstbir_resize_subpixel и другие...
        // Доступ к полям: org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static native int nstbir_resize_region(long arg0, int arg1, int arg2, int arg3, long arg4, int arg5, int arg6, int arg7, int arg8, int arg9, int arg10, int arg11, int arg12, int arg13, int arg14, int arg15, int arg16, long arg17, float arg18, float arg19, float arg20, float arg21);

    public static boolean stbir_resize_region(java.nio.ByteBuffer arg0, int arg1, int arg2, int arg3, java.nio.ByteBuffer arg4, int arg5, int arg6, int arg7, int arg8, int arg9, int arg10, int arg11, int arg12, int arg13, int arg14, int arg15, int arg16, long arg17, float arg18, float arg19, float arg20, float arg21) {
        // Байткод инструкций: 70
        // Вызовы методов: org.lwjgl.stb.STBImageResize.getTypeShift, org.lwjgl.system.Checks.check, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.stb.STBImageResize.nstbir_resize_region и другие...
        // Доступ к полям: org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static boolean stbir_resize_region(java.nio.ByteBuffer arg0, int arg1, int arg2, int arg3, java.nio.ByteBuffer arg4, int arg5, int arg6, int arg7, int arg8, int arg9, int arg10, int arg11, int arg12, int arg13, int arg14, int arg15, int arg16, float arg17, float arg18, float arg19, float arg20) {
        // Байткод инструкций: 67
        // Вызовы методов: org.lwjgl.stb.STBImageResize.getTypeShift, org.lwjgl.system.Checks.check, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.stb.STBImageResize.nstbir_resize_region и другие...
        // Доступ к полям: org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static native int nstbir_resize_float(float[] arg0, int arg1, int arg2, int arg3, float[] arg4, int arg5, int arg6, int arg7, int arg8);

    public static boolean stbir_resize_float(float[] arg0, int arg1, int arg2, int arg3, float[] arg4, int arg5, int arg6, int arg7, int arg8) {
        // Байткод инструкций: 50
        // Вызовы методов: org.lwjgl.system.Checks.check, org.lwjgl.stb.STBImageResize.nstbir_resize_float
        // Доступ к полям: org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static native int nstbir_resize_uint16_generic(short[] arg0, int arg1, int arg2, int arg3, short[] arg4, int arg5, int arg6, int arg7, int arg8, int arg9, int arg10, int arg11, int arg12, int arg13, long arg14);

    public static boolean stbir_resize_uint16_generic(short[] arg0, int arg1, int arg2, int arg3, short[] arg4, int arg5, int arg6, int arg7, int arg8, int arg9, int arg10, int arg11, int arg12, int arg13, long arg14) {
        // Байткод инструкций: 59
        // Вызовы методов: org.lwjgl.system.Checks.check, org.lwjgl.stb.STBImageResize.nstbir_resize_uint16_generic и другие...
        // Доступ к полям: org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static boolean stbir_resize_uint16_generic(short[] arg0, int arg1, int arg2, int arg3, short[] arg4, int arg5, int arg6, int arg7, int arg8, int arg9, int arg10, int arg11, int arg12, int arg13) {
        // Байткод инструкций: 56
        // Вызовы методов: org.lwjgl.system.Checks.check, org.lwjgl.stb.STBImageResize.nstbir_resize_uint16_generic и другие...
        // Доступ к полям: org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static native int nstbir_resize_float_generic(float[] arg0, int arg1, int arg2, int arg3, float[] arg4, int arg5, int arg6, int arg7, int arg8, int arg9, int arg10, int arg11, int arg12, int arg13, long arg14);

    public static boolean stbir_resize_float_generic(float[] arg0, int arg1, int arg2, int arg3, float[] arg4, int arg5, int arg6, int arg7, int arg8, int arg9, int arg10, int arg11, int arg12, int arg13, long arg14) {
        // Байткод инструкций: 59
        // Вызовы методов: org.lwjgl.system.Checks.check, org.lwjgl.stb.STBImageResize.nstbir_resize_float_generic и другие...
        // Доступ к полям: org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static boolean stbir_resize_float_generic(float[] arg0, int arg1, int arg2, int arg3, float[] arg4, int arg5, int arg6, int arg7, int arg8, int arg9, int arg10, int arg11, int arg12, int arg13) {
        // Байткод инструкций: 56
        // Вызовы методов: org.lwjgl.system.Checks.check, org.lwjgl.stb.STBImageResize.nstbir_resize_float_generic и другие...
        // Доступ к полям: org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private static int getTypeShift(int arg0) {
        // Байткод инструкций: 11
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

}
