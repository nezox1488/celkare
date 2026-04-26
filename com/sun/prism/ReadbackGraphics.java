package com.sun.prism;

// Декомпилировано с демаппингом из: com/sun/prism/ReadbackGraphics.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

public abstract interface ReadbackGraphics implements com.sun.prism.Graphics {

    // ========== МЕТОДЫ ==========

    public abstract boolean canReadBack();

    public abstract com.sun.prism.RTTexture readBack(com.sun.javafx.geom.Rectangle arg0);

    public abstract void releaseReadBackBuffer(com.sun.prism.RTTexture arg0);

}
