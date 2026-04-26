package io.netty.buffer;

// Декомпилировано с демаппингом из: io/netty/buffer/WrappedUnpooledUnsafeDirectByteBuf.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

final class WrappedUnpooledUnsafeDirectByteBuf extends io.netty.buffer.UnpooledUnsafeDirectByteBuf {

    // ========== МЕТОДЫ ==========

    WrappedUnpooledUnsafeDirectByteBuf(io.netty.buffer.ByteBufAllocator arg0, long arg1, int arg2, boolean arg3) {
        // Байткод инструкций: 9
        // Вызовы методов: io.netty.util.internal.PlatformDependent.directBuffer, io.netty.buffer.UnpooledUnsafeDirectByteBuf.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void freeDirect(java.nio.ByteBuffer arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.util.internal.PlatformDependent.freeMemory
        // Доступ к полям: io.netty.buffer.WrappedUnpooledUnsafeDirectByteBuf.memoryAddress
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
