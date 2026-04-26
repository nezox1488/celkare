package io.netty.handler.codec.socksx.v5;

// Декомпилировано с демаппингом из: io/netty/handler/codec/socksx/v5/Socks5PasswordAuthRequestDecoder.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public class Socks5PasswordAuthRequestDecoder extends io.netty.handler.codec.ReplayingDecoder {

    // ========== МЕТОДЫ ==========

    public Socks5PasswordAuthRequestDecoder() {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.handler.codec.ReplayingDecoder.<init>
        // Доступ к полям: io.netty.handler.codec.socksx.v5.Socks5PasswordAuthRequestDecoder$State.INIT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void decode(io.netty.channel.ChannelHandlerContext arg0, io.netty.buffer.ByteBuf arg1, java.util.List arg2) throws java.lang.Exception {
        // Байткод инструкций: 112
        // Строковые константы: "unsupported subnegotiation ver...", " (expected: 1)"
        // Вызовы методов: io.netty.handler.codec.socksx.v5.Socks5PasswordAuthRequestDecoder.state, io.netty.handler.codec.socksx.v5.Socks5PasswordAuthRequestDecoder$State.ordinal, io.netty.buffer.ByteBuf.readerIndex, io.netty.buffer.ByteBuf.getByte, java.lang.StringBuilder.<init> и другие...
        // Доступ к полям: io.netty.handler.codec.socksx.v5.Socks5PasswordAuthRequestDecoder$1.$SwitchMap$io$netty$handler$codec$socksx$v5$Socks5PasswordAuthRequestDecoder$State, io.netty.util.CharsetUtil.US_ASCII, io.netty.handler.codec.socksx.v5.Socks5PasswordAuthRequestDecoder$State.SUCCESS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void fail(java.util.List arg0, java.lang.Exception arg1) {
        // Байткод инструкций: 27
        // Строковые константы: "", ""
        // Вызовы методов: io.netty.handler.codec.DecoderException.<init>, io.netty.handler.codec.socksx.v5.Socks5PasswordAuthRequestDecoder.checkpoint, io.netty.handler.codec.socksx.v5.DefaultSocks5PasswordAuthRequest.<init>, io.netty.handler.codec.DecoderResult.failure, io.netty.handler.codec.socksx.v5.Socks5Message.setDecoderResult
        // Доступ к полям: io.netty.handler.codec.socksx.v5.Socks5PasswordAuthRequestDecoder$State.FAILURE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
