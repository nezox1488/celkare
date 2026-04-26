package com.sun.glass.ui;

// Декомпилировано с демаппингом из: com/sun/glass/ui/Pixels.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

public abstract class Pixels {

    // ========== ПОЛЯ ==========
    protected final int width;
    protected final int height;
    protected final int bytesPerComponent;
    protected final java.nio.ByteBuffer bytes;
    protected final java.nio.IntBuffer ints;
    private final float scalex;
    private final float scaley;

    // ========== МЕТОДЫ ==========

    public static int getNativeFormat() {
        // Байткод инструкций: 4
        // Вызовы методов: com.sun.glass.ui.Application.checkEventThread, com.sun.glass.ui.Application.GetApplication, com.sun.glass.ui.Application.staticPixels_getNativeFormat
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    protected Pixels(int arg0, int arg1, java.nio.ByteBuffer arg2) {
        // Байткод инструкций: 63
        // Вызовы методов: java.lang.Object.<init>, java.nio.ByteBuffer.slice, java.nio.ByteBuffer.capacity, java.lang.IllegalArgumentException.<init> и другие...
        // Доступ к полям: com.sun.glass.ui.Pixels.width, com.sun.glass.ui.Pixels.height, com.sun.glass.ui.Pixels.bytesPerComponent, com.sun.glass.ui.Pixels.bytes, com.sun.glass.ui.Pixels.ints
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected Pixels(int arg0, int arg1, java.nio.IntBuffer arg2) {
        // Байткод инструкций: 59
        // Вызовы методов: java.lang.Object.<init>, java.nio.IntBuffer.slice, java.nio.IntBuffer.capacity, java.lang.IllegalArgumentException.<init> и другие...
        // Доступ к полям: com.sun.glass.ui.Pixels.width, com.sun.glass.ui.Pixels.height, com.sun.glass.ui.Pixels.bytesPerComponent, com.sun.glass.ui.Pixels.ints, com.sun.glass.ui.Pixels.bytes
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected Pixels(int arg0, int arg1, java.nio.IntBuffer arg2, float arg3, float arg4) {
        // Байткод инструкций: 59
        // Вызовы методов: java.lang.Object.<init>, java.nio.IntBuffer.slice, java.nio.IntBuffer.capacity, java.lang.IllegalArgumentException.<init> и другие...
        // Доступ к полям: com.sun.glass.ui.Pixels.width, com.sun.glass.ui.Pixels.height, com.sun.glass.ui.Pixels.bytesPerComponent, com.sun.glass.ui.Pixels.ints, com.sun.glass.ui.Pixels.bytes
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final float getScaleX() {
        // Байткод инструкций: 4
        // Вызовы методов: com.sun.glass.ui.Application.checkEventThread
        // Доступ к полям: com.sun.glass.ui.Pixels.scalex
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public final float getScaleY() {
        // Байткод инструкций: 4
        // Вызовы методов: com.sun.glass.ui.Application.checkEventThread
        // Доступ к полям: com.sun.glass.ui.Pixels.scaley
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public final float getScaleXUnsafe() {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.glass.ui.Pixels.scalex
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public final float getScaleYUnsafe() {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.glass.ui.Pixels.scaley
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public final int getWidth() {
        // Байткод инструкций: 4
        // Вызовы методов: com.sun.glass.ui.Application.checkEventThread
        // Доступ к полям: com.sun.glass.ui.Pixels.width
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public final int getWidthUnsafe() {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.glass.ui.Pixels.width
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public final int getHeight() {
        // Байткод инструкций: 4
        // Вызовы методов: com.sun.glass.ui.Application.checkEventThread
        // Доступ к полям: com.sun.glass.ui.Pixels.height
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public final int getHeightUnsafe() {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.glass.ui.Pixels.height
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public final int getBytesPerComponent() {
        // Байткод инструкций: 4
        // Вызовы методов: com.sun.glass.ui.Application.checkEventThread
        // Доступ к полям: com.sun.glass.ui.Pixels.bytesPerComponent
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public final java.nio.Buffer getPixels() {
        // Байткод инструкций: 27
        // Строковые константы: "Unexpected Pixels state."
        // Вызовы методов: java.nio.ByteBuffer.rewind, java.nio.IntBuffer.rewind, java.lang.RuntimeException.<init>
        // Доступ к полям: com.sun.glass.ui.Pixels.bytes, com.sun.glass.ui.Pixels.ints
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final java.nio.Buffer getBuffer() {
        // Байткод инструкций: 19
        // Строковые константы: "Unexpected Pixels state."
        // Вызовы методов: java.lang.RuntimeException.<init>
        // Доступ к полям: com.sun.glass.ui.Pixels.bytes, com.sun.glass.ui.Pixels.ints
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final java.nio.ByteBuffer asByteBuffer() {
        // Байткод инструкций: 22
        // Вызовы методов: com.sun.glass.ui.Application.checkEventThread, com.sun.glass.ui.Pixels.getWidth, com.sun.glass.ui.Pixels.getHeight, java.nio.ByteBuffer.allocateDirect, java.nio.ByteOrder.nativeOrder
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final void asByteBuffer(java.nio.ByteBuffer arg0) {
        // Байткод инструкций: 30
        // Строковые константы: "Expected direct buffer.", "Too small buffer."
        // Вызовы методов: com.sun.glass.ui.Application.checkEventThread, java.nio.ByteBuffer.isDirect, java.lang.RuntimeException.<init>, java.nio.ByteBuffer.remaining, com.sun.glass.ui.Pixels.getWidth
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void attachData(long arg0) {
        // Байткод инструкций: 71
        // Вызовы методов: java.nio.IntBuffer.isDirect, java.nio.IntBuffer.array, java.nio.IntBuffer.arrayOffset, com.sun.glass.ui.Pixels._attachInt, java.nio.ByteBuffer.isDirect и другие...
        // Доступ к полям: com.sun.glass.ui.Pixels.ints, com.sun.glass.ui.Pixels.width, com.sun.glass.ui.Pixels.height, com.sun.glass.ui.Pixels.bytes
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected abstract void _fillDirectByteBuffer(java.nio.ByteBuffer arg0);

    protected abstract void _attachInt(long arg0, int arg1, int arg2, java.nio.IntBuffer arg3, int[] arg4, int arg5);

    protected abstract void _attachByte(long arg0, int arg1, int arg2, java.nio.ByteBuffer arg3, byte[] arg4, int arg5);

    public final boolean equals(java.lang.Object arg0) {
        // Байткод инструкций: 57
        // Вызовы методов: com.sun.glass.ui.Application.checkEventThread, java.lang.Object.getClass, java.lang.Object.equals, com.sun.glass.ui.Pixels.getWidth, com.sun.glass.ui.Pixels.getHeight и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public final int hashCode() {
        // Байткод инструкций: 21
        // Вызовы методов: com.sun.glass.ui.Application.checkEventThread, com.sun.glass.ui.Pixels.getWidth, com.sun.glass.ui.Pixels.getHeight, com.sun.glass.ui.Pixels.asByteBuffer, java.nio.ByteBuffer.hashCode
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

}
