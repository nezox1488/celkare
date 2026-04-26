package io.netty.handler.codec.socksx.v5;

// Декомпилировано с демаппингом из: io/netty/handler/codec/socksx/v5/Socks5CommandRequestDecoder.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public class Socks5CommandRequestDecoder extends io.netty.handler.codec.ReplayingDecoder {

    // ========== ПОЛЯ ==========
    private final io.netty.handler.codec.socksx.v5.Socks5AddressDecoder addressDecoder;

    // ========== МЕТОДЫ ==========

    public Socks5CommandRequestDecoder() {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.handler.codec.socksx.v5.Socks5CommandRequestDecoder.<init>
        // Доступ к полям: io.netty.handler.codec.socksx.v5.Socks5AddressDecoder.DEFAULT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Socks5CommandRequestDecoder(io.netty.handler.codec.socksx.v5.Socks5AddressDecoder arg0) {
        // Байткод инструкций: 15
        // Строковые константы: "addressDecoder"
        // Вызовы методов: io.netty.handler.codec.ReplayingDecoder.<init>, java.lang.NullPointerException.<init>
        // Доступ к полям: io.netty.handler.codec.socksx.v5.Socks5CommandRequestDecoder$State.INIT, io.netty.handler.codec.socksx.v5.Socks5CommandRequestDecoder.addressDecoder
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void decode(io.netty.channel.ChannelHandlerContext arg0, io.netty.buffer.ByteBuf arg1, java.util.List arg2) throws java.lang.Exception {
        // Байткод инструкций: 99
        // Строковые константы: "unsupported version: ", " (expected: "
        // Вызовы методов: io.netty.handler.codec.socksx.v5.Socks5CommandRequestDecoder.state, io.netty.handler.codec.socksx.v5.Socks5CommandRequestDecoder$State.ordinal, io.netty.buffer.ByteBuf.readByte, io.netty.handler.codec.socksx.SocksVersion.byteValue, java.lang.StringBuilder.<init> и другие...
        // Доступ к полям: io.netty.handler.codec.socksx.v5.Socks5CommandRequestDecoder$1.$SwitchMap$io$netty$handler$codec$socksx$v5$Socks5CommandRequestDecoder$State, io.netty.handler.codec.socksx.SocksVersion.SOCKS5, io.netty.handler.codec.socksx.v5.Socks5CommandRequestDecoder.addressDecoder, io.netty.handler.codec.socksx.v5.Socks5CommandRequestDecoder$State.SUCCESS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void fail(java.util.List arg0, java.lang.Exception arg1) {
        // Байткод инструкций: 29
        // Строковые константы: "0.0.0.0"
        // Вызовы методов: io.netty.handler.codec.DecoderException.<init>, io.netty.handler.codec.socksx.v5.Socks5CommandRequestDecoder.checkpoint, io.netty.handler.codec.socksx.v5.DefaultSocks5CommandRequest.<init>, io.netty.handler.codec.DecoderResult.failure, io.netty.handler.codec.socksx.v5.Socks5Message.setDecoderResult
        // Доступ к полям: io.netty.handler.codec.socksx.v5.Socks5CommandRequestDecoder$State.FAILURE, io.netty.handler.codec.socksx.v5.Socks5CommandType.CONNECT, io.netty.handler.codec.socksx.v5.Socks5AddressType.IPv4
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
