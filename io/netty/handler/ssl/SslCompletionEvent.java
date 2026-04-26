package io.netty.handler.ssl;

// Декомпилировано с демаппингом из: io/netty/handler/ssl/SslCompletionEvent.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public abstract class SslCompletionEvent {

    // ========== ПОЛЯ ==========
    private final java.lang.Throwable cause;

    // ========== МЕТОДЫ ==========

    SslCompletionEvent() {
        // Байткод инструкций: 6
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: io.netty.handler.ssl.SslCompletionEvent.cause
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    SslCompletionEvent(java.lang.Throwable arg0) {
        // Байткод инструкций: 9
        // Строковые константы: "cause"
        // Вызовы методов: java.lang.Object.<init>, io.netty.util.internal.ObjectUtil.checkNotNull
        // Доступ к полям: io.netty.handler.ssl.SslCompletionEvent.cause
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final boolean isSuccess() {
        // Байткод инструкций: 9
        // Доступ к полям: io.netty.handler.ssl.SslCompletionEvent.cause
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public final java.lang.Throwable cause() {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.handler.ssl.SslCompletionEvent.cause
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String toString() {
        // Байткод инструкций: 33
        // Строковые константы: "(SUCCESS)"
        // Вызовы методов: io.netty.handler.ssl.SslCompletionEvent.cause, java.lang.StringBuilder.<init>, java.lang.Object.getClass, java.lang.Class.getSimpleName, java.lang.StringBuilder.append
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
