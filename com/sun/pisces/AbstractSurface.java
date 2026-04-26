package com.sun.pisces;

// Декомпилировано с демаппингом из: com/sun/pisces/AbstractSurface.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

public abstract class AbstractSurface implements com.sun.pisces.Surface {

    // ========== ПОЛЯ ==========
    private long nativePtr;
    private int width;
    private int height;

    // ========== МЕТОДЫ ==========

    AbstractSurface(int arg0, int arg1) {
        // Байткод инструкций: 47
        // Строковые константы: "WIDTH must be positive", "HEIGHT must be positive", "WIDTH * HEIGHT is too large"
        // Вызовы методов: java.lang.Object.<init>, java.lang.IllegalArgumentException.<init>, java.lang.Integer.numberOfLeadingZeros
        // Доступ к полям: com.sun.pisces.AbstractSurface.nativePtr, com.sun.pisces.AbstractSurface.width, com.sun.pisces.AbstractSurface.height
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void addDisposerRecord() {
        // Байткод инструкций: 8
        // Вызовы методов: com.sun.pisces.AbstractSurface$AbstractSurfaceDisposerRecord.<init>, com.sun.prism.impl.Disposer.addRecord
        // Доступ к полям: com.sun.pisces.AbstractSurface.nativePtr
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final void getRGB(int[] arg0, int arg1, int arg2, int arg3, int arg4, int arg5, int arg6) {
        // Байткод инструкций: 20
        // Вызовы методов: com.sun.pisces.AbstractSurface.rgbCheck, com.sun.pisces.AbstractSurface.getRGBImpl
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private native void getRGBImpl(int[] arg0, int arg1, int arg2, int arg3, int arg4, int arg5, int arg6);

    public final void setRGB(int[] arg0, int arg1, int arg2, int arg3, int arg4, int arg5, int arg6) {
        // Байткод инструкций: 20
        // Вызовы методов: com.sun.pisces.AbstractSurface.rgbCheck, com.sun.pisces.AbstractSurface.setRGBImpl
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private native void setRGBImpl(int[] arg0, int arg1, int arg2, int arg3, int arg4, int arg5, int arg6);

    private void rgbCheck(int arg0, int arg1, int arg2, int arg3, int arg4, int arg5, int arg6) {
        // Байткод инструкций: 128
        // Строковые константы: "X is out of surface", "Y is out of surface", "WIDTH must be positive" и еще 8
        // Вызовы методов: java.lang.IllegalArgumentException.<init>, java.lang.Integer.numberOfLeadingZeros и другие...
        // Доступ к полям: com.sun.pisces.AbstractSurface.width, com.sun.pisces.AbstractSurface.height
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static native void disposeNative(long arg0);

    public final int getWidth() {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.pisces.AbstractSurface.width
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public final int getHeight() {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.pisces.AbstractSurface.height
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

}
