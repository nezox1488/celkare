package com.sun.prism;

// Декомпилировано с демаппингом из: com/sun/prism/Texture.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

public abstract interface Texture implements com.sun.prism.GraphicsResource {

    // ========== МЕТОДЫ ==========

    public abstract com.sun.prism.PixelFormat getPixelFormat();

    public abstract int getPhysicalWidth();

    public abstract int getPhysicalHeight();

    public abstract int getContentX();

    public abstract int getContentY();

    public abstract int getContentWidth();

    public abstract int getContentHeight();

    public abstract int getMaxContentWidth();

    public abstract int getMaxContentHeight();

    public abstract void setContentWidth(int arg0);

    public abstract void setContentHeight(int arg0);

    public abstract int getLastImageSerial();

    public abstract void setLastImageSerial(int arg0);

    public abstract void update(com.sun.prism.Image arg0);

    public abstract void update(com.sun.prism.Image arg0, int arg1, int arg2);

    public abstract void update(com.sun.prism.Image arg0, int arg1, int arg2, int arg3, int arg4);

    public abstract void update(com.sun.prism.Image arg0, int arg1, int arg2, int arg3, int arg4, boolean arg5);

    public abstract void update(java.nio.Buffer arg0, com.sun.prism.PixelFormat arg1, int arg2, int arg3, int arg4, int arg5, int arg6, int arg7, int arg8, boolean arg9);

    public abstract void update(com.sun.prism.MediaFrame arg0, boolean arg1);

    public abstract com.sun.prism.Texture$WrapMode getWrapMode();

    public abstract boolean getUseMipmap();

    public abstract com.sun.prism.Texture getSharedTexture(com.sun.prism.Texture$WrapMode arg0);

    public abstract boolean getLinearFiltering();

    public abstract void setLinearFiltering(boolean arg0);

    public abstract void lock();

    public abstract void unlock();

    public abstract boolean isLocked();

    public abstract int getLockCount();

    public abstract void assertLocked();

    public abstract void makePermanent();

    public abstract void contentsUseful();

    public abstract void contentsNotUseful();

    public abstract boolean isSurfaceLost();

}
