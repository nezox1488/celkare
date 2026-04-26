package io.netty.util.internal.shaded.org.jctools.util;

// Декомпилировано с демаппингом из: io/netty/util/internal/shaded/org/jctools/util/Pow2.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public final class Pow2 {

    // ========== ПОЛЯ ==========
    public static final int MAX_POW2 = 1073741824;

    // ========== МЕТОДЫ ==========

    public Pow2() {
        // Байткод инструкций: 3
        // Вызовы методов: java.lang.Object.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static int roundToPowerOfTwo(int arg0) {
        // Байткод инструкций: 46
        // Строковые константы: "There is no larger power of 2 ...", " since it exceeds 2^31.", "Given value:" и еще 1
        // Числовые константы: 1073741824
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.lang.IllegalArgumentException.<init>, java.lang.Integer.numberOfLeadingZeros
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static boolean isPowerOfTwo(int arg0) {
        // Байткод инструкций: 12
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static long align(long arg0, int arg1) {
        // Байткод инструкций: 30
        // Строковые константы: "alignment must be a power of 2..."
        // Вызовы методов: io.netty.util.internal.shaded.org.jctools.util.Pow2.isPowerOfTwo, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.lang.IllegalArgumentException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

}
