package io.netty.handler.codec.smtp;

// Декомпилировано с демаппингом из: io/netty/handler/codec/smtp/SmtpCommand.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public final class SmtpCommand {

    // ========== ПОЛЯ ==========
    public static final io.netty.handler.codec.smtp.SmtpCommand EHLO;
    public static final io.netty.handler.codec.smtp.SmtpCommand HELO;
    public static final io.netty.handler.codec.smtp.SmtpCommand MAIL;
    public static final io.netty.handler.codec.smtp.SmtpCommand RCPT;
    public static final io.netty.handler.codec.smtp.SmtpCommand DATA;
    public static final io.netty.handler.codec.smtp.SmtpCommand NOOP;
    public static final io.netty.handler.codec.smtp.SmtpCommand RSET;
    public static final io.netty.handler.codec.smtp.SmtpCommand EXPN;
    public static final io.netty.handler.codec.smtp.SmtpCommand VRFY;
    public static final io.netty.handler.codec.smtp.SmtpCommand HELP;
    public static final io.netty.handler.codec.smtp.SmtpCommand QUIT;
    private static final java.util.Map COMMANDS;
    private final io.netty.util.AsciiString name;

    // ========== МЕТОДЫ ==========

    public static io.netty.handler.codec.smtp.SmtpCommand valueOf(java.lang.CharSequence arg0) {
        // Байткод инструкций: 22
        // Строковые константы: "commandName"
        // Вызовы методов: io.netty.util.internal.ObjectUtil.checkNotNull, java.lang.CharSequence.toString, java.util.Map.get, io.netty.util.AsciiString.of, io.netty.handler.codec.smtp.SmtpCommand.<init>
        // Доступ к полям: io.netty.handler.codec.smtp.SmtpCommand.COMMANDS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private SmtpCommand(io.netty.util.AsciiString arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: io.netty.handler.codec.smtp.SmtpCommand.name
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public io.netty.util.AsciiString name() {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.handler.codec.smtp.SmtpCommand.name
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    void encode(io.netty.buffer.ByteBuf arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.buffer.ByteBufUtil.writeAscii
        // Доступ к полям: io.netty.handler.codec.smtp.SmtpCommand.name
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    boolean isContentExpected() {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.handler.codec.smtp.SmtpCommand.equals
        // Доступ к полям: io.netty.handler.codec.smtp.SmtpCommand.DATA
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public int hashCode() {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.util.AsciiString.hashCode
        // Доступ к полям: io.netty.handler.codec.smtp.SmtpCommand.name
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public boolean equals(java.lang.Object arg0) {
        // Байткод инструкций: 19
        // Вызовы методов: io.netty.handler.codec.smtp.SmtpCommand.name, io.netty.util.AsciiString.contentEqualsIgnoreCase
        // Доступ к полям: io.netty.handler.codec.smtp.SmtpCommand.name
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public java.lang.String toString() {
        // Байткод инструкций: 12
        // Строковые константы: "SmtpCommand{name="
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString
        // Доступ к полям: io.netty.handler.codec.smtp.SmtpCommand.name
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
