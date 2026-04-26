package io.netty.handler.codec.smtp;

// Декомпилировано с демаппингом из: io/netty/handler/codec/smtp/DefaultSmtpResponse.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public final class DefaultSmtpResponse implements io.netty.handler.codec.smtp.SmtpResponse {

    // ========== ПОЛЯ ==========
    private final int code;
    private final java.util.List details;

    // ========== МЕТОДЫ ==========

    public DefaultSmtpResponse(int arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.handler.codec.smtp.DefaultSmtpResponse.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public DefaultSmtpResponse(int arg0, java.lang.CharSequence[] arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.handler.codec.smtp.SmtpUtils.toUnmodifiableList, io.netty.handler.codec.smtp.DefaultSmtpResponse.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    DefaultSmtpResponse(int arg0, java.util.List arg1) {
        // Байткод инструкций: 31
        // Строковые константы: "code must be 100 <= code <= 59..."
        // Вызовы методов: java.lang.Object.<init>, java.lang.IllegalArgumentException.<init>, java.util.Collections.emptyList, java.util.Collections.unmodifiableList
        // Доступ к полям: io.netty.handler.codec.smtp.DefaultSmtpResponse.code, io.netty.handler.codec.smtp.DefaultSmtpResponse.details
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int code() {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.handler.codec.smtp.DefaultSmtpResponse.code
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public java.util.List details() {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.handler.codec.smtp.DefaultSmtpResponse.details
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int hashCode() {
        // Байткод инструкций: 9
        // Вызовы методов: java.util.List.hashCode
        // Доступ к полям: io.netty.handler.codec.smtp.DefaultSmtpResponse.code, io.netty.handler.codec.smtp.DefaultSmtpResponse.details
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public boolean equals(java.lang.Object arg0) {
        // Байткод инструкций: 32
        // Вызовы методов: io.netty.handler.codec.smtp.DefaultSmtpResponse.code, io.netty.handler.codec.smtp.DefaultSmtpResponse.details, java.util.List.equals
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public java.lang.String toString() {
        // Байткод инструкций: 17
        // Строковые константы: "DefaultSmtpResponse{code=", ", details="
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString
        // Доступ к полям: io.netty.handler.codec.smtp.DefaultSmtpResponse.code, io.netty.handler.codec.smtp.DefaultSmtpResponse.details
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
