package io.netty.handler.codec.sctp;

// Декомпилировано с демаппингом из: io/netty/handler/codec/sctp/SctpMessageToMessageDecoder.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public abstract class SctpMessageToMessageDecoder extends io.netty.handler.codec.MessageToMessageDecoder {

    // ========== МЕТОДЫ ==========

    public SctpMessageToMessageDecoder() {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.handler.codec.MessageToMessageDecoder.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean acceptInboundMessage(java.lang.Object arg0) throws java.lang.Exception {
        // Байткод инструкций: 28
        // Строковые константы: "Received SctpMessage is not co..."
        // Вызовы методов: io.netty.channel.sctp.SctpMessage.isComplete, java.lang.Class.getSimpleName, java.lang.String.format, io.netty.handler.codec.CodecException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

}
