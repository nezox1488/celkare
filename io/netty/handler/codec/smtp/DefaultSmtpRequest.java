package io.netty.handler.codec.smtp;

// Декомпилировано с демаппингом из: io/netty/handler/codec/smtp/DefaultSmtpRequest.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public final class DefaultSmtpRequest implements io.netty.handler.codec.smtp.SmtpRequest {

    // ========== ПОЛЯ ==========
    private final io.netty.handler.codec.smtp.SmtpCommand command;
    private final java.util.List parameters;

    // ========== МЕТОДЫ ==========

    public DefaultSmtpRequest(io.netty.handler.codec.smtp.SmtpCommand arg0) {
        // Байткод инструкций: 12
        // Строковые константы: "command"
        // Вызовы методов: java.lang.Object.<init>, io.netty.util.internal.ObjectUtil.checkNotNull, java.util.Collections.emptyList
        // Доступ к полям: io.netty.handler.codec.smtp.DefaultSmtpRequest.command, io.netty.handler.codec.smtp.DefaultSmtpRequest.parameters
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public DefaultSmtpRequest(io.netty.handler.codec.smtp.SmtpCommand arg0, java.lang.CharSequence[] arg1) {
        // Байткод инструкций: 13
        // Строковые константы: "command"
        // Вызовы методов: java.lang.Object.<init>, io.netty.util.internal.ObjectUtil.checkNotNull, io.netty.handler.codec.smtp.SmtpUtils.toUnmodifiableList
        // Доступ к полям: io.netty.handler.codec.smtp.DefaultSmtpRequest.command, io.netty.handler.codec.smtp.DefaultSmtpRequest.parameters
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public DefaultSmtpRequest(java.lang.CharSequence arg0, java.lang.CharSequence[] arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.handler.codec.smtp.SmtpCommand.valueOf, io.netty.handler.codec.smtp.DefaultSmtpRequest.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    DefaultSmtpRequest(io.netty.handler.codec.smtp.SmtpCommand arg0, java.util.List arg1) {
        // Байткод инструкций: 19
        // Строковые константы: "command"
        // Вызовы методов: java.lang.Object.<init>, io.netty.util.internal.ObjectUtil.checkNotNull, java.util.Collections.unmodifiableList, java.util.Collections.emptyList
        // Доступ к полям: io.netty.handler.codec.smtp.DefaultSmtpRequest.command, io.netty.handler.codec.smtp.DefaultSmtpRequest.parameters
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public io.netty.handler.codec.smtp.SmtpCommand command() {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.handler.codec.smtp.DefaultSmtpRequest.command
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.List parameters() {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.handler.codec.smtp.DefaultSmtpRequest.parameters
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int hashCode() {
        // Байткод инструкций: 10
        // Вызовы методов: io.netty.handler.codec.smtp.SmtpCommand.hashCode, java.util.List.hashCode
        // Доступ к полям: io.netty.handler.codec.smtp.DefaultSmtpRequest.command, io.netty.handler.codec.smtp.DefaultSmtpRequest.parameters
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public boolean equals(java.lang.Object arg0) {
        // Байткод инструкций: 33
        // Вызовы методов: io.netty.handler.codec.smtp.DefaultSmtpRequest.command, io.netty.handler.codec.smtp.SmtpCommand.equals, io.netty.handler.codec.smtp.DefaultSmtpRequest.parameters, java.util.List.equals
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public java.lang.String toString() {
        // Байткод инструкций: 17
        // Строковые константы: "DefaultSmtpRequest{command=", ", parameters="
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString
        // Доступ к полям: io.netty.handler.codec.smtp.DefaultSmtpRequest.command, io.netty.handler.codec.smtp.DefaultSmtpRequest.parameters
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
