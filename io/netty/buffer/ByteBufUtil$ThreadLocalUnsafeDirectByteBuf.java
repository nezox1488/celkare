package io.netty.buffer;

// Декомпилировано с демаппингом из: io/netty/buffer/ByteBufUtil$ThreadLocalUnsafeDirectByteBuf.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

final class ByteBufUtil$ThreadLocalUnsafeDirectByteBuf extends io.netty.buffer.UnpooledUnsafeDirectByteBuf {

    // ========== ПОЛЯ ==========
    private static final io.netty.util.Recycler RECYCLER;
    private final io.netty.util.Recycler$Handle handle;

    // ========== МЕТОДЫ ==========

    static io.netty.buffer.ByteBufUtil$ThreadLocalUnsafeDirectByteBuf newInstance() {
        // Байткод инструкций: 9
        // Вызовы методов: io.netty.util.Recycler.get, io.netty.buffer.ByteBufUtil$ThreadLocalUnsafeDirectByteBuf.setRefCnt
        // Доступ к полям: io.netty.buffer.ByteBufUtil$ThreadLocalUnsafeDirectByteBuf.RECYCLER
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private ByteBufUtil$ThreadLocalUnsafeDirectByteBuf(io.netty.util.Recycler$Handle arg0) {
        // Байткод инструкций: 9
        // Числовые константы: 2147483647
        // Вызовы методов: io.netty.buffer.UnpooledUnsafeDirectByteBuf.<init>
        // Доступ к полям: io.netty.buffer.UnpooledByteBufAllocator.DEFAULT, io.netty.buffer.ByteBufUtil$ThreadLocalUnsafeDirectByteBuf.handle
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void deallocate() {
        // Байткод инструкций: 17
        // Вызовы методов: io.netty.buffer.ByteBufUtil$ThreadLocalUnsafeDirectByteBuf.capacity, io.netty.buffer.ByteBufUtil.access$500, io.netty.buffer.UnpooledUnsafeDirectByteBuf.deallocate, io.netty.buffer.ByteBufUtil$ThreadLocalUnsafeDirectByteBuf.clear, io.netty.util.Recycler$Handle.recycle
        // Доступ к полям: io.netty.buffer.ByteBufUtil$ThreadLocalUnsafeDirectByteBuf.handle
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    ByteBufUtil$ThreadLocalUnsafeDirectByteBuf(io.netty.util.Recycler$Handle arg0, io.netty.buffer.ByteBufUtil$1 arg1) {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.buffer.ByteBufUtil$ThreadLocalUnsafeDirectByteBuf.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
