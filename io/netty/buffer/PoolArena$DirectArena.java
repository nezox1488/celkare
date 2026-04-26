package io.netty.buffer;

// Декомпилировано с демаппингом из: io/netty/buffer/PoolArena$DirectArena.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

final class PoolArena$DirectArena extends io.netty.buffer.PoolArena {

    // ========== МЕТОДЫ ==========

    PoolArena$DirectArena(io.netty.buffer.PooledByteBufAllocator arg0, int arg1, int arg2, int arg3, int arg4, int arg5) {
        // Байткод инструкций: 9
        // Вызовы методов: io.netty.buffer.PoolArena.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    boolean isDirect() {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private int offsetCacheLine(java.nio.ByteBuffer arg0) {
        // Байткод инструкций: 14
        // Вызовы методов: io.netty.util.internal.PlatformDependent.directBufferAddress
        // Доступ к полям: io.netty.buffer.PoolArena$DirectArena.HAS_UNSAFE, io.netty.buffer.PoolArena$DirectArena.directMemoryCacheAlignmentMask
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    protected io.netty.buffer.PoolChunk newChunk(int arg0, int arg1, int arg2, int arg3) {
        // Байткод инструкций: 35
        // Вызовы методов: io.netty.buffer.PoolArena$DirectArena.allocateDirect, io.netty.buffer.PoolChunk.<init>, io.netty.buffer.PoolArena$DirectArena.offsetCacheLine
        // Доступ к полям: io.netty.buffer.PoolArena$DirectArena.directMemoryCacheAlignment
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected io.netty.buffer.PoolChunk newUnpooledChunk(int arg0) {
        // Байткод инструкций: 29
        // Вызовы методов: io.netty.buffer.PoolArena$DirectArena.allocateDirect, io.netty.buffer.PoolChunk.<init>, io.netty.buffer.PoolArena$DirectArena.offsetCacheLine
        // Доступ к полям: io.netty.buffer.PoolArena$DirectArena.directMemoryCacheAlignment
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static java.nio.ByteBuffer allocateDirect(int arg0) {
        // Байткод инструкций: 10
        // Вызовы методов: io.netty.util.internal.PlatformDependent.useDirectBufferNoCleaner, io.netty.util.internal.PlatformDependent.allocateDirectNoCleaner, java.nio.ByteBuffer.allocateDirect
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected void destroyChunk(io.netty.buffer.PoolChunk arg0) {
        // Байткод инструкций: 14
        // Вызовы методов: io.netty.util.internal.PlatformDependent.useDirectBufferNoCleaner, io.netty.util.internal.PlatformDependent.freeDirectNoCleaner, io.netty.util.internal.PlatformDependent.freeDirectBuffer
        // Доступ к полям: io.netty.buffer.PoolChunk.memory
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected io.netty.buffer.PooledByteBuf newByteBuf(int arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: io.netty.buffer.PooledUnsafeDirectByteBuf.newInstance, io.netty.buffer.PooledDirectByteBuf.newInstance
        // Доступ к полям: io.netty.buffer.PoolArena$DirectArena.HAS_UNSAFE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected void memoryCopy(java.nio.ByteBuffer arg0, int arg1, java.nio.ByteBuffer arg2, int arg3, int arg4) {
        // Байткод инструкций: 45
        // Вызовы методов: io.netty.util.internal.PlatformDependent.directBufferAddress, io.netty.util.internal.PlatformDependent.copyMemory, java.nio.ByteBuffer.duplicate, java.nio.ByteBuffer.position, java.nio.Buffer.limit
        // Доступ к полям: io.netty.buffer.PoolArena$DirectArena.HAS_UNSAFE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void memoryCopy(java.lang.Object arg0, int arg1, java.lang.Object arg2, int arg3, int arg4) {
        // Байткод инструкций: 10
        // Вызовы методов: io.netty.buffer.PoolArena$DirectArena.memoryCopy
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
