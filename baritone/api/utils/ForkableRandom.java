package baritone.api.utils;

// Декомпилировано с демаппингом из: baritone/api/utils/ForkableRandom.class
// Версия Java: 60
// Обфусцированные имена заменены на читаемые

public final class ForkableRandom {

    // ========== ПОЛЯ ==========
    private final long[] s;
    private static final double DOUBLE_UNIT = 1.1102230246251565E-16;

    // ========== МЕТОДЫ ==========

    private static long rotl(long arg0, int arg1) {
        // Байткод инструкций: 10
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public ForkableRandom() {
        // Байткод инструкций: 6
        // Вызовы методов: java.lang.System.nanoTime, java.lang.System.currentTimeMillis, baritone.api.utils.ForkableRandom.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static long lambda$new$0(java.util.concurrent.atomic.AtomicLong arg0) {
        // Байткод инструкций: 26
        // Числовые константы: -7046029254386353131, -4658895280553007687, -7723592293110705685
        // Вызовы методов: java.util.concurrent.atomic.AtomicLong.addAndGet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public ForkableRandom(long arg0) {
        // Байткод инструкций: 35
        // Вызовы методов: java.lang.Object.<init>, java.util.concurrent.atomic.AtomicLong.<init>, java.util.function.LongSupplier.getAsLong
        // Доступ к полям: baritone.api.utils.ForkableRandom.s
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private ForkableRandom(long[] arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: baritone.api.utils.ForkableRandom.s
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public long next() {
        // Байткод инструкций: 88
        // Вызовы методов: baritone.api.utils.ForkableRandom.rotl и другие...
        // Доступ к полям: baritone.api.utils.ForkableRandom.s
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public double nextDouble() {
        // Байткод инструкций: 8
        // Числовые константы: 1.1102230246251565E-16
        // Вызовы методов: baritone.api.utils.ForkableRandom.next
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public baritone.api.utils.ForkableRandom fork() {
        // Байткод инструкций: 8
        // Вызовы методов: java.util.Arrays.copyOf, baritone.api.utils.ForkableRandom.<init>
        // Доступ к полям: baritone.api.utils.ForkableRandom.s
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
