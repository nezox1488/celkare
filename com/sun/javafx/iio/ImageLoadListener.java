package com.sun.javafx.iio;

// Декомпилировано с демаппингом из: com/sun/javafx/iio/ImageLoadListener.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

public abstract interface ImageLoadListener {

    // ========== МЕТОДЫ ==========

    public abstract void imageLoadProgress(com.sun.javafx.iio.ImageLoader arg0, float arg1);

    public abstract void imageLoadWarning(com.sun.javafx.iio.ImageLoader arg0, java.lang.String arg1);

    public abstract void imageLoadMetaData(com.sun.javafx.iio.ImageLoader arg0, com.sun.javafx.iio.ImageMetadata arg1);

}
