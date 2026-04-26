package javafx.scene.image;

// Декомпилировано с демаппингом из: javafx/scene/image/WritableImage.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

public class WritableImage extends javafx.scene.image.Image {

    // ========== ПОЛЯ ==========
    private com.sun.javafx.tk.ImageLoader tkImageLoader;
    private javafx.scene.image.PixelBuffer pixelBuffer;
    private javafx.scene.image.PixelWriter writer;

    // ========== МЕТОДЫ ==========

    public WritableImage(int arg0, int arg1) {
        // Байткод инструкций: 8
        // Вызовы методов: javafx.scene.image.Image.<init>
        // Доступ к полям: javafx.scene.image.WritableImage.pixelBuffer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public WritableImage(javafx.scene.image.PixelBuffer arg0) {
        // Байткод инструкций: 14
        // Вызовы методов: javafx.scene.image.WritableImage.validatePixelBuffer, javafx.scene.image.Image.<init>, javafx.scene.image.PixelBuffer.addImage
        // Доступ к полям: javafx.scene.image.WritableImage.pixelBuffer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public WritableImage(javafx.scene.image.PixelReader arg0, int arg1, int arg2) {
        // Байткод инструкций: 18
        // Вызовы методов: javafx.scene.image.Image.<init>, javafx.scene.image.WritableImage.getPixelWriter, javafx.scene.image.PixelWriter.setPixels
        // Доступ к полям: javafx.scene.image.WritableImage.pixelBuffer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public WritableImage(javafx.scene.image.PixelReader arg0, int arg1, int arg2, int arg3, int arg4) {
        // Байткод инструкций: 18
        // Вызовы методов: javafx.scene.image.Image.<init>, javafx.scene.image.WritableImage.getPixelWriter, javafx.scene.image.PixelWriter.setPixels
        // Доступ к полям: javafx.scene.image.WritableImage.pixelBuffer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    boolean isAnimation() {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    boolean pixelsReadable() {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    void bufferDirty(com.sun.javafx.geom.Rectangle arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: javafx.scene.image.WritableImage.getWritablePlatformImage, com.sun.javafx.tk.PlatformImage.bufferDirty, javafx.scene.image.WritableImage.pixelsDirty
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static javafx.scene.image.PixelBuffer validatePixelBuffer(javafx.scene.image.PixelBuffer arg0) {
        // Байткод инструкций: 5
        // Строковые константы: "pixelBuffer must not be null."
        // Вызовы методов: java.util.Objects.requireNonNull
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final javafx.scene.image.PixelWriter getPixelWriter() {
        // Байткод инструкций: 34
        // Строковые константы: "PixelWriter is not supported w..."
        // Вызовы методов: java.lang.UnsupportedOperationException.<init>, javafx.scene.image.WritableImage.getProgress, javafx.scene.image.WritableImage.isError, javafx.scene.image.WritableImage$2.<init>
        // Доступ к полям: javafx.scene.image.WritableImage.pixelBuffer, javafx.scene.image.WritableImage.writer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void loadTkImage(java.lang.Object arg0) {
        // Байткод инструкций: 45
        // Строковые константы: "Size of loader does not match ..."
        // Вызовы методов: java.lang.IllegalArgumentException.<init>, com.sun.javafx.tk.ImageLoader.getWidth, javafx.scene.image.WritableImage.getWidth, com.sun.javafx.tk.ImageLoader.getHeight, javafx.scene.image.WritableImage.getHeight
        // Доступ к полям: javafx.scene.image.WritableImage.tkImageLoader
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private java.lang.Object getTkImageLoader() {
        // Байткод инструкций: 3
        // Доступ к полям: javafx.scene.image.WritableImage.tkImageLoader
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
