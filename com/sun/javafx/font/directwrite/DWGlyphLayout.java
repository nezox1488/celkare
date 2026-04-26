package com.sun.javafx.font.directwrite;

// Декомпилировано с демаппингом из: com/sun/javafx/font/directwrite/DWGlyphLayout.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

public class DWGlyphLayout extends com.sun.javafx.text.GlyphLayout {

    // ========== ПОЛЯ ==========
    private static final java.lang.String LOCALE = "en-us";

    // ========== МЕТОДЫ ==========

    public DWGlyphLayout() {
        // Байткод инструкций: 3
        // Вызовы методов: com.sun.javafx.text.GlyphLayout.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected com.sun.javafx.text.TextRun addTextRun(com.sun.javafx.text.PrismTextLayout arg0, char[] arg1, int arg2, int arg3, com.sun.javafx.font.PGFont arg4, com.sun.javafx.scene.text.TextSpan arg5, byte arg6) {
        // Байткод инструкций: 108
        // Строковые константы: "en-us"
        // Вызовы методов: com.sun.javafx.font.directwrite.DWFactory.getDWriteFactory, com.sun.javafx.font.directwrite.IDWriteFactory.CreateTextAnalyzer, com.sun.javafx.text.TextRun.<init>, com.sun.javafx.font.directwrite.OS.NewJFXTextAnalysisSink, com.sun.javafx.font.directwrite.JFXTextAnalysisSink.AddRef и другие...
        // Доступ к полям: com.sun.javafx.font.directwrite.DWRITE_SCRIPT_ANALYSIS.script, com.sun.javafx.font.directwrite.DWRITE_SCRIPT_ANALYSIS.shapes
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void layout(com.sun.javafx.text.TextRun arg0, com.sun.javafx.font.PGFont arg1, com.sun.javafx.font.FontStrike arg2, char[] arg3) {
        // Байткод инструкций: 292
        // Числовые константы: -2147024774, 65535
        // Вызовы методов: com.sun.javafx.font.PGFont.getFontResource, com.sun.javafx.font.directwrite.DWGlyphLayout.getInitialSlot, com.sun.javafx.font.CompositeFontResource.getSlotResource, com.sun.javafx.font.directwrite.DWFontFile.getFontFace, com.sun.javafx.font.directwrite.DWFactory.getDWriteFactory и другие...
        // Доступ к полям: com.sun.javafx.font.directwrite.DWRITE_SCRIPT_ANALYSIS.script, com.sun.javafx.font.directwrite.DWRITE_SCRIPT_ANALYSIS.shapes
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private float[] getPositions(float[] arg0, float[] arg1, int arg2, boolean arg3) {
        // Байткод инструкций: 92
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private int[] getIndices(short[] arg0, int arg1, boolean arg2) {
        // Байткод инструкций: 113
        // Вызовы методов: java.util.Arrays.fill и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private java.lang.String getName(com.sun.javafx.font.directwrite.IDWriteLocalizedStrings arg0) {
        // Байткод инструкций: 28
        // Строковые константы: "en-us"
        // Вызовы методов: com.sun.javafx.font.directwrite.IDWriteLocalizedStrings.FindLocaleName, com.sun.javafx.font.directwrite.IDWriteLocalizedStrings.GetStringLength, com.sun.javafx.font.directwrite.IDWriteLocalizedStrings.GetString, com.sun.javafx.font.directwrite.IDWriteLocalizedStrings.Release
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private com.sun.javafx.font.FontResource checkFontResource(com.sun.javafx.font.FontResource arg0, java.lang.String arg1, java.lang.String arg2) {
        // Байткод инструкций: 40
        // Вызовы методов: com.sun.javafx.font.FontResource.getPSName, java.lang.String.equals, com.sun.javafx.font.FontResource.getFullName, com.sun.javafx.font.FontResource.getFamilyName, com.sun.javafx.font.FontResource.getStyleName
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private int getFontSlot(com.sun.javafx.font.directwrite.IDWriteFontFace arg0, com.sun.javafx.font.CompositeFontResource arg1, java.lang.String arg2, int arg3) {
        // Байткод инструкций: 202
        // Строковые константы: "	**** Failed to map IDWriteFon..."
        // Вызовы методов: com.sun.javafx.font.directwrite.DWFactory.getFontCollection, com.sun.javafx.font.PrismFontFactory.getFontFactory, com.sun.javafx.font.directwrite.IDWriteFontCollection.GetFontFromFontFace, com.sun.javafx.font.directwrite.IDWriteFont.GetFontFamily, com.sun.javafx.font.directwrite.IDWriteFontFamily.GetFamilyNames и другие...
        // Доступ к полям: com.sun.javafx.font.PrismFontFactory.debugFonts, java.lang.System.err
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private void renderShape(char[] arg0, com.sun.javafx.text.TextRun arg1, com.sun.javafx.font.PGFont arg2, int arg3) {
        // Байткод инструкций: 252
        // Строковые константы: "en-us"
        // Числовые константы: 100000.0, 100000.0
        // Вызовы методов: com.sun.javafx.font.PGFont.getFontResource, com.sun.javafx.font.CompositeFontResource.getSlotResource, com.sun.javafx.font.FontResource.getFamilyName, com.sun.javafx.font.FontResource.getFullName, com.sun.javafx.font.FontResource.isBold и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
