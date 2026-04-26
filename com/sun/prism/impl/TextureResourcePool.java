package com.sun.prism.impl;

// Декомпилировано с демаппингом из: com/sun/prism/impl/TextureResourcePool.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

public abstract interface TextureResourcePool implements com.sun.prism.impl.ResourcePool {

    // ========== МЕТОДЫ ==========

    public abstract long estimateTextureSize(int arg0, int arg1, com.sun.prism.PixelFormat arg2);

    public abstract long estimateRTTextureSize(int arg0, int arg1, boolean arg2);

}
