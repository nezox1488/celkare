package com.sun.prism;

// Декомпилировано с демаппингом из: com/sun/prism/Image$ScaledAccessor.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

class Image$ScaledAccessor extends com.sun.prism.Image$Accessor {

    // ========== ПОЛЯ ==========
    com.sun.prism.Image$Accessor theDelegate;
    float pixelScale;
    final com.sun.prism.Image this$0;

    // ========== МЕТОДЫ ==========

    Image$ScaledAccessor(com.sun.prism.Image arg0, com.sun.prism.Image$Accessor arg1, float arg2) {
        // Байткод инструкций: 13
        // Вызовы методов: com.sun.prism.Image$Accessor.<init>
        // Доступ к полям: com.sun.prism.Image$ScaledAccessor.this$0, com.sun.prism.Image$ScaledAccessor.theDelegate, com.sun.prism.Image$ScaledAccessor.pixelScale
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private int scale(int arg0) {
        // Байткод инструкций: 9
        // Числовые константы: 0.5
        // Доступ к полям: com.sun.prism.Image$ScaledAccessor.pixelScale
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int getArgb(int arg0, int arg1) {
        // Байткод инструкций: 10
        // Вызовы методов: com.sun.prism.Image$ScaledAccessor.scale, com.sun.prism.Image$Accessor.getArgb
        // Доступ к полям: com.sun.prism.Image$ScaledAccessor.theDelegate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public void setArgb(int arg0, int arg1, int arg2) {
        // Байткод инструкций: 5
        // Строковые константы: "Pixel setting for scaled image..."
        // Вызовы методов: java.lang.UnsupportedOperationException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public javafx.scene.image.PixelFormat getPlatformPixelFormat() {
        // Байткод инструкций: 4
        // Вызовы методов: com.sun.prism.Image$Accessor.getPlatformPixelFormat
        // Доступ к полям: com.sun.prism.Image$ScaledAccessor.theDelegate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean isWritable() {
        // Байткод инструкций: 4
        // Вызовы методов: com.sun.prism.Image$Accessor.isWritable
        // Доступ к полям: com.sun.prism.Image$ScaledAccessor.theDelegate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public com.sun.javafx.tk.PlatformImage promoteToWritableImage() {
        // Байткод инструкций: 5
        // Строковые константы: "Pixel setting for scaled image..."
        // Вызовы методов: java.lang.UnsupportedOperationException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void getPixels(int arg0, int arg1, int arg2, int arg3, javafx.scene.image.WritablePixelFormat arg4, java.nio.Buffer arg5, int arg6) {
        // Байткод инструкций: 59
        // Вызовы методов: com.sun.javafx.image.PixelUtils.getSetter, java.nio.Buffer.position, com.sun.javafx.image.PixelSetter.getNumElements, com.sun.prism.Image$ScaledAccessor.scale, com.sun.prism.Image$Accessor.getArgb и другие...
        // Доступ к полям: com.sun.prism.Image$ScaledAccessor.theDelegate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void getPixels(int arg0, int arg1, int arg2, int arg3, javafx.scene.image.WritablePixelFormat arg4, byte[] arg5, int arg6, int arg7) {
        // Байткод инструкций: 17
        // Вызовы методов: java.nio.ByteBuffer.wrap, java.nio.ByteBuffer.position, com.sun.prism.Image$ScaledAccessor.getPixels
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void getPixels(int arg0, int arg1, int arg2, int arg3, javafx.scene.image.WritablePixelFormat arg4, int[] arg5, int arg6, int arg7) {
        // Байткод инструкций: 17
        // Вызовы методов: java.nio.IntBuffer.wrap, java.nio.IntBuffer.position, com.sun.prism.Image$ScaledAccessor.getPixels
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setPixels(int arg0, int arg1, int arg2, int arg3, javafx.scene.image.PixelFormat arg4, java.nio.Buffer arg5, int arg6) {
        // Байткод инструкций: 5
        // Строковые константы: "Pixel setting for scaled image..."
        // Вызовы методов: java.lang.UnsupportedOperationException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setPixels(int arg0, int arg1, int arg2, int arg3, javafx.scene.image.PixelFormat arg4, byte[] arg5, int arg6, int arg7) {
        // Байткод инструкций: 5
        // Строковые константы: "Pixel setting for scaled image..."
        // Вызовы методов: java.lang.UnsupportedOperationException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setPixels(int arg0, int arg1, int arg2, int arg3, javafx.scene.image.PixelFormat arg4, int[] arg5, int arg6, int arg7) {
        // Байткод инструкций: 5
        // Строковые константы: "Pixel setting for scaled image..."
        // Вызовы методов: java.lang.UnsupportedOperationException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setPixels(int arg0, int arg1, int arg2, int arg3, javafx.scene.image.PixelReader arg4, int arg5, int arg6) {
        // Байткод инструкций: 5
        // Строковые константы: "Pixel setting for scaled image..."
        // Вызовы методов: java.lang.UnsupportedOperationException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
