package com.sun.prism;

// Декомпилировано с демаппингом из: com/sun/prism/Presentable.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

public abstract interface Presentable implements com.sun.prism.RenderTarget {

    // ========== МЕТОДЫ ==========

    public abstract boolean lockResources(com.sun.prism.PresentableState arg0);

    public abstract boolean prepare(com.sun.javafx.geom.Rectangle arg0);

    public abstract boolean present();

    public abstract float getPixelScaleFactorX();

    public abstract float getPixelScaleFactorY();

}
