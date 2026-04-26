package com.sun.javafx.image.impl;

// Декомпилировано с демаппингом из: com/sun/javafx/image/impl/BaseIntToByteConverter.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

public abstract class BaseIntToByteConverter implements com.sun.javafx.image.IntToBytePixelConverter {

    // ========== ПОЛЯ ==========
    protected final com.sun.javafx.image.IntPixelGetter getter;
    protected final com.sun.javafx.image.BytePixelSetter setter;
    protected final int nDstElems;

    // ========== МЕТОДЫ ==========

    BaseIntToByteConverter(com.sun.javafx.image.IntPixelGetter arg0, com.sun.javafx.image.BytePixelSetter arg1) {
        // Байткод инструкций: 13
        // Вызовы методов: java.lang.Object.<init>, com.sun.javafx.image.BytePixelSetter.getNumElements
        // Доступ к полям: com.sun.javafx.image.impl.BaseIntToByteConverter.getter, com.sun.javafx.image.impl.BaseIntToByteConverter.setter, com.sun.javafx.image.impl.BaseIntToByteConverter.nDstElems
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final com.sun.javafx.image.IntPixelGetter getGetter() {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.javafx.image.impl.BaseIntToByteConverter.getter
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final com.sun.javafx.image.BytePixelSetter getSetter() {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.javafx.image.impl.BaseIntToByteConverter.setter
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    abstract void doConvert(int[] arg0, int arg1, int arg2, byte[] arg3, int arg4, int arg5, int arg6, int arg7);

    abstract void doConvert(java.nio.IntBuffer arg0, int arg1, int arg2, java.nio.ByteBuffer arg3, int arg4, int arg5, int arg6, int arg7);

    public final void convert(int[] arg0, int arg1, int arg2, byte[] arg3, int arg4, int arg5, int arg6, int arg7) {
        // Байткод инструкций: 34
        // Вызовы методов: com.sun.javafx.image.impl.BaseIntToByteConverter.doConvert
        // Доступ к полям: com.sun.javafx.image.impl.BaseIntToByteConverter.nDstElems
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final void convert(java.nio.IntBuffer arg0, int arg1, int arg2, java.nio.ByteBuffer arg3, int arg4, int arg5, int arg6, int arg7) {
        // Байткод инструкций: 65
        // Вызовы методов: java.nio.IntBuffer.hasArray, java.nio.ByteBuffer.hasArray, java.nio.IntBuffer.arrayOffset, java.nio.ByteBuffer.arrayOffset, java.nio.IntBuffer.array и другие...
        // Доступ к полям: com.sun.javafx.image.impl.BaseIntToByteConverter.nDstElems
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final void convert(java.nio.IntBuffer arg0, int arg1, int arg2, byte[] arg3, int arg4, int arg5, int arg6, int arg7) {
        // Байткод инструкций: 61
        // Вызовы методов: java.nio.IntBuffer.hasArray, java.nio.IntBuffer.array, java.nio.IntBuffer.arrayOffset, com.sun.javafx.image.impl.BaseIntToByteConverter.doConvert, java.nio.ByteBuffer.wrap и другие...
        // Доступ к полям: com.sun.javafx.image.impl.BaseIntToByteConverter.nDstElems
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final void convert(int[] arg0, int arg1, int arg2, java.nio.ByteBuffer arg3, int arg4, int arg5, int arg6, int arg7) {
        // Байткод инструкций: 61
        // Вызовы методов: java.nio.ByteBuffer.hasArray, java.nio.ByteBuffer.array, java.nio.ByteBuffer.arrayOffset, com.sun.javafx.image.impl.BaseIntToByteConverter.doConvert, java.nio.IntBuffer.wrap и другие...
        // Доступ к полям: com.sun.javafx.image.impl.BaseIntToByteConverter.nDstElems
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public com.sun.javafx.image.PixelSetter getSetter() {
        // Байткод инструкций: 3
        // Вызовы методов: com.sun.javafx.image.impl.BaseIntToByteConverter.getSetter
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.sun.javafx.image.PixelGetter getGetter() {
        // Байткод инструкций: 3
        // Вызовы методов: com.sun.javafx.image.impl.BaseIntToByteConverter.getGetter
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void convert(java.nio.Buffer arg0, int arg1, int arg2, java.nio.Buffer arg3, int arg4, int arg5, int arg6, int arg7) {
        // Байткод инструкций: 13
        // Вызовы методов: com.sun.javafx.image.impl.BaseIntToByteConverter.convert
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
