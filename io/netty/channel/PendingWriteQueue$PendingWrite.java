package io.netty.channel;

// Декомпилировано с демаппингом из: io/netty/channel/PendingWriteQueue$PendingWrite.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

final class PendingWriteQueue$PendingWrite {

    // ========== ПОЛЯ ==========
    private static final io.netty.util.Recycler RECYCLER;
    private final io.netty.util.Recycler$Handle handle;
    private io.netty.channel.PendingWriteQueue$PendingWrite next;
    private long size;
    private io.netty.channel.ChannelPromise promise;
    private java.lang.Object msg;

    // ========== МЕТОДЫ ==========

    private PendingWriteQueue$PendingWrite(io.netty.util.Recycler$Handle arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: io.netty.channel.PendingWriteQueue$PendingWrite.handle
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static io.netty.channel.PendingWriteQueue$PendingWrite newInstance(java.lang.Object arg0, int arg1, io.netty.channel.ChannelPromise arg2) {
        // Байткод инструкций: 16
        // Вызовы методов: io.netty.util.Recycler.get
        // Доступ к полям: io.netty.channel.PendingWriteQueue$PendingWrite.RECYCLER, io.netty.channel.PendingWriteQueue$PendingWrite.size, io.netty.channel.PendingWriteQueue$PendingWrite.msg, io.netty.channel.PendingWriteQueue$PendingWrite.promise
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void recycle() {
        // Байткод инструкций: 17
        // Вызовы методов: io.netty.util.Recycler$Handle.recycle
        // Доступ к полям: io.netty.channel.PendingWriteQueue$PendingWrite.size, io.netty.channel.PendingWriteQueue$PendingWrite.next, io.netty.channel.PendingWriteQueue$PendingWrite.msg, io.netty.channel.PendingWriteQueue$PendingWrite.promise, io.netty.channel.PendingWriteQueue$PendingWrite.handle
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static io.netty.channel.PendingWriteQueue$PendingWrite access$002(io.netty.channel.PendingWriteQueue$PendingWrite arg0, io.netty.channel.PendingWriteQueue$PendingWrite arg1) {
        // Байткод инструкций: 5
        // Доступ к полям: io.netty.channel.PendingWriteQueue$PendingWrite.next
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static long access$100(io.netty.channel.PendingWriteQueue$PendingWrite arg0) {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.channel.PendingWriteQueue$PendingWrite.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    static io.netty.channel.PendingWriteQueue$PendingWrite access$000(io.netty.channel.PendingWriteQueue$PendingWrite arg0) {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.channel.PendingWriteQueue$PendingWrite.next
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static java.lang.Object access$200(io.netty.channel.PendingWriteQueue$PendingWrite arg0) {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.channel.PendingWriteQueue$PendingWrite.msg
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static io.netty.channel.ChannelPromise access$300(io.netty.channel.PendingWriteQueue$PendingWrite arg0) {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.channel.PendingWriteQueue$PendingWrite.promise
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static void access$400(io.netty.channel.PendingWriteQueue$PendingWrite arg0) {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.channel.PendingWriteQueue$PendingWrite.recycle
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    PendingWriteQueue$PendingWrite(io.netty.util.Recycler$Handle arg0, io.netty.channel.PendingWriteQueue$1 arg1) {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.channel.PendingWriteQueue$PendingWrite.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
