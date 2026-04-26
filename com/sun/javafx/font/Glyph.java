package com.sun.javafx.font;

// Декомпилировано с демаппингом из: com/sun/javafx/font/Glyph.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

public abstract interface Glyph {

    // ========== МЕТОДЫ ==========

    public abstract int getGlyphCode();

    public abstract com.sun.javafx.geom.RectBounds getBBox();

    public abstract float getAdvance();

    public abstract com.sun.javafx.geom.Shape getShape();

    public abstract byte[] getPixelData();

    public abstract byte[] getPixelData(int arg0);

    public abstract float getPixelXAdvance();

    public abstract float getPixelYAdvance();

    public abstract boolean isLCDGlyph();

    public abstract int getWidth();

    public abstract int getHeight();

    public abstract int getOriginX();

    public abstract int getOriginY();

}
