package com.sun.javafx.iio.common;

// Декомпилировано с демаппингом из: com/sun/javafx/iio/common/ImageLoaderImpl.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

public abstract class ImageLoaderImpl implements com.sun.javafx.iio.ImageLoader {

    // ========== ПОЛЯ ==========
    protected com.sun.javafx.iio.ImageFormatDescription formatDescription;
    protected java.util.HashSet listeners;
    protected int lastPercentDone;

    // ========== МЕТОДЫ ==========

    protected ImageLoaderImpl(com.sun.javafx.iio.ImageFormatDescription arg0) {
        // Байткод инструкций: 17
        // Строковые константы: "formatDescription == null!"
        // Вызовы методов: java.lang.Object.<init>, java.lang.IllegalArgumentException.<init>
        // Доступ к полям: com.sun.javafx.iio.common.ImageLoaderImpl.lastPercentDone, com.sun.javafx.iio.common.ImageLoaderImpl.formatDescription
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final com.sun.javafx.iio.ImageFormatDescription getFormatDescription() {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.javafx.iio.common.ImageLoaderImpl.formatDescription
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final void addListener(com.sun.javafx.iio.ImageLoadListener arg0) {
        // Байткод инструкций: 15
        // Вызовы методов: java.util.HashSet.<init>, java.util.HashSet.add
        // Доступ к полям: com.sun.javafx.iio.common.ImageLoaderImpl.listeners
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final void removeListener(com.sun.javafx.iio.ImageLoadListener arg0) {
        // Байткод инструкций: 10
        // Вызовы методов: java.util.HashSet.remove
        // Доступ к полям: com.sun.javafx.iio.common.ImageLoaderImpl.listeners
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void emitWarning(java.lang.String arg0) {
        // Байткод инструкций: 26
        // Вызовы методов: java.util.HashSet.isEmpty, java.util.HashSet.iterator, java.util.Iterator.hasNext, java.util.Iterator.next, com.sun.javafx.iio.ImageLoadListener.imageLoadWarning
        // Доступ к полям: com.sun.javafx.iio.common.ImageLoaderImpl.listeners
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void updateImageProgress(float arg0) {
        // Байткод инструкций: 47
        // Вызовы методов: java.util.HashSet.isEmpty, java.util.HashSet.iterator, java.util.Iterator.hasNext, java.util.Iterator.next, com.sun.javafx.iio.ImageLoadListener.imageLoadProgress
        // Доступ к полям: com.sun.javafx.iio.common.ImageLoaderImpl.listeners, com.sun.javafx.iio.common.ImageLoaderImpl.lastPercentDone
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void updateImageMetadata(com.sun.javafx.iio.ImageMetadata arg0) {
        // Байткод инструкций: 26
        // Вызовы методов: java.util.HashSet.isEmpty, java.util.HashSet.iterator, java.util.Iterator.hasNext, java.util.Iterator.next, com.sun.javafx.iio.ImageLoadListener.imageLoadMetaData
        // Доступ к полям: com.sun.javafx.iio.common.ImageLoaderImpl.listeners
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
