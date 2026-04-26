package io.netty.buffer;

// Декомпилировано с демаппингом из: io/netty/buffer/SimpleLeakAwareCompositeByteBuf.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

class SimpleLeakAwareCompositeByteBuf extends io.netty.buffer.WrappedCompositeByteBuf {

    // ========== ПОЛЯ ==========
    final io.netty.util.ResourceLeakTracker leak;
    static final boolean $assertionsDisabled;

    // ========== МЕТОДЫ ==========

    SimpleLeakAwareCompositeByteBuf(io.netty.buffer.CompositeByteBuf arg0, io.netty.util.ResourceLeakTracker arg1) {
        // Байткод инструкций: 10
        // Строковые константы: "leak"
        // Вызовы методов: io.netty.buffer.WrappedCompositeByteBuf.<init>, io.netty.util.internal.ObjectUtil.checkNotNull
        // Доступ к полям: io.netty.buffer.SimpleLeakAwareCompositeByteBuf.leak
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean release() {
        // Байткод инструкций: 14
        // Вызовы методов: io.netty.buffer.SimpleLeakAwareCompositeByteBuf.unwrap, io.netty.buffer.WrappedCompositeByteBuf.release, io.netty.buffer.SimpleLeakAwareCompositeByteBuf.closeLeak
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean release(int arg0) {
        // Байткод инструкций: 15
        // Вызовы методов: io.netty.buffer.SimpleLeakAwareCompositeByteBuf.unwrap, io.netty.buffer.WrappedCompositeByteBuf.release, io.netty.buffer.SimpleLeakAwareCompositeByteBuf.closeLeak
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private void closeLeak(io.netty.buffer.ByteBuf arg0) {
        // Байткод инструкций: 15
        // Вызовы методов: io.netty.util.ResourceLeakTracker.close, java.lang.AssertionError.<init>
        // Доступ к полям: io.netty.buffer.SimpleLeakAwareCompositeByteBuf.leak, io.netty.buffer.SimpleLeakAwareCompositeByteBuf.$assertionsDisabled
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public io.netty.buffer.ByteBuf order(java.nio.ByteOrder arg0) {
        // Байткод инструкций: 13
        // Вызовы методов: io.netty.buffer.SimpleLeakAwareCompositeByteBuf.order, io.netty.buffer.WrappedCompositeByteBuf.order, io.netty.buffer.SimpleLeakAwareCompositeByteBuf.newLeakAwareByteBuf
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.buffer.ByteBuf slice() {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.buffer.WrappedCompositeByteBuf.slice, io.netty.buffer.SimpleLeakAwareCompositeByteBuf.newLeakAwareByteBuf
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.buffer.ByteBuf retainedSlice() {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.buffer.WrappedCompositeByteBuf.retainedSlice, io.netty.buffer.SimpleLeakAwareCompositeByteBuf.newLeakAwareByteBuf
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.buffer.ByteBuf slice(int arg0, int arg1) {
        // Байткод инструкций: 7
        // Вызовы методов: io.netty.buffer.WrappedCompositeByteBuf.slice, io.netty.buffer.SimpleLeakAwareCompositeByteBuf.newLeakAwareByteBuf
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.buffer.ByteBuf retainedSlice(int arg0, int arg1) {
        // Байткод инструкций: 7
        // Вызовы методов: io.netty.buffer.WrappedCompositeByteBuf.retainedSlice, io.netty.buffer.SimpleLeakAwareCompositeByteBuf.newLeakAwareByteBuf
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.buffer.ByteBuf duplicate() {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.buffer.WrappedCompositeByteBuf.duplicate, io.netty.buffer.SimpleLeakAwareCompositeByteBuf.newLeakAwareByteBuf
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.buffer.ByteBuf retainedDuplicate() {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.buffer.WrappedCompositeByteBuf.retainedDuplicate, io.netty.buffer.SimpleLeakAwareCompositeByteBuf.newLeakAwareByteBuf
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.buffer.ByteBuf readSlice(int arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.buffer.WrappedCompositeByteBuf.readSlice, io.netty.buffer.SimpleLeakAwareCompositeByteBuf.newLeakAwareByteBuf
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.buffer.ByteBuf readRetainedSlice(int arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.buffer.WrappedCompositeByteBuf.readRetainedSlice, io.netty.buffer.SimpleLeakAwareCompositeByteBuf.newLeakAwareByteBuf
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.buffer.ByteBuf asReadOnly() {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.buffer.WrappedCompositeByteBuf.asReadOnly, io.netty.buffer.SimpleLeakAwareCompositeByteBuf.newLeakAwareByteBuf
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private io.netty.buffer.SimpleLeakAwareByteBuf newLeakAwareByteBuf(io.netty.buffer.ByteBuf arg0) {
        // Байткод инструкций: 8
        // Вызовы методов: io.netty.buffer.SimpleLeakAwareCompositeByteBuf.unwrap, io.netty.buffer.SimpleLeakAwareCompositeByteBuf.newLeakAwareByteBuf
        // Доступ к полям: io.netty.buffer.SimpleLeakAwareCompositeByteBuf.leak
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

}
