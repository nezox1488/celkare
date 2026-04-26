package io.netty.buffer;

// Декомпилировано с демаппингом из: io/netty/buffer/UnpooledUnsafeNoCleanerDirectByteBuf.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

class UnpooledUnsafeNoCleanerDirectByteBuf extends io.netty.buffer.UnpooledUnsafeDirectByteBuf {

    // ========== МЕТОДЫ ==========

    UnpooledUnsafeNoCleanerDirectByteBuf(io.netty.buffer.ByteBufAllocator arg0, int arg1, int arg2) {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.buffer.UnpooledUnsafeDirectByteBuf.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected java.nio.ByteBuffer allocateDirect(int arg0) {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.util.internal.PlatformDependent.allocateDirectNoCleaner
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    java.nio.ByteBuffer reallocateDirect(java.nio.ByteBuffer arg0, int arg1) {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.util.internal.PlatformDependent.reallocateDirectNoCleaner
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected void freeDirect(java.nio.ByteBuffer arg0) {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.util.internal.PlatformDependent.freeDirectNoCleaner
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public io.netty.buffer.ByteBuf capacity(int arg0) {
        // Байткод инструкций: 47
        // Вызовы методов: io.netty.buffer.UnpooledUnsafeNoCleanerDirectByteBuf.checkNewCapacity, io.netty.buffer.UnpooledUnsafeNoCleanerDirectByteBuf.capacity, io.netty.buffer.UnpooledUnsafeNoCleanerDirectByteBuf.reallocateDirect, io.netty.buffer.UnpooledUnsafeNoCleanerDirectByteBuf.readerIndex, io.netty.buffer.UnpooledUnsafeNoCleanerDirectByteBuf.writerIndex
        // Доступ к полям: io.netty.buffer.UnpooledUnsafeNoCleanerDirectByteBuf.buffer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
