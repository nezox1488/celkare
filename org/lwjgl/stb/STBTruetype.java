package org.lwjgl.stb;

// Декомпилировано с демаппингом из: org/lwjgl/stb/STBTruetype.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public class STBTruetype {

    // ========== ПОЛЯ ==========
    public static final byte STBTT_vmove = 1;
    public static final byte STBTT_vline = 2;
    public static final byte STBTT_vcurve = 3;
    public static final byte STBTT_vcubic = 4;
    public static final int STBTT_MACSTYLE_DONTCARE = 0;
    public static final int STBTT_MACSTYLE_BOLD = 1;
    public static final int STBTT_MACSTYLE_ITALIC = 2;
    public static final int STBTT_MACSTYLE_UNDERSCORE = 4;
    public static final int STBTT_MACSTYLE_NONE = 8;
    public static final int STBTT_PLATFORM_ID_UNICODE = 0;
    public static final int STBTT_PLATFORM_ID_MAC = 1;
    public static final int STBTT_PLATFORM_ID_ISO = 2;
    public static final int STBTT_PLATFORM_ID_MICROSOFT = 3;
    public static final int STBTT_UNICODE_EID_UNICODE_1_0 = 0;
    public static final int STBTT_UNICODE_EID_UNICODE_1_1 = 1;
    public static final int STBTT_UNICODE_EID_ISO_10646 = 2;
    public static final int STBTT_UNICODE_EID_UNICODE_2_0_BMP = 3;
    public static final int STBTT_UNICODE_EID_UNICODE_2_0_FULL = 4;
    public static final int STBTT_MS_EID_SYMBOL = 0;
    public static final int STBTT_MS_EID_UNICODE_BMP = 1;
    public static final int STBTT_MS_EID_SHIFTJIS = 2;
    public static final int STBTT_MS_EID_UNICODE_FULL = 10;
    public static final int STBTT_MAC_EID_ROMAN = 0;
    public static final int STBTT_MAC_EID_JAPANESE = 1;
    public static final int STBTT_MAC_EID_CHINESE_TRAD = 2;
    public static final int STBTT_MAC_EID_KOREAN = 3;
    public static final int STBTT_MAC_EID_ARABIC = 4;
    public static final int STBTT_MAC_EID_HEBREW = 5;
    public static final int STBTT_MAC_EID_GREEK = 6;
    public static final int STBTT_MAC_EID_RUSSIAN = 7;
    public static final int STBTT_MS_LANG_ENGLISH = 1033;
    public static final int STBTT_MS_LANG_CHINESE = 2052;
    public static final int STBTT_MS_LANG_DUTCH = 1043;
    public static final int STBTT_MS_LANG_FRENCH = 1036;
    public static final int STBTT_MS_LANG_GERMAN = 1031;
    public static final int STBTT_MS_LANG_HEBREW = 1037;
    public static final int STBTT_MS_LANG_ITALIAN = 1040;
    public static final int STBTT_MS_LANG_JAPANESE = 1041;
    public static final int STBTT_MS_LANG_KOREAN = 1042;
    public static final int STBTT_MS_LANG_RUSSIAN = 1049;
    public static final int STBTT_MS_LANG_SPANISH = 1033;
    public static final int STBTT_MS_LANG_SWEDISH = 1053;
    public static final int STBTT_MAC_LANG_ENGLISH = 0;
    public static final int STBTT_MAC_LANG_ARABIC = 12;
    public static final int STBTT_MAC_LANG_DUTCH = 4;
    public static final int STBTT_MAC_LANG_FRENCH = 1;
    public static final int STBTT_MAC_LANG_GERMAN = 2;
    public static final int STBTT_MAC_LANG_HEBREW = 10;
    public static final int STBTT_MAC_LANG_ITALIAN = 3;
    public static final int STBTT_MAC_LANG_JAPANESE = 11;
    public static final int STBTT_MAC_LANG_KOREAN = 23;
    public static final int STBTT_MAC_LANG_RUSSIAN = 32;
    public static final int STBTT_MAC_LANG_SPANISH = 6;
    public static final int STBTT_MAC_LANG_SWEDISH = 5;
    public static final int STBTT_MAC_LANG_CHINESE_SIMPLIFIED = 33;
    public static final int STBTT_MAC_LANG_CHINESE_TRAD = 19;

    // ========== МЕТОДЫ ==========

    protected STBTruetype() {
        // Байткод инструкций: 6
        // Вызовы методов: java.lang.Object.<init>, java.lang.UnsupportedOperationException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static native int nstbtt_BakeFontBitmap(long arg0, int arg1, float arg2, long arg3, int arg4, int arg5, int arg6, int arg7, long arg8);

    public static int stbtt_BakeFontBitmap(java.nio.ByteBuffer arg0, float arg1, java.nio.ByteBuffer arg2, int arg3, int arg4, int arg5, org.lwjgl.stb.STBTTBakedChar$Buffer arg6) {
        // Байткод инструкций: 23
        // Вызовы методов: org.lwjgl.system.Checks.check, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.stb.STBTTBakedChar$Buffer.remaining, org.lwjgl.stb.STBTTBakedChar$Buffer.address, org.lwjgl.stb.STBTruetype.nstbtt_BakeFontBitmap
        // Доступ к полям: org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static native void nstbtt_GetBakedQuad(long arg0, int arg1, int arg2, int arg3, long arg4, long arg5, long arg6, int arg7);

    public static void stbtt_GetBakedQuad(org.lwjgl.stb.STBTTBakedChar$Buffer arg0, int arg1, int arg2, int arg3, java.nio.FloatBuffer arg4, java.nio.FloatBuffer arg5, org.lwjgl.stb.STBTTAlignedQuad arg6, boolean arg7) {
        // Байткод инструкций: 34
        // Вызовы методов: org.lwjgl.system.Checks.check, org.lwjgl.stb.STBTTBakedChar$Buffer.address, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.stb.STBTTAlignedQuad.address, org.lwjgl.stb.STBTruetype.nstbtt_GetBakedQuad
        // Доступ к полям: org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static native void nstbtt_GetScaledFontVMetrics(long arg0, int arg1, float arg2, long arg3, long arg4, long arg5);

    public static void stbtt_GetScaledFontVMetrics(java.nio.ByteBuffer arg0, int arg1, float arg2, java.nio.FloatBuffer arg3, java.nio.FloatBuffer arg4, java.nio.FloatBuffer arg5) {
        // Байткод инструкций: 24
        // Вызовы методов: org.lwjgl.system.Checks.check, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.stb.STBTruetype.nstbtt_GetScaledFontVMetrics
        // Доступ к полям: org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static native int nstbtt_PackBegin(long arg0, long arg1, int arg2, int arg3, int arg4, int arg5, long arg6);

    public static boolean stbtt_PackBegin(org.lwjgl.stb.STBTTPackContext arg0, java.nio.ByteBuffer arg1, int arg2, int arg3, int arg4, int arg5, long arg6) {
        // Байткод инструкций: 31
        // Вызовы методов: org.lwjgl.system.Checks.checkSafe, org.lwjgl.stb.STBTTPackContext.address, org.lwjgl.system.MemoryUtil.memAddressSafe, org.lwjgl.stb.STBTruetype.nstbtt_PackBegin
        // Доступ к полям: org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static boolean stbtt_PackBegin(org.lwjgl.stb.STBTTPackContext arg0, java.nio.ByteBuffer arg1, int arg2, int arg3, int arg4, int arg5) {
        // Байткод инструкций: 31
        // Вызовы методов: org.lwjgl.system.Checks.checkSafe, org.lwjgl.stb.STBTTPackContext.address, org.lwjgl.system.MemoryUtil.memAddressSafe, org.lwjgl.stb.STBTruetype.nstbtt_PackBegin
        // Доступ к полям: org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static native void nstbtt_PackEnd(long arg0);

    public static void stbtt_PackEnd(org.lwjgl.stb.STBTTPackContext arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: org.lwjgl.stb.STBTTPackContext.address, org.lwjgl.stb.STBTruetype.nstbtt_PackEnd
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static int STBTT_POINT_SIZE(int arg0) {
        // Байткод инструкций: 3
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static native int nstbtt_PackFontRange(long arg0, long arg1, int arg2, float arg3, int arg4, int arg5, long arg6);

    public static boolean stbtt_PackFontRange(org.lwjgl.stb.STBTTPackContext arg0, java.nio.ByteBuffer arg1, int arg2, float arg3, int arg4, org.lwjgl.stb.STBTTPackedchar$Buffer arg5) {
        // Байткод инструкций: 19
        // Вызовы методов: org.lwjgl.stb.STBTTPackContext.address, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.stb.STBTTPackedchar$Buffer.remaining, org.lwjgl.stb.STBTTPackedchar$Buffer.address, org.lwjgl.stb.STBTruetype.nstbtt_PackFontRange
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static native int nstbtt_PackFontRanges(long arg0, long arg1, int arg2, long arg3, int arg4);

    public static boolean stbtt_PackFontRanges(org.lwjgl.stb.STBTTPackContext arg0, java.nio.ByteBuffer arg1, int arg2, org.lwjgl.stb.STBTTPackRange$Buffer arg3) {
        // Байткод инструкций: 25
        // Вызовы методов: org.lwjgl.stb.STBTTPackRange$Buffer.address, org.lwjgl.stb.STBTTPackRange$Buffer.remaining, org.lwjgl.stb.STBTTPackRange.validate, org.lwjgl.stb.STBTTPackContext.address, org.lwjgl.system.MemoryUtil.memAddress
        // Доступ к полям: org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static native void nstbtt_PackSetOversampling(long arg0, int arg1, int arg2);

    public static void stbtt_PackSetOversampling(org.lwjgl.stb.STBTTPackContext arg0, int arg1, int arg2) {
        // Байткод инструкций: 6
        // Вызовы методов: org.lwjgl.stb.STBTTPackContext.address, org.lwjgl.stb.STBTruetype.nstbtt_PackSetOversampling
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static native void nstbtt_PackSetSkipMissingCodepoints(long arg0, int arg1);

    public static void stbtt_PackSetSkipMissingCodepoints(org.lwjgl.stb.STBTTPackContext arg0, boolean arg1) {
        // Байткод инструкций: 11
        // Вызовы методов: org.lwjgl.stb.STBTTPackContext.address, org.lwjgl.stb.STBTruetype.nstbtt_PackSetSkipMissingCodepoints
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static native void nstbtt_GetPackedQuad(long arg0, int arg1, int arg2, int arg3, long arg4, long arg5, long arg6, int arg7);

    public static void stbtt_GetPackedQuad(org.lwjgl.stb.STBTTPackedchar$Buffer arg0, int arg1, int arg2, int arg3, java.nio.FloatBuffer arg4, java.nio.FloatBuffer arg5, org.lwjgl.stb.STBTTAlignedQuad arg6, boolean arg7) {
        // Байткод инструкций: 34
        // Вызовы методов: org.lwjgl.system.Checks.check, org.lwjgl.stb.STBTTPackedchar$Buffer.address, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.stb.STBTTAlignedQuad.address, org.lwjgl.stb.STBTruetype.nstbtt_GetPackedQuad
        // Доступ к полям: org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static native int nstbtt_PackFontRangesGatherRects(long arg0, long arg1, long arg2, int arg3, long arg4);

    public static int stbtt_PackFontRangesGatherRects(org.lwjgl.stb.STBTTPackContext arg0, org.lwjgl.stb.STBTTFontinfo arg1, org.lwjgl.stb.STBTTPackRange$Buffer arg2, org.lwjgl.stb.STBRPRect$Buffer arg3) {
        // Байткод инструкций: 20
        // Вызовы методов: org.lwjgl.stb.STBTTPackRange$Buffer.address, org.lwjgl.stb.STBTTPackRange$Buffer.remaining, org.lwjgl.stb.STBTTPackRange.validate, org.lwjgl.stb.STBTTPackContext.address, org.lwjgl.stb.STBTTFontinfo.address
        // Доступ к полям: org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static native void nstbtt_PackFontRangesPackRects(long arg0, long arg1, int arg2);

    public static void stbtt_PackFontRangesPackRects(org.lwjgl.stb.STBTTPackContext arg0, org.lwjgl.stb.STBRPRect$Buffer arg1) {
        // Байткод инструкций: 8
        // Вызовы методов: org.lwjgl.stb.STBTTPackContext.address, org.lwjgl.stb.STBRPRect$Buffer.address, org.lwjgl.stb.STBRPRect$Buffer.remaining, org.lwjgl.stb.STBTruetype.nstbtt_PackFontRangesPackRects
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static native int nstbtt_PackFontRangesRenderIntoRects(long arg0, long arg1, long arg2, int arg3, long arg4);

    public static boolean stbtt_PackFontRangesRenderIntoRects(org.lwjgl.stb.STBTTPackContext arg0, org.lwjgl.stb.STBTTFontinfo arg1, org.lwjgl.stb.STBTTPackRange$Buffer arg2, org.lwjgl.stb.STBRPRect$Buffer arg3) {
        // Байткод инструкций: 26
        // Вызовы методов: org.lwjgl.stb.STBTTPackRange$Buffer.address, org.lwjgl.stb.STBTTPackRange$Buffer.remaining, org.lwjgl.stb.STBTTPackRange.validate, org.lwjgl.stb.STBTTPackContext.address, org.lwjgl.stb.STBTTFontinfo.address
        // Доступ к полям: org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static native int nstbtt_GetNumberOfFonts(long arg0);

    public static int stbtt_GetNumberOfFonts(java.nio.ByteBuffer arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.stb.STBTruetype.nstbtt_GetNumberOfFonts
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static native int nstbtt_GetFontOffsetForIndex(long arg0, int arg1);

    public static int stbtt_GetFontOffsetForIndex(java.nio.ByteBuffer arg0, int arg1) {
        // Байткод инструкций: 5
        // Вызовы методов: org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.stb.STBTruetype.nstbtt_GetFontOffsetForIndex
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static native int nstbtt_InitFont(long arg0, long arg1, int arg2);

    public static boolean stbtt_InitFont(org.lwjgl.stb.STBTTFontinfo arg0, java.nio.ByteBuffer arg1, int arg2) {
        // Байткод инструкций: 13
        // Вызовы методов: org.lwjgl.stb.STBTTFontinfo.address, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.stb.STBTruetype.nstbtt_InitFont
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static boolean stbtt_InitFont(org.lwjgl.stb.STBTTFontinfo arg0, java.nio.ByteBuffer arg1) {
        // Байткод инструкций: 13
        // Вызовы методов: org.lwjgl.stb.STBTTFontinfo.address, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.stb.STBTruetype.nstbtt_InitFont
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static native int nstbtt_FindGlyphIndex(long arg0, int arg1);

    public static int stbtt_FindGlyphIndex(org.lwjgl.stb.STBTTFontinfo arg0, int arg1) {
        // Байткод инструкций: 5
        // Вызовы методов: org.lwjgl.stb.STBTTFontinfo.address, org.lwjgl.stb.STBTruetype.nstbtt_FindGlyphIndex
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static native float nstbtt_ScaleForPixelHeight(long arg0, float arg1);

    public static float stbtt_ScaleForPixelHeight(org.lwjgl.stb.STBTTFontinfo arg0, float arg1) {
        // Байткод инструкций: 5
        // Вызовы методов: org.lwjgl.stb.STBTTFontinfo.address, org.lwjgl.stb.STBTruetype.nstbtt_ScaleForPixelHeight
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public static native float nstbtt_ScaleForMappingEmToPixels(long arg0, float arg1);

    public static float stbtt_ScaleForMappingEmToPixels(org.lwjgl.stb.STBTTFontinfo arg0, float arg1) {
        // Байткод инструкций: 5
        // Вызовы методов: org.lwjgl.stb.STBTTFontinfo.address, org.lwjgl.stb.STBTruetype.nstbtt_ScaleForMappingEmToPixels
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public static native void nstbtt_GetFontVMetrics(long arg0, long arg1, long arg2, long arg3);

    public static void stbtt_GetFontVMetrics(org.lwjgl.stb.STBTTFontinfo arg0, java.nio.IntBuffer arg1, java.nio.IntBuffer arg2, java.nio.IntBuffer arg3) {
        // Байткод инструкций: 22
        // Вызовы методов: org.lwjgl.system.Checks.checkSafe, org.lwjgl.stb.STBTTFontinfo.address, org.lwjgl.system.MemoryUtil.memAddressSafe, org.lwjgl.stb.STBTruetype.nstbtt_GetFontVMetrics
        // Доступ к полям: org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static native int nstbtt_GetFontVMetricsOS2(long arg0, long arg1, long arg2, long arg3);

    public static boolean stbtt_GetFontVMetricsOS2(org.lwjgl.stb.STBTTFontinfo arg0, java.nio.IntBuffer arg1, java.nio.IntBuffer arg2, java.nio.IntBuffer arg3) {
        // Байткод инструкций: 28
        // Вызовы методов: org.lwjgl.system.Checks.checkSafe, org.lwjgl.stb.STBTTFontinfo.address, org.lwjgl.system.MemoryUtil.memAddressSafe, org.lwjgl.stb.STBTruetype.nstbtt_GetFontVMetricsOS2
        // Доступ к полям: org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static native void nstbtt_GetFontBoundingBox(long arg0, long arg1, long arg2, long arg3, long arg4);

    public static void stbtt_GetFontBoundingBox(org.lwjgl.stb.STBTTFontinfo arg0, java.nio.IntBuffer arg1, java.nio.IntBuffer arg2, java.nio.IntBuffer arg3, java.nio.IntBuffer arg4) {
        // Байткод инструкций: 27
        // Вызовы методов: org.lwjgl.system.Checks.check, org.lwjgl.stb.STBTTFontinfo.address, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.stb.STBTruetype.nstbtt_GetFontBoundingBox
        // Доступ к полям: org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static native void nstbtt_GetCodepointHMetrics(long arg0, int arg1, long arg2, long arg3);

    public static void stbtt_GetCodepointHMetrics(org.lwjgl.stb.STBTTFontinfo arg0, int arg1, java.nio.IntBuffer arg2, java.nio.IntBuffer arg3) {
        // Байткод инструкций: 18
        // Вызовы методов: org.lwjgl.system.Checks.checkSafe, org.lwjgl.stb.STBTTFontinfo.address, org.lwjgl.system.MemoryUtil.memAddressSafe, org.lwjgl.stb.STBTruetype.nstbtt_GetCodepointHMetrics
        // Доступ к полям: org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static native int nstbtt_GetCodepointKernAdvance(long arg0, int arg1, int arg2);

    public static int stbtt_GetCodepointKernAdvance(org.lwjgl.stb.STBTTFontinfo arg0, int arg1, int arg2) {
        // Байткод инструкций: 6
        // Вызовы методов: org.lwjgl.stb.STBTTFontinfo.address, org.lwjgl.stb.STBTruetype.nstbtt_GetCodepointKernAdvance
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static native int nstbtt_GetCodepointBox(long arg0, int arg1, long arg2, long arg3, long arg4, long arg5);

    public static boolean stbtt_GetCodepointBox(org.lwjgl.stb.STBTTFontinfo arg0, int arg1, java.nio.IntBuffer arg2, java.nio.IntBuffer arg3, java.nio.IntBuffer arg4, java.nio.IntBuffer arg5) {
        // Байткод инструкций: 34
        // Вызовы методов: org.lwjgl.system.Checks.checkSafe, org.lwjgl.stb.STBTTFontinfo.address, org.lwjgl.system.MemoryUtil.memAddressSafe, org.lwjgl.stb.STBTruetype.nstbtt_GetCodepointBox
        // Доступ к полям: org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static native void nstbtt_GetGlyphHMetrics(long arg0, int arg1, long arg2, long arg3);

    public static void stbtt_GetGlyphHMetrics(org.lwjgl.stb.STBTTFontinfo arg0, int arg1, java.nio.IntBuffer arg2, java.nio.IntBuffer arg3) {
        // Байткод инструкций: 18
        // Вызовы методов: org.lwjgl.system.Checks.checkSafe, org.lwjgl.stb.STBTTFontinfo.address, org.lwjgl.system.MemoryUtil.memAddressSafe, org.lwjgl.stb.STBTruetype.nstbtt_GetGlyphHMetrics
        // Доступ к полям: org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static native int nstbtt_GetGlyphKernAdvance(long arg0, int arg1, int arg2);

    public static int stbtt_GetGlyphKernAdvance(org.lwjgl.stb.STBTTFontinfo arg0, int arg1, int arg2) {
        // Байткод инструкций: 6
        // Вызовы методов: org.lwjgl.stb.STBTTFontinfo.address, org.lwjgl.stb.STBTruetype.nstbtt_GetGlyphKernAdvance
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static native int nstbtt_GetGlyphBox(long arg0, int arg1, long arg2, long arg3, long arg4, long arg5);

    public static boolean stbtt_GetGlyphBox(org.lwjgl.stb.STBTTFontinfo arg0, int arg1, java.nio.IntBuffer arg2, java.nio.IntBuffer arg3, java.nio.IntBuffer arg4, java.nio.IntBuffer arg5) {
        // Байткод инструкций: 34
        // Вызовы методов: org.lwjgl.system.Checks.checkSafe, org.lwjgl.stb.STBTTFontinfo.address, org.lwjgl.system.MemoryUtil.memAddressSafe, org.lwjgl.stb.STBTruetype.nstbtt_GetGlyphBox
        // Доступ к полям: org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static native int nstbtt_IsGlyphEmpty(long arg0, int arg1);

    public static boolean stbtt_IsGlyphEmpty(org.lwjgl.stb.STBTTFontinfo arg0, int arg1) {
        // Байткод инструкций: 11
        // Вызовы методов: org.lwjgl.stb.STBTTFontinfo.address, org.lwjgl.stb.STBTruetype.nstbtt_IsGlyphEmpty
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static native int nstbtt_GetCodepointShape(long arg0, int arg1, long arg2);

    public static int stbtt_GetCodepointShape(org.lwjgl.stb.STBTTFontinfo arg0, int arg1, org.lwjgl.PointerBuffer arg2) {
        // Байткод инструкций: 13
        // Вызовы методов: org.lwjgl.system.Checks.check, org.lwjgl.stb.STBTTFontinfo.address, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.stb.STBTruetype.nstbtt_GetCodepointShape
        // Доступ к полям: org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static org.lwjgl.stb.STBTTVertex$Buffer stbtt_GetCodepointShape(org.lwjgl.stb.STBTTFontinfo arg0, int arg1) {
        // Байткод инструкций: 37
        // Вызовы методов: org.lwjgl.system.MemoryStack.stackGet, org.lwjgl.system.MemoryStack.getPointer, org.lwjgl.system.MemoryStack.pointers, org.lwjgl.stb.STBTTFontinfo.address, org.lwjgl.system.MemoryUtil.memAddress
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static native int nstbtt_GetGlyphShape(long arg0, int arg1, long arg2);

    public static int stbtt_GetGlyphShape(org.lwjgl.stb.STBTTFontinfo arg0, int arg1, org.lwjgl.PointerBuffer arg2) {
        // Байткод инструкций: 13
        // Вызовы методов: org.lwjgl.system.Checks.check, org.lwjgl.stb.STBTTFontinfo.address, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.stb.STBTruetype.nstbtt_GetGlyphShape
        // Доступ к полям: org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static org.lwjgl.stb.STBTTVertex$Buffer stbtt_GetGlyphShape(org.lwjgl.stb.STBTTFontinfo arg0, int arg1) {
        // Байткод инструкций: 37
        // Вызовы методов: org.lwjgl.system.MemoryStack.stackGet, org.lwjgl.system.MemoryStack.getPointer, org.lwjgl.system.MemoryStack.pointers, org.lwjgl.stb.STBTTFontinfo.address, org.lwjgl.system.MemoryUtil.memAddress
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static native void nstbtt_FreeShape(long arg0, long arg1);

    public static void stbtt_FreeShape(org.lwjgl.stb.STBTTFontinfo arg0, org.lwjgl.stb.STBTTVertex$Buffer arg1) {
        // Байткод инструкций: 12
        // Вызовы методов: org.lwjgl.system.Checks.check, org.lwjgl.stb.STBTTFontinfo.address, org.lwjgl.stb.STBTTVertex$Buffer.address, org.lwjgl.stb.STBTruetype.nstbtt_FreeShape
        // Доступ к полям: org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static native void nstbtt_FreeBitmap(long arg0, long arg1);

    public static void stbtt_FreeBitmap(java.nio.ByteBuffer arg0, long arg1) {
        // Байткод инструкций: 5
        // Вызовы методов: org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.stb.STBTruetype.nstbtt_FreeBitmap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void stbtt_FreeBitmap(java.nio.ByteBuffer arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.stb.STBTruetype.nstbtt_FreeBitmap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static native long nstbtt_GetCodepointBitmap(long arg0, float arg1, float arg2, int arg3, long arg4, long arg5, long arg6, long arg7);

    public static java.nio.ByteBuffer stbtt_GetCodepointBitmap(org.lwjgl.stb.STBTTFontinfo arg0, float arg1, float arg2, int arg3, java.nio.IntBuffer arg4, java.nio.IntBuffer arg5, java.nio.IntBuffer arg6, java.nio.IntBuffer arg7) {
        // Байткод инструкций: 42
        // Вызовы методов: org.lwjgl.system.Checks.check, org.lwjgl.system.Checks.checkSafe, org.lwjgl.stb.STBTTFontinfo.address, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.system.MemoryUtil.memAddressSafe
        // Доступ к полям: org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static native long nstbtt_GetCodepointBitmapSubpixel(long arg0, float arg1, float arg2, float arg3, float arg4, int arg5, long arg6, long arg7, long arg8, long arg9);

    public static java.nio.ByteBuffer stbtt_GetCodepointBitmapSubpixel(org.lwjgl.stb.STBTTFontinfo arg0, float arg1, float arg2, float arg3, float arg4, int arg5, java.nio.IntBuffer arg6, java.nio.IntBuffer arg7, java.nio.IntBuffer arg8, java.nio.IntBuffer arg9) {
        // Байткод инструкций: 44
        // Вызовы методов: org.lwjgl.system.Checks.check, org.lwjgl.system.Checks.checkSafe, org.lwjgl.stb.STBTTFontinfo.address, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.system.MemoryUtil.memAddressSafe
        // Доступ к полям: org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static native void nstbtt_MakeCodepointBitmap(long arg0, long arg1, int arg2, int arg3, int arg4, float arg5, float arg6, int arg7);

    public static void stbtt_MakeCodepointBitmap(org.lwjgl.stb.STBTTFontinfo arg0, java.nio.ByteBuffer arg1, int arg2, int arg3, int arg4, float arg5, float arg6, int arg7) {
        // Байткод инструкций: 26
        // Вызовы методов: org.lwjgl.system.Checks.check, org.lwjgl.stb.STBTTFontinfo.address, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.stb.STBTruetype.nstbtt_MakeCodepointBitmap
        // Доступ к полям: org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static native void nstbtt_MakeCodepointBitmapSubpixel(long arg0, long arg1, int arg2, int arg3, int arg4, float arg5, float arg6, float arg7, float arg8, int arg9);

    public static void stbtt_MakeCodepointBitmapSubpixel(org.lwjgl.stb.STBTTFontinfo arg0, java.nio.ByteBuffer arg1, int arg2, int arg3, int arg4, float arg5, float arg6, float arg7, float arg8, int arg9) {
        // Байткод инструкций: 28
        // Вызовы методов: org.lwjgl.system.Checks.check, org.lwjgl.stb.STBTTFontinfo.address, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.stb.STBTruetype.nstbtt_MakeCodepointBitmapSubpixel
        // Доступ к полям: org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static native void nstbtt_MakeCodepointBitmapSubpixelPrefilter(long arg0, long arg1, int arg2, int arg3, int arg4, float arg5, float arg6, float arg7, float arg8, int arg9, int arg10, long arg11, long arg12, int arg13);

    public static void stbtt_MakeCodepointBitmapSubpixelPrefilter(org.lwjgl.stb.STBTTFontinfo arg0, java.nio.ByteBuffer arg1, int arg2, int arg3, int arg4, float arg5, float arg6, float arg7, float arg8, int arg9, int arg10, java.nio.FloatBuffer arg11, java.nio.FloatBuffer arg12, int arg13) {
        // Байткод инструкций: 40
        // Вызовы методов: org.lwjgl.system.Checks.check, org.lwjgl.stb.STBTTFontinfo.address, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.stb.STBTruetype.nstbtt_MakeCodepointBitmapSubpixelPrefilter
        // Доступ к полям: org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static native void nstbtt_GetCodepointBitmapBox(long arg0, int arg1, float arg2, float arg3, long arg4, long arg5, long arg6, long arg7);

    public static void stbtt_GetCodepointBitmapBox(org.lwjgl.stb.STBTTFontinfo arg0, int arg1, float arg2, float arg3, java.nio.IntBuffer arg4, java.nio.IntBuffer arg5, java.nio.IntBuffer arg6, java.nio.IntBuffer arg7) {
        // Байткод инструкций: 30
        // Вызовы методов: org.lwjgl.system.Checks.checkSafe, org.lwjgl.stb.STBTTFontinfo.address, org.lwjgl.system.MemoryUtil.memAddressSafe, org.lwjgl.stb.STBTruetype.nstbtt_GetCodepointBitmapBox
        // Доступ к полям: org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static native void nstbtt_GetCodepointBitmapBoxSubpixel(long arg0, int arg1, float arg2, float arg3, float arg4, float arg5, long arg6, long arg7, long arg8, long arg9);

    public static void stbtt_GetCodepointBitmapBoxSubpixel(org.lwjgl.stb.STBTTFontinfo arg0, int arg1, float arg2, float arg3, float arg4, float arg5, java.nio.IntBuffer arg6, java.nio.IntBuffer arg7, java.nio.IntBuffer arg8, java.nio.IntBuffer arg9) {
        // Байткод инструкций: 32
        // Вызовы методов: org.lwjgl.system.Checks.checkSafe, org.lwjgl.stb.STBTTFontinfo.address, org.lwjgl.system.MemoryUtil.memAddressSafe, org.lwjgl.stb.STBTruetype.nstbtt_GetCodepointBitmapBoxSubpixel
        // Доступ к полям: org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static native long nstbtt_GetGlyphBitmap(long arg0, float arg1, float arg2, int arg3, long arg4, long arg5, long arg6, long arg7);

    public static java.nio.ByteBuffer stbtt_GetGlyphBitmap(org.lwjgl.stb.STBTTFontinfo arg0, float arg1, float arg2, int arg3, java.nio.IntBuffer arg4, java.nio.IntBuffer arg5, java.nio.IntBuffer arg6, java.nio.IntBuffer arg7) {
        // Байткод инструкций: 42
        // Вызовы методов: org.lwjgl.system.Checks.check, org.lwjgl.system.Checks.checkSafe, org.lwjgl.stb.STBTTFontinfo.address, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.system.MemoryUtil.memAddressSafe
        // Доступ к полям: org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static native long nstbtt_GetGlyphBitmapSubpixel(long arg0, float arg1, float arg2, float arg3, float arg4, int arg5, long arg6, long arg7, long arg8, long arg9);

    public static java.nio.ByteBuffer stbtt_GetGlyphBitmapSubpixel(org.lwjgl.stb.STBTTFontinfo arg0, float arg1, float arg2, float arg3, float arg4, int arg5, java.nio.IntBuffer arg6, java.nio.IntBuffer arg7, java.nio.IntBuffer arg8, java.nio.IntBuffer arg9) {
        // Байткод инструкций: 44
        // Вызовы методов: org.lwjgl.system.Checks.check, org.lwjgl.system.Checks.checkSafe, org.lwjgl.stb.STBTTFontinfo.address, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.system.MemoryUtil.memAddressSafe
        // Доступ к полям: org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static native void nstbtt_MakeGlyphBitmap(long arg0, long arg1, int arg2, int arg3, int arg4, float arg5, float arg6, int arg7);

    public static void stbtt_MakeGlyphBitmap(org.lwjgl.stb.STBTTFontinfo arg0, java.nio.ByteBuffer arg1, int arg2, int arg3, int arg4, float arg5, float arg6, int arg7) {
        // Байткод инструкций: 26
        // Вызовы методов: org.lwjgl.system.Checks.check, org.lwjgl.stb.STBTTFontinfo.address, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.stb.STBTruetype.nstbtt_MakeGlyphBitmap
        // Доступ к полям: org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static native void nstbtt_MakeGlyphBitmapSubpixel(long arg0, long arg1, int arg2, int arg3, int arg4, float arg5, float arg6, float arg7, float arg8, int arg9);

    public static void stbtt_MakeGlyphBitmapSubpixel(org.lwjgl.stb.STBTTFontinfo arg0, java.nio.ByteBuffer arg1, int arg2, int arg3, int arg4, float arg5, float arg6, float arg7, float arg8, int arg9) {
        // Байткод инструкций: 28
        // Вызовы методов: org.lwjgl.system.Checks.check, org.lwjgl.stb.STBTTFontinfo.address, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.stb.STBTruetype.nstbtt_MakeGlyphBitmapSubpixel
        // Доступ к полям: org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static native void nstbtt_MakeGlyphBitmapSubpixelPrefilter(long arg0, long arg1, int arg2, int arg3, int arg4, float arg5, float arg6, float arg7, float arg8, int arg9, int arg10, long arg11, long arg12, int arg13);

    public static void stbtt_MakeGlyphBitmapSubpixelPrefilter(org.lwjgl.stb.STBTTFontinfo arg0, java.nio.ByteBuffer arg1, int arg2, int arg3, int arg4, float arg5, float arg6, float arg7, float arg8, int arg9, int arg10, java.nio.FloatBuffer arg11, java.nio.FloatBuffer arg12, int arg13) {
        // Байткод инструкций: 40
        // Вызовы методов: org.lwjgl.system.Checks.check, org.lwjgl.stb.STBTTFontinfo.address, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.stb.STBTruetype.nstbtt_MakeGlyphBitmapSubpixelPrefilter
        // Доступ к полям: org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static native void nstbtt_GetGlyphBitmapBox(long arg0, int arg1, float arg2, float arg3, long arg4, long arg5, long arg6, long arg7);

    public static void stbtt_GetGlyphBitmapBox(org.lwjgl.stb.STBTTFontinfo arg0, int arg1, float arg2, float arg3, java.nio.IntBuffer arg4, java.nio.IntBuffer arg5, java.nio.IntBuffer arg6, java.nio.IntBuffer arg7) {
        // Байткод инструкций: 30
        // Вызовы методов: org.lwjgl.system.Checks.checkSafe, org.lwjgl.stb.STBTTFontinfo.address, org.lwjgl.system.MemoryUtil.memAddressSafe, org.lwjgl.stb.STBTruetype.nstbtt_GetGlyphBitmapBox
        // Доступ к полям: org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static native void nstbtt_GetGlyphBitmapBoxSubpixel(long arg0, int arg1, float arg2, float arg3, float arg4, float arg5, long arg6, long arg7, long arg8, long arg9);

    public static void stbtt_GetGlyphBitmapBoxSubpixel(org.lwjgl.stb.STBTTFontinfo arg0, int arg1, float arg2, float arg3, float arg4, float arg5, java.nio.IntBuffer arg6, java.nio.IntBuffer arg7, java.nio.IntBuffer arg8, java.nio.IntBuffer arg9) {
        // Байткод инструкций: 32
        // Вызовы методов: org.lwjgl.system.Checks.checkSafe, org.lwjgl.stb.STBTTFontinfo.address, org.lwjgl.system.MemoryUtil.memAddressSafe, org.lwjgl.stb.STBTruetype.nstbtt_GetGlyphBitmapBoxSubpixel
        // Доступ к полям: org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static native void nstbtt_Rasterize(long arg0, float arg1, long arg2, int arg3, float arg4, float arg5, float arg6, float arg7, int arg8, int arg9, int arg10, long arg11);

    public static void stbtt_Rasterize(org.lwjgl.stb.STBTTBitmap arg0, float arg1, org.lwjgl.stb.STBTTVertex$Buffer arg2, float arg3, float arg4, float arg5, float arg6, int arg7, int arg8, boolean arg9) {
        // Байткод инструкций: 23
        // Вызовы методов: org.lwjgl.stb.STBTTBitmap.address, org.lwjgl.stb.STBTTVertex$Buffer.address, org.lwjgl.stb.STBTTVertex$Buffer.remaining, org.lwjgl.stb.STBTruetype.nstbtt_Rasterize
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static native void nstbtt_FreeSDF(long arg0, long arg1);

    public static void stbtt_FreeSDF(java.nio.ByteBuffer arg0, long arg1) {
        // Байткод инструкций: 5
        // Вызовы методов: org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.stb.STBTruetype.nstbtt_FreeSDF
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void stbtt_FreeSDF(java.nio.ByteBuffer arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.stb.STBTruetype.nstbtt_FreeSDF
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static native long nstbtt_GetGlyphSDF(long arg0, float arg1, int arg2, int arg3, byte arg4, float arg5, long arg6, long arg7, long arg8, long arg9);

    public static java.nio.ByteBuffer stbtt_GetGlyphSDF(org.lwjgl.stb.STBTTFontinfo arg0, float arg1, int arg2, int arg3, byte arg4, float arg5, java.nio.IntBuffer arg6, java.nio.IntBuffer arg7, java.nio.IntBuffer arg8, java.nio.IntBuffer arg9) {
        // Байткод инструкций: 44
        // Вызовы методов: org.lwjgl.system.Checks.check, org.lwjgl.stb.STBTTFontinfo.address, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.stb.STBTruetype.nstbtt_GetGlyphSDF, java.nio.IntBuffer.position
        // Доступ к полям: org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static native long nstbtt_GetCodepointSDF(long arg0, float arg1, int arg2, int arg3, byte arg4, float arg5, long arg6, long arg7, long arg8, long arg9);

    public static java.nio.ByteBuffer stbtt_GetCodepointSDF(org.lwjgl.stb.STBTTFontinfo arg0, float arg1, int arg2, int arg3, byte arg4, float arg5, java.nio.IntBuffer arg6, java.nio.IntBuffer arg7, java.nio.IntBuffer arg8, java.nio.IntBuffer arg9) {
        // Байткод инструкций: 44
        // Вызовы методов: org.lwjgl.system.Checks.check, org.lwjgl.stb.STBTTFontinfo.address, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.stb.STBTruetype.nstbtt_GetCodepointSDF, java.nio.IntBuffer.position
        // Доступ к полям: org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static native int nstbtt_FindMatchingFont(long arg0, long arg1, int arg2);

    public static int stbtt_FindMatchingFont(java.nio.ByteBuffer arg0, java.nio.ByteBuffer arg1, int arg2) {
        // Байткод инструкций: 12
        // Вызовы методов: org.lwjgl.system.Checks.checkNT1, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.stb.STBTruetype.nstbtt_FindMatchingFont
        // Доступ к полям: org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static int stbtt_FindMatchingFont(java.nio.ByteBuffer arg0, java.lang.CharSequence arg1, int arg2) {
        // Байткод инструкций: 34
        // Вызовы методов: org.lwjgl.system.MemoryStack.stackGet, org.lwjgl.system.MemoryStack.getPointer, org.lwjgl.system.MemoryStack.nUTF8, org.lwjgl.system.MemoryStack.getPointerAddress, org.lwjgl.system.MemoryUtil.memAddress
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static native int nstbtt_CompareUTF8toUTF16_bigendian(long arg0, int arg1, long arg2, int arg3);

    public static boolean stbtt_CompareUTF8toUTF16_bigendian(java.nio.ByteBuffer arg0, java.nio.ByteBuffer arg1) {
        // Байткод инструкций: 16
        // Вызовы методов: org.lwjgl.system.MemoryUtil.memAddress, java.nio.ByteBuffer.remaining, org.lwjgl.stb.STBTruetype.nstbtt_CompareUTF8toUTF16_bigendian
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static native long nstbtt_GetFontNameString(long arg0, long arg1, int arg2, int arg3, int arg4, int arg5);

    public static java.nio.ByteBuffer stbtt_GetFontNameString(org.lwjgl.stb.STBTTFontinfo arg0, int arg1, int arg2, int arg3, int arg4) {
        // Байткод инструкций: 40
        // Вызовы методов: org.lwjgl.system.MemoryStack.stackGet, org.lwjgl.system.MemoryStack.getPointer, org.lwjgl.system.MemoryStack.callocInt, org.lwjgl.stb.STBTTFontinfo.address, org.lwjgl.system.MemoryUtil.memAddress
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static native void nstbtt_GetBakedQuad(long arg0, int arg1, int arg2, int arg3, float[] arg4, float[] arg5, long arg6, int arg7);

    public static void stbtt_GetBakedQuad(org.lwjgl.stb.STBTTBakedChar$Buffer arg0, int arg1, int arg2, int arg3, float[] arg4, float[] arg5, org.lwjgl.stb.STBTTAlignedQuad arg6, boolean arg7) {
        // Байткод инструкций: 32
        // Вызовы методов: org.lwjgl.system.Checks.check, org.lwjgl.stb.STBTTBakedChar$Buffer.address, org.lwjgl.stb.STBTTAlignedQuad.address, org.lwjgl.stb.STBTruetype.nstbtt_GetBakedQuad
        // Доступ к полям: org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static native void nstbtt_GetScaledFontVMetrics(long arg0, int arg1, float arg2, float[] arg3, float[] arg4, float[] arg5);

    public static void stbtt_GetScaledFontVMetrics(java.nio.ByteBuffer arg0, int arg1, float arg2, float[] arg3, float[] arg4, float[] arg5) {
        // Байткод инструкций: 21
        // Вызовы методов: org.lwjgl.system.Checks.check, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.stb.STBTruetype.nstbtt_GetScaledFontVMetrics
        // Доступ к полям: org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static native void nstbtt_GetPackedQuad(long arg0, int arg1, int arg2, int arg3, float[] arg4, float[] arg5, long arg6, int arg7);

    public static void stbtt_GetPackedQuad(org.lwjgl.stb.STBTTPackedchar$Buffer arg0, int arg1, int arg2, int arg3, float[] arg4, float[] arg5, org.lwjgl.stb.STBTTAlignedQuad arg6, boolean arg7) {
        // Байткод инструкций: 32
        // Вызовы методов: org.lwjgl.system.Checks.check, org.lwjgl.stb.STBTTPackedchar$Buffer.address, org.lwjgl.stb.STBTTAlignedQuad.address, org.lwjgl.stb.STBTruetype.nstbtt_GetPackedQuad
        // Доступ к полям: org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static native void nstbtt_GetFontVMetrics(long arg0, int[] arg1, int[] arg2, int[] arg3);

    public static void stbtt_GetFontVMetrics(org.lwjgl.stb.STBTTFontinfo arg0, int[] arg1, int[] arg2, int[] arg3) {
        // Байткод инструкций: 19
        // Вызовы методов: org.lwjgl.system.Checks.checkSafe, org.lwjgl.stb.STBTTFontinfo.address, org.lwjgl.stb.STBTruetype.nstbtt_GetFontVMetrics
        // Доступ к полям: org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static native int nstbtt_GetFontVMetricsOS2(long arg0, int[] arg1, int[] arg2, int[] arg3);

    public static boolean stbtt_GetFontVMetricsOS2(org.lwjgl.stb.STBTTFontinfo arg0, int[] arg1, int[] arg2, int[] arg3) {
        // Байткод инструкций: 25
        // Вызовы методов: org.lwjgl.system.Checks.checkSafe, org.lwjgl.stb.STBTTFontinfo.address, org.lwjgl.stb.STBTruetype.nstbtt_GetFontVMetricsOS2
        // Доступ к полям: org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static native void nstbtt_GetFontBoundingBox(long arg0, int[] arg1, int[] arg2, int[] arg3, int[] arg4);

    public static void stbtt_GetFontBoundingBox(org.lwjgl.stb.STBTTFontinfo arg0, int[] arg1, int[] arg2, int[] arg3, int[] arg4) {
        // Байткод инструкций: 23
        // Вызовы методов: org.lwjgl.system.Checks.check, org.lwjgl.stb.STBTTFontinfo.address, org.lwjgl.stb.STBTruetype.nstbtt_GetFontBoundingBox
        // Доступ к полям: org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static native void nstbtt_GetCodepointHMetrics(long arg0, int arg1, int[] arg2, int[] arg3);

    public static void stbtt_GetCodepointHMetrics(org.lwjgl.stb.STBTTFontinfo arg0, int arg1, int[] arg2, int[] arg3) {
        // Байткод инструкций: 16
        // Вызовы методов: org.lwjgl.system.Checks.checkSafe, org.lwjgl.stb.STBTTFontinfo.address, org.lwjgl.stb.STBTruetype.nstbtt_GetCodepointHMetrics
        // Доступ к полям: org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static native int nstbtt_GetCodepointBox(long arg0, int arg1, int[] arg2, int[] arg3, int[] arg4, int[] arg5);

    public static boolean stbtt_GetCodepointBox(org.lwjgl.stb.STBTTFontinfo arg0, int arg1, int[] arg2, int[] arg3, int[] arg4, int[] arg5) {
        // Байткод инструкций: 30
        // Вызовы методов: org.lwjgl.system.Checks.checkSafe, org.lwjgl.stb.STBTTFontinfo.address, org.lwjgl.stb.STBTruetype.nstbtt_GetCodepointBox
        // Доступ к полям: org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static native void nstbtt_GetGlyphHMetrics(long arg0, int arg1, int[] arg2, int[] arg3);

    public static void stbtt_GetGlyphHMetrics(org.lwjgl.stb.STBTTFontinfo arg0, int arg1, int[] arg2, int[] arg3) {
        // Байткод инструкций: 16
        // Вызовы методов: org.lwjgl.system.Checks.checkSafe, org.lwjgl.stb.STBTTFontinfo.address, org.lwjgl.stb.STBTruetype.nstbtt_GetGlyphHMetrics
        // Доступ к полям: org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static native int nstbtt_GetGlyphBox(long arg0, int arg1, int[] arg2, int[] arg3, int[] arg4, int[] arg5);

    public static boolean stbtt_GetGlyphBox(org.lwjgl.stb.STBTTFontinfo arg0, int arg1, int[] arg2, int[] arg3, int[] arg4, int[] arg5) {
        // Байткод инструкций: 30
        // Вызовы методов: org.lwjgl.system.Checks.checkSafe, org.lwjgl.stb.STBTTFontinfo.address, org.lwjgl.stb.STBTruetype.nstbtt_GetGlyphBox
        // Доступ к полям: org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static native long nstbtt_GetCodepointBitmap(long arg0, float arg1, float arg2, int arg3, int[] arg4, int[] arg5, int[] arg6, int[] arg7);

    public static java.nio.ByteBuffer stbtt_GetCodepointBitmap(org.lwjgl.stb.STBTTFontinfo arg0, float arg1, float arg2, int arg3, int[] arg4, int[] arg5, int[] arg6, int[] arg7) {
        // Байткод инструкций: 36
        // Вызовы методов: org.lwjgl.system.Checks.check, org.lwjgl.system.Checks.checkSafe, org.lwjgl.stb.STBTTFontinfo.address, org.lwjgl.stb.STBTruetype.nstbtt_GetCodepointBitmap, org.lwjgl.system.MemoryUtil.memByteBufferSafe
        // Доступ к полям: org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static native long nstbtt_GetCodepointBitmapSubpixel(long arg0, float arg1, float arg2, float arg3, float arg4, int arg5, int[] arg6, int[] arg7, int[] arg8, int[] arg9);

    public static java.nio.ByteBuffer stbtt_GetCodepointBitmapSubpixel(org.lwjgl.stb.STBTTFontinfo arg0, float arg1, float arg2, float arg3, float arg4, int arg5, int[] arg6, int[] arg7, int[] arg8, int[] arg9) {
        // Байткод инструкций: 38
        // Вызовы методов: org.lwjgl.system.Checks.check, org.lwjgl.system.Checks.checkSafe, org.lwjgl.stb.STBTTFontinfo.address, org.lwjgl.stb.STBTruetype.nstbtt_GetCodepointBitmapSubpixel, org.lwjgl.system.MemoryUtil.memByteBufferSafe
        // Доступ к полям: org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static native void nstbtt_MakeCodepointBitmapSubpixelPrefilter(long arg0, long arg1, int arg2, int arg3, int arg4, float arg5, float arg6, float arg7, float arg8, int arg9, int arg10, float[] arg11, float[] arg12, int arg13);

    public static void stbtt_MakeCodepointBitmapSubpixelPrefilter(org.lwjgl.stb.STBTTFontinfo arg0, java.nio.ByteBuffer arg1, int arg2, int arg3, int arg4, float arg5, float arg6, float arg7, float arg8, int arg9, int arg10, float[] arg11, float[] arg12, int arg13) {
        // Байткод инструкций: 38
        // Вызовы методов: org.lwjgl.system.Checks.check, org.lwjgl.stb.STBTTFontinfo.address, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.stb.STBTruetype.nstbtt_MakeCodepointBitmapSubpixelPrefilter
        // Доступ к полям: org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static native void nstbtt_GetCodepointBitmapBox(long arg0, int arg1, float arg2, float arg3, int[] arg4, int[] arg5, int[] arg6, int[] arg7);

    public static void stbtt_GetCodepointBitmapBox(org.lwjgl.stb.STBTTFontinfo arg0, int arg1, float arg2, float arg3, int[] arg4, int[] arg5, int[] arg6, int[] arg7) {
        // Байткод инструкций: 26
        // Вызовы методов: org.lwjgl.system.Checks.checkSafe, org.lwjgl.stb.STBTTFontinfo.address, org.lwjgl.stb.STBTruetype.nstbtt_GetCodepointBitmapBox
        // Доступ к полям: org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static native void nstbtt_GetCodepointBitmapBoxSubpixel(long arg0, int arg1, float arg2, float arg3, float arg4, float arg5, int[] arg6, int[] arg7, int[] arg8, int[] arg9);

    public static void stbtt_GetCodepointBitmapBoxSubpixel(org.lwjgl.stb.STBTTFontinfo arg0, int arg1, float arg2, float arg3, float arg4, float arg5, int[] arg6, int[] arg7, int[] arg8, int[] arg9) {
        // Байткод инструкций: 28
        // Вызовы методов: org.lwjgl.system.Checks.checkSafe, org.lwjgl.stb.STBTTFontinfo.address, org.lwjgl.stb.STBTruetype.nstbtt_GetCodepointBitmapBoxSubpixel
        // Доступ к полям: org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static native long nstbtt_GetGlyphBitmap(long arg0, float arg1, float arg2, int arg3, int[] arg4, int[] arg5, int[] arg6, int[] arg7);

    public static java.nio.ByteBuffer stbtt_GetGlyphBitmap(org.lwjgl.stb.STBTTFontinfo arg0, float arg1, float arg2, int arg3, int[] arg4, int[] arg5, int[] arg6, int[] arg7) {
        // Байткод инструкций: 36
        // Вызовы методов: org.lwjgl.system.Checks.check, org.lwjgl.system.Checks.checkSafe, org.lwjgl.stb.STBTTFontinfo.address, org.lwjgl.stb.STBTruetype.nstbtt_GetGlyphBitmap, org.lwjgl.system.MemoryUtil.memByteBufferSafe
        // Доступ к полям: org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static native long nstbtt_GetGlyphBitmapSubpixel(long arg0, float arg1, float arg2, float arg3, float arg4, int arg5, int[] arg6, int[] arg7, int[] arg8, int[] arg9);

    public static java.nio.ByteBuffer stbtt_GetGlyphBitmapSubpixel(org.lwjgl.stb.STBTTFontinfo arg0, float arg1, float arg2, float arg3, float arg4, int arg5, int[] arg6, int[] arg7, int[] arg8, int[] arg9) {
        // Байткод инструкций: 38
        // Вызовы методов: org.lwjgl.system.Checks.check, org.lwjgl.system.Checks.checkSafe, org.lwjgl.stb.STBTTFontinfo.address, org.lwjgl.stb.STBTruetype.nstbtt_GetGlyphBitmapSubpixel, org.lwjgl.system.MemoryUtil.memByteBufferSafe
        // Доступ к полям: org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static native void nstbtt_MakeGlyphBitmapSubpixelPrefilter(long arg0, long arg1, int arg2, int arg3, int arg4, float arg5, float arg6, float arg7, float arg8, int arg9, int arg10, float[] arg11, float[] arg12, int arg13);

    public static void stbtt_MakeGlyphBitmapSubpixelPrefilter(org.lwjgl.stb.STBTTFontinfo arg0, java.nio.ByteBuffer arg1, int arg2, int arg3, int arg4, float arg5, float arg6, float arg7, float arg8, int arg9, int arg10, float[] arg11, float[] arg12, int arg13) {
        // Байткод инструкций: 38
        // Вызовы методов: org.lwjgl.system.Checks.check, org.lwjgl.stb.STBTTFontinfo.address, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.stb.STBTruetype.nstbtt_MakeGlyphBitmapSubpixelPrefilter
        // Доступ к полям: org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static native void nstbtt_GetGlyphBitmapBox(long arg0, int arg1, float arg2, float arg3, int[] arg4, int[] arg5, int[] arg6, int[] arg7);

    public static void stbtt_GetGlyphBitmapBox(org.lwjgl.stb.STBTTFontinfo arg0, int arg1, float arg2, float arg3, int[] arg4, int[] arg5, int[] arg6, int[] arg7) {
        // Байткод инструкций: 26
        // Вызовы методов: org.lwjgl.system.Checks.checkSafe, org.lwjgl.stb.STBTTFontinfo.address, org.lwjgl.stb.STBTruetype.nstbtt_GetGlyphBitmapBox
        // Доступ к полям: org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static native void nstbtt_GetGlyphBitmapBoxSubpixel(long arg0, int arg1, float arg2, float arg3, float arg4, float arg5, int[] arg6, int[] arg7, int[] arg8, int[] arg9);

    public static void stbtt_GetGlyphBitmapBoxSubpixel(org.lwjgl.stb.STBTTFontinfo arg0, int arg1, float arg2, float arg3, float arg4, float arg5, int[] arg6, int[] arg7, int[] arg8, int[] arg9) {
        // Байткод инструкций: 28
        // Вызовы методов: org.lwjgl.system.Checks.checkSafe, org.lwjgl.stb.STBTTFontinfo.address, org.lwjgl.stb.STBTruetype.nstbtt_GetGlyphBitmapBoxSubpixel
        // Доступ к полям: org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static native long nstbtt_GetGlyphSDF(long arg0, float arg1, int arg2, int arg3, byte arg4, float arg5, int[] arg6, int[] arg7, int[] arg8, int[] arg9);

    public static java.nio.ByteBuffer stbtt_GetGlyphSDF(org.lwjgl.stb.STBTTFontinfo arg0, float arg1, int arg2, int arg3, byte arg4, float arg5, int[] arg6, int[] arg7, int[] arg8, int[] arg9) {
        // Байткод инструкций: 38
        // Вызовы методов: org.lwjgl.system.Checks.check, org.lwjgl.stb.STBTTFontinfo.address, org.lwjgl.stb.STBTruetype.nstbtt_GetGlyphSDF, org.lwjgl.system.MemoryUtil.memByteBufferSafe
        // Доступ к полям: org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static native long nstbtt_GetCodepointSDF(long arg0, float arg1, int arg2, int arg3, byte arg4, float arg5, int[] arg6, int[] arg7, int[] arg8, int[] arg9);

    public static java.nio.ByteBuffer stbtt_GetCodepointSDF(org.lwjgl.stb.STBTTFontinfo arg0, float arg1, int arg2, int arg3, byte arg4, float arg5, int[] arg6, int[] arg7, int[] arg8, int[] arg9) {
        // Байткод инструкций: 38
        // Вызовы методов: org.lwjgl.system.Checks.check, org.lwjgl.stb.STBTTFontinfo.address, org.lwjgl.stb.STBTruetype.nstbtt_GetCodepointSDF, org.lwjgl.system.MemoryUtil.memByteBufferSafe
        // Доступ к полям: org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
