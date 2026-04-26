package com.sun.javafx.font.coretext;

// Декомпилировано с демаппингом из: com/sun/javafx/font/coretext/CTFontFile.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

class CTFontFile extends com.sun.javafx.font.PrismFontFile {

    // ========== ПОЛЯ ==========
    private final long cgFontRef;
    private static final com.sun.javafx.font.coretext.CGAffineTransform field148;

    // ========== МЕТОДЫ ==========

    CTFontFile(java.lang.String arg0, java.lang.String arg1, int arg2, boolean arg3, boolean arg4, boolean arg5, boolean arg6) throws java.lang.Exception {
        // Байткод инструкций: 30
        // Вызовы методов: com.sun.javafx.font.PrismFontFile.<init>, com.sun.javafx.font.coretext.CTFontFile.createCGFontForEmbeddedFont, com.sun.javafx.font.coretext.CTFontFile$SelfDisposerRecord.<init>, com.sun.javafx.font.Disposer.addRecord
        // Доступ к полям: com.sun.javafx.font.coretext.CTFontFile.cgFontRef
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static boolean registerFont(java.lang.String arg0) {
        // Байткод инструкций: 44
        // Вызовы методов: com.sun.javafx.font.coretext.OS.kCFAllocatorDefault, com.sun.javafx.font.coretext.OS.CFStringCreate, com.sun.javafx.font.coretext.OS.CFURLCreateWithFileSystemPath, com.sun.javafx.font.coretext.OS.CTFontManagerRegisterFontsForURL, com.sun.javafx.font.coretext.OS.CFRelease
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private long createCGFontForEmbeddedFont() {
        // Байткод инструкций: 41
        // Вызовы методов: com.sun.javafx.font.coretext.CTFontFile.getFileName, com.sun.javafx.font.coretext.OS.CFStringCreate, com.sun.javafx.font.coretext.OS.kCFAllocatorDefault, com.sun.javafx.font.coretext.OS.CFURLCreateWithFileSystemPath, com.sun.javafx.font.coretext.OS.CGDataProviderCreateWithURL
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    long getCGFontRef() {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.javafx.font.coretext.CTFontFile.cgFontRef
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    com.sun.javafx.font.coretext.CGRect getBBox(int arg0, float arg1) {
        // Байткод инструкций: 36
        // Вызовы методов: com.sun.javafx.font.coretext.CTFontFile.getStrike, com.sun.javafx.font.coretext.CTFontStrike.getFontRef, com.sun.javafx.font.coretext.OS.CTFontCreatePathForGlyph, com.sun.javafx.font.coretext.OS.CGPathGetPathBoundingBox, com.sun.javafx.font.coretext.OS.CGPathRelease
        // Доступ к полям: com.sun.javafx.geom.transform.BaseTransform.IDENTITY_TRANSFORM, com.sun.javafx.font.coretext.CTFontFile.tx
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    com.sun.javafx.geom.Path2D getGlyphOutline(int arg0, float arg1) {
        // Байткод инструкций: 36
        // Вызовы методов: com.sun.javafx.font.coretext.CTFontFile.getStrike, com.sun.javafx.font.coretext.CTFontStrike.getFontRef, com.sun.javafx.font.coretext.OS.CTFontCreatePathForGlyph, com.sun.javafx.font.coretext.OS.CGPathApply, com.sun.javafx.font.coretext.OS.CGPathRelease
        // Доступ к полям: com.sun.javafx.geom.transform.BaseTransform.IDENTITY_TRANSFORM, com.sun.javafx.font.coretext.CTFontFile.tx
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected int[] createGlyphBoundingBox(int arg0) {
        // Байткод инструкций: 115
        // Числовые константы: 12.0
        // Вызовы методов: com.sun.javafx.font.coretext.CTFontFile.getStrike, com.sun.javafx.font.coretext.CTFontStrike.getFontRef, com.sun.javafx.font.coretext.CTFontFile.isCFF, com.sun.javafx.font.coretext.CTFontFile.getIndexToLocFormat, com.sun.javafx.font.coretext.OS.CTFontGetBoundingRectForGlyphUsingTables и другие...
        // Доступ к полям: com.sun.javafx.geom.transform.BaseTransform.IDENTITY_TRANSFORM, com.sun.javafx.font.coretext.CGRect.origin, com.sun.javafx.font.coretext.CGPoint.x, com.sun.javafx.font.coretext.CGPoint.y, com.sun.javafx.font.coretext.CGRect.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected com.sun.javafx.font.PrismFontStrike createStrike(float arg0, com.sun.javafx.geom.transform.BaseTransform arg1, int arg2, com.sun.javafx.font.FontStrikeDesc arg3) {
        // Байткод инструкций: 9
        // Вызовы методов: com.sun.javafx.font.coretext.CTFontStrike.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
