package com.sun.prism;

// Декомпилировано с демаппингом из: com/sun/prism/Image$BaseAccessor.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

abstract class Image$BaseAccessor extends com.sun.prism.Image$Accessor {

    // ========== ПОЛЯ ==========
    javafx.scene.image.PixelFormat theFormat;
    com.sun.javafx.image.PixelGetter theGetter;
    com.sun.javafx.image.PixelSetter theSetter;
    java.nio.Buffer theBuffer;
    int pixelElems;
    int scanlineElems;
    int offsetElems;
    final com.sun.prism.Image this$0;

    // ========== МЕТОДЫ ==========

    Image$BaseAccessor(com.sun.prism.Image arg0, javafx.scene.image.PixelFormat arg1, java.nio.Buffer arg2, int arg3) {
        // Байткод инструкций: 11
        // Вызовы методов: com.sun.javafx.image.PixelUtils.getGetter, com.sun.prism.Image.getSetterIfWritable, com.sun.prism.Image$BaseAccessor.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    Image$BaseAccessor(com.sun.prism.Image arg0, javafx.scene.image.PixelFormat arg1, com.sun.javafx.image.PixelGetter arg2, com.sun.javafx.image.PixelSetter arg3, java.nio.Buffer arg4, int arg5) {
        // Байткод инструкций: 43
        // Вызовы методов: com.sun.prism.Image$Accessor.<init>, com.sun.prism.PixelFormat.getDataType, com.sun.prism.PixelFormat$DataType.getSizeInBytes
        // Доступ к полям: com.sun.prism.Image$BaseAccessor.this$0, com.sun.prism.Image$BaseAccessor.theFormat, com.sun.prism.Image$BaseAccessor.theGetter, com.sun.prism.Image$BaseAccessor.theSetter, com.sun.prism.Image$BaseAccessor.theBuffer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int getIndex(int arg0, int arg1) {
        // Байткод инструкций: 36
        // Вызовы методов: java.lang.IndexOutOfBoundsException.<init>
        // Доступ к полям: com.sun.prism.Image$BaseAccessor.this$0, com.sun.prism.Image.width, com.sun.prism.Image.height, com.sun.prism.Image$BaseAccessor.offsetElems, com.sun.prism.Image$BaseAccessor.scanlineElems
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public java.nio.Buffer getBuffer() {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.prism.Image$BaseAccessor.theBuffer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.sun.javafx.image.PixelGetter getGetter() {
        // Байткод инструкций: 12
        // Строковые константы: "Unsupported Image type"
        // Вызовы методов: java.lang.UnsupportedOperationException.<init>
        // Доступ к полям: com.sun.prism.Image$BaseAccessor.theGetter
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.sun.javafx.image.PixelSetter getSetter() {
        // Байткод инструкций: 12
        // Строковые константы: "Unsupported Image type"
        // Вызовы методов: java.lang.UnsupportedOperationException.<init>
        // Доступ к полям: com.sun.prism.Image$BaseAccessor.theSetter
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public javafx.scene.image.PixelFormat getPlatformPixelFormat() {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.prism.Image$BaseAccessor.theFormat
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean isWritable() {
        // Байткод инструкций: 9
        // Доступ к полям: com.sun.prism.Image$BaseAccessor.theSetter
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public com.sun.javafx.tk.PlatformImage promoteToWritableImage() {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.prism.Image$BaseAccessor.this$0
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int getArgb(int arg0, int arg1) {
        // Байткод инструкций: 10
        // Вызовы методов: com.sun.prism.Image$BaseAccessor.getGetter, com.sun.prism.Image$BaseAccessor.getBuffer, com.sun.prism.Image$BaseAccessor.getIndex, com.sun.javafx.image.PixelGetter.getArgb
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public void setArgb(int arg0, int arg1, int arg2) {
        // Байткод инструкций: 11
        // Вызовы методов: com.sun.prism.Image$BaseAccessor.getSetter, com.sun.prism.Image$BaseAccessor.getBuffer, com.sun.prism.Image$BaseAccessor.getIndex, com.sun.javafx.image.PixelSetter.setArgb
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void getPixels(int arg0, int arg1, int arg2, int arg3, javafx.scene.image.WritablePixelFormat arg4, java.nio.Buffer arg5, int arg6) {
        // Байткод инструкций: 27
        // Вызовы методов: com.sun.javafx.image.PixelUtils.getSetter, com.sun.prism.Image$BaseAccessor.getGetter, com.sun.javafx.image.PixelUtils.getConverter, java.nio.Buffer.position, com.sun.prism.Image$BaseAccessor.getBuffer
        // Доступ к полям: com.sun.prism.Image$BaseAccessor.scanlineElems
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setPixels(int arg0, int arg1, int arg2, int arg3, javafx.scene.image.PixelFormat arg4, java.nio.Buffer arg5, int arg6) {
        // Байткод инструкций: 27
        // Вызовы методов: com.sun.javafx.image.PixelUtils.getGetter, com.sun.prism.Image$BaseAccessor.getSetter, com.sun.javafx.image.PixelUtils.getConverter, java.nio.Buffer.position, com.sun.prism.Image$BaseAccessor.getBuffer
        // Доступ к полям: com.sun.prism.Image$BaseAccessor.scanlineElems
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
