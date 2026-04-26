package com.sun.javafx.image;

// Декомпилировано с демаппингом из: com/sun/javafx/image/PixelGetter.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

public abstract interface PixelGetter {

    // ========== МЕТОДЫ ==========

    public abstract com.sun.javafx.image.AlphaType getAlphaType();

    public abstract int getNumElements();

    public abstract int getArgb(java.nio.Buffer arg0, int arg1);

    public abstract int getArgbPre(java.nio.Buffer arg0, int arg1);

}
