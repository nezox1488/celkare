package com.sun.javafx.font;

// Декомпилировано с демаппингом из: com/sun/javafx/font/FontStrike.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

public abstract interface FontStrike {

    // ========== МЕТОДЫ ==========

    public abstract com.sun.javafx.font.FontResource getFontResource();

    public abstract float getSize();

    public abstract com.sun.javafx.geom.transform.BaseTransform getTransform();

    public abstract boolean drawAsShapes();

    public abstract int getQuantizedPosition(com.sun.javafx.geom.Point2D arg0);

    public abstract com.sun.javafx.font.Metrics getMetrics();

    public abstract com.sun.javafx.font.Glyph getGlyph(char arg0);

    public abstract com.sun.javafx.font.Glyph getGlyph(int arg0);

    public abstract void clearDesc();

    public abstract int getAAMode();

    public abstract float getCharAdvance(char arg0);

    public abstract com.sun.javafx.geom.Shape getOutline(com.sun.javafx.scene.text.GlyphList arg0, com.sun.javafx.geom.transform.BaseTransform arg1);

}
