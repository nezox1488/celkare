package com.sun.prism;

// Декомпилировано с демаппингом из: com/sun/prism/PixelSource.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

public abstract interface PixelSource {

    // ========== МЕТОДЫ ==========

    public abstract com.sun.glass.ui.Pixels getLatestPixels();

    public abstract void doneWithPixels(com.sun.glass.ui.Pixels arg0);

    public abstract void skipLatestPixels();

}
