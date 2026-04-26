package io.netty.handler.codec.socksx.v4;

// Декомпилировано с демаппингом из: io/netty/handler/codec/socksx/v4/Socks4ClientDecoder.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public class Socks4ClientDecoder extends io.netty.handler.codec.ReplayingDecoder {

    // ========== МЕТОДЫ ==========

    public Socks4ClientDecoder() {
        // Байткод инструкций: 7
        // Вызовы методов: io.netty.handler.codec.ReplayingDecoder.<init>, io.netty.handler.codec.socksx.v4.Socks4ClientDecoder.setSingleDecode
        // Доступ к полям: io.netty.handler.codec.socksx.v4.Socks4ClientDecoder$State.START
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void decode(io.netty.channel.ChannelHandlerContext arg0, io.netty.buffer.ByteBuf arg1, java.util.List arg2) throws java.lang.Exception {
        // Байткод инструкций: 81
        // Строковые константы: "unsupported reply version: ", " (expected: 0)"
        // Вызовы методов: io.netty.handler.codec.socksx.v4.Socks4ClientDecoder.state, io.netty.handler.codec.socksx.v4.Socks4ClientDecoder$State.ordinal, io.netty.buffer.ByteBuf.readUnsignedByte, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append и другие...
        // Доступ к полям: io.netty.handler.codec.socksx.v4.Socks4ClientDecoder$1.$SwitchMap$io$netty$handler$codec$socksx$v4$Socks4ClientDecoder$State, io.netty.handler.codec.socksx.v4.Socks4ClientDecoder$State.SUCCESS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void fail(java.util.List arg0, java.lang.Exception arg1) {
        // Байткод инструкций: 26
        // Вызовы методов: io.netty.handler.codec.DecoderException.<init>, io.netty.handler.codec.socksx.v4.DefaultSocks4CommandResponse.<init>, io.netty.handler.codec.DecoderResult.failure, io.netty.handler.codec.socksx.v4.Socks4CommandResponse.setDecoderResult, java.util.List.add
        // Доступ к полям: io.netty.handler.codec.socksx.v4.Socks4CommandStatus.REJECTED_OR_FAILED, io.netty.handler.codec.socksx.v4.Socks4ClientDecoder$State.FAILURE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
