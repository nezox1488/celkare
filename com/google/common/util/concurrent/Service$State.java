package com.google.common.util.concurrent;

// Декомпилировано с демаппингом из: com/google/common/util/concurrent/Service$State.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public abstract enum Service$State extends java.lang.Enum {

    // ========== ПОЛЯ ==========
    public static final com.google.common.util.concurrent.Service$State NEW;
    public static final com.google.common.util.concurrent.Service$State STARTING;
    public static final com.google.common.util.concurrent.Service$State RUNNING;
    public static final com.google.common.util.concurrent.Service$State STOPPING;
    public static final com.google.common.util.concurrent.Service$State TERMINATED;
    public static final com.google.common.util.concurrent.Service$State FAILED;
    private static final com.google.common.util.concurrent.Service$State[] $VALUES;

    // ========== МЕТОДЫ ==========

    public static com.google.common.util.concurrent.Service$State[] values() {
        // Байткод инструкций: 4
        // Вызовы методов: [Lcom.google.common.util.concurrent.Service$State;.clone
        // Доступ к полям: com.google.common.util.concurrent.Service$State.$VALUES
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.google.common.util.concurrent.Service$State valueOf(java.lang.String arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: java.lang.Enum.valueOf
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private Service$State(java.lang.String arg0, int arg1) {
        // Байткод инструкций: 5
        // Вызовы методов: java.lang.Enum.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    abstract boolean isTerminal();

    Service$State(java.lang.String arg0, int arg1, com.google.common.util.concurrent.Service$1 arg2) {
        // Байткод инструкций: 5
        // Вызовы методов: com.google.common.util.concurrent.Service$State.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
