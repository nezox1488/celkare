package com.sun.javafx.image.impl;

// Декомпилировано с демаппингом из: com/sun/javafx/image/impl/BaseByteToIntConverter.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

public abstract class BaseByteToIntConverter implements com.sun.javafx.image.ByteToIntPixelConverter {

    // ========== ПОЛЯ ==========
    protected final com.sun.javafx.image.BytePixelGetter getter;
    protected final com.sun.javafx.image.IntPixelSetter setter;
    protected final int nSrcElems;

    // ========== МЕТОДЫ ==========

    BaseByteToIntConverter(com.sun.javafx.image.BytePixelGetter arg0, com.sun.javafx.image.IntPixelSetter arg1) {
        // Байткод инструкций: 13
        // Вызовы методов: java.lang.Object.<init>, com.sun.javafx.image.BytePixelGetter.getNumElements
        // Доступ к полям: com.sun.javafx.image.impl.BaseByteToIntConverter.getter, com.sun.javafx.image.impl.BaseByteToIntConverter.setter, com.sun.javafx.image.impl.BaseByteToIntConverter.nSrcElems
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final com.sun.javafx.image.BytePixelGetter getGetter() {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.javafx.image.impl.BaseByteToIntConverter.getter
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final com.sun.javafx.image.IntPixelSetter getSetter() {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.javafx.image.impl.BaseByteToIntConverter.setter
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    abstract void doConvert(byte[] arg0, int arg1, int arg2, int[] arg3, int arg4, int arg5, int arg6, int arg7);

    abstract void doConvert(java.nio.ByteBuffer arg0, int arg1, int arg2, java.nio.IntBuffer arg3, int arg4, int arg5, int arg6, int arg7);

    public final void convert(byte[] arg0, int arg1, int arg2, int[] arg3, int arg4, int arg5, int arg6, int arg7) {
        // Байткод инструкций: 34
        // Вызовы методов: com.sun.javafx.image.impl.BaseByteToIntConverter.doConvert
        // Доступ к полям: com.sun.javafx.image.impl.BaseByteToIntConverter.nSrcElems
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final void convert(java.nio.ByteBuffer arg0, int arg1, int arg2, java.nio.IntBuffer arg3, int arg4, int arg5, int arg6, int arg7) {
        // Байткод инструкций: 65
        // Вызовы методов: java.nio.ByteBuffer.hasArray, java.nio.IntBuffer.hasArray, java.nio.ByteBuffer.arrayOffset, java.nio.IntBuffer.arrayOffset, java.nio.ByteBuffer.array и другие...
        // Доступ к полям: com.sun.javafx.image.impl.BaseByteToIntConverter.nSrcElems
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final void convert(java.nio.ByteBuffer arg0, int arg1, int arg2, int[] arg3, int arg4, int arg5, int arg6, int arg7) {
        // Байткод инструкций: 61
        // Вызовы методов: java.nio.ByteBuffer.hasArray, java.nio.ByteBuffer.array, java.nio.ByteBuffer.arrayOffset, com.sun.javafx.image.impl.BaseByteToIntConverter.doConvert, java.nio.IntBuffer.wrap и другие...
        // Доступ к полям: com.sun.javafx.image.impl.BaseByteToIntConverter.nSrcElems
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final void convert(byte[] arg0, int arg1, int arg2, java.nio.IntBuffer arg3, int arg4, int arg5, int arg6, int arg7) {
        // Байткод инструкций: 61
        // Вызовы методов: java.nio.IntBuffer.hasArray, java.nio.IntBuffer.array, java.nio.IntBuffer.arrayOffset, com.sun.javafx.image.impl.BaseByteToIntConverter.doConvert, java.nio.ByteBuffer.wrap и другие...
        // Доступ к полям: com.sun.javafx.image.impl.BaseByteToIntConverter.nSrcElems
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public com.sun.javafx.image.PixelSetter getSetter() {
        // Байткод инструкций: 3
        // Вызовы методов: com.sun.javafx.image.impl.BaseByteToIntConverter.getSetter
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.sun.javafx.image.PixelGetter getGetter() {
        // Байткод инструкций: 3
        // Вызовы методов: com.sun.javafx.image.impl.BaseByteToIntConverter.getGetter
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void convert(java.nio.Buffer arg0, int arg1, int arg2, java.nio.Buffer arg3, int arg4, int arg5, int arg6, int arg7) {
        // Байткод инструкций: 13
        // Вызовы методов: com.sun.javafx.image.impl.BaseByteToIntConverter.convert
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
