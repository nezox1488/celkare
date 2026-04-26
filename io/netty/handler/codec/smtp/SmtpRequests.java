package io.netty.handler.codec.smtp;

// Декомпилировано с демаппингом из: io/netty/handler/codec/smtp/SmtpRequests.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public final class SmtpRequests {

    // ========== ПОЛЯ ==========
    private static final io.netty.handler.codec.smtp.SmtpRequest DATA;
    private static final io.netty.handler.codec.smtp.SmtpRequest NOOP;
    private static final io.netty.handler.codec.smtp.SmtpRequest RSET;
    private static final io.netty.handler.codec.smtp.SmtpRequest HELP_NO_ARG;
    private static final io.netty.handler.codec.smtp.SmtpRequest QUIT;
    private static final io.netty.util.AsciiString FROM_NULL_SENDER;

    // ========== МЕТОДЫ ==========

    public static io.netty.handler.codec.smtp.SmtpRequest helo(java.lang.CharSequence arg0) {
        // Байткод инструкций: 11
        // Вызовы методов: io.netty.handler.codec.smtp.DefaultSmtpRequest.<init>
        // Доступ к полям: io.netty.handler.codec.smtp.SmtpCommand.HELO
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static io.netty.handler.codec.smtp.SmtpRequest ehlo(java.lang.CharSequence arg0) {
        // Байткод инструкций: 11
        // Вызовы методов: io.netty.handler.codec.smtp.DefaultSmtpRequest.<init>
        // Доступ к полям: io.netty.handler.codec.smtp.SmtpCommand.EHLO
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static io.netty.handler.codec.smtp.SmtpRequest noop() {
        // Байткод инструкций: 2
        // Доступ к полям: io.netty.handler.codec.smtp.SmtpRequests.NOOP
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static io.netty.handler.codec.smtp.SmtpRequest data() {
        // Байткод инструкций: 2
        // Доступ к полям: io.netty.handler.codec.smtp.SmtpRequests.DATA
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static io.netty.handler.codec.smtp.SmtpRequest rset() {
        // Байткод инструкций: 2
        // Доступ к полям: io.netty.handler.codec.smtp.SmtpRequests.RSET
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static io.netty.handler.codec.smtp.SmtpRequest help(java.lang.String arg0) {
        // Байткод инструкций: 17
        // Вызовы методов: io.netty.handler.codec.smtp.DefaultSmtpRequest.<init>
        // Доступ к полям: io.netty.handler.codec.smtp.SmtpRequests.HELP_NO_ARG, io.netty.handler.codec.smtp.SmtpCommand.HELP
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static io.netty.handler.codec.smtp.SmtpRequest quit() {
        // Байткод инструкций: 2
        // Доступ к полям: io.netty.handler.codec.smtp.SmtpRequests.QUIT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static io.netty.handler.codec.smtp.SmtpRequest mail(java.lang.CharSequence arg0, java.lang.CharSequence[] arg1) {
        // Байткод инструкций: 89
        // Строковые константы: "FROM:<", "FROM:<"
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, io.netty.handler.codec.smtp.DefaultSmtpRequest.<init>, java.util.ArrayList.<init> и другие...
        // Доступ к полям: io.netty.handler.codec.smtp.SmtpCommand.MAIL, io.netty.handler.codec.smtp.SmtpRequests.FROM_NULL_SENDER
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static io.netty.handler.codec.smtp.SmtpRequest rcpt(java.lang.CharSequence arg0, java.lang.CharSequence[] arg1) {
        // Байткод инструкций: 80
        // Строковые константы: "recipient", "TO:<", "TO:<"
        // Вызовы методов: io.netty.util.internal.ObjectUtil.checkNotNull, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, io.netty.handler.codec.smtp.DefaultSmtpRequest.<init> и другие...
        // Доступ к полям: io.netty.handler.codec.smtp.SmtpCommand.RCPT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static io.netty.handler.codec.smtp.SmtpRequest expn(java.lang.CharSequence arg0) {
        // Байткод инструкций: 14
        // Строковые константы: "mailingList"
        // Вызовы методов: io.netty.util.internal.ObjectUtil.checkNotNull, io.netty.handler.codec.smtp.DefaultSmtpRequest.<init>
        // Доступ к полям: io.netty.handler.codec.smtp.SmtpCommand.EXPN
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static io.netty.handler.codec.smtp.SmtpRequest vrfy(java.lang.CharSequence arg0) {
        // Байткод инструкций: 14
        // Строковые константы: "user"
        // Вызовы методов: io.netty.util.internal.ObjectUtil.checkNotNull, io.netty.handler.codec.smtp.DefaultSmtpRequest.<init>
        // Доступ к полям: io.netty.handler.codec.smtp.SmtpCommand.VRFY
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private SmtpRequests() {
        // Байткод инструкций: 3
        // Вызовы методов: java.lang.Object.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
