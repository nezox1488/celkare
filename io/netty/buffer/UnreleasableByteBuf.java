package io.netty.buffer;

// Декомпилировано с демаппингом из: io/netty/buffer/UnreleasableByteBuf.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

final class UnreleasableByteBuf extends io.netty.buffer.WrappedByteBuf {

    // ========== ПОЛЯ ==========
    private io.netty.buffer.SwappedByteBuf swappedBuf;

    // ========== МЕТОДЫ ==========

    UnreleasableByteBuf(io.netty.buffer.ByteBuf arg0) {
        // Байткод инструкций: 12
        // Вызовы методов: io.netty.buffer.ByteBuf.unwrap, io.netty.buffer.WrappedByteBuf.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public io.netty.buffer.ByteBuf order(java.nio.ByteOrder arg0) {
        // Байткод инструкций: 31
        // Строковые константы: "endianness"
        // Вызовы методов: java.lang.NullPointerException.<init>, io.netty.buffer.UnreleasableByteBuf.order, io.netty.buffer.SwappedByteBuf.<init>
        // Доступ к полям: io.netty.buffer.UnreleasableByteBuf.swappedBuf
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.buffer.ByteBuf asReadOnly() {
        // Байткод инструкций: 15
        // Вызовы методов: io.netty.buffer.ByteBuf.isReadOnly, io.netty.buffer.ByteBuf.asReadOnly, io.netty.buffer.UnreleasableByteBuf.<init>
        // Доступ к полям: io.netty.buffer.UnreleasableByteBuf.buf
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.buffer.ByteBuf readSlice(int arg0) {
        // Байткод инструкций: 8
        // Вызовы методов: io.netty.buffer.ByteBuf.readSlice, io.netty.buffer.UnreleasableByteBuf.<init>
        // Доступ к полям: io.netty.buffer.UnreleasableByteBuf.buf
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.buffer.ByteBuf readRetainedSlice(int arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.buffer.UnreleasableByteBuf.readSlice
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.buffer.ByteBuf slice() {
        // Байткод инструкций: 7
        // Вызовы методов: io.netty.buffer.ByteBuf.slice, io.netty.buffer.UnreleasableByteBuf.<init>
        // Доступ к полям: io.netty.buffer.UnreleasableByteBuf.buf
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.buffer.ByteBuf retainedSlice() {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.buffer.UnreleasableByteBuf.slice
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.buffer.ByteBuf slice(int arg0, int arg1) {
        // Байткод инструкций: 9
        // Вызовы методов: io.netty.buffer.ByteBuf.slice, io.netty.buffer.UnreleasableByteBuf.<init>
        // Доступ к полям: io.netty.buffer.UnreleasableByteBuf.buf
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.buffer.ByteBuf retainedSlice(int arg0, int arg1) {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.buffer.UnreleasableByteBuf.slice
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.buffer.ByteBuf duplicate() {
        // Байткод инструкций: 7
        // Вызовы методов: io.netty.buffer.ByteBuf.duplicate, io.netty.buffer.UnreleasableByteBuf.<init>
        // Доступ к полям: io.netty.buffer.UnreleasableByteBuf.buf
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.buffer.ByteBuf retainedDuplicate() {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.buffer.UnreleasableByteBuf.duplicate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.buffer.ByteBuf retain(int arg0) {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.buffer.ByteBuf retain() {
        // Байткод инструкций: 2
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
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean release(int arg0) {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public io.netty.util.ReferenceCounted touch(java.lang.Object arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.buffer.UnreleasableByteBuf.touch
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.util.ReferenceCounted touch() {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.buffer.UnreleasableByteBuf.touch
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.util.ReferenceCounted retain(int arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.buffer.UnreleasableByteBuf.retain
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.util.ReferenceCounted retain() {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.buffer.UnreleasableByteBuf.retain
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
