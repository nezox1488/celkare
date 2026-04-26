package com.google.common.util.concurrent;

// Декомпилировано с демаппингом из: com/google/common/util/concurrent/Futures$1.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

final class Futures$1 implements java.util.concurrent.Future {

    // ========== ПОЛЯ ==========
    final java.util.concurrent.Future val$input;
    final com.google.common.base.Function val$function;

    // ========== МЕТОДЫ ==========

    Futures$1(java.util.concurrent.Future arg0, com.google.common.base.Function arg1) {
        // Байткод инструкций: 9
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: com.google.common.util.concurrent.Futures$1.val$input, com.google.common.util.concurrent.Futures$1.val$function
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean cancel(boolean arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: java.util.concurrent.Future.cancel
        // Доступ к полям: com.google.common.util.concurrent.Futures$1.val$input
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean isCancelled() {
        // Байткод инструкций: 4
        // Вызовы методов: java.util.concurrent.Future.isCancelled
        // Доступ к полям: com.google.common.util.concurrent.Futures$1.val$input
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean isDone() {
        // Байткод инструкций: 4
        // Вызовы методов: java.util.concurrent.Future.isDone
        // Доступ к полям: com.google.common.util.concurrent.Futures$1.val$input
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public java.lang.Object get() throws java.lang.InterruptedException, java.util.concurrent.ExecutionException {
        // Байткод инструкций: 6
        // Вызовы методов: java.util.concurrent.Future.get, com.google.common.util.concurrent.Futures$1.applyTransformation
        // Доступ к полям: com.google.common.util.concurrent.Futures$1.val$input
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object get(long arg0, java.util.concurrent.TimeUnit arg1) throws java.lang.InterruptedException, java.util.concurrent.ExecutionException, java.util.concurrent.TimeoutException {
        // Байткод инструкций: 8
        // Вызовы методов: java.util.concurrent.Future.get, com.google.common.util.concurrent.Futures$1.applyTransformation
        // Доступ к полям: com.google.common.util.concurrent.Futures$1.val$input
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private java.lang.Object applyTransformation(java.lang.Object arg0) throws java.util.concurrent.ExecutionException {
        // Байткод инструкций: 14
        // Вызовы методов: com.google.common.base.Function.apply, java.util.concurrent.ExecutionException.<init>
        // Доступ к полям: com.google.common.util.concurrent.Futures$1.val$function
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
