package io.netty.handler.codec.compression;

// Декомпилировано с демаппингом из: io/netty/handler/codec/compression/ZlibEncoder.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public abstract class ZlibEncoder extends io.netty.handler.codec.MessageToByteEncoder {

    // ========== МЕТОДЫ ==========

    protected ZlibEncoder() {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.handler.codec.MessageToByteEncoder.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public abstract boolean isClosed();

    public abstract io.netty.channel.ChannelFuture close();

    public abstract io.netty.channel.ChannelFuture close(io.netty.channel.ChannelPromise arg0);

}
