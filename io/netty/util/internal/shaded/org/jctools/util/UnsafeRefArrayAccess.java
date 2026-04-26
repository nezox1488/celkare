package io.netty.util.internal.shaded.org.jctools.util;

// Декомпилировано с демаппингом из: io/netty/util/internal/shaded/org/jctools/util/UnsafeRefArrayAccess.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public final class UnsafeRefArrayAccess {

    // ========== ПОЛЯ ==========
    public static final long REF_ARRAY_BASE;
    public static final int REF_ELEMENT_SHIFT;

    // ========== МЕТОДЫ ==========

    public UnsafeRefArrayAccess() {
        // Байткод инструкций: 3
        // Вызовы методов: java.lang.Object.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void spElement(java.lang.Object[] arg0, long arg1, java.lang.Object arg2) {
        // Байткод инструкций: 6
        // Вызовы методов: sun.misc.Unsafe.putObject
        // Доступ к полям: io.netty.util.internal.shaded.org.jctools.util.UnsafeAccess.UNSAFE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void soElement(java.lang.Object[] arg0, long arg1, java.lang.Object arg2) {
        // Байткод инструкций: 6
        // Вызовы методов: sun.misc.Unsafe.putOrderedObject
        // Доступ к полям: io.netty.util.internal.shaded.org.jctools.util.UnsafeAccess.UNSAFE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static java.lang.Object lpElement(java.lang.Object[] arg0, long arg1) {
        // Байткод инструкций: 5
        // Вызовы методов: sun.misc.Unsafe.getObject
        // Доступ к полям: io.netty.util.internal.shaded.org.jctools.util.UnsafeAccess.UNSAFE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.lang.Object lvElement(java.lang.Object[] arg0, long arg1) {
        // Байткод инструкций: 5
        // Вызовы методов: sun.misc.Unsafe.getObjectVolatile
        // Доступ к полям: io.netty.util.internal.shaded.org.jctools.util.UnsafeAccess.UNSAFE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static long calcElementOffset(long arg0) {
        // Байткод инструкций: 6
        // Доступ к полям: io.netty.util.internal.shaded.org.jctools.util.UnsafeRefArrayAccess.REF_ARRAY_BASE, io.netty.util.internal.shaded.org.jctools.util.UnsafeRefArrayAccess.REF_ELEMENT_SHIFT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

}
