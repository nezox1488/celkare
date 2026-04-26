package org.lwjgl.system;

// Декомпилировано с демаппингом из: org/lwjgl/system/Pointer.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public abstract interface Pointer {

    // ========== ПОЛЯ ==========
    public static final int POINTER_SIZE;
    public static final int POINTER_SHIFT;
    public static final int CLONG_SIZE;
    public static final int CLONG_SHIFT;
    public static final boolean BITS32;
    public static final boolean BITS64;

    // ========== МЕТОДЫ ==========

    public abstract long address();

}
