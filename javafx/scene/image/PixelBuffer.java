package javafx.scene.image;

// Декомпилировано с демаппингом из: javafx/scene/image/PixelBuffer.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

public class PixelBuffer {

    // ========== ПОЛЯ ==========
    private final java.nio.Buffer buffer;
    private final int width;
    private final int height;
    private final javafx.scene.image.PixelFormat pixelFormat;
    private final java.util.List imageRefs;

    // ========== МЕТОДЫ ==========

    public PixelBuffer(int arg0, int arg1, java.nio.Buffer arg2, javafx.scene.image.PixelFormat arg3) {
        // Байткод инструкций: 98
        // Строковые константы: "buffer must not be null.", "pixelFormat must not be null.", "PixelBuffer dimensions must be..." и еще 4
        // Вызовы методов: java.lang.Object.<init>, java.util.Objects.requireNonNull, java.lang.IllegalArgumentException.<init>, javafx.scene.image.PixelFormat.getType, javafx.scene.image.PixelFormat$Type.ordinal и другие...
        // Доступ к полям: javafx.scene.image.PixelBuffer$1.$SwitchMap$javafx$scene$image$PixelFormat$Type, javafx.scene.image.PixelBuffer.buffer, javafx.scene.image.PixelBuffer.width, javafx.scene.image.PixelBuffer.height, javafx.scene.image.PixelBuffer.pixelFormat
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.nio.Buffer getBuffer() {
        // Байткод инструкций: 3
        // Доступ к полям: javafx.scene.image.PixelBuffer.buffer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int getWidth() {
        // Байткод инструкций: 3
        // Доступ к полям: javafx.scene.image.PixelBuffer.width
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int getHeight() {
        // Байткод инструкций: 3
        // Доступ к полям: javafx.scene.image.PixelBuffer.height
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public javafx.scene.image.PixelFormat getPixelFormat() {
        // Байткод инструкций: 3
        // Доступ к полям: javafx.scene.image.PixelBuffer.pixelFormat
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void updateBuffer(javafx.util.Callback arg0) {
        // Байткод инструкций: 63
        // Строковые константы: "callback must not be null."
        // Вызовы методов: com.sun.javafx.tk.Toolkit.getToolkit, com.sun.javafx.tk.Toolkit.checkFxUserThread, java.util.Objects.requireNonNull, javafx.util.Callback.call, javafx.geometry.Rectangle2D.getWidth и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void bufferDirty(com.sun.javafx.geom.Rectangle arg0) {
        // Байткод инструкций: 27
        // Вызовы методов: java.util.List.iterator, java.util.Iterator.hasNext, java.util.Iterator.next, java.lang.ref.WeakReference.get, javafx.scene.image.WritableImage.bufferDirty
        // Доступ к полям: javafx.scene.image.PixelBuffer.imageRefs
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    void addImage(javafx.scene.image.WritableImage arg0) {
        // Байткод инструкций: 14
        // Вызовы методов: java.lang.ref.WeakReference.<init>, java.util.List.add, java.util.List.removeIf
        // Доступ к полям: javafx.scene.image.PixelBuffer.imageRefs
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static boolean lambda$addImage$0(java.lang.ref.WeakReference arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: java.lang.ref.WeakReference.get
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

}
