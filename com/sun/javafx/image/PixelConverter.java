package com.sun.javafx.image;

// Декомпилировано с демаппингом из: com/sun/javafx/image/PixelConverter.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

public abstract interface PixelConverter {

    // ========== МЕТОДЫ ==========

    public abstract void convert(java.nio.Buffer arg0, int arg1, int arg2, java.nio.Buffer arg3, int arg4, int arg5, int arg6, int arg7);

    public abstract com.sun.javafx.image.PixelGetter getGetter();

    public abstract com.sun.javafx.image.PixelSetter getSetter();

}
