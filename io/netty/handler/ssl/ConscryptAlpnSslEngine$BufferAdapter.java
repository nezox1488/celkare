package io.netty.handler.ssl;

// Декомпилировано с демаппингом из: io/netty/handler/ssl/ConscryptAlpnSslEngine$BufferAdapter.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

final class ConscryptAlpnSslEngine$BufferAdapter extends org.conscrypt.AllocatedBuffer {

    // ========== ПОЛЯ ==========
    private final io.netty.buffer.ByteBuf nettyBuffer;
    private final java.nio.ByteBuffer buffer;

    // ========== МЕТОДЫ ==========

    ConscryptAlpnSslEngine$BufferAdapter(io.netty.buffer.ByteBuf arg0) {
        // Байткод инструкций: 13
        // Вызовы методов: org.conscrypt.AllocatedBuffer.<init>, io.netty.buffer.ByteBuf.capacity, io.netty.buffer.ByteBuf.nioBuffer
        // Доступ к полям: io.netty.handler.ssl.ConscryptAlpnSslEngine$BufferAdapter.nettyBuffer, io.netty.handler.ssl.ConscryptAlpnSslEngine$BufferAdapter.buffer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.nio.ByteBuffer nioBuffer() {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.handler.ssl.ConscryptAlpnSslEngine$BufferAdapter.buffer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.conscrypt.AllocatedBuffer retain() {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.buffer.ByteBuf.retain
        // Доступ к полям: io.netty.handler.ssl.ConscryptAlpnSslEngine$BufferAdapter.nettyBuffer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.conscrypt.AllocatedBuffer release() {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.buffer.ByteBuf.release
        // Доступ к полям: io.netty.handler.ssl.ConscryptAlpnSslEngine$BufferAdapter.nettyBuffer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
