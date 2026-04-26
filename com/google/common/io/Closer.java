package com.google.common.io;

// Декомпилировано с демаппингом из: com/google/common/io/Closer.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public final class Closer implements java.io.Closeable {

    // ========== ПОЛЯ ==========
    private static final com.google.common.io.Closer$Suppressor SUPPRESSOR;
    final com.google.common.io.Closer$Suppressor suppressor;
    private final java.util.Deque stack;
    private java.lang.Throwable thrown;

    // ========== МЕТОДЫ ==========

    public static com.google.common.io.Closer create() {
        // Байткод инструкций: 5
        // Вызовы методов: com.google.common.io.Closer.<init>
        // Доступ к полям: com.google.common.io.Closer.SUPPRESSOR
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    Closer(com.google.common.io.Closer$Suppressor arg0) {
        // Байткод инструкций: 14
        // Вызовы методов: java.lang.Object.<init>, java.util.ArrayDeque.<init>, com.google.common.base.Preconditions.checkNotNull
        // Доступ к полям: com.google.common.io.Closer.stack, com.google.common.io.Closer.suppressor
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.io.Closeable register(java.io.Closeable arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: java.util.Deque.addFirst
        // Доступ к полям: com.google.common.io.Closer.stack
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.RuntimeException rethrow(java.lang.Throwable arg0) throws java.io.IOException {
        // Байткод инструкций: 14
        // Вызовы методов: com.google.common.base.Preconditions.checkNotNull, com.google.common.base.Throwables.propagateIfPossible, java.lang.RuntimeException.<init>
        // Доступ к полям: com.google.common.io.Closer.thrown
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.RuntimeException rethrow(java.lang.Throwable arg0, java.lang.Class arg1) throws java.io.IOException, java.lang.Exception {
        // Байткод инструкций: 17
        // Вызовы методов: com.google.common.base.Preconditions.checkNotNull, com.google.common.base.Throwables.propagateIfPossible, java.lang.RuntimeException.<init>
        // Доступ к полям: com.google.common.io.Closer.thrown
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.RuntimeException rethrow(java.lang.Throwable arg0, java.lang.Class arg1, java.lang.Class arg2) throws java.io.IOException, java.lang.Exception, java.lang.Exception {
        // Байткод инструкций: 18
        // Вызовы методов: com.google.common.base.Preconditions.checkNotNull, com.google.common.base.Throwables.propagateIfPossible, java.lang.RuntimeException.<init>
        // Доступ к полям: com.google.common.io.Closer.thrown
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void close() throws java.io.IOException {
        // Байткод инструкций: 50
        // Вызовы методов: java.util.Deque.isEmpty, java.util.Deque.removeFirst, java.io.Closeable.close, com.google.common.io.Closer$Suppressor.suppress, com.google.common.base.Throwables.propagateIfPossible
        // Доступ к полям: com.google.common.io.Closer.thrown, com.google.common.io.Closer.stack, com.google.common.io.Closer.suppressor
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
