package com.sun.javafx.font.freetype;

// Декомпилировано с демаппингом из: com/sun/javafx/font/freetype/OSPango.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

class OSPango {

    // ========== ПОЛЯ ==========
    static final int PANGO_SCALE = 1024;
    static final int PANGO_STRETCH_ULTRA_CONDENSED = 0;
    static final int PANGO_STRETCH_EXTRA_CONDENSED = 1;
    static final int PANGO_STRETCH_CONDENSED = 2;
    static final int PANGO_STRETCH_SEMI_CONDENSED = 3;
    static final int PANGO_STRETCH_NORMAL = 4;
    static final int PANGO_STRETCH_SEMI_EXPANDED = 5;
    static final int PANGO_STRETCH_EXPANDED = 6;
    static final int PANGO_STRETCH_EXTRA_EXPANDED = 7;
    static final int PANGO_STRETCH_ULTRA_EXPANDED = 8;
    static final int PANGO_STYLE_ITALIC = 2;
    static final int PANGO_STYLE_NORMAL = 0;
    static final int PANGO_STYLE_OBLIQUE = 1;
    static final int PANGO_WEIGHT_BOLD = 700;
    static final int PANGO_WEIGHT_NORMAL = 400;
    static final int PANGO_DIRECTION_RTL = 1;

    // ========== МЕТОДЫ ==========

    OSPango() {
        // Байткод инструкций: 3
        // Вызовы методов: java.lang.Object.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static final native void pango_context_set_base_dir(long arg0, int arg1);

    static final native long pango_ft2_font_map_new();

    static final native long pango_font_map_create_context(long arg0);

    static final native long pango_font_describe(long arg0);

    static final native long pango_font_description_new();

    static final native void pango_font_description_free(long arg0);

    static final native java.lang.String pango_font_description_get_family(long arg0);

    static final native int pango_font_description_get_stretch(long arg0);

    static final native int pango_font_description_get_style(long arg0);

    static final native int pango_font_description_get_weight(long arg0);

    static final native void pango_font_description_set_family(long arg0, java.lang.String arg1);

    static final native void pango_font_description_set_absolute_size(long arg0, double arg1);

    static final native void pango_font_description_set_stretch(long arg0, int arg1);

    static final native void pango_font_description_set_style(long arg0, int arg1);

    static final native void pango_font_description_set_weight(long arg0, int arg1);

    static final native long pango_attr_list_new();

    static final native long pango_attr_font_desc_new(long arg0);

    static final native long pango_attr_fallback_new(boolean arg0);

    static final native void pango_attr_list_unref(long arg0);

    static final native void pango_attr_list_insert(long arg0, long arg1);

    static final native long pango_itemize(long arg0, long arg1, int arg2, int arg3, long arg4, long arg5);

    static final native com.sun.javafx.font.freetype.PangoGlyphString pango_shape(long arg0, long arg1);

    static final native void pango_item_free(long arg0);

    static final native long g_utf8_offset_to_pointer(long arg0, long arg1);

    static final native long g_utf8_pointer_to_offset(long arg0, long arg1);

    static final native long g_utf8_strlen(long arg0, long arg1);

    static final native long g_utf16_to_utf8(char[] arg0);

    static final native void g_free(long arg0);

    static final native int g_list_length(long arg0);

    static final native long g_list_nth_data(long arg0, int arg1);

    static final native void g_list_free(long arg0);

    static final native void g_object_unref(long arg0);

    static final native boolean FcConfigAppFontAddFile(long arg0, java.lang.String arg1);

    private static java.lang.Void lambda$static$0() {
        // Байткод инструкций: 4
        // Строковые константы: "javafx_font_pango"
        // Вызовы методов: com.sun.glass.utils.NativeLibLoader.loadLibrary
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
