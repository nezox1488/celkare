package com.sun.javafx.font.directwrite;

// Декомпилировано с демаппингом из: com/sun/javafx/font/directwrite/OS.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

class OS {

    // ========== ПОЛЯ ==========
    static final int S_OK = 0;
    static final int E_NOT_SUFFICIENT_BUFFER = -2147024774;
    static final int COINIT_APARTMENTTHREADED = 2;
    static final int COINIT_DISABLE_OLE1DDE = 4;
    static final int D2D1_FACTORY_TYPE_SINGLE_THREADED = 0;
    static final int D2D1_RENDER_TARGET_TYPE_DEFAULT = 0;
    static final int D2D1_RENDER_TARGET_TYPE_SOFTWARE = 1;
    static final int D2D1_RENDER_TARGET_TYPE_HARDWARE = 2;
    static final int D2D1_RENDER_TARGET_USAGE_NONE = 0;
    static final int D2D1_RENDER_TARGET_USAGE_FORCE_BITMAP_REMOTING = 1;
    static final int D2D1_RENDER_TARGET_USAGE_GDI_COMPATIBLE = 2;
    static final int D2D1_FEATURE_LEVEL_DEFAULT = 0;
    static final int D2D1_ALPHA_MODE_UNKNOWN = 0;
    static final int D2D1_ALPHA_MODE_PREMULTIPLIED = 1;
    static final int D2D1_ALPHA_MODE_STRAIGHT = 2;
    static final int D2D1_ALPHA_MODE_IGNORE = 3;
    static final int DXGI_FORMAT_UNKNOWN = 0;
    static final int DXGI_FORMAT_A8_UNORM = 65;
    static final int DXGI_FORMAT_B8G8R8A8_UNORM = 87;
    static final int D2D1_TEXT_ANTIALIAS_MODE_DEFAULT = 0;
    static final int D2D1_TEXT_ANTIALIAS_MODE_CLEARTYPE = 1;
    static final int D2D1_TEXT_ANTIALIAS_MODE_GRAYSCALE = 2;
    static final int D2D1_TEXT_ANTIALIAS_MODE_ALIASED = 3;
    static final int GUID_WICPixelFormat8bppGray = 1;
    static final int GUID_WICPixelFormat8bppAlpha = 2;
    static final int GUID_WICPixelFormat16bppGray = 3;
    static final int GUID_WICPixelFormat24bppRGB = 4;
    static final int GUID_WICPixelFormat24bppBGR = 5;
    static final int GUID_WICPixelFormat32bppBGR = 6;
    static final int GUID_WICPixelFormat32bppBGRA = 7;
    static final int GUID_WICPixelFormat32bppPBGRA = 8;
    static final int GUID_WICPixelFormat32bppGrayFloat = 9;
    static final int GUID_WICPixelFormat32bppRGBA = 10;
    static final int GUID_WICPixelFormat32bppPRGBA = 11;
    static final int WICBitmapNoCache = 0;
    static final int WICBitmapCacheOnDemand = 1;
    static final int WICBitmapCacheOnLoad = 2;
    static final int WICBitmapLockRead = 1;
    static final int WICBitmapLockWrite = 2;
    static final int DWRITE_FONT_WEIGHT_THIN = 100;
    static final int DWRITE_FONT_WEIGHT_EXTRA_LIGHT = 200;
    static final int DWRITE_FONT_WEIGHT_ULTRA_LIGHT = 200;
    static final int DWRITE_FONT_WEIGHT_LIGHT = 300;
    static final int DWRITE_FONT_WEIGHT_SEMI_LIGHT = 350;
    static final int DWRITE_FONT_WEIGHT_NORMAL = 400;
    static final int DWRITE_FONT_WEIGHT_REGULAR = 400;
    static final int DWRITE_FONT_WEIGHT_MEDIUM = 500;
    static final int DWRITE_FONT_WEIGHT_DEMI_BOLD = 600;
    static final int DWRITE_FONT_WEIGHT_SEMI_BOLD = 600;
    static final int DWRITE_FONT_WEIGHT_BOLD = 700;
    static final int DWRITE_FONT_WEIGHT_EXTRA_BOLD = 800;
    static final int DWRITE_FONT_WEIGHT_ULTRA_BOLD = 800;
    static final int DWRITE_FONT_WEIGHT_BLACK = 900;
    static final int DWRITE_FONT_WEIGHT_HEAVY = 900;
    static final int DWRITE_FONT_WEIGHT_EXTRA_BLACK = 950;
    static final int DWRITE_FONT_WEIGHT_ULTRA_BLACK = 950;
    static final int DWRITE_FONT_STRETCH_UNDEFINED = 0;
    static final int DWRITE_FONT_STRETCH_ULTRA_CONDENSED = 1;
    static final int DWRITE_FONT_STRETCH_EXTRA_CONDENSED = 2;
    static final int DWRITE_FONT_STRETCH_CONDENSED = 3;
    static final int DWRITE_FONT_STRETCH_SEMI_CONDENSED = 4;
    static final int DWRITE_FONT_STRETCH_NORMAL = 5;
    static final int DWRITE_FONT_STRETCH_MEDIUM = 5;
    static final int DWRITE_FONT_STRETCH_SEMI_EXPANDED = 6;
    static final int DWRITE_FONT_STRETCH_EXPANDED = 7;
    static final int DWRITE_FONT_STRETCH_EXTRA_EXPANDED = 8;
    static final int DWRITE_FONT_STRETCH_ULTRA_EXPANDED = 9;
    static final int DWRITE_FONT_STYLE_NORMAL = 0;
    static final int DWRITE_FONT_STYLE_OBLIQUE = 1;
    static final int DWRITE_FONT_STYLE_ITALIC = 2;
    static final int DWRITE_TEXTURE_ALIASED_1x1 = 0;
    static final int DWRITE_TEXTURE_CLEARTYPE_3x1 = 1;
    static final int DWRITE_RENDERING_MODE_DEFAULT = 0;
    static final int DWRITE_RENDERING_MODE_ALIASED = 1;
    static final int DWRITE_RENDERING_MODE_GDI_CLASSIC = 2;
    static final int DWRITE_RENDERING_MODE_GDI_NATURAL = 3;
    static final int DWRITE_RENDERING_MODE_NATURAL = 4;
    static final int DWRITE_RENDERING_MODE_NATURAL_SYMMETRIC = 5;
    static final int DWRITE_RENDERING_MODE_OUTLINE = 6;
    static final int DWRITE_RENDERING_MODE_CLEARTYPE_GDI_CLASSIC = 2;
    static final int DWRITE_RENDERING_MODE_CLEARTYPE_GDI_NATURAL = 3;
    static final int DWRITE_RENDERING_MODE_CLEARTYPE_NATURAL = 4;
    static final int DWRITE_RENDERING_MODE_CLEARTYPE_NATURAL_SYMMETRIC = 5;
    static final int DWRITE_MEASURING_MODE_NATURAL = 0;
    static final int DWRITE_MEASURING_MODE_GDI_CLASSIC = 1;
    static final int DWRITE_MEASURING_MODE_GDI_NATURAL = 2;
    static final int DWRITE_FACTORY_TYPE_SHARED = 0;
    static final int DWRITE_READING_DIRECTION_LEFT_TO_RIGHT = 0;
    static final int DWRITE_READING_DIRECTION_RIGHT_TO_LEFT = 1;
    static final int DWRITE_FONT_SIMULATIONS_NONE = 0;
    static final int DWRITE_FONT_SIMULATIONS_BOLD = 1;
    static final int DWRITE_FONT_SIMULATIONS_OBLIQUE = 2;
    static final int DWRITE_INFORMATIONAL_STRING_NONE = 0;
    static final int DWRITE_INFORMATIONAL_STRING_COPYRIGHT_NOTICE = 1;
    static final int DWRITE_INFORMATIONAL_STRING_VERSION_STRINGS = 2;
    static final int DWRITE_INFORMATIONAL_STRING_TRADEMARK = 3;
    static final int DWRITE_INFORMATIONAL_STRING_MANUFACTURER = 4;
    static final int DWRITE_INFORMATIONAL_STRING_DESIGNER = 5;
    static final int DWRITE_INFORMATIONAL_STRING_DESIGNER_URL = 6;
    static final int DWRITE_INFORMATIONAL_STRING_DESCRIPTION = 7;
    static final int DWRITE_INFORMATIONAL_STRING_FONT_VENDOR_URL = 8;
    static final int DWRITE_INFORMATIONAL_STRING_LICENSE_DESCRIPTION = 9;
    static final int DWRITE_INFORMATIONAL_STRING_LICENSE_INFO_URL = 10;
    static final int DWRITE_INFORMATIONAL_STRING_WIN32_FAMILY_NAMES = 11;
    static final int DWRITE_INFORMATIONAL_STRING_WIN32_SUBFAMILY_NAMES = 12;
    static final int DWRITE_INFORMATIONAL_STRING_PREFERRED_FAMILY_NAMES = 13;
    static final int DWRITE_INFORMATIONAL_STRING_PREFERRED_SUBFAMILY_NAMES = 14;
    static final int DWRITE_INFORMATIONAL_STRING_SAMPLE_TEXT = 15;
    static final int DWRITE_INFORMATIONAL_STRING_FULL_NAME = 16;
    static final int DWRITE_INFORMATIONAL_STRING_POSTSCRIPT_NAME = 17;
    static final int DWRITE_INFORMATIONAL_STRING_POSTSCRIPT_CID_NAME = 18;

