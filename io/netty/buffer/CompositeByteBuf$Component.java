package io.netty.buffer;

// Декомпилировано с демаппингом из: io/netty/buffer/CompositeByteBuf$Component.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

final class CompositeByteBuf$Component {

    // ========== ПОЛЯ ==========
    final io.netty.buffer.ByteBuf buf;
    final int length;
    int offset;
    int endOffset;

    // ========== МЕТОДЫ ==========

    CompositeByteBuf$Component(io.netty.buffer.ByteBuf arg0) {
        // Байткод инструкций: 10
        // Вызовы методов: java.lang.Object.<init>, io.netty.buffer.ByteBuf.readableBytes
        // Доступ к полям: io.netty.buffer.CompositeByteBuf$Component.buf, io.netty.buffer.CompositeByteBuf$Component.length
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    void freeIfNecessary() {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.buffer.ByteBuf.release
        // Доступ к полям: io.netty.buffer.CompositeByteBuf$Component.buf
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
