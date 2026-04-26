package com.sun.javafx.tk.quantum;

// Декомпилировано с демаппингом из: com/sun/javafx/tk/quantum/PrismImageLoader2.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

class PrismImageLoader2 implements com.sun.javafx.tk.ImageLoader {

    // ========== ПОЛЯ ==========
    private static com.sun.javafx.logging.PlatformLogger imageioLogger;
    private com.sun.prism.Image[] images;
    private int[] delayTimes;
    private int loopCount;
    private double width;
    private double height;
    private float pixelScale;
    private java.lang.Exception exception;

    // ========== МЕТОДЫ ==========

    public PrismImageLoader2(java.lang.String arg0, double arg1, double arg2, boolean arg3, float arg4, boolean arg5) {
        // Байткод инструкций: 11
        // Вызовы методов: java.lang.Object.<init>, com.sun.javafx.tk.quantum.PrismImageLoader2.loadAll
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public PrismImageLoader2(java.io.InputStream arg0, double arg1, double arg2, boolean arg3, boolean arg4) {
        // Байткод инструкций: 10
        // Вызовы методов: java.lang.Object.<init>, com.sun.javafx.tk.quantum.PrismImageLoader2.loadAll
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public double getWidth() {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.javafx.tk.quantum.PrismImageLoader2.width
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public double getHeight() {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.javafx.tk.quantum.PrismImageLoader2.height
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public int getFrameCount() {
        // Байткод инструкций: 10
        // Доступ к полям: com.sun.javafx.tk.quantum.PrismImageLoader2.images
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public com.sun.javafx.tk.PlatformImage getFrame(int arg0) {
        // Байткод инструкций: 11
        // Доступ к полям: com.sun.javafx.tk.quantum.PrismImageLoader2.images
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int getFrameDelay(int arg0) {
        // Байткод инструкций: 11
        // Доступ к полям: com.sun.javafx.tk.quantum.PrismImageLoader2.images, com.sun.javafx.tk.quantum.PrismImageLoader2.delayTimes
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int getLoopCount() {
        // Байткод инструкций: 9
        // Доступ к полям: com.sun.javafx.tk.quantum.PrismImageLoader2.images, com.sun.javafx.tk.quantum.PrismImageLoader2.loopCount
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public java.lang.Exception getException() {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.javafx.tk.quantum.PrismImageLoader2.exception
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void loadAll(java.lang.String arg0, double arg1, double arg2, boolean arg3, float arg4, boolean arg5) {
        // Байткод инструкций: 33
        // Вызовы методов: com.sun.javafx.tk.quantum.PrismImageLoader2$PrismLoadListener.<init>, com.sun.javafx.iio.ImageStorage.loadAll, com.sun.javafx.tk.quantum.PrismImageLoader2.convertAll, com.sun.javafx.tk.quantum.PrismImageLoader2.handleException
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void loadAll(java.io.InputStream arg0, double arg1, double arg2, boolean arg3, boolean arg4) {
        // Байткод инструкций: 33
        // Вызовы методов: com.sun.javafx.tk.quantum.PrismImageLoader2$PrismLoadListener.<init>, com.sun.javafx.iio.ImageStorage.loadAll, com.sun.javafx.tk.quantum.PrismImageLoader2.convertAll, com.sun.javafx.tk.quantum.PrismImageLoader2.handleException
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void handleException(com.sun.javafx.iio.ImageStorageException arg0) {
        // Байткод инструкций: 17
        // Вызовы методов: com.sun.javafx.iio.ImageStorageException.getCause, com.sun.javafx.tk.quantum.PrismImageLoader2.handleException
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void handleException(java.lang.Exception arg0) {
        // Байткод инструкций: 10
        // Вызовы методов: java.lang.Exception.printStackTrace
        // Доступ к полям: com.sun.prism.impl.PrismSettings.verbose, java.lang.System.err, com.sun.javafx.tk.quantum.PrismImageLoader2.exception
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void convertAll(com.sun.javafx.iio.ImageFrame[] arg0) {
        // Байткод инструкций: 71
        // Вызовы методов: com.sun.prism.Image.convertImageFrame, com.sun.javafx.iio.ImageFrame.getMetadata, java.lang.Integer.intValue, com.sun.javafx.iio.ImageFrame.getWidth, com.sun.javafx.iio.ImageFrame.getHeight и другие...
        // Доступ к полям: com.sun.javafx.tk.quantum.PrismImageLoader2.images, com.sun.javafx.tk.quantum.PrismImageLoader2.delayTimes, com.sun.javafx.iio.ImageMetadata.delayTime, com.sun.javafx.iio.ImageMetadata.loopCount, com.sun.javafx.tk.quantum.PrismImageLoader2.loopCount
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static synchronized com.sun.javafx.logging.PlatformLogger getImageioLogger() {
        // Байткод инструкций: 8
        // Строковые константы: "javafx.scene.image"
        // Вызовы методов: com.sun.javafx.logging.PlatformLogger.getLogger
        // Доступ к полям: com.sun.javafx.tk.quantum.PrismImageLoader2.imageioLogger
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
