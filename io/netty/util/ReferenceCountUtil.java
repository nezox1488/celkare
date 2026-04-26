package io.netty.util;

// Декомпилировано с демаппингом из: io/netty/util/ReferenceCountUtil.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public final class ReferenceCountUtil {

    // ========== ПОЛЯ ==========
    private static final io.netty.util.internal.logging.InternalLogger logger;

    // ========== МЕТОДЫ ==========

    public static java.lang.Object retain(java.lang.Object arg0) {
        // Байткод инструкций: 10
        // Вызовы методов: io.netty.util.ReferenceCounted.retain
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.lang.Object retain(java.lang.Object arg0, int arg1) {
        // Байткод инструкций: 11
        // Вызовы методов: io.netty.util.ReferenceCounted.retain
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.lang.Object touch(java.lang.Object arg0) {
        // Байткод инструкций: 10
        // Вызовы методов: io.netty.util.ReferenceCounted.touch
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.lang.Object touch(java.lang.Object arg0, java.lang.Object arg1) {
        // Байткод инструкций: 11
        // Вызовы методов: io.netty.util.ReferenceCounted.touch
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static boolean release(java.lang.Object arg0) {
        // Байткод инструкций: 10
        // Вызовы методов: io.netty.util.ReferenceCounted.release
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static boolean release(java.lang.Object arg0, int arg1) {
        // Байткод инструкций: 11
        // Вызовы методов: io.netty.util.ReferenceCounted.release
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static void safeRelease(java.lang.Object arg0) {
        // Байткод инструкций: 15
        // Строковые константы: "Failed to release a message: {..."
        // Вызовы методов: io.netty.util.ReferenceCountUtil.release, io.netty.util.internal.logging.InternalLogger.warn
        // Доступ к полям: io.netty.util.ReferenceCountUtil.logger
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void safeRelease(java.lang.Object arg0, int arg1) {
        // Байткод инструкций: 32
        // Строковые константы: "Failed to release a message: {..."
        // Вызовы методов: io.netty.util.ReferenceCountUtil.release, io.netty.util.internal.logging.InternalLogger.isWarnEnabled, java.lang.Integer.valueOf, io.netty.util.internal.logging.InternalLogger.warn
        // Доступ к полям: io.netty.util.ReferenceCountUtil.logger
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static java.lang.Object releaseLater(java.lang.Object arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.util.ReferenceCountUtil.releaseLater
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.lang.Object releaseLater(java.lang.Object arg0, int arg1) {
        // Байткод инструкций: 14
        // Вызовы методов: java.lang.Thread.currentThread, io.netty.util.ReferenceCountUtil$ReleasingTask.<init>, io.netty.util.ThreadDeathWatcher.watch
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static int refCnt(java.lang.Object arg0) {
        // Байткод инструкций: 11
        // Вызовы методов: io.netty.util.ReferenceCounted.refCnt
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private ReferenceCountUtil() {
        // Байткод инструкций: 3
        // Вызовы методов: java.lang.Object.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static io.netty.util.internal.logging.InternalLogger access$000() {
        // Байткод инструкций: 2
        // Доступ к полям: io.netty.util.ReferenceCountUtil.logger
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
