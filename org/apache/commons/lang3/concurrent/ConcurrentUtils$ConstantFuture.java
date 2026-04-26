package org.apache.commons.lang3.concurrent;

// Декомпилировано с демаппингом из: org/apache/commons/lang3/concurrent/ConcurrentUtils$ConstantFuture.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

final class ConcurrentUtils$ConstantFuture implements java.util.concurrent.Future {

    // ========== ПОЛЯ ==========
    private final java.lang.Object value;

    // ========== МЕТОДЫ ==========

    ConcurrentUtils$ConstantFuture(java.lang.Object arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: org.apache.commons.lang3.concurrent.ConcurrentUtils$ConstantFuture.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean isDone() {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public java.lang.Object get() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.commons.lang3.concurrent.ConcurrentUtils$ConstantFuture.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object get(long arg0, java.util.concurrent.TimeUnit arg1) {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.commons.lang3.concurrent.ConcurrentUtils$ConstantFuture.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean isCancelled() {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean cancel(boolean arg0) {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

}
