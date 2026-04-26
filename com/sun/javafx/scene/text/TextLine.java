package com.sun.javafx.scene.text;

// Декомпилировано с демаппингом из: com/sun/javafx/scene/text/TextLine.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

public abstract interface TextLine {

    // ========== МЕТОДЫ ==========

    public abstract com.sun.javafx.scene.text.GlyphList[] getRuns();

    public abstract com.sun.javafx.geom.RectBounds getBounds();

    public abstract float getLeftSideBearing();

    public abstract float getRightSideBearing();

    public abstract int getStart();

    public abstract int getLength();

}
