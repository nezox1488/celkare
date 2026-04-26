package io.netty.buffer;

// Декомпилировано с демаппингом из: io/netty/buffer/SimpleLeakAwareByteBuf.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

class SimpleLeakAwareByteBuf extends io.netty.buffer.WrappedByteBuf {

    // ========== ПОЛЯ ==========
    private final io.netty.buffer.ByteBuf trackedByteBuf;
    final io.netty.util.ResourceLeakTracker leak;
    static final boolean $assertionsDisabled;

    // ========== МЕТОДЫ ==========

    SimpleLeakAwareByteBuf(io.netty.buffer.ByteBuf arg0, io.netty.buffer.ByteBuf arg1, io.netty.util.ResourceLeakTracker arg2) {
        // Байткод инструкций: 16
        // Строковые константы: "trackedByteBuf", "leak"
        // Вызовы методов: io.netty.buffer.WrappedByteBuf.<init>, io.netty.util.internal.ObjectUtil.checkNotNull
        // Доступ к полям: io.netty.buffer.SimpleLeakAwareByteBuf.trackedByteBuf, io.netty.buffer.SimpleLeakAwareByteBuf.leak
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    SimpleLeakAwareByteBuf(io.netty.buffer.ByteBuf arg0, io.netty.util.ResourceLeakTracker arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.buffer.SimpleLeakAwareByteBuf.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public io.netty.buffer.ByteBuf slice() {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.buffer.WrappedByteBuf.slice, io.netty.buffer.SimpleLeakAwareByteBuf.newSharedLeakAwareByteBuf
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.buffer.ByteBuf retainedSlice() {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.buffer.WrappedByteBuf.retainedSlice, io.netty.buffer.SimpleLeakAwareByteBuf.unwrappedDerived
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.buffer.ByteBuf retainedSlice(int arg0, int arg1) {
        // Байткод инструкций: 7
        // Вызовы методов: io.netty.buffer.WrappedByteBuf.retainedSlice, io.netty.buffer.SimpleLeakAwareByteBuf.unwrappedDerived
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.buffer.ByteBuf retainedDuplicate() {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.buffer.WrappedByteBuf.retainedDuplicate, io.netty.buffer.SimpleLeakAwareByteBuf.unwrappedDerived
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.buffer.ByteBuf readRetainedSlice(int arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.buffer.WrappedByteBuf.readRetainedSlice, io.netty.buffer.SimpleLeakAwareByteBuf.unwrappedDerived
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.buffer.ByteBuf slice(int arg0, int arg1) {
        // Байткод инструкций: 7
        // Вызовы методов: io.netty.buffer.WrappedByteBuf.slice, io.netty.buffer.SimpleLeakAwareByteBuf.newSharedLeakAwareByteBuf
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.buffer.ByteBuf duplicate() {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.buffer.WrappedByteBuf.duplicate, io.netty.buffer.SimpleLeakAwareByteBuf.newSharedLeakAwareByteBuf
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.buffer.ByteBuf readSlice(int arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.buffer.WrappedByteBuf.readSlice, io.netty.buffer.SimpleLeakAwareByteBuf.newSharedLeakAwareByteBuf
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.buffer.ByteBuf asReadOnly() {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.buffer.WrappedByteBuf.asReadOnly, io.netty.buffer.SimpleLeakAwareByteBuf.newSharedLeakAwareByteBuf
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.buffer.ByteBuf touch() {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.buffer.ByteBuf touch(java.lang.Object arg0) {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean release() {
        // Байткод инструкций: 10
        // Вызовы методов: io.netty.buffer.WrappedByteBuf.release, io.netty.buffer.SimpleLeakAwareByteBuf.closeLeak
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean release(int arg0) {
        // Байткод инструкций: 11
        // Вызовы методов: io.netty.buffer.WrappedByteBuf.release, io.netty.buffer.SimpleLeakAwareByteBuf.closeLeak
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private void closeLeak() {
        // Байткод инструкций: 16
        // Вызовы методов: io.netty.util.ResourceLeakTracker.close, java.lang.AssertionError.<init>
        // Доступ к полям: io.netty.buffer.SimpleLeakAwareByteBuf.leak, io.netty.buffer.SimpleLeakAwareByteBuf.trackedByteBuf, io.netty.buffer.SimpleLeakAwareByteBuf.$assertionsDisabled
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public io.netty.buffer.ByteBuf order(java.nio.ByteOrder arg0) {
        // Байткод инструкций: 13
        // Вызовы методов: io.netty.buffer.SimpleLeakAwareByteBuf.order, io.netty.buffer.WrappedByteBuf.order, io.netty.buffer.SimpleLeakAwareByteBuf.newSharedLeakAwareByteBuf
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private io.netty.buffer.ByteBuf unwrappedDerived(io.netty.buffer.ByteBuf arg0) {
        // Байткод инструкций: 29
        // Вызовы методов: io.netty.buffer.SimpleLeakAwareByteBuf.unwrapSwapped, io.netty.buffer.AbstractPooledDerivedByteBuf.parent, io.netty.util.ResourceLeakDetector.track, io.netty.buffer.SimpleLeakAwareByteBuf.newLeakAwareByteBuf, io.netty.buffer.SimpleLeakAwareByteBuf.newSharedLeakAwareByteBuf
        // Доступ к полям: io.netty.buffer.AbstractByteBuf.leakDetector
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static io.netty.buffer.ByteBuf unwrapSwapped(io.netty.buffer.ByteBuf arg0) {
        // Байткод инструкций: 15
        // Вызовы методов: io.netty.buffer.ByteBuf.unwrap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private io.netty.buffer.SimpleLeakAwareByteBuf newSharedLeakAwareByteBuf(io.netty.buffer.ByteBuf arg0) {
        // Байткод инструкций: 8
        // Вызовы методов: io.netty.buffer.SimpleLeakAwareByteBuf.newLeakAwareByteBuf
        // Доступ к полям: io.netty.buffer.SimpleLeakAwareByteBuf.trackedByteBuf, io.netty.buffer.SimpleLeakAwareByteBuf.leak
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private io.netty.buffer.SimpleLeakAwareByteBuf newLeakAwareByteBuf(io.netty.buffer.ByteBuf arg0, io.netty.util.ResourceLeakTracker arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.buffer.SimpleLeakAwareByteBuf.newLeakAwareByteBuf
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected io.netty.buffer.SimpleLeakAwareByteBuf newLeakAwareByteBuf(io.netty.buffer.ByteBuf arg0, io.netty.buffer.ByteBuf arg1, io.netty.util.ResourceLeakTracker arg2) {
        // Байткод инструкций: 7
        // Вызовы методов: io.netty.buffer.SimpleLeakAwareByteBuf.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.util.ReferenceCounted touch(java.lang.Object arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.buffer.SimpleLeakAwareByteBuf.touch
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.util.ReferenceCounted touch() {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.buffer.SimpleLeakAwareByteBuf.touch
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
