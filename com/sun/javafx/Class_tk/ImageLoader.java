package com.sun.javafx.tk;

// Декомпилировано с демаппингом из: com/sun/javafx/tk/ImageLoader.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

public abstract interface ImageLoader {

    // ========== МЕТОДЫ ==========

    public abstract java.lang.Exception getException();

    public abstract int getFrameCount();

    public abstract com.sun.javafx.tk.PlatformImage getFrame(int arg0);

    public abstract int getFrameDelay(int arg0);

    public abstract int getLoopCount();

    public abstract double getWidth();

    public abstract double getHeight();

}
