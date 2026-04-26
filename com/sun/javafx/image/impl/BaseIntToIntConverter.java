package com.sun.javafx.image.impl;

// Декомпилировано с демаппингом из: com/sun/javafx/image/impl/BaseIntToIntConverter.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

public abstract class BaseIntToIntConverter implements com.sun.javafx.image.IntToIntPixelConverter {

    // ========== ПОЛЯ ==========
    protected final com.sun.javafx.image.IntPixelGetter getter;
    protected final com.sun.javafx.image.IntPixelSetter setter;

    // ========== МЕТОДЫ ==========

    public BaseIntToIntConverter(com.sun.javafx.image.IntPixelGetter arg0, com.sun.javafx.image.IntPixelSetter arg1) {
        // Байткод инструкций: 9
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: com.sun.javafx.image.impl.BaseIntToIntConverter.getter, com.sun.javafx.image.impl.BaseIntToIntConverter.setter
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final com.sun.javafx.image.IntPixelGetter getGetter() {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.javafx.image.impl.BaseIntToIntConverter.getter
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final com.sun.javafx.image.IntPixelSetter getSetter() {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.javafx.image.impl.BaseIntToIntConverter.setter
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    abstract void doConvert(int[] arg0, int arg1, int arg2, int[] arg3, int arg4, int arg5, int arg6, int arg7);

    abstract void doConvert(java.nio.IntBuffer arg0, int arg1, int arg2, java.nio.IntBuffer arg3, int arg4, int arg5, int arg6, int arg7);

    public final void convert(int[] arg0, int arg1, int arg2, int[] arg3, int arg4, int arg5, int arg6, int arg7) {
        // Байткод инструкций: 31
        // Вызовы методов: com.sun.javafx.image.impl.BaseIntToIntConverter.doConvert
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final void convert(java.nio.IntBuffer arg0, int arg1, int arg2, java.nio.IntBuffer arg3, int arg4, int arg5, int arg6, int arg7) {
        // Байткод инструкций: 62
        // Вызовы методов: java.nio.IntBuffer.hasArray, java.nio.IntBuffer.arrayOffset, java.nio.IntBuffer.array, com.sun.javafx.image.impl.BaseIntToIntConverter.doConvert и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final void convert(java.nio.IntBuffer arg0, int arg1, int arg2, int[] arg3, int arg4, int arg5, int arg6, int arg7) {
        // Байткод инструкций: 58
        // Вызовы методов: java.nio.IntBuffer.hasArray, java.nio.IntBuffer.array, java.nio.IntBuffer.arrayOffset, com.sun.javafx.image.impl.BaseIntToIntConverter.doConvert, java.nio.IntBuffer.wrap и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final void convert(int[] arg0, int arg1, int arg2, java.nio.IntBuffer arg3, int arg4, int arg5, int arg6, int arg7) {
        // Байткод инструкций: 58
        // Вызовы методов: java.nio.IntBuffer.hasArray, java.nio.IntBuffer.array, java.nio.IntBuffer.arrayOffset, com.sun.javafx.image.impl.BaseIntToIntConverter.doConvert, java.nio.IntBuffer.wrap и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static com.sun.javafx.image.IntToIntPixelConverter create(com.sun.javafx.image.IntPixelAccessor arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.sun.javafx.image.impl.BaseIntToIntConverter$IntAnyToSameConverter.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.sun.javafx.image.PixelSetter getSetter() {
        // Байткод инструкций: 3
        // Вызовы методов: com.sun.javafx.image.impl.BaseIntToIntConverter.getSetter
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.sun.javafx.image.PixelGetter getGetter() {
        // Байткод инструкций: 3
        // Вызовы методов: com.sun.javafx.image.impl.BaseIntToIntConverter.getGetter
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void convert(java.nio.Buffer arg0, int arg1, int arg2, java.nio.Buffer arg3, int arg4, int arg5, int arg6, int arg7) {
        // Байткод инструкций: 13
        // Вызовы методов: com.sun.javafx.image.impl.BaseIntToIntConverter.convert
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
