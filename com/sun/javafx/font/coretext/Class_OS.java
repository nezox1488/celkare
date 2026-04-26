package com.sun.javafx.font.coretext;

// Декомпилировано с демаппингом из: com/sun/javafx/font/coretext/OS.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

class OS {

    // ========== ПОЛЯ ==========
    static final int kCFURLPOSIXPathStyle = 0;
    static final int kCTFontOrientationDefault = 0;
    static final int kCTFontManagerScopeProcess = 1;
    static final int kCGBitmapByteOrder32Big = 16384;
    static final int kCGBitmapByteOrder32Little = 8192;
    static final int kCGBitmapByteOrder32Host;
    static final int kCGImageAlphaPremultipliedFirst = 2;
    static final int kCGImageAlphaNone = 0;
    static final int kCTWritingDirectionRightToLeft = 1;

    // ========== МЕТОДЫ ==========

    OS() {
        // Байткод инструкций: 3
        // Вызовы методов: java.lang.Object.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static final long CFStringCreate(java.lang.String arg0) {
        // Байткод инструкций: 12
        // Вызовы методов: java.lang.String.toCharArray, com.sun.javafx.font.coretext.OS.kCFAllocatorDefault, com.sun.javafx.font.coretext.OS.CFStringCreateWithCharacters
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    static final native byte[] CGBitmapContextGetData(long arg0, int arg1, int arg2, int arg3);

    static final native void CGRectApplyAffineTransform(com.sun.javafx.font.coretext.CGRect arg0, com.sun.javafx.font.coretext.CGAffineTransform arg1);

    static final native com.sun.javafx.geom.Path2D CGPathApply(long arg0);

    static final native com.sun.javafx.font.coretext.CGRect CGPathGetPathBoundingBox(long arg0);

    static final native long CFStringCreateWithCharacters(long arg0, char[] arg1, long arg2, long arg3);

    static final native java.lang.String CTFontCopyAttributeDisplayName(long arg0);

    static final native void CTFontDrawGlyphs(long arg0, short arg1, double arg2, double arg3, long arg4);

    static final native double CTFontGetAdvancesForGlyphs(long arg0, int arg1, short arg2, com.sun.javafx.font.coretext.CGSize arg3);

    static final native boolean CTFontGetBoundingRectForGlyphUsingTables(long arg0, short arg1, short arg2, int[] arg3);

    static final native int CTRunGetGlyphs(long arg0, int arg1, int arg2, int[] arg3);

    static final native int CTRunGetStringIndices(long arg0, int arg1, int[] arg2);

    static final native int CTRunGetPositions(long arg0, int arg1, float[] arg2);

    static final native long kCFAllocatorDefault();

    static final native long kCFTypeDictionaryKeyCallBacks();

    static final native long kCFTypeDictionaryValueCallBacks();

    static final native long kCTFontAttributeName();

    static final native long kCTParagraphStyleAttributeName();

    static final native long CFArrayGetCount(long arg0);

    static final native long CFArrayGetValueAtIndex(long arg0, long arg1);

    static final native long CFAttributedStringCreate(long arg0, long arg1, long arg2);

    static final native void CFDictionaryAddValue(long arg0, long arg1, long arg2);

    static final native long CFDictionaryCreateMutable(long arg0, long arg1, long arg2, long arg3);

    static final native long CFDictionaryGetValue(long arg0, long arg1);

    static final native void CFRelease(long arg0);

    static final native long CFStringCreateWithCharacters(long arg0, char[] arg1, long arg2);

    static final native long CFURLCreateWithFileSystemPath(long arg0, long arg1, long arg2, boolean arg3);

    static final native long CGBitmapContextCreate(long arg0, long arg1, long arg2, long arg3, long arg4, long arg5, int arg6);

    static final native void CGContextFillRect(long arg0, com.sun.javafx.font.coretext.CGRect arg1);

    static final native void CGContextRelease(long arg0);

    static final native void CGContextSetAllowsFontSmoothing(long arg0, boolean arg1);

    static final native void CGContextSetAllowsAntialiasing(long arg0, boolean arg1);

    static final native void CGContextSetAllowsFontSubpixelPositioning(long arg0, boolean arg1);

    static final native void CGContextSetAllowsFontSubpixelQuantization(long arg0, boolean arg1);

    static final native void CGContextSetRGBFillColor(long arg0, double arg1, double arg2, double arg3, double arg4);

    static final native void CGContextTranslateCTM(long arg0, double arg1, double arg2);

    static final native long CGColorSpaceCreateDeviceGray();

    static final native long CGColorSpaceCreateDeviceRGB();

    static final native void CGColorSpaceRelease(long arg0);

    static final native long CGDataProviderCreateWithURL(long arg0);

    static final native long CGFontCreateWithDataProvider(long arg0);

    static final native void CGPathRelease(long arg0);

    static final native long CTFontCreatePathForGlyph(long arg0, short arg1, com.sun.javafx.font.coretext.CGAffineTransform arg2);

    static final native long CTFontCreateWithGraphicsFont(long arg0, double arg1, com.sun.javafx.font.coretext.CGAffineTransform arg2, long arg3);

    static final native long CTFontCreateWithName(long arg0, double arg1, com.sun.javafx.font.coretext.CGAffineTransform arg2);

    static final native boolean CTFontManagerRegisterFontsForURL(long arg0, int arg1, long arg2);

    static final native long CTLineCreateWithAttributedString(long arg0);

    static final native long CTLineGetGlyphRuns(long arg0);

    static final native long CTLineGetGlyphCount(long arg0);

    static final native double CTLineGetTypographicBounds(long arg0);

    static final native long CTRunGetGlyphCount(long arg0);

    static final native long CTRunGetAttributes(long arg0);

    static final native long CTParagraphStyleCreate(int arg0);

    private static java.lang.Void lambda$static$0() {
        // Байткод инструкций: 4
        // Строковые константы: "javafx_font"
        // Вызовы методов: com.sun.glass.utils.NativeLibLoader.loadLibrary
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
