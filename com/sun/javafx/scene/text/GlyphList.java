package com.sun.javafx.scene.text;

// Декомпилировано с демаппингом из: com/sun/javafx/scene/text/GlyphList.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

public abstract interface GlyphList {

    // ========== МЕТОДЫ ==========

    public abstract int getGlyphCount();

    public abstract int getGlyphCode(int arg0);

    public abstract float getPosX(int arg0);

    public abstract float getPosY(int arg0);

    public abstract float getWidth();

    public abstract float getHeight();

    public abstract com.sun.javafx.geom.RectBounds getLineBounds();

    public abstract com.sun.javafx.geom.Point2D getLocation();

    public abstract int getCharOffset(int arg0);

    public abstract boolean isComplex();

    public abstract com.sun.javafx.scene.text.TextSpan getTextSpan();

}
