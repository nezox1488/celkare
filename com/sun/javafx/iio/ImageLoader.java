package com.sun.javafx.iio;

// Декомпилировано с демаппингом из: com/sun/javafx/iio/ImageLoader.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

public abstract interface ImageLoader {

    // ========== МЕТОДЫ ==========

    public abstract com.sun.javafx.iio.ImageFormatDescription getFormatDescription();

    public abstract void dispose();

    public abstract void addListener(com.sun.javafx.iio.ImageLoadListener arg0);

    public abstract void removeListener(com.sun.javafx.iio.ImageLoadListener arg0);

    public abstract com.sun.javafx.iio.ImageFrame load(int arg0, int arg1, int arg2, boolean arg3, boolean arg4) throws java.io.IOException;

}
