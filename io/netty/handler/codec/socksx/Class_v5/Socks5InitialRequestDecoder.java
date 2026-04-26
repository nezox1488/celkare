package io.netty.handler.codec.socksx.v5;

// Декомпилировано с демаппингом из: io/netty/handler/codec/socksx/v5/Socks5InitialRequestDecoder.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public class Socks5InitialRequestDecoder extends io.netty.handler.codec.ReplayingDecoder {

    // ========== МЕТОДЫ ==========

    public Socks5InitialRequestDecoder() {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.handler.codec.ReplayingDecoder.<init>
        // Доступ к полям: io.netty.handler.codec.socksx.v5.Socks5InitialRequestDecoder$State.INIT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void decode(io.netty.channel.ChannelHandlerContext arg0, io.netty.buffer.ByteBuf arg1, java.util.List arg2) throws java.lang.Exception {
        // Байткод инструкций: 102
        // Строковые константы: "unsupported version: ", " (expected: "
        // Вызовы методов: io.netty.handler.codec.socksx.v5.Socks5InitialRequestDecoder.state, io.netty.handler.codec.socksx.v5.Socks5InitialRequestDecoder$State.ordinal, io.netty.buffer.ByteBuf.readByte, io.netty.handler.codec.socksx.SocksVersion.byteValue, java.lang.StringBuilder.<init> и другие...
        // Доступ к полям: io.netty.handler.codec.socksx.v5.Socks5InitialRequestDecoder$1.$SwitchMap$io$netty$handler$codec$socksx$v5$Socks5InitialRequestDecoder$State, io.netty.handler.codec.socksx.SocksVersion.SOCKS5, io.netty.handler.codec.socksx.v5.Socks5InitialRequestDecoder$State.SUCCESS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void fail(java.util.List arg0, java.lang.Exception arg1) {
        // Байткод инструкций: 31
        // Вызовы методов: io.netty.handler.codec.DecoderException.<init>, io.netty.handler.codec.socksx.v5.Socks5InitialRequestDecoder.checkpoint, io.netty.handler.codec.socksx.v5.DefaultSocks5InitialRequest.<init>, io.netty.handler.codec.DecoderResult.failure, io.netty.handler.codec.socksx.v5.Socks5Message.setDecoderResult
        // Доступ к полям: io.netty.handler.codec.socksx.v5.Socks5InitialRequestDecoder$State.FAILURE, io.netty.handler.codec.socksx.v5.Socks5AuthMethod.NO_AUTH
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
