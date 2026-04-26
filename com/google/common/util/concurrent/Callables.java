package com.google.common.util.concurrent;

// Декомпилировано с демаппингом из: com/google/common/util/concurrent/Callables.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public final class Callables {

    // ========== МЕТОДЫ ==========

    private Callables() {
        // Байткод инструкций: 3
        // Вызовы методов: java.lang.Object.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static java.util.concurrent.Callable returning(java.lang.Object arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.google.common.util.concurrent.Callables$1.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.google.common.util.concurrent.AsyncCallable asAsyncCallable(java.util.concurrent.Callable arg0, com.google.common.util.concurrent.ListeningExecutorService arg1) {
        // Байткод инструкций: 12
        // Вызовы методов: com.google.common.base.Preconditions.checkNotNull, com.google.common.util.concurrent.Callables$2.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static java.util.concurrent.Callable threadRenaming(java.util.concurrent.Callable arg0, com.google.common.base.Supplier arg1) {
        // Байткод инструкций: 12
        // Вызовы методов: com.google.common.base.Preconditions.checkNotNull, com.google.common.util.concurrent.Callables$3.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static java.lang.Runnable threadRenaming(java.lang.Runnable arg0, com.google.common.base.Supplier arg1) {
        // Байткод инструкций: 12
        // Вызовы методов: com.google.common.base.Preconditions.checkNotNull, com.google.common.util.concurrent.Callables$4.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static boolean trySetName(java.lang.String arg0, java.lang.Thread arg1) {
        // Байткод инструкций: 11
        // Вызовы методов: java.lang.Thread.setName
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    static boolean access$000(java.lang.String arg0, java.lang.Thread arg1) {
        // Байткод инструкций: 4
        // Вызовы методов: com.google.common.util.concurrent.Callables.trySetName
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

}
