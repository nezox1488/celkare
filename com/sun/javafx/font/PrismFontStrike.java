package com.sun.javafx.font;

// Декомпилировано с демаппингом из: com/sun/javafx/font/PrismFontStrike.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

public abstract class PrismFontStrike implements com.sun.javafx.font.FontStrike {

    // ========== ПОЛЯ ==========
    private com.sun.javafx.font.DisposerRecord disposer;
    private com.sun.javafx.font.PrismFontFile fontResource;
    private java.util.Map glyphMap;
    private com.sun.javafx.font.PrismMetrics metrics;
    protected boolean drawShapes;
    private float size;
    private com.sun.javafx.geom.transform.BaseTransform transform;
    private int aaMode;
    private com.sun.javafx.font.FontStrikeDesc desc;
    private int hash;

    // ========== МЕТОДЫ ==========

    protected PrismFontStrike(com.sun.javafx.font.PrismFontFile arg0, float arg1, com.sun.javafx.geom.transform.BaseTransform arg2, int arg3, com.sun.javafx.font.FontStrikeDesc arg4) {
        // Байткод инструкций: 58
        // Вызовы методов: java.lang.Object.<init>, java.util.HashMap.<init>, com.sun.javafx.font.PrismFontFactory.getFontFactory, com.sun.javafx.font.PrismFontFactory.isLCDTextSupported, com.sun.javafx.geom.transform.BaseTransform.isTranslateOrIdentity и другие...
        // Доступ к полям: com.sun.javafx.font.PrismFontStrike.glyphMap, com.sun.javafx.font.PrismFontStrike.drawShapes, com.sun.javafx.font.PrismFontStrike.fontResource, com.sun.javafx.font.PrismFontStrike.size, com.sun.javafx.font.PrismFontStrike.desc
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    com.sun.javafx.font.DisposerRecord getDisposer() {
        // Байткод инструкций: 13
        // Вызовы методов: com.sun.javafx.font.PrismFontStrike.createDisposer
        // Доступ к полям: com.sun.javafx.font.PrismFontStrike.disposer, com.sun.javafx.font.PrismFontStrike.desc
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected abstract com.sun.javafx.font.DisposerRecord createDisposer(com.sun.javafx.font.FontStrikeDesc arg0);

    public synchronized void clearDesc() {
        // Байткод инструкций: 8
        // Вызовы методов: com.sun.javafx.font.PrismFontFile.getStrikeMap, java.util.Map.remove
        // Доступ к полям: com.sun.javafx.font.PrismFontStrike.fontResource, com.sun.javafx.font.PrismFontStrike.desc
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public float getSize() {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.javafx.font.PrismFontStrike.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public com.sun.javafx.font.Metrics getMetrics() {
        // Байткод инструкций: 14
        // Вызовы методов: com.sun.javafx.font.PrismFontFile.getFontMetrics
        // Доступ к полям: com.sun.javafx.font.PrismFontStrike.metrics, com.sun.javafx.font.PrismFontStrike.fontResource, com.sun.javafx.font.PrismFontStrike.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.sun.javafx.font.PrismFontFile getFontResource() {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.javafx.font.PrismFontStrike.fontResource
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean drawAsShapes() {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.javafx.font.PrismFontStrike.drawShapes
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public int getAAMode() {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.javafx.font.PrismFontStrike.aaMode
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public com.sun.javafx.geom.transform.BaseTransform getTransform() {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.javafx.font.PrismFontStrike.transform
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int getQuantizedPosition(com.sun.javafx.geom.Point2D arg0) {
        // Байткод инструкций: 31
        // Числовые константы: 3.0, 3.0
        // Вызовы методов: java.lang.Math.round
        // Доступ к полям: com.sun.javafx.font.PrismFontStrike.aaMode, com.sun.javafx.geom.Point2D.x, com.sun.javafx.geom.Point2D.y
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public float getCharAdvance(char arg0) {
        // Байткод инструкций: 13
        // Вызовы методов: com.sun.javafx.font.PrismFontFile.getGlyphMapper, com.sun.javafx.font.CharToGlyphMapper.charToGlyph, com.sun.javafx.font.PrismFontFile.getAdvance
        // Доступ к полям: com.sun.javafx.font.PrismFontStrike.fontResource, com.sun.javafx.font.PrismFontStrike.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public com.sun.javafx.font.Glyph getGlyph(char arg0) {
        // Байткод инструкций: 10
        // Вызовы методов: com.sun.javafx.font.PrismFontFile.getGlyphMapper, com.sun.javafx.font.CharToGlyphMapper.charToGlyph, com.sun.javafx.font.PrismFontStrike.getGlyph
        // Доступ к полям: com.sun.javafx.font.PrismFontStrike.fontResource
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected abstract com.sun.javafx.font.Glyph createGlyph(int arg0);

    public com.sun.javafx.font.Glyph getGlyph(int arg0) {
        // Байткод инструкций: 23
        // Вызовы методов: java.lang.Integer.valueOf, java.util.Map.get, com.sun.javafx.font.PrismFontStrike.createGlyph, java.util.Map.put
        // Доступ к полям: com.sun.javafx.font.PrismFontStrike.glyphMap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected abstract com.sun.javafx.geom.Path2D createGlyphOutline(int arg0);

    public com.sun.javafx.geom.Shape getOutline(com.sun.javafx.scene.text.GlyphList arg0, com.sun.javafx.geom.transform.BaseTransform arg1) {
        // Байткод инструкций: 11
        // Вызовы методов: com.sun.javafx.geom.Path2D.<init>, com.sun.javafx.font.PrismFontStrike.getOutline
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    void getOutline(com.sun.javafx.scene.text.GlyphList arg0, com.sun.javafx.geom.transform.BaseTransform arg1, com.sun.javafx.geom.Path2D arg2) {
        // Байткод инструкций: 59
        // Числовые константы: 65535
        // Вызовы методов: com.sun.javafx.geom.Path2D.reset, com.sun.javafx.geom.transform.Affine2D.<init>, com.sun.javafx.scene.text.GlyphList.getGlyphCount, com.sun.javafx.scene.text.GlyphList.getGlyphCode, com.sun.javafx.font.PrismFontStrike.createGlyphOutline и другие...
        // Доступ к полям: com.sun.javafx.geom.transform.BaseTransform.IDENTITY_TRANSFORM
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean equals(java.lang.Object arg0) {
        // Байткод инструкций: 64
        // Вызовы методов: com.sun.javafx.geom.transform.BaseTransform.getMxx, com.sun.javafx.geom.transform.BaseTransform.getMxy, com.sun.javafx.geom.transform.BaseTransform.getMyx, com.sun.javafx.geom.transform.BaseTransform.getMyy, com.sun.javafx.font.PrismFontFile.equals и другие...
        // Доступ к полям: com.sun.javafx.font.PrismFontStrike.size, com.sun.javafx.font.PrismFontStrike.transform, com.sun.javafx.font.PrismFontStrike.fontResource
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public int hashCode() {
        // Байткод инструкций: 49
        // Вызовы методов: java.lang.Float.floatToIntBits, com.sun.javafx.geom.transform.BaseTransform.getMxx, com.sun.javafx.geom.transform.BaseTransform.getMyx, com.sun.javafx.geom.transform.BaseTransform.getMxy, com.sun.javafx.geom.transform.BaseTransform.getMyy
        // Доступ к полям: com.sun.javafx.font.PrismFontStrike.hash, com.sun.javafx.font.PrismFontStrike.size, com.sun.javafx.font.PrismFontStrike.transform, com.sun.javafx.font.PrismFontStrike.fontResource
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public java.lang.String toString() {
        // Байткод инструкций: 10
        // Вызовы методов: java.lang.Object.toString
        // Доступ к полям: com.sun.javafx.font.PrismFontStrike.fontResource, com.sun.javafx.font.PrismFontStrike.size, com.sun.javafx.font.PrismFontStrike.transform
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.sun.javafx.font.FontResource getFontResource() {
        // Байткод инструкций: 3
        // Вызовы методов: com.sun.javafx.font.PrismFontStrike.getFontResource
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
