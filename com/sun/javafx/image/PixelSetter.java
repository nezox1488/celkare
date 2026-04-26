package com.sun.javafx.image;

// Декомпилировано с демаппингом из: com/sun/javafx/image/PixelSetter.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

public abstract interface PixelSetter {

    // ========== МЕТОДЫ ==========

    public abstract com.sun.javafx.image.AlphaType getAlphaType();

    public abstract int getNumElements();

    public abstract void setArgb(java.nio.Buffer arg0, int arg1, int arg2);

    public abstract void setArgbPre(java.nio.Buffer arg0, int arg1, int arg2);

}
