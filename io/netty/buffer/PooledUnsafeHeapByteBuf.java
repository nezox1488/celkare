package io.netty.buffer;

// Декомпилировано с демаппингом из: io/netty/buffer/PooledUnsafeHeapByteBuf.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

final class PooledUnsafeHeapByteBuf extends io.netty.buffer.PooledHeapByteBuf {

    // ========== ПОЛЯ ==========
    private static final io.netty.util.Recycler RECYCLER;

    // ========== МЕТОДЫ ==========

    static io.netty.buffer.PooledUnsafeHeapByteBuf newUnsafeInstance(int arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: io.netty.util.Recycler.get, io.netty.buffer.PooledUnsafeHeapByteBuf.reuse
        // Доступ к полям: io.netty.buffer.PooledUnsafeHeapByteBuf.RECYCLER
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private PooledUnsafeHeapByteBuf(io.netty.util.Recycler$Handle arg0, int arg1) {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.buffer.PooledHeapByteBuf.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected byte _getByte(int arg0) {
        // Байткод инструкций: 8
        // Вызовы методов: io.netty.buffer.PooledUnsafeHeapByteBuf.idx, io.netty.buffer.UnsafeByteBufUtil.getByte
        // Доступ к полям: io.netty.buffer.PooledUnsafeHeapByteBuf.memory
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    protected short _getShort(int arg0) {
        // Байткод инструкций: 8
        // Вызовы методов: io.netty.buffer.PooledUnsafeHeapByteBuf.idx, io.netty.buffer.UnsafeByteBufUtil.getShort
        // Доступ к полям: io.netty.buffer.PooledUnsafeHeapByteBuf.memory
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    protected short _getShortLE(int arg0) {
        // Байткод инструкций: 8
        // Вызовы методов: io.netty.buffer.PooledUnsafeHeapByteBuf.idx, io.netty.buffer.UnsafeByteBufUtil.getShortLE
        // Доступ к полям: io.netty.buffer.PooledUnsafeHeapByteBuf.memory
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    protected int _getUnsignedMedium(int arg0) {
        // Байткод инструкций: 8
        // Вызовы методов: io.netty.buffer.PooledUnsafeHeapByteBuf.idx, io.netty.buffer.UnsafeByteBufUtil.getUnsignedMedium
        // Доступ к полям: io.netty.buffer.PooledUnsafeHeapByteBuf.memory
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    protected int _getUnsignedMediumLE(int arg0) {
        // Байткод инструкций: 8
        // Вызовы методов: io.netty.buffer.PooledUnsafeHeapByteBuf.idx, io.netty.buffer.UnsafeByteBufUtil.getUnsignedMediumLE
        // Доступ к полям: io.netty.buffer.PooledUnsafeHeapByteBuf.memory
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    protected int _getInt(int arg0) {
        // Байткод инструкций: 8
        // Вызовы методов: io.netty.buffer.PooledUnsafeHeapByteBuf.idx, io.netty.buffer.UnsafeByteBufUtil.getInt
        // Доступ к полям: io.netty.buffer.PooledUnsafeHeapByteBuf.memory
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    protected int _getIntLE(int arg0) {
        // Байткод инструкций: 8
        // Вызовы методов: io.netty.buffer.PooledUnsafeHeapByteBuf.idx, io.netty.buffer.UnsafeByteBufUtil.getIntLE
        // Доступ к полям: io.netty.buffer.PooledUnsafeHeapByteBuf.memory
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    protected long _getLong(int arg0) {
        // Байткод инструкций: 8
        // Вызовы методов: io.netty.buffer.PooledUnsafeHeapByteBuf.idx, io.netty.buffer.UnsafeByteBufUtil.getLong
        // Доступ к полям: io.netty.buffer.PooledUnsafeHeapByteBuf.memory
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    protected long _getLongLE(int arg0) {
        // Байткод инструкций: 8
        // Вызовы методов: io.netty.buffer.PooledUnsafeHeapByteBuf.idx, io.netty.buffer.UnsafeByteBufUtil.getLongLE
        // Доступ к полям: io.netty.buffer.PooledUnsafeHeapByteBuf.memory
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    protected void _setByte(int arg0, int arg1) {
        // Байткод инструкций: 9
        // Вызовы методов: io.netty.buffer.PooledUnsafeHeapByteBuf.idx, io.netty.buffer.UnsafeByteBufUtil.setByte
        // Доступ к полям: io.netty.buffer.PooledUnsafeHeapByteBuf.memory
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void _setShort(int arg0, int arg1) {
        // Байткод инструкций: 9
        // Вызовы методов: io.netty.buffer.PooledUnsafeHeapByteBuf.idx, io.netty.buffer.UnsafeByteBufUtil.setShort
        // Доступ к полям: io.netty.buffer.PooledUnsafeHeapByteBuf.memory
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void _setShortLE(int arg0, int arg1) {
        // Байткод инструкций: 9
        // Вызовы методов: io.netty.buffer.PooledUnsafeHeapByteBuf.idx, io.netty.buffer.UnsafeByteBufUtil.setShortLE
        // Доступ к полям: io.netty.buffer.PooledUnsafeHeapByteBuf.memory
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void _setMedium(int arg0, int arg1) {
        // Байткод инструкций: 9
        // Вызовы методов: io.netty.buffer.PooledUnsafeHeapByteBuf.idx, io.netty.buffer.UnsafeByteBufUtil.setMedium
        // Доступ к полям: io.netty.buffer.PooledUnsafeHeapByteBuf.memory
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void _setMediumLE(int arg0, int arg1) {
        // Байткод инструкций: 9
        // Вызовы методов: io.netty.buffer.PooledUnsafeHeapByteBuf.idx, io.netty.buffer.UnsafeByteBufUtil.setMediumLE
        // Доступ к полям: io.netty.buffer.PooledUnsafeHeapByteBuf.memory
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void _setInt(int arg0, int arg1) {
        // Байткод инструкций: 9
        // Вызовы методов: io.netty.buffer.PooledUnsafeHeapByteBuf.idx, io.netty.buffer.UnsafeByteBufUtil.setInt
        // Доступ к полям: io.netty.buffer.PooledUnsafeHeapByteBuf.memory
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void _setIntLE(int arg0, int arg1) {
        // Байткод инструкций: 9
        // Вызовы методов: io.netty.buffer.PooledUnsafeHeapByteBuf.idx, io.netty.buffer.UnsafeByteBufUtil.setIntLE
        // Доступ к полям: io.netty.buffer.PooledUnsafeHeapByteBuf.memory
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void _setLong(int arg0, long arg1) {
        // Байткод инструкций: 9
        // Вызовы методов: io.netty.buffer.PooledUnsafeHeapByteBuf.idx, io.netty.buffer.UnsafeByteBufUtil.setLong
        // Доступ к полям: io.netty.buffer.PooledUnsafeHeapByteBuf.memory
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void _setLongLE(int arg0, long arg1) {
        // Байткод инструкций: 9
        // Вызовы методов: io.netty.buffer.PooledUnsafeHeapByteBuf.idx, io.netty.buffer.UnsafeByteBufUtil.setLongLE
        // Доступ к полям: io.netty.buffer.PooledUnsafeHeapByteBuf.memory
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public io.netty.buffer.ByteBuf setZero(int arg0, int arg1) {
        // Байткод инструкций: 23
        // Вызовы методов: io.netty.util.internal.PlatformDependent.javaVersion, io.netty.buffer.PooledUnsafeHeapByteBuf.checkIndex, io.netty.buffer.PooledUnsafeHeapByteBuf.idx, io.netty.buffer.UnsafeByteBufUtil.setZero, io.netty.buffer.PooledHeapByteBuf.setZero
        // Доступ к полям: io.netty.buffer.PooledUnsafeHeapByteBuf.memory
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.buffer.ByteBuf writeZero(int arg0) {
        // Байткод инструкций: 30
        // Вызовы методов: io.netty.util.internal.PlatformDependent.javaVersion, io.netty.buffer.PooledUnsafeHeapByteBuf.ensureWritable, io.netty.buffer.PooledUnsafeHeapByteBuf.idx, io.netty.buffer.UnsafeByteBufUtil.setZero, io.netty.buffer.PooledHeapByteBuf.writeZero
        // Доступ к полям: io.netty.buffer.PooledUnsafeHeapByteBuf.writerIndex, io.netty.buffer.PooledUnsafeHeapByteBuf.memory
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected io.netty.buffer.SwappedByteBuf newSwappedByteBuf() {
        // Байткод инструкций: 11
        // Вызовы методов: io.netty.util.internal.PlatformDependent.isUnaligned, io.netty.buffer.UnsafeHeapSwappedByteBuf.<init>, io.netty.buffer.PooledHeapByteBuf.newSwappedByteBuf
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    PooledUnsafeHeapByteBuf(io.netty.util.Recycler$Handle arg0, int arg1, io.netty.buffer.PooledUnsafeHeapByteBuf$1 arg2) {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.buffer.PooledUnsafeHeapByteBuf.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