    // ========== МЕТОДЫ ==========

    OS() {
        // Байткод инструкций: 3
        // Вызовы методов: java.lang.Object.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static final native long _DWriteCreateFactory(int arg0);

    static final com.sun.javafx.font.directwrite.IDWriteFactory DWriteCreateFactory(int arg0) {
        // Байткод инструкций: 16
        // Вызовы методов: com.sun.javafx.font.directwrite.OS._DWriteCreateFactory, com.sun.javafx.font.directwrite.IDWriteFactory.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static final native long _D2D1CreateFactory(int arg0);

    static final com.sun.javafx.font.directwrite.ID2D1Factory D2D1CreateFactory(int arg0) {
        // Байткод инструкций: 16
        // Вызовы методов: com.sun.javafx.font.directwrite.OS._D2D1CreateFactory, com.sun.javafx.font.directwrite.ID2D1Factory.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static final native long _WICCreateImagingFactory();

    static final com.sun.javafx.font.directwrite.IWICImagingFactory WICCreateImagingFactory() {
        // Байткод инструкций: 15
        // Вызовы методов: com.sun.javafx.font.directwrite.OS._WICCreateImagingFactory, com.sun.javafx.font.directwrite.IWICImagingFactory.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static final native boolean CoInitializeEx(int arg0);

    static final native void CoUninitialize();

    private static final native long _NewJFXTextAnalysisSink(char[] arg0, int arg1, int arg2, char[] arg3, int arg4, long arg5);

    static final com.sun.javafx.font.directwrite.JFXTextAnalysisSink NewJFXTextAnalysisSink(char[] arg0, int arg1, int arg2, java.lang.String arg3, int arg4) {
        // Байткод инструкций: 23
        // Вызовы методов: java.lang.String.toCharArray, com.sun.javafx.font.directwrite.OS._NewJFXTextAnalysisSink, com.sun.javafx.font.directwrite.JFXTextAnalysisSink.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static final native long _NewJFXTextRenderer();

    static final com.sun.javafx.font.directwrite.JFXTextRenderer NewJFXTextRenderer() {
        // Байткод инструкций: 15
        // Вызовы методов: com.sun.javafx.font.directwrite.OS._NewJFXTextRenderer, com.sun.javafx.font.directwrite.JFXTextRenderer.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static final native boolean Next(long arg0);

    static final native int GetStart(long arg0);

    static final native int GetLength(long arg0);

    static final native com.sun.javafx.font.directwrite.DWRITE_SCRIPT_ANALYSIS GetAnalysis(long arg0);

    static final native boolean JFXTextRendererNext(long arg0);

    static final native int JFXTextRendererGetStart(long arg0);

    static final native int JFXTextRendererGetLength(long arg0);

    static final native int JFXTextRendererGetGlyphCount(long arg0);

    static final native int JFXTextRendererGetTotalGlyphCount(long arg0);

    static final native long JFXTextRendererGetFontFace(long arg0);

    static final native int JFXTextRendererGetGlyphIndices(long arg0, int[] arg1, int arg2, int arg3);

    static final native int JFXTextRendererGetGlyphAdvances(long arg0, float[] arg1, int arg2);

    static final native int JFXTextRendererGetGlyphOffsets(long arg0, float[] arg1, int arg2);

    static final native int JFXTextRendererGetClusterMap(long arg0, short[] arg1, int arg2, int arg3);

    static final native com.sun.javafx.font.directwrite.DWRITE_GLYPH_METRICS GetDesignGlyphMetrics(long arg0, short arg1, boolean arg2);

    static final native com.sun.javafx.geom.Path2D GetGlyphRunOutline(long arg0, float arg1, short arg2, boolean arg3);

    static final native long CreateFontFace(long arg0);

    static final native long GetFaceNames(long arg0);

    static final native long GetFontFamily(long arg0);

    static final native int GetStretch(long arg0);

    static final native int GetStyle(long arg0);

    static final native int GetWeight(long arg0);

    static final native long GetInformationalStrings(long arg0, int arg1);

    static final native int GetSimulations(long arg0);

    static final native int GetFontCount(long arg0);

    static final native long GetFont(long arg0, int arg1);

    static final native int Analyze(long arg0, boolean[] arg1, int[] arg2, int[] arg3, int[] arg4);

    static final native char[] GetString(long arg0, int arg1, int arg2);

    static final native int GetStringLength(long arg0, int arg1);

    static final native int FindLocaleName(long arg0, char[] arg1);

    static final native long GetFamilyNames(long arg0);

    static final native long GetFirstMatchingFont(long arg0, int arg1, int arg2, int arg3);

    static final native int GetFontFamilyCount(long arg0);

    static final native long GetFontFamily(long arg0, int arg1);

    static final native int FindFamilyName(long arg0, char[] arg1);

    static final native long GetFontFromFontFace(long arg0, long arg1);

    static final native byte[] CreateAlphaTexture(long arg0, int arg1, com.sun.javafx.font.directwrite.RECT arg2);

    static final native com.sun.javafx.font.directwrite.RECT GetAlphaTextureBounds(long arg0, int arg1);

    static final native long GetSystemFontCollection(long arg0, boolean arg1);

    static final native long CreateGlyphRunAnalysis(long arg0, com.sun.javafx.font.directwrite.DWRITE_GLYPH_RUN arg1, float arg2, com.sun.javafx.font.directwrite.DWRITE_MATRIX arg3, int arg4, int arg5, float arg6, float arg7);

    static final native long CreateTextAnalyzer(long arg0);

    static final native long CreateTextFormat(long arg0, char[] arg1, long arg2, int arg3, int arg4, int arg5, float arg6, char[] arg7);

    static final native long CreateTextLayout(long arg0, char[] arg1, int arg2, int arg3, long arg4, float arg5, float arg6);

    static final native long CreateFontFileReference(long arg0, char[] arg1);

    static final native long CreateFontFace(long arg0, int arg1, long arg2, int arg3, int arg4);

    static final native int AddRef(long arg0);

    static final native int Release(long arg0);

    static final native int AnalyzeScript(long arg0, long arg1, int arg2, int arg3, long arg4);

    static final native int GetGlyphs(long arg0, char[] arg1, int arg2, int arg3, long arg4, boolean arg5, boolean arg6, com.sun.javafx.font.directwrite.DWRITE_SCRIPT_ANALYSIS arg7, char[] arg8, long arg9, long[] arg10, int[] arg11, int arg12, int arg13, short[] arg14, short[] arg15, short[] arg16, short[] arg17, int[] arg18);

    static final native int GetGlyphPlacements(long arg0, char[] arg1, short[] arg2, short[] arg3, int arg4, int arg5, short[] arg6, short[] arg7, int arg8, long arg9, float arg10, boolean arg11, boolean arg12, com.sun.javafx.font.directwrite.DWRITE_SCRIPT_ANALYSIS arg13, char[] arg14, long[] arg15, int[] arg16, int arg17, float[] arg18, float[] arg19);

    static final native int Draw(long arg0, long arg1, long arg2, float arg3, float arg4);

    static final native long CreateBitmap(long arg0, int arg1, int arg2, int arg3, int arg4);

    static final native long Lock(long arg0, int arg1, int arg2, int arg3, int arg4, int arg5);

    static final native byte[] GetDataPointer(long arg0);

    static final native int GetStride(long arg0);

    static final native long CreateWicBitmapRenderTarget(long arg0, long arg1, com.sun.javafx.font.directwrite.D2D1_RENDER_TARGET_PROPERTIES arg2);

    static final native void BeginDraw(long arg0);

    static final native int EndDraw(long arg0);

    static final native void Clear(long arg0, com.sun.javafx.font.directwrite.D2D1_COLOR_F arg1);

    static final native void SetTextAntialiasMode(long arg0, int arg1);

    static final native void SetTransform(long arg0, com.sun.javafx.font.directwrite.D2D1_MATRIX_3X2_F arg1);

    static final native void DrawGlyphRun(long arg0, com.sun.javafx.font.directwrite.D2D1_POINT_2F arg1, com.sun.javafx.font.directwrite.DWRITE_GLYPH_RUN arg2, long arg3, int arg4);

    static final native long CreateSolidColorBrush(long arg0, com.sun.javafx.font.directwrite.D2D1_COLOR_F arg1);

    private static java.lang.Void lambda$static$0() {
        // Байткод инструкций: 4
        // Строковые константы: "javafx_font"
        // Вызовы методов: com.sun.glass.utils.NativeLibLoader.loadLibrary
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
