package io.netty.channel.oio;

// Декомпилировано с демаппингом из: io/netty/channel/oio/AbstractOioMessageChannel.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public abstract class AbstractOioMessageChannel extends io.netty.channel.oio.AbstractOioChannel {

    // ========== ПОЛЯ ==========
    private final java.util.List readBuf;

    // ========== МЕТОДЫ ==========

    protected AbstractOioMessageChannel(io.netty.channel.Channel arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: io.netty.channel.oio.AbstractOioChannel.<init>, java.util.ArrayList.<init>
        // Доступ к полям: io.netty.channel.oio.AbstractOioMessageChannel.readBuf
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void doRead() {
        // Байткод инструкций: 135
        // Вызовы методов: io.netty.channel.oio.AbstractOioMessageChannel.config, io.netty.channel.oio.AbstractOioMessageChannel.pipeline, io.netty.channel.oio.AbstractOioMessageChannel.unsafe, io.netty.channel.Channel$Unsafe.recvBufAllocHandle, io.netty.channel.RecvByteBufAllocator$Handle.reset и другие...
        // Доступ к полям: io.netty.channel.oio.AbstractOioMessageChannel.readPending, io.netty.channel.oio.AbstractOioMessageChannel.readBuf
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected abstract int doReadMessages(java.util.List arg0) throws java.lang.Exception;

}
