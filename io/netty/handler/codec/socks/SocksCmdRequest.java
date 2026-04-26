package io.netty.handler.codec.socks;

// Декомпилировано с демаппингом из: io/netty/handler/codec/socks/SocksCmdRequest.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public final class SocksCmdRequest extends io.netty.handler.codec.socks.SocksRequest {

    // ========== ПОЛЯ ==========
    private final io.netty.handler.codec.socks.SocksCmdType cmdType;
    private final io.netty.handler.codec.socks.SocksAddressType addressType;
    private final java.lang.String host;
    private final int port;

    // ========== МЕТОДЫ ==========

    public SocksCmdRequest(io.netty.handler.codec.socks.SocksCmdType arg0, io.netty.handler.codec.socks.SocksAddressType arg1, java.lang.String arg2, int arg3) {
        // Байткод инструкций: 125
        // Строковые константы: "cmdType", "addressType", "host" и еще 5
        // Числовые константы: 65536
        // Вызовы методов: io.netty.handler.codec.socks.SocksRequest.<init>, java.lang.NullPointerException.<init>, io.netty.handler.codec.socks.SocksAddressType.ordinal, io.netty.util.NetUtil.isValidIpV4Address, java.lang.StringBuilder.<init> и другие...
        // Доступ к полям: io.netty.handler.codec.socks.SocksRequestType.CMD, io.netty.handler.codec.socks.SocksCmdRequest$1.$SwitchMap$io$netty$handler$codec$socks$SocksAddressType, io.netty.handler.codec.socks.SocksCmdRequest.cmdType, io.netty.handler.codec.socks.SocksCmdRequest.addressType, io.netty.handler.codec.socks.SocksCmdRequest.host
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public io.netty.handler.codec.socks.SocksCmdType cmdType() {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.handler.codec.socks.SocksCmdRequest.cmdType
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.handler.codec.socks.SocksAddressType addressType() {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.handler.codec.socks.SocksCmdRequest.addressType
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String host() {
        // Байткод инструкций: 13
        // Вызовы методов: java.net.IDN.toUnicode
        // Доступ к полям: io.netty.handler.codec.socks.SocksCmdRequest.addressType, io.netty.handler.codec.socks.SocksAddressType.DOMAIN, io.netty.handler.codec.socks.SocksCmdRequest.host
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int port() {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.handler.codec.socks.SocksCmdRequest.port
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public void encodeAsByteBuf(io.netty.buffer.ByteBuf arg0) {
        // Байткод инструкций: 74
        // Вызовы методов: io.netty.handler.codec.socks.SocksCmdRequest.protocolVersion, io.netty.handler.codec.socks.SocksProtocolVersion.byteValue, io.netty.buffer.ByteBuf.writeByte, io.netty.handler.codec.socks.SocksCmdType.byteValue, io.netty.handler.codec.socks.SocksAddressType.byteValue и другие...
        // Доступ к полям: io.netty.handler.codec.socks.SocksCmdRequest.cmdType, io.netty.handler.codec.socks.SocksCmdRequest.addressType, io.netty.handler.codec.socks.SocksCmdRequest$1.$SwitchMap$io$netty$handler$codec$socks$SocksAddressType, io.netty.handler.codec.socks.SocksCmdRequest.host, io.netty.handler.codec.socks.SocksCmdRequest.port
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
