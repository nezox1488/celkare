package com.sun.javafx.font;

// Декомпилировано с демаппингом из: com/sun/javafx/font/FallbackResource.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

class FallbackResource implements com.sun.javafx.font.CompositeFontResource {

    // ========== ПОЛЯ ==========
    private java.util.ArrayList linkedFontFiles;
    private java.util.ArrayList linkedFontNames;
    private com.sun.javafx.font.FontResource[] fallbacks;
    private com.sun.javafx.font.FontResource[] nativeFallbacks;
    private boolean isBold;
    private boolean isItalic;
    private int aaMode;
    private com.sun.javafx.font.CompositeGlyphMapper mapper;
    java.util.Map strikeMap;
    static com.sun.javafx.font.FallbackResource[] greyFallBackResource;
    static com.sun.javafx.font.FallbackResource[] lcdFallBackResource;

    // ========== МЕТОДЫ ==========

    public java.util.Map getStrikeMap() {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.javafx.font.FallbackResource.strikeMap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    FallbackResource(boolean arg0, boolean arg1, int arg2) {
        // Байткод инструкций: 17
        // Вызовы методов: java.lang.Object.<init>, java.util.concurrent.ConcurrentHashMap.<init>
        // Доступ к полям: com.sun.javafx.font.FallbackResource.strikeMap, com.sun.javafx.font.FallbackResource.isBold, com.sun.javafx.font.FallbackResource.isItalic, com.sun.javafx.font.FallbackResource.aaMode
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static com.sun.javafx.font.FallbackResource getFallbackResource(boolean arg0, boolean arg1, int arg2) {
        // Байткод инструкций: 40
        // Вызовы методов: com.sun.javafx.font.FallbackResource.<init>
        // Доступ к полям: com.sun.javafx.font.FallbackResource.greyFallBackResource, com.sun.javafx.font.FallbackResource.lcdFallBackResource
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int getDefaultAAMode() {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.javafx.font.FallbackResource.aaMode
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private java.lang.String throwException() {
        // Байткод инструкций: 5
        // Строковые константы: "Not supported"
        // Вызовы методов: java.lang.UnsupportedOperationException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String getFullName() {
        // Байткод инструкций: 3
        // Вызовы методов: com.sun.javafx.font.FallbackResource.throwException
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String getPSName() {
        // Байткод инструкций: 3
        // Вызовы методов: com.sun.javafx.font.FallbackResource.throwException
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String getFamilyName() {
        // Байткод инструкций: 3
        // Вызовы методов: com.sun.javafx.font.FallbackResource.throwException
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String getStyleName() {
        // Байткод инструкций: 3
        // Вызовы методов: com.sun.javafx.font.FallbackResource.throwException
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String getLocaleFullName() {
        // Байткод инструкций: 3
        // Вызовы методов: com.sun.javafx.font.FallbackResource.throwException
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String getLocaleFamilyName() {
        // Байткод инструкций: 3
        // Вызовы методов: com.sun.javafx.font.FallbackResource.throwException
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String getLocaleStyleName() {
        // Байткод инструкций: 3
        // Вызовы методов: com.sun.javafx.font.FallbackResource.throwException
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean isBold() {
        // Байткод инструкций: 5
        // Строковые константы: "Not supported"
        // Вызовы методов: java.lang.UnsupportedOperationException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean isItalic() {
        // Байткод инструкций: 5
        // Строковые константы: "Not supported"
        // Вызовы методов: java.lang.UnsupportedOperationException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public int getFeatures() {
        // Байткод инструкций: 5
        // Строковые константы: "Not supported"
        // Вызовы методов: java.lang.UnsupportedOperationException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public java.lang.String getFileName() {
        // Байткод инструкций: 3
        // Вызовы методов: com.sun.javafx.font.FallbackResource.throwException
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object getPeer() {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void setPeer(java.lang.Object arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: com.sun.javafx.font.FallbackResource.throwException
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean isEmbeddedFont() {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public com.sun.javafx.font.CharToGlyphMapper getGlyphMapper() {
        // Байткод инструкций: 13
        // Вызовы методов: com.sun.javafx.font.CompositeGlyphMapper.<init>
        // Доступ к полям: com.sun.javafx.font.FallbackResource.mapper
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int getSlotForFont(java.lang.String arg0) {
        // Байткод инструкций: 126
        // Строковые константы: "	Too many font fallbacks!"
        // Вызовы методов: com.sun.javafx.font.FallbackResource.getLinkedFonts, java.util.ArrayList.iterator, java.util.Iterator.hasNext, java.util.Iterator.next, java.lang.String.equalsIgnoreCase и другие...
        // Доступ к полям: com.sun.javafx.font.FallbackResource.linkedFontNames, com.sun.javafx.font.FallbackResource.nativeFallbacks, com.sun.javafx.font.PrismFontFactory.debugFonts, java.lang.System.err
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private void getLinkedFonts() {
        // Байткод инструкций: 61
        // Строковые константы: "sans", "Arial Unicode MS", "Tahoma"
        // Вызовы методов: com.sun.javafx.font.FontConfigManager.getFontConfigFont, com.sun.javafx.font.FontConfigManager.getFileNames, com.sun.javafx.font.FontConfigManager.getFontNames, java.util.ArrayList.size, com.sun.javafx.font.PrismFontFactory.getLinkedFonts и другие...
        // Доступ к полям: com.sun.javafx.font.FallbackResource.fallbacks, com.sun.javafx.font.PrismFontFactory.isLinux, com.sun.javafx.font.FallbackResource.isBold, com.sun.javafx.font.FallbackResource.isItalic, com.sun.javafx.font.FallbackResource.linkedFontFiles
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int getNumSlots() {
        // Байткод инструкций: 18
        // Вызовы методов: com.sun.javafx.font.FallbackResource.getLinkedFonts, java.util.ArrayList.size
        // Доступ к полям: com.sun.javafx.font.FallbackResource.linkedFontFiles, com.sun.javafx.font.FallbackResource.nativeFallbacks
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public float[] getGlyphBoundingBox(int arg0, float arg1, float[] arg2) {
        // Байткод инструкций: 18
        // Числовые константы: 16777215
        // Вызовы методов: com.sun.javafx.font.FallbackResource.getSlotResource, com.sun.javafx.font.FontResource.getGlyphBoundingBox
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public float getAdvance(int arg0, float arg1) {
        // Байткод инструкций: 17
        // Числовые константы: 16777215
        // Вызовы методов: com.sun.javafx.font.FallbackResource.getSlotResource, com.sun.javafx.font.FontResource.getAdvance
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public synchronized com.sun.javafx.font.FontResource getSlotResource(int arg0) {
        // Байткод инструкций: 63
        // Вызовы методов: com.sun.javafx.font.FallbackResource.getLinkedFonts, java.util.ArrayList.get, com.sun.javafx.font.PrismFontFactory.getFontFactory, com.sun.javafx.font.PrismFontFactory.getFontResource и другие...
        // Доступ к полям: com.sun.javafx.font.FallbackResource.fallbacks, com.sun.javafx.font.FallbackResource.nativeFallbacks, com.sun.javafx.font.FallbackResource.linkedFontFiles, com.sun.javafx.font.FallbackResource.linkedFontNames
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.sun.javafx.font.FontStrike getStrike(float arg0, com.sun.javafx.geom.transform.BaseTransform arg1) {
        // Байткод инструкций: 7
        // Вызовы методов: com.sun.javafx.font.FallbackResource.getDefaultAAMode, com.sun.javafx.font.FallbackResource.getStrike
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.sun.javafx.font.FontStrike getStrike(float arg0, com.sun.javafx.geom.transform.BaseTransform arg1, int arg2) {
        // Байткод инструкций: 58
        // Вызовы методов: com.sun.javafx.font.FontStrikeDesc.<init>, java.util.Map.get, java.lang.ref.WeakReference.get, com.sun.javafx.font.CompositeStrike.<init>, com.sun.javafx.font.Disposer.addRecord и другие...
        // Доступ к полям: com.sun.javafx.font.FallbackResource.strikeMap, com.sun.javafx.font.CompositeStrike.disposer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
