package io.netty.util;

// Декомпилировано с демаппингом из: io/netty/util/ReferenceCountUtil$ReleasingTask.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

final class ReferenceCountUtil$ReleasingTask implements java.lang.Runnable {

    // ========== ПОЛЯ ==========
    private final io.netty.util.ReferenceCounted obj;
    private final int decrement;

    // ========== МЕТОДЫ ==========

    ReferenceCountUtil$ReleasingTask(io.netty.util.ReferenceCounted arg0, int arg1) {
        // Байткод инструкций: 9
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: io.netty.util.ReferenceCountUtil$ReleasingTask.obj, io.netty.util.ReferenceCountUtil$ReleasingTask.decrement
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void run() {
        // Байткод инструкций: 29
        // Строковые константы: "Non-zero refCnt: {}", "Released: {}", "Failed to release an object: {..."
        // Вызовы методов: io.netty.util.ReferenceCounted.release, io.netty.util.ReferenceCountUtil.access$000, io.netty.util.internal.logging.InternalLogger.warn, io.netty.util.internal.logging.InternalLogger.debug
        // Доступ к полям: io.netty.util.ReferenceCountUtil$ReleasingTask.obj, io.netty.util.ReferenceCountUtil$ReleasingTask.decrement
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.String toString() {
        // Байткод инструкций: 20
        // Строковые константы: ".release(", ") refCnt: "
        // Вызовы методов: java.lang.StringBuilder.<init>, io.netty.util.internal.StringUtil.simpleClassName, java.lang.StringBuilder.append, io.netty.util.ReferenceCounted.refCnt, java.lang.StringBuilder.toString
        // Доступ к полям: io.netty.util.ReferenceCountUtil$ReleasingTask.obj, io.netty.util.ReferenceCountUtil$ReleasingTask.decrement
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
