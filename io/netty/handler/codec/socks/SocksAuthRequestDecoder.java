package io.netty.handler.codec.socks;

// Декомпилировано с демаппингом из: io/netty/handler/codec/socks/SocksAuthRequestDecoder.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public class SocksAuthRequestDecoder extends io.netty.handler.codec.ReplayingDecoder {

    // ========== ПОЛЯ ==========
    private java.lang.String username;

    // ========== МЕТОДЫ ==========

    public SocksAuthRequestDecoder() {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.handler.codec.ReplayingDecoder.<init>
        // Доступ к полям: io.netty.handler.codec.socks.SocksAuthRequestDecoder$State.CHECK_PROTOCOL_VERSION
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void decode(io.netty.channel.ChannelHandlerContext arg0, io.netty.buffer.ByteBuf arg1, java.util.List arg2) throws java.lang.Exception {
        // Байткод инструкций: 64
        // Вызовы методов: io.netty.handler.codec.socks.SocksAuthRequestDecoder.state, io.netty.handler.codec.socks.SocksAuthRequestDecoder$State.ordinal, io.netty.buffer.ByteBuf.readByte, io.netty.handler.codec.socks.SocksSubnegotiationVersion.byteValue, java.util.List.add и другие...
        // Доступ к полям: io.netty.handler.codec.socks.SocksAuthRequestDecoder$1.$SwitchMap$io$netty$handler$codec$socks$SocksAuthRequestDecoder$State, io.netty.handler.codec.socks.SocksSubnegotiationVersion.AUTH_PASSWORD, io.netty.handler.codec.socks.SocksCommonUtils.UNKNOWN_SOCKS_REQUEST, io.netty.handler.codec.socks.SocksAuthRequestDecoder$State.READ_USERNAME, io.netty.handler.codec.socks.SocksAuthRequestDecoder.username
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
