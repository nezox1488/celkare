package com.sun.javafx.tk;

// Декомпилировано с демаппингом из: com/sun/javafx/tk/PlatformImage.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

public abstract interface PlatformImage {

    // ========== МЕТОДЫ ==========

    public abstract float getPixelScale();

    public abstract int getArgb(int arg0, int arg1);

    public abstract void setArgb(int arg0, int arg1, int arg2);

    public abstract javafx.scene.image.PixelFormat getPlatformPixelFormat();

    public abstract boolean isWritable();

    public abstract com.sun.javafx.tk.PlatformImage promoteToWritableImage();

    public abstract void getPixels(int arg0, int arg1, int arg2, int arg3, javafx.scene.image.WritablePixelFormat arg4, java.nio.Buffer arg5, int arg6);

    public abstract void getPixels(int arg0, int arg1, int arg2, int arg3, javafx.scene.image.WritablePixelFormat arg4, byte[] arg5, int arg6, int arg7);

    public abstract void getPixels(int arg0, int arg1, int arg2, int arg3, javafx.scene.image.WritablePixelFormat arg4, int[] arg5, int arg6, int arg7);

    public abstract void setPixels(int arg0, int arg1, int arg2, int arg3, javafx.scene.image.PixelFormat arg4, java.nio.Buffer arg5, int arg6);

    public abstract void setPixels(int arg0, int arg1, int arg2, int arg3, javafx.scene.image.PixelFormat arg4, byte[] arg5, int arg6, int arg7);

    public abstract void setPixels(int arg0, int arg1, int arg2, int arg3, javafx.scene.image.PixelFormat arg4, int[] arg5, int arg6, int arg7);

    public abstract void setPixels(int arg0, int arg1, int arg2, int arg3, javafx.scene.image.PixelReader arg4, int arg5, int arg6);

    public abstract void bufferDirty(com.sun.javafx.geom.Rectangle arg0);

}
