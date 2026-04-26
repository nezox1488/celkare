package javafx.scene.image;

// Декомпилировано с демаппингом из: javafx/scene/image/WritableImage$2.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

class WritableImage$2 implements javafx.scene.image.PixelWriter {

    // ========== ПОЛЯ ==========
    javafx.beans.property.ReadOnlyObjectProperty pimgprop;
    final javafx.scene.image.WritableImage this$0;

    // ========== МЕТОДЫ ==========

    WritableImage$2(javafx.scene.image.WritableImage arg0) {
        // Байткод инструкций: 11
        // Вызовы методов: java.lang.Object.<init>, javafx.scene.image.WritableImage.acc_platformImageProperty
        // Доступ к полям: javafx.scene.image.WritableImage$2.this$0, javafx.scene.image.WritableImage$2.pimgprop
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public javafx.scene.image.PixelFormat getPixelFormat() {
        // Байткод инструкций: 7
        // Вызовы методов: javafx.scene.image.WritableImage.getWritablePlatformImage, com.sun.javafx.tk.PlatformImage.getPlatformPixelFormat
        // Доступ к полям: javafx.scene.image.WritableImage$2.this$0
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void setArgb(int arg0, int arg1, int arg2) {
        // Байткод инструкций: 11
        // Вызовы методов: javafx.scene.image.WritableImage.getWritablePlatformImage, com.sun.javafx.tk.PlatformImage.setArgb, javafx.scene.image.WritableImage.pixelsDirty
        // Доступ к полям: javafx.scene.image.WritableImage$2.this$0
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setColor(int arg0, int arg1, javafx.scene.paint.Color arg2) {
        // Байткод инструкций: 54
        // Строковые константы: "Color cannot be null"
        // Числовые константы: 255.0, 255.0, 255.0, 255.0
        // Вызовы методов: java.lang.NullPointerException.<init>, javafx.scene.paint.Color.getOpacity, java.lang.Math.round, javafx.scene.paint.Color.getRed, javafx.scene.paint.Color.getGreen и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setPixels(int arg0, int arg1, int arg2, int arg3, javafx.scene.image.PixelFormat arg4, java.nio.Buffer arg5, int arg6) {
        // Байткод инструкций: 33
        // Строковые константы: "PixelFormat cannot be null", "Buffer cannot be null"
        // Вызовы методов: java.lang.NullPointerException.<init>, javafx.scene.image.WritableImage.getWritablePlatformImage, com.sun.javafx.tk.PlatformImage.setPixels, javafx.scene.image.WritableImage.pixelsDirty
        // Доступ к полям: javafx.scene.image.WritableImage$2.this$0
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setPixels(int arg0, int arg1, int arg2, int arg3, javafx.scene.image.PixelFormat arg4, byte[] arg5, int arg6, int arg7) {
        // Байткод инструкций: 34
        // Строковые константы: "PixelFormat cannot be null", "Buffer cannot be null"
        // Вызовы методов: java.lang.NullPointerException.<init>, javafx.scene.image.WritableImage.getWritablePlatformImage, com.sun.javafx.tk.PlatformImage.setPixels, javafx.scene.image.WritableImage.pixelsDirty
        // Доступ к полям: javafx.scene.image.WritableImage$2.this$0
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setPixels(int arg0, int arg1, int arg2, int arg3, javafx.scene.image.PixelFormat arg4, int[] arg5, int arg6, int arg7) {
        // Байткод инструкций: 34
        // Строковые константы: "PixelFormat cannot be null", "Buffer cannot be null"
        // Вызовы методов: java.lang.NullPointerException.<init>, javafx.scene.image.WritableImage.getWritablePlatformImage, com.sun.javafx.tk.PlatformImage.setPixels, javafx.scene.image.WritableImage.pixelsDirty
        // Доступ к полям: javafx.scene.image.WritableImage$2.this$0
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setPixels(int arg0, int arg1, int arg2, int arg3, javafx.scene.image.PixelReader arg4, int arg5, int arg6) {
        // Байткод инструкций: 25
        // Строковые константы: "Reader cannot be null"
        // Вызовы методов: java.lang.NullPointerException.<init>, javafx.scene.image.WritableImage.getWritablePlatformImage, com.sun.javafx.tk.PlatformImage.setPixels, javafx.scene.image.WritableImage.pixelsDirty
        // Доступ к полям: javafx.scene.image.WritableImage$2.this$0
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
