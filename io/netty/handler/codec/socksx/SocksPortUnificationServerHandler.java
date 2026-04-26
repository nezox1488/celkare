package io.netty.handler.codec.socksx;

// Декомпилировано с демаппингом из: io/netty/handler/codec/socksx/SocksPortUnificationServerHandler.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public class SocksPortUnificationServerHandler extends io.netty.handler.codec.ByteToMessageDecoder {

    // ========== ПОЛЯ ==========
    private static final io.netty.util.internal.logging.InternalLogger logger;
    private final io.netty.handler.codec.socksx.v5.Socks5ServerEncoder socks5encoder;

    // ========== МЕТОДЫ ==========

    public SocksPortUnificationServerHandler() {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.handler.codec.socksx.SocksPortUnificationServerHandler.<init>
        // Доступ к полям: io.netty.handler.codec.socksx.v5.Socks5ServerEncoder.DEFAULT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public SocksPortUnificationServerHandler(io.netty.handler.codec.socksx.v5.Socks5ServerEncoder arg0) {
        // Байткод инструкций: 14
        // Строковые константы: "socks5encoder"
        // Вызовы методов: io.netty.handler.codec.ByteToMessageDecoder.<init>, java.lang.NullPointerException.<init>
        // Доступ к полям: io.netty.handler.codec.socksx.SocksPortUnificationServerHandler.socks5encoder
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void decode(io.netty.channel.ChannelHandlerContext arg0, io.netty.buffer.ByteBuf arg1, java.util.List arg2) throws java.lang.Exception {
        // Байткод инструкций: 86
        // Вызовы методов: io.netty.buffer.ByteBuf.readerIndex, io.netty.buffer.ByteBuf.writerIndex, io.netty.channel.ChannelHandlerContext.pipeline, io.netty.buffer.ByteBuf.getByte, io.netty.handler.codec.socksx.SocksVersion.valueOf и другие...
        // Доступ к полям: io.netty.handler.codec.socksx.SocksPortUnificationServerHandler$1.$SwitchMap$io$netty$handler$codec$socksx$SocksVersion, io.netty.handler.codec.socksx.v4.Socks4ServerEncoder.INSTANCE, io.netty.handler.codec.socksx.SocksPortUnificationServerHandler.socks5encoder
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static void logKnownVersion(io.netty.channel.ChannelHandlerContext arg0, io.netty.handler.codec.socksx.SocksVersion arg1) {
        // Байткод инструкций: 7
        // Строковые константы: "{} Protocol version: {}({})"
        // Вызовы методов: io.netty.channel.ChannelHandlerContext.channel, io.netty.util.internal.logging.InternalLogger.debug
        // Доступ к полям: io.netty.handler.codec.socksx.SocksPortUnificationServerHandler.logger
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static void logUnknownVersion(io.netty.channel.ChannelHandlerContext arg0, byte arg1) {
        // Байткод инструкций: 14
        // Строковые константы: "{} Unknown protocol version: {..."
        // Вызовы методов: io.netty.util.internal.logging.InternalLogger.isDebugEnabled, io.netty.channel.ChannelHandlerContext.channel, java.lang.Integer.valueOf, io.netty.util.internal.logging.InternalLogger.debug
        // Доступ к полям: io.netty.handler.codec.socksx.SocksPortUnificationServerHandler.logger
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
