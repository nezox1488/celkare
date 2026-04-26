package com.sun.prism;

// Декомпилировано с демаппингом из: com/sun/prism/RenderTarget.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

public abstract interface RenderTarget implements com.sun.prism.Surface {

    // ========== МЕТОДЫ ==========

    public abstract com.sun.glass.ui.Screen getAssociatedScreen();

    public abstract com.sun.prism.Graphics createGraphics();

    public abstract boolean isOpaque();

    public abstract void setOpaque(boolean arg0);

    public abstract boolean isMSAA();

}
