package com.sun.javafx.iio;

// Декомпилировано с демаппингом из: com/sun/javafx/iio/ImageStorage.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

public class ImageStorage {

    // ========== ПОЛЯ ==========
    private static final java.util.HashMap loaderFactoriesBySignature;
    private static final com.sun.javafx.iio.ImageLoaderFactory[] loaderFactories;
    private static final boolean isIOS;
    private static int maxSignatureLength;

    // ========== МЕТОДЫ ==========

    public static com.sun.javafx.iio.ImageFormatDescription[] getSupportedDescriptions() {
        // Байткод инструкций: 23
        // Вызовы методов: com.sun.javafx.iio.ImageLoaderFactory.getFormatDescription
        // Доступ к полям: com.sun.javafx.iio.ImageStorage.loaderFactories
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static int getNumBands(com.sun.javafx.iio.ImageStorage$ImageType arg0) {
        // Байткод инструкций: 33
        // Вызовы методов: com.sun.javafx.iio.ImageStorage$ImageType.ordinal, java.lang.IllegalArgumentException.<init>
        // Доступ к полям: com.sun.javafx.iio.ImageStorage$1.$SwitchMap$com$sun$javafx$iio$ImageStorage$ImageType
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static void addImageLoaderFactory(com.sun.javafx.iio.ImageLoaderFactory arg0) {
        // Байткод инструкций: 42
        // Вызовы методов: com.sun.javafx.iio.ImageLoaderFactory.getFormatDescription, com.sun.javafx.iio.ImageFormatDescription.getSignatures, java.util.List.iterator, java.util.Iterator.hasNext, java.util.Iterator.next
        // Доступ к полям: com.sun.javafx.iio.ImageStorage.loaderFactoriesBySignature, com.sun.javafx.iio.ImageStorage.maxSignatureLength
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static com.sun.javafx.iio.ImageFrame[] loadAll(java.io.InputStream arg0, com.sun.javafx.iio.ImageLoadListener arg1, double arg2, double arg3, boolean arg4, float arg5, boolean arg6) throws com.sun.javafx.iio.ImageStorageException {
        // Байткод инструкций: 67
        // Строковые константы: "No loader for image data"
        // Вызовы методов: com.sun.javafx.iio.ios.IosImageLoaderFactory.getInstance, com.sun.javafx.iio.ios.IosImageLoaderFactory.createImageLoader, com.sun.javafx.iio.ImageStorage.getLoaderBySignature, com.sun.javafx.iio.ImageStorage.loadAll, com.sun.javafx.iio.ImageStorageException.<init> и другие...
        // Доступ к полям: com.sun.javafx.iio.ImageStorage.isIOS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.sun.javafx.iio.ImageFrame[] loadAll(java.lang.String arg0, com.sun.javafx.iio.ImageLoadListener arg1, double arg2, double arg3, boolean arg4, float arg5, boolean arg6) throws com.sun.javafx.iio.ImageStorageException {
        // Байткод инструкций: 162
        // Строковые константы: "URL can't be null or empty", "image", "No loader for image data"
        // Числовые константы: 1.5
        // Вызовы методов: java.lang.String.isEmpty, com.sun.javafx.iio.ImageStorageException.<init>, com.sun.javafx.iio.common.ImageTools.getScaledImageName, com.sun.javafx.iio.common.ImageTools.createInputStream, com.sun.javafx.util.DataURI.tryParse и другие...
        // Доступ к полям: com.sun.javafx.iio.ImageStorage.isIOS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static synchronized int getMaxSignatureLength() {
        // Байткод инструкций: 29
        // Вызовы методов: java.util.HashMap.keySet, java.util.Set.iterator, java.util.Iterator.hasNext, java.util.Iterator.next, com.sun.javafx.iio.ImageFormatDescription$Signature.getLength
        // Доступ к полям: com.sun.javafx.iio.ImageStorage.maxSignatureLength, com.sun.javafx.iio.ImageStorage.loaderFactoriesBySignature
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private static com.sun.javafx.iio.ImageFrame[] loadAll(com.sun.javafx.iio.ImageLoader arg0, double arg1, double arg2, boolean arg3, float arg4, boolean arg5) throws com.sun.javafx.iio.ImageStorageException {
        // Байткод инструкций: 77
        // Вызовы методов: java.util.ArrayList.<init>, java.lang.Math.round, com.sun.javafx.iio.ImageLoader.load, java.lang.Exception.getMessage, com.sun.javafx.iio.ImageStorageException.<init> и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static com.sun.javafx.iio.ImageLoader getLoaderBySignature(java.io.InputStream arg0, com.sun.javafx.iio.ImageLoadListener arg1) throws java.io.IOException {
        // Байткод инструкций: 55
        // Вызовы методов: com.sun.javafx.iio.ImageStorage.getMaxSignatureLength, com.sun.javafx.iio.common.ImageTools.readFully, java.util.HashMap.entrySet, java.util.Set.iterator, java.util.Iterator.hasNext и другие...
        // Доступ к полям: com.sun.javafx.iio.ImageStorage.loaderFactoriesBySignature
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private ImageStorage() {
        // Байткод инструкций: 3
        // Вызовы методов: java.lang.Object.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
