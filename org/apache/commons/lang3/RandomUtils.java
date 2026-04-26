package org.apache.commons.lang3;

// Декомпилировано с демаппингом из: org/apache/commons/lang3/RandomUtils.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public class RandomUtils {

    // ========== ПОЛЯ ==========
    private static final java.util.Random RANDOM;

    // ========== МЕТОДЫ ==========

    public RandomUtils() {
        // Байткод инструкций: 3
        // Вызовы методов: java.lang.Object.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static boolean nextBoolean() {
        // Байткод инструкций: 3
        // Вызовы методов: java.util.Random.nextBoolean
        // Доступ к полям: org.apache.commons.lang3.RandomUtils.RANDOM
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static byte[] nextBytes(int arg0) {
        // Байткод инструкций: 19
        // Строковые константы: "Count cannot be negative."
        // Вызовы методов: org.apache.commons.lang3.Validate.isTrue, java.util.Random.nextBytes
        // Доступ к полям: org.apache.commons.lang3.RandomUtils.RANDOM
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static int nextInt(int arg0, int arg1) {
        // Байткод инструкций: 37
        // Строковые константы: "Start value must be smaller or...", "Both range values must be non-..."
        // Вызовы методов: org.apache.commons.lang3.Validate.isTrue, java.util.Random.nextInt
        // Доступ к полям: org.apache.commons.lang3.RandomUtils.RANDOM
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static int nextInt() {
        // Байткод инструкций: 4
        // Числовые константы: 2147483647
        // Вызовы методов: org.apache.commons.lang3.RandomUtils.nextInt
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static long nextLong(long arg0, long arg1) {
        // Байткод инструкций: 40
        // Строковые константы: "Start value must be smaller or...", "Both range values must be non-..."
        // Вызовы методов: org.apache.commons.lang3.Validate.isTrue, org.apache.commons.lang3.RandomUtils.nextDouble
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public static long nextLong() {
        // Байткод инструкций: 4
        // Числовые константы: 9223372036854775807
        // Вызовы методов: org.apache.commons.lang3.RandomUtils.nextLong
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public static double nextDouble(double arg0, double arg1) {
        // Байткод инструкций: 42
        // Строковые константы: "Start value must be smaller or...", "Both range values must be non-..."
        // Вызовы методов: org.apache.commons.lang3.Validate.isTrue, java.util.Random.nextDouble
        // Доступ к полям: org.apache.commons.lang3.RandomUtils.RANDOM
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public static double nextDouble() {
        // Байткод инструкций: 4
        // Числовые константы: 1.7976931348623157E308
        // Вызовы методов: org.apache.commons.lang3.RandomUtils.nextDouble
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public static float nextFloat(float arg0, float arg1) {
        // Байткод инструкций: 42
        // Строковые константы: "Start value must be smaller or...", "Both range values must be non-..."
        // Вызовы методов: org.apache.commons.lang3.Validate.isTrue, java.util.Random.nextFloat
        // Доступ к полям: org.apache.commons.lang3.RandomUtils.RANDOM
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public static float nextFloat() {
        // Байткод инструкций: 4
        // Числовые константы: 3.4028235E38
        // Вызовы методов: org.apache.commons.lang3.RandomUtils.nextFloat
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

}
