package com.sun.javafx.font;

// Декомпилировано с демаппингом из: com/sun/javafx/font/PGFont.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

public abstract interface PGFont {

    // ========== МЕТОДЫ ==========

    public abstract java.lang.String getFullName();

    public abstract java.lang.String getFamilyName();

    public abstract java.lang.String getStyleName();

    public abstract java.lang.String getName();

    public abstract float getSize();

    public abstract com.sun.javafx.font.FontResource getFontResource();

    public abstract com.sun.javafx.font.FontStrike getStrike(com.sun.javafx.geom.transform.BaseTransform arg0);

    public abstract com.sun.javafx.font.FontStrike getStrike(com.sun.javafx.geom.transform.BaseTransform arg0, int arg1);

    public abstract int getFeatures();

}
