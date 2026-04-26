package io.netty.handler.codec.socksx.v5;

// Декомпилировано с демаппингом из: io/netty/handler/codec/socksx/v5/Socks5PasswordAuthResponseDecoder.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public class Socks5PasswordAuthResponseDecoder extends io.netty.handler.codec.ReplayingDecoder {

    // ========== МЕТОДЫ ==========

    public Socks5PasswordAuthResponseDecoder() {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.handler.codec.ReplayingDecoder.<init>
        // Доступ к полям: io.netty.handler.codec.socksx.v5.Socks5PasswordAuthResponseDecoder$State.INIT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void decode(io.netty.channel.ChannelHandlerContext arg0, io.netty.buffer.ByteBuf arg1, java.util.List arg2) throws java.lang.Exception {
        // Байткод инструкций: 71
        // Строковые константы: "unsupported subnegotiation ver...", " (expected: 1)"
        // Вызовы методов: io.netty.handler.codec.socksx.v5.Socks5PasswordAuthResponseDecoder.state, io.netty.handler.codec.socksx.v5.Socks5PasswordAuthResponseDecoder$State.ordinal, io.netty.buffer.ByteBuf.readByte, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append и другие...
        // Доступ к полям: io.netty.handler.codec.socksx.v5.Socks5PasswordAuthResponseDecoder$1.$SwitchMap$io$netty$handler$codec$socksx$v5$Socks5PasswordAuthResponseDecoder$State, io.netty.handler.codec.socksx.v5.Socks5PasswordAuthResponseDecoder$State.SUCCESS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void fail(java.util.List arg0, java.lang.Exception arg1) {
        // Байткод инструкций: 26
        // Вызовы методов: io.netty.handler.codec.DecoderException.<init>, io.netty.handler.codec.socksx.v5.Socks5PasswordAuthResponseDecoder.checkpoint, io.netty.handler.codec.socksx.v5.DefaultSocks5PasswordAuthResponse.<init>, io.netty.handler.codec.DecoderResult.failure, io.netty.handler.codec.socksx.v5.Socks5Message.setDecoderResult
        // Доступ к полям: io.netty.handler.codec.socksx.v5.Socks5PasswordAuthResponseDecoder$State.FAILURE, io.netty.handler.codec.socksx.v5.Socks5PasswordAuthStatus.FAILURE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
