package com.sun.javafx.font.freetype;

// Декомпилировано с демаппингом из: com/sun/javafx/font/freetype/OSFreetype.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

class OSFreetype {

    // ========== ПОЛЯ ==========
    static final int FT_FACE_FLAG_SCALABLE = 1;
    static final int FT_FACE_FLAG_FIXED_SIZES = 2;
    static final int FT_FACE_FLAG_FIXED_WIDTH = 4;
    static final int FT_FACE_FLAG_SFNT = 8;
    static final int FT_FACE_FLAG_HORIZONTAL = 16;
    static final int FT_FACE_FLAG_VERTICAL = 32;
    static final int FT_FACE_FLAG_KERNING = 64;
    static final int FT_FACE_FLAG_FAST_GLYPHS = 128;
    static final int FT_FACE_FLAG_MULTIPLE_MASTERS = 256;
    static final int FT_FACE_FLAG_GLYPH_NAMES = 512;
    static final int FT_FACE_FLAG_EXTERNAL_STREAM = 1024;
    static final int FT_FACE_FLAG_HINTER = 2048;
    static final int FT_FACE_FLAG_CID_KEYED = 4096;
    static final int FT_FACE_FLAG_TRICKY = 8192;
    static final int FT_STYLE_FLAG_ITALIC = 1;
    static final int FT_STYLE_FLAG_BOLD = 2;
    static final int FT_RENDER_MODE_NORMAL = 0;
    static final int FT_RENDER_MODE_LIGHT = 1;
    static final int FT_RENDER_MODE_MONO = 2;
    static final int FT_RENDER_MODE_LCD = 3;
    static final int FT_RENDER_MODE_LCD_V = 4;
    static final int FT_PIXEL_MODE_NONE = 0;
    static final int FT_PIXEL_MODE_MONO = 1;
    static final int FT_PIXEL_MODE_GRAY = 2;
    static final int FT_PIXEL_MODE_GRAY2 = 3;
    static final int FT_PIXEL_MODE_GRAY4 = 4;
    static final int FT_PIXEL_MODE_LCD = 5;
    static final int FT_PIXEL_MODE_LCD_V = 6;
    static final int FT_LOAD_DEFAULT = 0;
    static final int FT_LOAD_NO_SCALE = 1;
    static final int FT_LOAD_NO_HINTING = 2;
    static final int FT_LOAD_RENDER = 4;
    static final int FT_LOAD_NO_BITMAP = 8;
    static final int FT_LOAD_VERTICAL_LAYOUT = 16;
    static final int FT_LOAD_FORCE_AUTOHINT = 32;
    static final int FT_LOAD_CROP_BITMAP = 64;
    static final int FT_LOAD_PEDANTIC = 128;
    static final int FT_LOAD_IGNORE_GLOBAL_ADVANCE_WIDTH = 512;
    static final int FT_LOAD_NO_RECURSE = 1024;
    static final int FT_LOAD_IGNORE_TRANSFORM = 2048;
    static final int FT_LOAD_MONOCHROME = 4096;
    static final int FT_LOAD_LINEAR_DESIGN = 8192;
    static final int FT_LOAD_NO_AUTOHINT = 32768;
    static final int FT_LOAD_TARGET_NORMAL = 0;
    static final int FT_LOAD_TARGET_LIGHT = 65536;
    static final int FT_LOAD_TARGET_MONO = 131072;
    static final int FT_LOAD_TARGET_LCD = 196608;
    static final int FT_LOAD_TARGET_LCD_V = 262144;
    static final int FT_LCD_FILTER_NONE = 0;
    static final int FT_LCD_FILTER_DEFAULT = 1;
    static final int FT_LCD_FILTER_LIGHT = 2;
    static final int FT_LCD_FILTER_LEGACY = 16;

    // ========== МЕТОДЫ ==========

    OSFreetype() {
        // Байткод инструкций: 3
        // Вызовы методов: java.lang.Object.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static final int FT_LOAD_TARGET_MODE(int arg0) {
        // Байткод инструкций: 6
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    static final native com.sun.javafx.geom.Path2D FT_Outline_Decompose(long arg0);

    static final native int FT_Init_FreeType(long[] arg0);

    static final native int FT_Done_FreeType(long arg0);

    static final native void FT_Library_Version(long arg0, int[] arg1, int[] arg2, int[] arg3);

    static final native int FT_Library_SetLcdFilter(long arg0, int arg1);

    static final native int FT_New_Face(long arg0, byte[] arg1, long arg2, long[] arg3);

    static final native int FT_Done_Face(long arg0);

    static final native int FT_Get_Char_Index(long arg0, long arg1);

    static final native int FT_Set_Char_Size(long arg0, long arg1, long arg2, int arg3, int arg4);

    static final native int FT_Load_Glyph(long arg0, int arg1, int arg2);

    static final native void FT_Set_Transform(long arg0, com.sun.javafx.font.freetype.FT_Matrix arg1, long arg2, long arg3);

    static final native com.sun.javafx.font.freetype.FT_GlyphSlotRec getGlyphSlot(long arg0);

    static final native byte[] getBitmapData(long arg0);

    static final native boolean isPangoEnabled();

    static final native boolean isHarfbuzzEnabled();

    private static java.lang.Void lambda$static$0() {
        // Байткод инструкций: 4
        // Строковые константы: "javafx_font_freetype"
        // Вызовы методов: com.sun.glass.utils.NativeLibLoader.loadLibrary
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
