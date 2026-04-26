package com.google.common.primitives;

// Декомпилировано с демаппингом из: com/google/common/primitives/Floats.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public final class Floats {

    // ========== ПОЛЯ ==========
    public static final int BYTES = 4;

    // ========== МЕТОДЫ ==========

    private Floats() {
        // Байткод инструкций: 3
        // Вызовы методов: java.lang.Object.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static int hashCode(float arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: java.lang.Float.valueOf, java.lang.Float.hashCode
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static int compare(float arg0, float arg1) {
        // Байткод инструкций: 4
        // Вызовы методов: java.lang.Float.compare
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static boolean isFinite(float arg0) {
        // Байткод инструкций: 20
        // Числовые константы: -Infinity, Infinity
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static boolean contains(float[] arg0, float arg1) {
        // Байткод инструкций: 27
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static int indexOf(float[] arg0, float arg1) {
        // Байткод инструкций: 7
        // Вызовы методов: com.google.common.primitives.Floats.indexOf
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private static int indexOf(float[] arg0, float arg1, int arg2, int arg3) {
        // Байткод инструкций: 20
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static int indexOf(float[] arg0, float[] arg1) {
        // Байткод инструкций: 56
        // Строковые константы: "array", "target"
        // Вызовы методов: com.google.common.base.Preconditions.checkNotNull и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static int lastIndexOf(float[] arg0, float arg1) {
        // Байткод инструкций: 7
        // Вызовы методов: com.google.common.primitives.Floats.lastIndexOf
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private static int lastIndexOf(float[] arg0, float arg1, int arg2, int arg3) {
        // Байткод инструкций: 22
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static float min(float[] arg0) {
        // Байткод инструкций: 31
        // Вызовы методов: com.google.common.base.Preconditions.checkArgument, java.lang.Math.min
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public static float max(float[] arg0) {
        // Байткод инструкций: 31
        // Вызовы методов: com.google.common.base.Preconditions.checkArgument, java.lang.Math.max
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public static float constrainToRange(float arg0, float arg1, float arg2) {
        // Байткод инструкций: 21
        // Строковые константы: "min (%s) must be less than or ..."
        // Вызовы методов: java.lang.Float.valueOf, com.google.common.base.Preconditions.checkArgument, java.lang.Math.max, java.lang.Math.min
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public static float[] concat(float[][] arg0) {
        // Байткод инструкций: 62
        // Вызовы методов: java.lang.System.arraycopy и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.google.common.base.Converter stringConverter() {
        // Байткод инструкций: 2
        // Доступ к полям: com.google.common.primitives.Floats$FloatConverter.INSTANCE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static float[] ensureCapacity(float[] arg0, int arg1, int arg2) {
        // Байткод инструкций: 34
        // Строковые константы: "Invalid minLength: %s", "Invalid padding: %s"
        // Вызовы методов: com.google.common.base.Preconditions.checkArgument, java.util.Arrays.copyOf
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.lang.String join(java.lang.String arg0, float[] arg1) {
        // Байткод инструкций: 44
        // Строковые константы: ""
        // Вызовы методов: com.google.common.base.Preconditions.checkNotNull, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.util.Comparator lexicographicalComparator() {
        // Байткод инструкций: 2
        // Доступ к полям: com.google.common.primitives.Floats$LexicographicalComparator.INSTANCE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static float[] toArray(java.util.Collection arg0) {
        // Байткод инструкций: 37
        // Вызовы методов: com.google.common.primitives.Floats$FloatArrayAsList.toFloatArray, java.util.Collection.toArray, com.google.common.base.Preconditions.checkNotNull, java.lang.Number.floatValue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.util.List asList(float[] arg0) {
        // Байткод инструкций: 11
        // Вызовы методов: java.util.Collections.emptyList, com.google.common.primitives.Floats$FloatArrayAsList.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.lang.Float tryParse(java.lang.String arg0) {
        // Байткод инструкций: 16
        // Вызовы методов: java.util.regex.Pattern.matcher, java.util.regex.Matcher.matches, java.lang.Float.parseFloat, java.lang.Float.valueOf
        // Доступ к полям: com.google.common.primitives.Doubles.FLOATING_POINT_PATTERN
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static int access$000(float[] arg0, float arg1, int arg2, int arg3) {
        // Байткод инструкций: 6
        // Вызовы методов: com.google.common.primitives.Floats.indexOf
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    static int access$100(float[] arg0, float arg1, int arg2, int arg3) {
        // Байткод инструкций: 6
        // Вызовы методов: com.google.common.primitives.Floats.lastIndexOf
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

}
