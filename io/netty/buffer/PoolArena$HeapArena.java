package io.netty.buffer;

// Декомпилировано с демаппингом из: io/netty/buffer/PoolArena$HeapArena.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

final class PoolArena$HeapArena extends io.netty.buffer.PoolArena {

    // ========== МЕТОДЫ ==========

    PoolArena$HeapArena(io.netty.buffer.PooledByteBufAllocator arg0, int arg1, int arg2, int arg3, int arg4, int arg5) {
        // Байткод инструкций: 9
        // Вызовы методов: io.netty.buffer.PoolArena.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static byte[] newByteArray(int arg0) {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.util.internal.PlatformDependent.allocateUninitializedArray
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    boolean isDirect() {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    protected io.netty.buffer.PoolChunk newChunk(int arg0, int arg1, int arg2, int arg3) {
        // Байткод инструкций: 12
        // Вызовы методов: io.netty.buffer.PoolArena$HeapArena.newByteArray, io.netty.buffer.PoolChunk.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected io.netty.buffer.PoolChunk newUnpooledChunk(int arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: io.netty.buffer.PoolArena$HeapArena.newByteArray, io.netty.buffer.PoolChunk.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected void destroyChunk(io.netty.buffer.PoolChunk arg0) {
        // Байткод инструкций: 1
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected io.netty.buffer.PooledByteBuf newByteBuf(int arg0) {
        // Байткод инструкций: 10
        // Вызовы методов: io.netty.buffer.PooledUnsafeHeapByteBuf.newUnsafeInstance, io.netty.buffer.PooledHeapByteBuf.newInstance
        // Доступ к полям: io.netty.buffer.PoolArena$HeapArena.HAS_UNSAFE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected void memoryCopy(byte[] arg0, int arg1, byte[] arg2, int arg3, int arg4) {
        // Байткод инструкций: 11
        // Вызовы методов: java.lang.System.arraycopy
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void memoryCopy(java.lang.Object arg0, int arg1, java.lang.Object arg2, int arg3, int arg4) {
        // Байткод инструкций: 10
        // Вызовы методов: io.netty.buffer.PoolArena$HeapArena.memoryCopy
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
