package com.sun.prism;

// Декомпилировано с демаппингом из: com/sun/prism/MediaFrame.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

public abstract interface MediaFrame {

    // ========== МЕТОДЫ ==========

    public abstract java.nio.ByteBuffer getBufferForPlane(int arg0);

    public abstract com.sun.prism.PixelFormat getPixelFormat();

    public abstract int getWidth();

    public abstract int getHeight();

    public abstract int getEncodedWidth();

    public abstract int getEncodedHeight();

    public abstract int planeCount();

    public abstract int[] planeStrides();

    public abstract int strideForPlane(int arg0);

    public abstract com.sun.prism.MediaFrame convertToFormat(com.sun.prism.PixelFormat arg0);

    public abstract void holdFrame();

    public abstract void releaseFrame();

}
