package io.netty.handler.codec.socks;

// Декомпилировано с демаппингом из: io/netty/handler/codec/socks/SocksAuthResponseDecoder.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public class SocksAuthResponseDecoder extends io.netty.handler.codec.ReplayingDecoder {

    // ========== МЕТОДЫ ==========

    public SocksAuthResponseDecoder() {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.handler.codec.ReplayingDecoder.<init>
        // Доступ к полям: io.netty.handler.codec.socks.SocksAuthResponseDecoder$State.CHECK_PROTOCOL_VERSION
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void decode(io.netty.channel.ChannelHandlerContext arg0, io.netty.buffer.ByteBuf arg1, java.util.List arg2) throws java.lang.Exception {
        // Байткод инструкций: 47
        // Вызовы методов: io.netty.handler.codec.socks.SocksAuthResponseDecoder.state, io.netty.handler.codec.socks.SocksAuthResponseDecoder$State.ordinal, io.netty.buffer.ByteBuf.readByte, io.netty.handler.codec.socks.SocksSubnegotiationVersion.byteValue, java.util.List.add
        // Доступ к полям: io.netty.handler.codec.socks.SocksAuthResponseDecoder$1.$SwitchMap$io$netty$handler$codec$socks$SocksAuthResponseDecoder$State, io.netty.handler.codec.socks.SocksSubnegotiationVersion.AUTH_PASSWORD, io.netty.handler.codec.socks.SocksCommonUtils.UNKNOWN_SOCKS_RESPONSE, io.netty.handler.codec.socks.SocksAuthResponseDecoder$State.READ_AUTH_RESPONSE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
