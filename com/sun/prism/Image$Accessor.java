package com.sun.prism;

// Декомпилировано с демаппингом из: com/sun/prism/Image$Accessor.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

abstract class Image$Accessor {

    // ========== ПОЛЯ ==========
    final com.sun.prism.Image this$0;

    // ========== МЕТОДЫ ==========

    Image$Accessor(com.sun.prism.Image arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: com.sun.prism.Image$Accessor.this$0
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public abstract int getArgb(int arg0, int arg1);

    public abstract void setArgb(int arg0, int arg1, int arg2);

    public abstract javafx.scene.image.PixelFormat getPlatformPixelFormat();

    public abstract boolean isWritable();

    public abstract com.sun.javafx.tk.PlatformImage promoteToWritableImage();

    public abstract void getPixels(int arg0, int arg1, int arg2, int arg3, javafx.scene.image.WritablePixelFormat arg4, java.nio.Buffer arg5, int arg6);

    public abstract void getPixels(int arg0, int arg1, int arg2, int arg3, javafx.scene.image.WritablePixelFormat arg4, byte[] arg5, int arg6, int arg7);

    public abstract void getPixels(int arg0, int arg1, int arg2, int arg3, javafx.scene.image.WritablePixelFormat arg4, int[] arg5, int arg6, int arg7);

    public abstract void setPixels(int arg0, int arg1, int arg2, int arg3, javafx.scene.image.PixelFormat arg4, java.nio.Buffer arg5, int arg6);

    public abstract void setPixels(int arg0, int arg1, int arg2, int arg3, javafx.scene.image.PixelFormat arg4, byte[] arg5, int arg6, int arg7);

    public abstract void setPixels(int arg0, int arg1, int arg2, int arg3, javafx.scene.image.PixelFormat arg4, int[] arg5, int arg6, int arg7);

    public abstract void setPixels(int arg0, int arg1, int arg2, int arg3, javafx.scene.image.PixelReader arg4, int arg5, int arg6);

}
