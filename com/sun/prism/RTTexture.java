package com.sun.prism;

// Декомпилировано с демаппингом из: com/sun/prism/RTTexture.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

public abstract interface RTTexture implements com.sun.prism.Texture, com.sun.prism.RenderTarget {

    // ========== МЕТОДЫ ==========

    public abstract int[] getPixels();

    public abstract boolean readPixels(java.nio.Buffer arg0);

    public abstract boolean readPixels(java.nio.Buffer arg0, int arg1, int arg2, int arg3, int arg4);

    public abstract boolean isVolatile();

}
