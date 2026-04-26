package com.sun.javafx.iio;

// Декомпилировано с демаппингом из: com/sun/javafx/iio/ImageLoaderFactory.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

public abstract interface ImageLoaderFactory {

    // ========== МЕТОДЫ ==========

    public abstract com.sun.javafx.iio.ImageFormatDescription getFormatDescription();

    public abstract com.sun.javafx.iio.ImageLoader createImageLoader(java.io.InputStream arg0) throws java.io.IOException;

}
