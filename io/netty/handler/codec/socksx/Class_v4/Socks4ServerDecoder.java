package io.netty.handler.codec.socksx.v4;

// Декомпилировано с демаппингом из: io/netty/handler/codec/socksx/v4/Socks4ServerDecoder.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public class Socks4ServerDecoder extends io.netty.handler.codec.ReplayingDecoder {

    // ========== ПОЛЯ ==========
    private static final int MAX_FIELD_LENGTH = 255;
    private io.netty.handler.codec.socksx.v4.Socks4CommandType type;
    private java.lang.String dstAddr;
    private int dstPort;
    private java.lang.String userId;

    // ========== МЕТОДЫ ==========

    public Socks4ServerDecoder() {
        // Байткод инструкций: 7
        // Вызовы методов: io.netty.handler.codec.ReplayingDecoder.<init>, io.netty.handler.codec.socksx.v4.Socks4ServerDecoder.setSingleDecode
        // Доступ к полям: io.netty.handler.codec.socksx.v4.Socks4ServerDecoder$State.START
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void decode(io.netty.channel.ChannelHandlerContext arg0, io.netty.buffer.ByteBuf arg1, java.util.List arg2) throws java.lang.Exception {
        // Байткод инструкций: 118
        // Строковые константы: "unsupported protocol version: ", "userid", "0.0.0.0" и еще 2
        // Вызовы методов: io.netty.handler.codec.socksx.v4.Socks4ServerDecoder.state, io.netty.handler.codec.socksx.v4.Socks4ServerDecoder$State.ordinal, io.netty.buffer.ByteBuf.readUnsignedByte, io.netty.handler.codec.socksx.SocksVersion.byteValue, java.lang.StringBuilder.<init> и другие...
        // Доступ к полям: io.netty.handler.codec.socksx.v4.Socks4ServerDecoder$1.$SwitchMap$io$netty$handler$codec$socksx$v4$Socks4ServerDecoder$State, io.netty.handler.codec.socksx.SocksVersion.SOCKS4a, io.netty.handler.codec.socksx.v4.Socks4ServerDecoder.type, io.netty.handler.codec.socksx.v4.Socks4ServerDecoder.dstPort, io.netty.handler.codec.socksx.v4.Socks4ServerDecoder.dstAddr
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void fail(java.util.List arg0, java.lang.Exception arg1) {
        // Байткод инструкций: 61
        // Строковые константы: "", ""
        // Числовые константы: 65535
        // Вызовы методов: io.netty.handler.codec.DecoderException.<init>, io.netty.handler.codec.socksx.v4.DefaultSocks4CommandRequest.<init>, io.netty.handler.codec.DecoderResult.failure, io.netty.handler.codec.socksx.v4.Socks4CommandRequest.setDecoderResult, java.util.List.add и другие...
        // Доступ к полям: io.netty.handler.codec.socksx.v4.Socks4ServerDecoder.type, io.netty.handler.codec.socksx.v4.Socks4CommandType.CONNECT, io.netty.handler.codec.socksx.v4.Socks4ServerDecoder.dstAddr, io.netty.handler.codec.socksx.v4.Socks4ServerDecoder.dstPort, io.netty.handler.codec.socksx.v4.Socks4ServerDecoder.userId
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static java.lang.String readString(java.lang.String arg0, io.netty.buffer.ByteBuf arg1) {
        // Байткод инструкций: 38
        // Строковые константы: "field '", "' longer than ", " chars"
        // Вызовы методов: io.netty.buffer.ByteBuf.bytesBefore, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, io.netty.handler.codec.DecoderException.<init>
        // Доступ к полям: io.netty.util.CharsetUtil.US_ASCII
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
