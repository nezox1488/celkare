package com.sun.javafx.tk.quantum;

// Декомпилировано с демаппингом из: com/sun/javafx/tk/quantum/PixelUtils.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

class PixelUtils {

    // ========== ПОЛЯ ==========
    private static com.sun.javafx.iio.ImageFormatDescription[] supportedFormats;

    // ========== МЕТОДЫ ==========

    private PixelUtils() {
        // Байткод инструкций: 3
        // Вызовы методов: java.lang.Object.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected static boolean supportedFormatType(java.lang.String arg0) {
        // Байткод инструкций: 41
        // Вызовы методов: com.sun.javafx.iio.ImageFormatDescription.getExtensions, java.util.List.iterator, java.util.Iterator.hasNext, java.util.Iterator.next, java.lang.String.endsWith
        // Доступ к полям: com.sun.javafx.tk.quantum.PixelUtils.supportedFormats
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static com.sun.glass.ui.Pixels imageToPixels(com.sun.prism.Image arg0) {
        // Байткод инструкций: 139
        // Строковые константы: "non-RGB image format", "INT_ARGB_PRE only supported fo..."
        // Вызовы методов: com.sun.prism.Image.getDataType, com.sun.glass.ui.Application.GetApplication, com.sun.glass.ui.Pixels.getNativeFormat, com.sun.prism.Image.getPixelBuffer, com.sun.prism.Image.getWidth и другие...
        // Доступ к полям: com.sun.prism.PixelFormat$DataType.BYTE, com.sun.prism.PixelFormat.BYTE_BGRA_PRE, com.sun.prism.PixelFormat$DataType.INT, java.nio.ByteOrder.LITTLE_ENDIAN
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.sun.prism.Image pixelsToImage(com.sun.glass.ui.Pixels arg0) {
        // Байткод инструкций: 60
        // Вызовы методов: com.sun.glass.ui.Pixels.getPixels, com.sun.glass.ui.Pixels.getBytesPerComponent, java.nio.Buffer.capacity, java.nio.ByteBuffer.allocateDirect, java.nio.ByteBuffer.put и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
