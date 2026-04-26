package org.apache.commons.lang3.time;

// Декомпилировано с демаппингом из: org/apache/commons/lang3/time/StopWatch$State.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

abstract enum StopWatch$State extends java.lang.Enum {

    // ========== ПОЛЯ ==========
    public static final org.apache.commons.lang3.time.StopWatch$State UNSTARTED;
    public static final org.apache.commons.lang3.time.StopWatch$State RUNNING;
    public static final org.apache.commons.lang3.time.StopWatch$State STOPPED;
    public static final org.apache.commons.lang3.time.StopWatch$State SUSPENDED;
    private static final org.apache.commons.lang3.time.StopWatch$State[] $VALUES;

    // ========== МЕТОДЫ ==========

    public static org.apache.commons.lang3.time.StopWatch$State[] values() {
        // Байткод инструкций: 4
        // Вызовы методов: [Lorg.apache.commons.lang3.time.StopWatch$State;.clone
        // Доступ к полям: org.apache.commons.lang3.time.StopWatch$State.$VALUES
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static org.apache.commons.lang3.time.StopWatch$State valueOf(java.lang.String arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: java.lang.Enum.valueOf
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private StopWatch$State(java.lang.String arg0, int arg1) {
        // Байткод инструкций: 5
        // Вызовы методов: java.lang.Enum.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    abstract boolean isStarted();

    abstract boolean isStopped();

    abstract boolean isSuspended();

    StopWatch$State(java.lang.String arg0, int arg1, org.apache.commons.lang3.time.StopWatch$1 arg2) {
        // Байткод инструкций: 5
        // Вызовы методов: org.apache.commons.lang3.time.StopWatch$State.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
