package io.netty.handler.codec.socks;

// Декомпилировано с демаппингом из: io/netty/handler/codec/socks/SocksCmdRequestDecoder.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public class SocksCmdRequestDecoder extends io.netty.handler.codec.ReplayingDecoder {

    // ========== ПОЛЯ ==========
    private io.netty.handler.codec.socks.SocksCmdType cmdType;
    private io.netty.handler.codec.socks.SocksAddressType addressType;

    // ========== МЕТОДЫ ==========

    public SocksCmdRequestDecoder() {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.handler.codec.ReplayingDecoder.<init>
        // Доступ к полям: io.netty.handler.codec.socks.SocksCmdRequestDecoder$State.CHECK_PROTOCOL_VERSION
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void decode(io.netty.channel.ChannelHandlerContext arg0, io.netty.buffer.ByteBuf arg1, java.util.List arg2) throws java.lang.Exception {
        // Байткод инструкций: 142
        // Вызовы методов: io.netty.handler.codec.socks.SocksCmdRequestDecoder.state, io.netty.handler.codec.socks.SocksCmdRequestDecoder$State.ordinal, io.netty.buffer.ByteBuf.readByte, io.netty.handler.codec.socks.SocksProtocolVersion.byteValue, java.util.List.add и другие...
        // Доступ к полям: io.netty.handler.codec.socks.SocksCmdRequestDecoder$1.$SwitchMap$io$netty$handler$codec$socks$SocksCmdRequestDecoder$State, io.netty.handler.codec.socks.SocksProtocolVersion.SOCKS5, io.netty.handler.codec.socks.SocksCommonUtils.UNKNOWN_SOCKS_REQUEST, io.netty.handler.codec.socks.SocksCmdRequestDecoder$State.READ_CMD_HEADER, io.netty.handler.codec.socks.SocksCmdRequestDecoder.cmdType
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
