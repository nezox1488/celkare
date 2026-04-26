package io.netty.util.internal;

// Декомпилировано с демаппингом из: io/netty/util/internal/ThrowableUtil.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public final class ThrowableUtil {

    // ========== МЕТОДЫ ==========

    private ThrowableUtil() {
        // Байткод инструкций: 3
        // Вызовы методов: java.lang.Object.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static java.lang.Throwable unknownStackTrace(java.lang.Throwable arg0, java.lang.Class arg1, java.lang.String arg2) {
        // Байткод инструкций: 17
        // Вызовы методов: java.lang.Class.getName, java.lang.StackTraceElement.<init>, java.lang.Throwable.setStackTrace
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.lang.String stackTraceToString(java.lang.Throwable arg0) {
        // Байткод инструкций: 43
        // Вызовы методов: java.io.ByteArrayOutputStream.<init>, java.io.PrintStream.<init>, java.lang.Throwable.printStackTrace, java.io.PrintStream.flush, java.io.ByteArrayOutputStream.toByteArray
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static boolean haveSuppressed() {
        // Байткод инструкций: 9
        // Вызовы методов: io.netty.util.internal.PlatformDependent.javaVersion
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static void addSuppressed(java.lang.Throwable arg0, java.lang.Throwable arg1) {
        // Байткод инструкций: 8
        // Вызовы методов: io.netty.util.internal.ThrowableUtil.haveSuppressed, java.lang.Throwable.addSuppressed
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void addSuppressedAndClear(java.lang.Throwable arg0, java.util.List arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.util.internal.ThrowableUtil.addSuppressed, java.util.List.clear
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void addSuppressed(java.lang.Throwable arg0, java.util.List arg1) {
        // Байткод инструкций: 17
        // Вызовы методов: java.util.List.iterator, java.util.Iterator.hasNext, java.util.Iterator.next, io.netty.util.internal.ThrowableUtil.addSuppressed
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
