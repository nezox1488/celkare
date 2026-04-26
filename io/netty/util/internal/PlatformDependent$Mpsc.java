package io.netty.util.internal;

// Декомпилировано с демаппингом из: io/netty/util/internal/PlatformDependent$Mpsc.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

final class PlatformDependent$Mpsc {

    // ========== ПОЛЯ ==========
    private static final boolean USE_MPSC_CHUNKED_ARRAY_QUEUE;

    // ========== МЕТОДЫ ==========

    private PlatformDependent$Mpsc() {
        // Байткод инструкций: 3
        // Вызовы методов: java.lang.Object.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static java.util.Queue newMpscQueue(int arg0) {
        // Байткод инструкций: 22
        // Числовые константы: 1073741824
        // Вызовы методов: java.lang.Math.min, java.lang.Math.max, io.netty.util.internal.shaded.org.jctools.queues.MpscChunkedArrayQueue.<init>, io.netty.util.internal.shaded.org.jctools.queues.atomic.MpscGrowableAtomicArrayQueue.<init>
        // Доступ к полям: io.netty.util.internal.PlatformDependent$Mpsc.USE_MPSC_CHUNKED_ARRAY_QUEUE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static java.util.Queue newMpscQueue() {
        // Байткод инструкций: 14
        // Вызовы методов: io.netty.util.internal.shaded.org.jctools.queues.MpscUnboundedArrayQueue.<init>, io.netty.util.internal.shaded.org.jctools.queues.atomic.MpscUnboundedAtomicArrayQueue.<init>
        // Доступ к полям: io.netty.util.internal.PlatformDependent$Mpsc.USE_MPSC_CHUNKED_ARRAY_QUEUE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
