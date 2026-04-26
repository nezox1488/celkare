package io.netty.handler.codec.smtp;

// Декомпилировано с демаппингом из: io/netty/handler/codec/smtp/SmtpContent.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public abstract interface SmtpContent implements io.netty.buffer.ByteBufHolder {

    // ========== МЕТОДЫ ==========

    public abstract io.netty.handler.codec.smtp.SmtpContent copy();

    public abstract io.netty.handler.codec.smtp.SmtpContent duplicate();

    public abstract io.netty.handler.codec.smtp.SmtpContent retainedDuplicate();

    public abstract io.netty.handler.codec.smtp.SmtpContent replace(io.netty.buffer.ByteBuf arg0);

    public abstract io.netty.handler.codec.smtp.SmtpContent retain();

    public abstract io.netty.handler.codec.smtp.SmtpContent retain(int arg0);

    public abstract io.netty.handler.codec.smtp.SmtpContent touch();

    public abstract io.netty.handler.codec.smtp.SmtpContent touch(java.lang.Object arg0);

}
