package com.sun.javafx.font;

// Декомпилировано с демаппингом из: com/sun/javafx/font/PrismCompositeFontResource.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

class PrismCompositeFontResource implements com.sun.javafx.font.CompositeFontResource {

    // ========== ПОЛЯ ==========
    private com.sun.javafx.font.FontResource primaryResource;
    private com.sun.javafx.font.FallbackResource fallbackResource;
    com.sun.javafx.font.CompositeGlyphMapper mapper;
    java.util.Map strikeMap;

    // ========== МЕТОДЫ ==========

    PrismCompositeFontResource(com.sun.javafx.font.FontResource arg0, java.lang.String arg1) {
        // Байткод инструкций: 47
        // Строковые константы: "wrong resource type"
        // Вызовы методов: java.lang.Object.<init>, java.util.concurrent.ConcurrentHashMap.<init>, java.lang.Thread.dumpStack, java.lang.IllegalStateException.<init>, com.sun.javafx.font.PrismFontFactory.getFontFactory
        // Доступ к полям: com.sun.javafx.font.PrismCompositeFontResource.strikeMap, com.sun.javafx.font.PrismFontFactory.compResourceMap, com.sun.javafx.font.PrismCompositeFontResource.primaryResource, com.sun.javafx.font.PrismCompositeFontResource.fallbackResource
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int getNumSlots() {
        // Байткод инструкций: 6
        // Вызовы методов: com.sun.javafx.font.FallbackResource.getNumSlots
        // Доступ к полям: com.sun.javafx.font.PrismCompositeFontResource.fallbackResource
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int getSlotForFont(java.lang.String arg0) {
        // Байткод инструкций: 16
        // Вызовы методов: com.sun.javafx.font.FontResource.getFullName, java.lang.String.equalsIgnoreCase, com.sun.javafx.font.FallbackResource.getSlotForFont
        // Доступ к полям: com.sun.javafx.font.PrismCompositeFontResource.primaryResource, com.sun.javafx.font.PrismCompositeFontResource.fallbackResource
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public com.sun.javafx.font.FontResource getSlotResource(int arg0) {
        // Байткод инструкций: 21
        // Вызовы методов: com.sun.javafx.font.FallbackResource.getSlotResource
        // Доступ к полям: com.sun.javafx.font.PrismCompositeFontResource.primaryResource, com.sun.javafx.font.PrismCompositeFontResource.fallbackResource
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String getFullName() {
        // Байткод инструкций: 4
        // Вызовы методов: com.sun.javafx.font.FontResource.getFullName
        // Доступ к полям: com.sun.javafx.font.PrismCompositeFontResource.primaryResource
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String getPSName() {
        // Байткод инструкций: 4
        // Вызовы методов: com.sun.javafx.font.FontResource.getPSName
        // Доступ к полям: com.sun.javafx.font.PrismCompositeFontResource.primaryResource
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String getFamilyName() {
        // Байткод инструкций: 4
        // Вызовы методов: com.sun.javafx.font.FontResource.getFamilyName
        // Доступ к полям: com.sun.javafx.font.PrismCompositeFontResource.primaryResource
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String getStyleName() {
        // Байткод инструкций: 4
        // Вызовы методов: com.sun.javafx.font.FontResource.getStyleName
        // Доступ к полям: com.sun.javafx.font.PrismCompositeFontResource.primaryResource
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String getLocaleFullName() {
        // Байткод инструкций: 4
        // Вызовы методов: com.sun.javafx.font.FontResource.getLocaleFullName
        // Доступ к полям: com.sun.javafx.font.PrismCompositeFontResource.primaryResource
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String getLocaleFamilyName() {
        // Байткод инструкций: 4
        // Вызовы методов: com.sun.javafx.font.FontResource.getLocaleFamilyName
        // Доступ к полям: com.sun.javafx.font.PrismCompositeFontResource.primaryResource
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String getLocaleStyleName() {
        // Байткод инструкций: 4
        // Вызовы методов: com.sun.javafx.font.FontResource.getLocaleStyleName
        // Доступ к полям: com.sun.javafx.font.PrismCompositeFontResource.primaryResource
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String getFileName() {
        // Байткод инструкций: 4
        // Вызовы методов: com.sun.javafx.font.FontResource.getFileName
        // Доступ к полям: com.sun.javafx.font.PrismCompositeFontResource.primaryResource
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int getFeatures() {
        // Байткод инструкций: 4
        // Вызовы методов: com.sun.javafx.font.FontResource.getFeatures
        // Доступ к полям: com.sun.javafx.font.PrismCompositeFontResource.primaryResource
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public java.lang.Object getPeer() {
        // Байткод инструкций: 4
        // Вызовы методов: com.sun.javafx.font.FontResource.getPeer
        // Доступ к полям: com.sun.javafx.font.PrismCompositeFontResource.primaryResource
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void setPeer(java.lang.Object arg0) {
        // Байткод инструкций: 5
        // Строковые константы: "Not supported"
        // Вызовы методов: java.lang.UnsupportedOperationException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean isEmbeddedFont() {
        // Байткод инструкций: 4
        // Вызовы методов: com.sun.javafx.font.FontResource.isEmbeddedFont
        // Доступ к полям: com.sun.javafx.font.PrismCompositeFontResource.primaryResource
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean isBold() {
        // Байткод инструкций: 4
        // Вызовы методов: com.sun.javafx.font.FontResource.isBold
        // Доступ к полям: com.sun.javafx.font.PrismCompositeFontResource.primaryResource
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean isItalic() {
        // Байткод инструкций: 4
        // Вызовы методов: com.sun.javafx.font.FontResource.isItalic
        // Доступ к полям: com.sun.javafx.font.PrismCompositeFontResource.primaryResource
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public com.sun.javafx.font.CharToGlyphMapper getGlyphMapper() {
        // Байткод инструкций: 13
        // Вызовы методов: com.sun.javafx.font.CompositeGlyphMapper.<init>
        // Доступ к полям: com.sun.javafx.font.PrismCompositeFontResource.mapper
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public float[] getGlyphBoundingBox(int arg0, float arg1, float[] arg2) {
        // Байткод инструкций: 18
        // Числовые константы: 16777215
        // Вызовы методов: com.sun.javafx.font.PrismCompositeFontResource.getSlotResource, com.sun.javafx.font.FontResource.getGlyphBoundingBox
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public float getAdvance(int arg0, float arg1) {
        // Байткод инструкций: 17
        // Числовые константы: 16777215
        // Вызовы методов: com.sun.javafx.font.PrismCompositeFontResource.getSlotResource, com.sun.javafx.font.FontResource.getAdvance
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public java.util.Map getStrikeMap() {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.javafx.font.PrismCompositeFontResource.strikeMap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int getDefaultAAMode() {
        // Байткод инструкций: 5
        // Вызовы методов: com.sun.javafx.font.PrismCompositeFontResource.getSlotResource, com.sun.javafx.font.FontResource.getDefaultAAMode
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public com.sun.javafx.font.FontStrike getStrike(float arg0, com.sun.javafx.geom.transform.BaseTransform arg1) {
        // Байткод инструкций: 7
        // Вызовы методов: com.sun.javafx.font.PrismCompositeFontResource.getDefaultAAMode, com.sun.javafx.font.PrismCompositeFontResource.getStrike
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.sun.javafx.font.FontStrike getStrike(float arg0, com.sun.javafx.geom.transform.BaseTransform arg1, int arg2) {
        // Байткод инструкций: 58
        // Вызовы методов: com.sun.javafx.font.FontStrikeDesc.<init>, java.util.Map.get, java.lang.ref.WeakReference.get, com.sun.javafx.font.CompositeStrike.<init>, com.sun.javafx.font.Disposer.addRecord и другие...
        // Доступ к полям: com.sun.javafx.font.PrismCompositeFontResource.strikeMap, com.sun.javafx.font.CompositeStrike.disposer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean equals(java.lang.Object arg0) {
        // Байткод инструкций: 20
        // Вызовы методов: java.lang.Object.equals
        // Доступ к полям: com.sun.javafx.font.PrismCompositeFontResource.primaryResource
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public int hashCode() {
        // Байткод инструкций: 4
        // Вызовы методов: java.lang.Object.hashCode
        // Доступ к полям: com.sun.javafx.font.PrismCompositeFontResource.primaryResource
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

}
