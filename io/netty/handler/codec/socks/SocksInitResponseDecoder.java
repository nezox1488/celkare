package io.netty.handler.codec.socks;

// Декомпилировано с демаппингом из: io/netty/handler/codec/socks/SocksInitResponseDecoder.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public class SocksInitResponseDecoder extends io.netty.handler.codec.ReplayingDecoder {

    // ========== МЕТОДЫ ==========

    public SocksInitResponseDecoder() {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.handler.codec.ReplayingDecoder.<init>
        // Доступ к полям: io.netty.handler.codec.socks.SocksInitResponseDecoder$State.CHECK_PROTOCOL_VERSION
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void decode(io.netty.channel.ChannelHandlerContext arg0, io.netty.buffer.ByteBuf arg1, java.util.List arg2) throws java.lang.Exception {
        // Байткод инструкций: 47
        // Вызовы методов: io.netty.handler.codec.socks.SocksInitResponseDecoder.state, io.netty.handler.codec.socks.SocksInitResponseDecoder$State.ordinal, io.netty.buffer.ByteBuf.readByte, io.netty.handler.codec.socks.SocksProtocolVersion.byteValue, java.util.List.add
        // Доступ к полям: io.netty.handler.codec.socks.SocksInitResponseDecoder$1.$SwitchMap$io$netty$handler$codec$socks$SocksInitResponseDecoder$State, io.netty.handler.codec.socks.SocksProtocolVersion.SOCKS5, io.netty.handler.codec.socks.SocksCommonUtils.UNKNOWN_SOCKS_RESPONSE, io.netty.handler.codec.socks.SocksInitResponseDecoder$State.READ_PREFERRED_AUTH_TYPE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
