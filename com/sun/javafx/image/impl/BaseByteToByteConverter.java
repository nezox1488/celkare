package com.sun.javafx.image.impl;

// Декомпилировано с демаппингом из: com/sun/javafx/image/impl/BaseByteToByteConverter.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

abstract class BaseByteToByteConverter implements com.sun.javafx.image.ByteToBytePixelConverter {

    // ========== ПОЛЯ ==========
    protected final com.sun.javafx.image.BytePixelGetter getter;
    protected final com.sun.javafx.image.BytePixelSetter setter;
    protected final int nSrcElems;
    protected final int nDstElems;

    // ========== МЕТОДЫ ==========

    BaseByteToByteConverter(com.sun.javafx.image.BytePixelGetter arg0, com.sun.javafx.image.BytePixelSetter arg1) {
        // Байткод инструкций: 17
        // Вызовы методов: java.lang.Object.<init>, com.sun.javafx.image.BytePixelGetter.getNumElements, com.sun.javafx.image.BytePixelSetter.getNumElements
        // Доступ к полям: com.sun.javafx.image.impl.BaseByteToByteConverter.getter, com.sun.javafx.image.impl.BaseByteToByteConverter.setter, com.sun.javafx.image.impl.BaseByteToByteConverter.nSrcElems, com.sun.javafx.image.impl.BaseByteToByteConverter.nDstElems
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final com.sun.javafx.image.BytePixelGetter getGetter() {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.javafx.image.impl.BaseByteToByteConverter.getter
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final com.sun.javafx.image.BytePixelSetter getSetter() {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.javafx.image.impl.BaseByteToByteConverter.setter
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    abstract void doConvert(byte[] arg0, int arg1, int arg2, byte[] arg3, int arg4, int arg5, int arg6, int arg7);

    abstract void doConvert(java.nio.ByteBuffer arg0, int arg1, int arg2, java.nio.ByteBuffer arg3, int arg4, int arg5, int arg6, int arg7);

    public final void convert(byte[] arg0, int arg1, int arg2, byte[] arg3, int arg4, int arg5, int arg6, int arg7) {
        // Байткод инструкций: 37
        // Вызовы методов: com.sun.javafx.image.impl.BaseByteToByteConverter.doConvert
        // Доступ к полям: com.sun.javafx.image.impl.BaseByteToByteConverter.nSrcElems, com.sun.javafx.image.impl.BaseByteToByteConverter.nDstElems
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final void convert(java.nio.ByteBuffer arg0, int arg1, int arg2, java.nio.ByteBuffer arg3, int arg4, int arg5, int arg6, int arg7) {
        // Байткод инструкций: 68
        // Вызовы методов: java.nio.ByteBuffer.hasArray, java.nio.ByteBuffer.arrayOffset, java.nio.ByteBuffer.array, com.sun.javafx.image.impl.BaseByteToByteConverter.doConvert и другие...
        // Доступ к полям: com.sun.javafx.image.impl.BaseByteToByteConverter.nSrcElems, com.sun.javafx.image.impl.BaseByteToByteConverter.nDstElems
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final void convert(java.nio.ByteBuffer arg0, int arg1, int arg2, byte[] arg3, int arg4, int arg5, int arg6, int arg7) {
        // Байткод инструкций: 64
        // Вызовы методов: java.nio.ByteBuffer.hasArray, java.nio.ByteBuffer.array, java.nio.ByteBuffer.arrayOffset, com.sun.javafx.image.impl.BaseByteToByteConverter.doConvert, java.nio.ByteBuffer.wrap и другие...
        // Доступ к полям: com.sun.javafx.image.impl.BaseByteToByteConverter.nSrcElems, com.sun.javafx.image.impl.BaseByteToByteConverter.nDstElems
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final void convert(byte[] arg0, int arg1, int arg2, java.nio.ByteBuffer arg3, int arg4, int arg5, int arg6, int arg7) {
        // Байткод инструкций: 64
        // Вызовы методов: java.nio.ByteBuffer.hasArray, java.nio.ByteBuffer.array, java.nio.ByteBuffer.arrayOffset, com.sun.javafx.image.impl.BaseByteToByteConverter.doConvert, java.nio.ByteBuffer.wrap и другие...
        // Доступ к полям: com.sun.javafx.image.impl.BaseByteToByteConverter.nSrcElems, com.sun.javafx.image.impl.BaseByteToByteConverter.nDstElems
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static com.sun.javafx.image.ByteToBytePixelConverter create(com.sun.javafx.image.BytePixelAccessor arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.sun.javafx.image.impl.BaseByteToByteConverter$ByteAnyToSameConverter.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.sun.javafx.image.ByteToBytePixelConverter createReorderer(com.sun.javafx.image.BytePixelGetter arg0, com.sun.javafx.image.BytePixelSetter arg1, int arg2, int arg3, int arg4, int arg5) {
        // Байткод инструкций: 10
        // Вызовы методов: com.sun.javafx.image.impl.BaseByteToByteConverter$FourByteReorderer.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.sun.javafx.image.PixelSetter getSetter() {
        // Байткод инструкций: 3
        // Вызовы методов: com.sun.javafx.image.impl.BaseByteToByteConverter.getSetter
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.sun.javafx.image.PixelGetter getGetter() {
        // Байткод инструкций: 3
        // Вызовы методов: com.sun.javafx.image.impl.BaseByteToByteConverter.getGetter
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void convert(java.nio.Buffer arg0, int arg1, int arg2, java.nio.Buffer arg3, int arg4, int arg5, int arg6, int arg7) {
        // Байткод инструкций: 13
        // Вызовы методов: com.sun.javafx.image.impl.BaseByteToByteConverter.convert
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
