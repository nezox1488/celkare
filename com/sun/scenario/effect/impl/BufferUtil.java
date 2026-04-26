package com.sun.scenario.effect.impl;

// Декомпилировано с демаппингом из: com/sun/scenario/effect/impl/BufferUtil.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

public class BufferUtil {

    // ========== ПОЛЯ ==========
    public static final int SIZEOF_BYTE = 1;
    public static final int SIZEOF_SHORT = 2;
    public static final int SIZEOF_INT = 4;
    public static final int SIZEOF_FLOAT = 4;
    public static final int SIZEOF_DOUBLE = 8;
    private static boolean isCDCFP;
    private static java.lang.Class byteOrderClass;
    private static java.lang.Object nativeOrderObject;
    private static java.lang.reflect.Method orderMethod;

    // ========== МЕТОДЫ ==========

    private BufferUtil() {
        // Байткод инструкций: 3
        // Вызовы методов: java.lang.Object.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void nativeOrder(java.nio.ByteBuffer arg0) {
        // Байткод инструкций: 57
        // Строковые константы: "order", "nativeOrder"
        // Вызовы методов: java.security.AccessController.doPrivileged, java.lang.Class.getMethod, java.lang.reflect.Method.invoke и другие...
        // Доступ к полям: com.sun.scenario.effect.impl.BufferUtil.isCDCFP, com.sun.scenario.effect.impl.BufferUtil.byteOrderClass, com.sun.scenario.effect.impl.BufferUtil.orderMethod, com.sun.scenario.effect.impl.BufferUtil.nativeOrderObject
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static java.nio.ByteBuffer newByteBuffer(int arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: java.nio.ByteBuffer.allocateDirect, com.sun.scenario.effect.impl.BufferUtil.nativeOrder
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.nio.DoubleBuffer newDoubleBuffer(int arg0) {
        // Байткод инструкций: 8
        // Вызовы методов: com.sun.scenario.effect.impl.BufferUtil.newByteBuffer, java.nio.ByteBuffer.asDoubleBuffer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.nio.FloatBuffer newFloatBuffer(int arg0) {
        // Байткод инструкций: 8
        // Вызовы методов: com.sun.scenario.effect.impl.BufferUtil.newByteBuffer, java.nio.ByteBuffer.asFloatBuffer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.nio.IntBuffer newIntBuffer(int arg0) {
        // Байткод инструкций: 8
        // Вызовы методов: com.sun.scenario.effect.impl.BufferUtil.newByteBuffer, java.nio.ByteBuffer.asIntBuffer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.nio.ShortBuffer newShortBuffer(int arg0) {
        // Байткод инструкций: 8
        // Вызовы методов: com.sun.scenario.effect.impl.BufferUtil.newByteBuffer, java.nio.ByteBuffer.asShortBuffer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static java.lang.Object lambda$nativeOrder$0() throws java.lang.Exception {
        // Байткод инструкций: 5
        // Строковые константы: "java.nio.ByteOrder"
        // Вызовы методов: java.lang.Class.forName
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
