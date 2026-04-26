package io.netty.buffer;

// Декомпилировано с демаппингом из: io/netty/buffer/ByteBufUtil$ThreadLocalDirectByteBuf.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

final class ByteBufUtil$ThreadLocalDirectByteBuf extends io.netty.buffer.UnpooledDirectByteBuf {

    // ========== ПОЛЯ ==========
    private static final io.netty.util.Recycler RECYCLER;
    private final io.netty.util.Recycler$Handle handle;

    // ========== МЕТОДЫ ==========

    static io.netty.buffer.ByteBufUtil$ThreadLocalDirectByteBuf newInstance() {
        // Байткод инструкций: 9
        // Вызовы методов: io.netty.util.Recycler.get, io.netty.buffer.ByteBufUtil$ThreadLocalDirectByteBuf.setRefCnt
        // Доступ к полям: io.netty.buffer.ByteBufUtil$ThreadLocalDirectByteBuf.RECYCLER
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private ByteBufUtil$ThreadLocalDirectByteBuf(io.netty.util.Recycler$Handle arg0) {
        // Байткод инструкций: 9
        // Числовые константы: 2147483647
        // Вызовы методов: io.netty.buffer.UnpooledDirectByteBuf.<init>
        // Доступ к полям: io.netty.buffer.UnpooledByteBufAllocator.DEFAULT, io.netty.buffer.ByteBufUtil$ThreadLocalDirectByteBuf.handle
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void deallocate() {
        // Байткод инструкций: 17
        // Вызовы методов: io.netty.buffer.ByteBufUtil$ThreadLocalDirectByteBuf.capacity, io.netty.buffer.ByteBufUtil.access$500, io.netty.buffer.UnpooledDirectByteBuf.deallocate, io.netty.buffer.ByteBufUtil$ThreadLocalDirectByteBuf.clear, io.netty.util.Recycler$Handle.recycle
        // Доступ к полям: io.netty.buffer.ByteBufUtil$ThreadLocalDirectByteBuf.handle
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    ByteBufUtil$ThreadLocalDirectByteBuf(io.netty.util.Recycler$Handle arg0, io.netty.buffer.ByteBufUtil$1 arg1) {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.buffer.ByteBufUtil$ThreadLocalDirectByteBuf.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
