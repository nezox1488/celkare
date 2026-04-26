package com.sun.javafx.font.directwrite;

// Декомпилировано с демаппингом из: com/sun/javafx/font/directwrite/DWFactory.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

public class DWFactory extends com.sun.javafx.font.PrismFontFactory {

    // ========== ПОЛЯ ==========
    private static com.sun.javafx.font.directwrite.IDWriteFactory DWRITE_FACTORY;
    private static com.sun.javafx.font.directwrite.IDWriteFontCollection FONT_COLLECTION;
    private static com.sun.javafx.font.directwrite.IWICImagingFactory WIC_FACTORY;
    private static com.sun.javafx.font.directwrite.ID2D1Factory D2D_FACTORY;
    private static java.lang.Thread d2dThread;

    // ========== МЕТОДЫ ==========

    public static com.sun.javafx.font.PrismFontFactory getFactory() {
        // Байткод инструкций: 9
        // Вызовы методов: com.sun.javafx.font.directwrite.DWFactory.getDWriteFactory, com.sun.javafx.font.directwrite.DWFactory.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private DWFactory() {
        // Байткод инструкций: 3
        // Вызовы методов: com.sun.javafx.font.PrismFontFactory.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected com.sun.javafx.font.PrismFontFile createFontFile(java.lang.String arg0, java.lang.String arg1, int arg2, boolean arg3, boolean arg4, boolean arg5, boolean arg6) throws java.lang.Exception {
        // Байткод инструкций: 11
        // Вызовы методов: com.sun.javafx.font.directwrite.DWFontFile.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.sun.javafx.text.GlyphLayout createGlyphLayout() {
        // Байткод инструкций: 4
        // Вызовы методов: com.sun.javafx.font.directwrite.DWGlyphLayout.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected boolean registerEmbeddedFont(java.lang.String arg0) {
        // Байткод инструкций: 42
        // Вызовы методов: com.sun.javafx.font.directwrite.DWFactory.getDWriteFactory, com.sun.javafx.font.directwrite.IDWriteFactory.CreateFontFileReference, com.sun.javafx.font.directwrite.IDWriteFontFile.Analyze, com.sun.javafx.font.directwrite.IDWriteFontFile.Release
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    static com.sun.javafx.font.directwrite.IDWriteFactory getDWriteFactory() {
        // Байткод инструкций: 8
        // Вызовы методов: com.sun.javafx.font.directwrite.OS.DWriteCreateFactory
        // Доступ к полям: com.sun.javafx.font.directwrite.DWFactory.DWRITE_FACTORY
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static com.sun.javafx.font.directwrite.IDWriteFontCollection getFontCollection() {
        // Байткод инструкций: 9
        // Вызовы методов: com.sun.javafx.font.directwrite.DWFactory.getDWriteFactory, com.sun.javafx.font.directwrite.IDWriteFactory.GetSystemFontCollection
        // Доступ к полям: com.sun.javafx.font.directwrite.DWFactory.FONT_COLLECTION
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static void checkThread() {
        // Байткод инструкций: 19
        // Вызовы методов: java.lang.Thread.currentThread, java.lang.Thread.getName, java.lang.IllegalStateException.<init>
        // Доступ к полям: com.sun.javafx.font.directwrite.DWFactory.d2dThread
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static synchronized com.sun.javafx.font.directwrite.IWICImagingFactory getWICFactory() {
        // Байткод инструкций: 22
        // Вызовы методов: com.sun.javafx.font.directwrite.DWFactory.checkThread, com.sun.javafx.font.directwrite.OS.CoInitializeEx, com.sun.javafx.font.directwrite.OS.WICCreateImagingFactory, com.sun.prism.GraphicsPipeline.getPipeline, com.sun.prism.GraphicsPipeline.addDisposeHook
        // Доступ к полям: com.sun.javafx.font.directwrite.DWFactory.WIC_FACTORY
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static synchronized com.sun.javafx.font.directwrite.ID2D1Factory getD2DFactory() {
        // Байткод инструкций: 9
        // Вызовы методов: com.sun.javafx.font.directwrite.DWFactory.checkThread, com.sun.javafx.font.directwrite.OS.D2D1CreateFactory
        // Доступ к полям: com.sun.javafx.font.directwrite.DWFactory.D2D_FACTORY
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static void lambda$getWICFactory$0() {
        // Байткод инструкций: 8
        // Вызовы методов: com.sun.javafx.font.directwrite.DWFactory.checkThread, com.sun.javafx.font.directwrite.IWICImagingFactory.Release, com.sun.javafx.font.directwrite.OS.CoUninitialize
        // Доступ к полям: com.sun.javafx.font.directwrite.DWFactory.WIC_FACTORY
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
