package com.sun.javafx.font;

// Декомпилировано с демаппингом из: com/sun/javafx/font/CompositeStrike.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

public class CompositeStrike implements com.sun.javafx.font.FontStrike {

    // ========== ПОЛЯ ==========
    private com.sun.javafx.font.CompositeFontResource fontResource;
    private float size;
    private int aaMode;
    com.sun.javafx.geom.transform.BaseTransform transform;
    private com.sun.javafx.font.FontStrike slot0Strike;
    private com.sun.javafx.font.FontStrike[] strikeSlots;
    private com.sun.javafx.font.FontStrikeDesc desc;
    com.sun.javafx.font.DisposerRecord disposer;
    private com.sun.javafx.font.PrismMetrics metrics;

    // ========== МЕТОДЫ ==========

    public void clearDesc() {
        // Байткод инструкций: 40
        // Вызовы методов: com.sun.javafx.font.CompositeFontResource.getStrikeMap, java.util.Map.remove, com.sun.javafx.font.FontStrike.clearDesc
        // Доступ к полям: com.sun.javafx.font.CompositeStrike.fontResource, com.sun.javafx.font.CompositeStrike.desc, com.sun.javafx.font.CompositeStrike.slot0Strike, com.sun.javafx.font.CompositeStrike.strikeSlots
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    CompositeStrike(com.sun.javafx.font.CompositeFontResource arg0, float arg1, com.sun.javafx.geom.transform.BaseTransform arg2, int arg3, com.sun.javafx.font.FontStrikeDesc arg4) {
        // Байткод инструкций: 35
        // Вызовы методов: java.lang.Object.<init>, com.sun.javafx.geom.transform.BaseTransform.isTranslateOrIdentity, com.sun.javafx.geom.transform.BaseTransform.copy, com.sun.javafx.font.CompositeStrikeDisposer.<init>
        // Доступ к полям: com.sun.javafx.font.CompositeStrike.fontResource, com.sun.javafx.font.CompositeStrike.size, com.sun.javafx.geom.transform.BaseTransform.IDENTITY_TRANSFORM, com.sun.javafx.font.CompositeStrike.transform, com.sun.javafx.font.CompositeStrike.desc
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int getAAMode() {
        // Байткод инструкций: 11
        // Вызовы методов: com.sun.javafx.font.PrismFontFactory.getFontFactory, com.sun.javafx.font.PrismFontFactory.isLCDTextSupported
        // Доступ к полям: com.sun.javafx.font.CompositeStrike.aaMode
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public com.sun.javafx.geom.transform.BaseTransform getTransform() {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.javafx.font.CompositeStrike.transform
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.sun.javafx.font.FontStrike getStrikeSlot(int arg0) {
        // Байткод инструкций: 86
        // Вызовы методов: com.sun.javafx.font.CompositeFontResource.getSlotResource, com.sun.javafx.font.CompositeStrike.getAAMode, com.sun.javafx.font.FontResource.getStrike, com.sun.javafx.font.CompositeFontResource.getNumSlots, java.lang.System.arraycopy и другие...
        // Доступ к полям: com.sun.javafx.font.CompositeStrike.slot0Strike, com.sun.javafx.font.CompositeStrike.fontResource, com.sun.javafx.font.CompositeStrike.size, com.sun.javafx.font.CompositeStrike.transform, com.sun.javafx.font.CompositeStrike.strikeSlots
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.sun.javafx.font.FontResource getFontResource() {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.javafx.font.CompositeStrike.fontResource
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int getStrikeSlotForGlyph(int arg0) {
        // Байткод инструкций: 4
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public float getSize() {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.javafx.font.CompositeStrike.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public boolean drawAsShapes() {
        // Байткод инструкций: 5
        // Вызовы методов: com.sun.javafx.font.CompositeStrike.getStrikeSlot, com.sun.javafx.font.FontStrike.drawAsShapes
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public com.sun.javafx.font.Metrics getMetrics() {
        // Байткод инструкций: 19
        // Вызовы методов: com.sun.javafx.font.CompositeFontResource.getSlotResource, com.sun.javafx.font.PrismFontFile.getFontMetrics
        // Доступ к полям: com.sun.javafx.font.CompositeStrike.metrics, com.sun.javafx.font.CompositeStrike.fontResource, com.sun.javafx.font.CompositeStrike.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.sun.javafx.font.Glyph getGlyph(char arg0) {
        // Байткод инструкций: 10
        // Вызовы методов: com.sun.javafx.font.CompositeFontResource.getGlyphMapper, com.sun.javafx.font.CharToGlyphMapper.charToGlyph, com.sun.javafx.font.CompositeStrike.getGlyph
        // Доступ к полям: com.sun.javafx.font.CompositeStrike.fontResource
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.sun.javafx.font.Glyph getGlyph(int arg0) {
        // Байткод инструкций: 14
        // Числовые константы: 16777215
        // Вызовы методов: com.sun.javafx.font.CompositeStrike.getStrikeSlot, com.sun.javafx.font.FontStrike.getGlyph
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public float getCharAdvance(char arg0) {
        // Байткод инструкций: 13
        // Вызовы методов: com.sun.javafx.font.CompositeFontResource.getGlyphMapper, com.sun.javafx.font.CharToGlyphMapper.charToGlyph, com.sun.javafx.font.CompositeFontResource.getAdvance
        // Доступ к полям: com.sun.javafx.font.CompositeStrike.fontResource, com.sun.javafx.font.CompositeStrike.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public int getQuantizedPosition(com.sun.javafx.geom.Point2D arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: com.sun.javafx.font.CompositeStrike.getStrikeSlot, com.sun.javafx.font.FontStrike.getQuantizedPosition
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public com.sun.javafx.geom.Shape getOutline(com.sun.javafx.scene.text.GlyphList arg0, com.sun.javafx.geom.transform.BaseTransform arg1) {
        // Байткод инструкций: 11
        // Вызовы методов: com.sun.javafx.geom.Path2D.<init>, com.sun.javafx.font.CompositeStrike.getOutline
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    void getOutline(com.sun.javafx.scene.text.GlyphList arg0, com.sun.javafx.geom.transform.BaseTransform arg1, com.sun.javafx.geom.Path2D arg2) {
        // Байткод инструкций: 62
        // Числовые константы: 65535
        // Вызовы методов: com.sun.javafx.geom.Path2D.reset, com.sun.javafx.geom.transform.Affine2D.<init>, com.sun.javafx.scene.text.GlyphList.getGlyphCount, com.sun.javafx.scene.text.GlyphList.getGlyphCode, com.sun.javafx.font.CompositeStrike.getGlyph и другие...
        // Доступ к полям: com.sun.javafx.geom.transform.BaseTransform.IDENTITY_TRANSFORM
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
