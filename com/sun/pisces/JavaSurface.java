package com.sun.pisces;

// Декомпилировано с демаппингом из: com/sun/pisces/JavaSurface.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

public final class JavaSurface extends com.sun.pisces.AbstractSurface {

    // ========== ПОЛЯ ==========
    private java.nio.IntBuffer dataBuffer;
    private int[] dataInt;

    // ========== МЕТОДЫ ==========

    public JavaSurface(int[] arg0, int arg1, int arg2, int arg3) {
        // Байткод инструкций: 36
        // Вызовы методов: com.sun.pisces.AbstractSurface.<init>, java.lang.IllegalArgumentException.<init>, java.nio.IntBuffer.wrap, com.sun.pisces.JavaSurface.initialize, com.sun.pisces.JavaSurface.addDisposerRecord
        // Доступ к полям: com.sun.pisces.JavaSurface.dataInt, com.sun.pisces.JavaSurface.dataBuffer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.nio.IntBuffer getDataIntBuffer() {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.pisces.JavaSurface.dataBuffer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private native void initialize(int arg0, int arg1, int arg2);

}
