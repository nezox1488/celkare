package com.google.common.primitives;

// Декомпилировано с демаппингом из: com/google/common/primitives/Chars.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public final class Chars {

    // ========== ПОЛЯ ==========
    public static final int BYTES = 2;

    // ========== МЕТОДЫ ==========

    private Chars() {
        // Байткод инструкций: 3
        // Вызовы методов: java.lang.Object.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static int hashCode(char arg0) {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static char checkedCast(long arg0) {
        // Байткод инструкций: 19
        // Строковые константы: "Out of range: %s"
        // Вызовы методов: com.google.common.base.Preconditions.checkArgument
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return '\0';
    }

    public static char saturatedCast(long arg0) {
        // Байткод инструкций: 18
        // Числовые константы: 65535, 65535
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return '\0';
    }

    public static int compare(char arg0, char arg1) {
        // Байткод инструкций: 4
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static boolean contains(char[] arg0, char arg1) {
        // Байткод инструкций: 26
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static int indexOf(char[] arg0, char arg1) {
        // Байткод инструкций: 7
        // Вызовы методов: com.google.common.primitives.Chars.indexOf
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private static int indexOf(char[] arg0, char arg1, int arg2, int arg3) {
        // Байткод инструкций: 19
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static int indexOf(char[] arg0, char[] arg1) {
        // Байткод инструкций: 55
        // Строковые константы: "array", "target"
        // Вызовы методов: com.google.common.base.Preconditions.checkNotNull и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static int lastIndexOf(char[] arg0, char arg1) {
        // Байткод инструкций: 7
        // Вызовы методов: com.google.common.primitives.Chars.lastIndexOf
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private static int lastIndexOf(char[] arg0, char arg1, int arg2, int arg3) {
        // Байткод инструкций: 21
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static char min(char[] arg0) {
        // Байткод инструкций: 35
        // Вызовы методов: com.google.common.base.Preconditions.checkArgument
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return '\0';
    }

    public static char max(char[] arg0) {
        // Байткод инструкций: 35
        // Вызовы методов: com.google.common.base.Preconditions.checkArgument
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return '\0';
    }

    public static char constrainToRange(char arg0, char arg1, char arg2) {
        // Байткод инструкций: 27
        // Строковые константы: "min (%s) must be less than or ..."
        // Вызовы методов: com.google.common.base.Preconditions.checkArgument
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return '\0';
    }

    public static char[] concat(char[][] arg0) {
        // Байткод инструкций: 62
        // Вызовы методов: java.lang.System.arraycopy и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static byte[] toByteArray(char arg0) {
        // Байткод инструкций: 15
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static char fromByteArray(byte[] arg0) {
        // Байткод инструкций: 22
        // Строковые константы: "array too small: %s < %s"
        // Вызовы методов: com.google.common.base.Preconditions.checkArgument, com.google.common.primitives.Chars.fromBytes
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return '\0';
    }

    public static char fromBytes(byte arg0, byte arg1) {
        // Байткод инструкций: 9
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return '\0';
    }

    public static char[] ensureCapacity(char[] arg0, int arg1, int arg2) {
        // Байткод инструкций: 34
        // Строковые константы: "Invalid minLength: %s", "Invalid padding: %s"
        // Вызовы методов: com.google.common.base.Preconditions.checkArgument, java.util.Arrays.copyOf
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.lang.String join(java.lang.String arg0, char[] arg1) {
        // Байткод инструкций: 49
        // Строковые константы: ""
        // Вызовы методов: com.google.common.base.Preconditions.checkNotNull, java.lang.String.length, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.util.Comparator lexicographicalComparator() {
        // Байткод инструкций: 2
        // Доступ к полям: com.google.common.primitives.Chars$LexicographicalComparator.INSTANCE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static char[] toArray(java.util.Collection arg0) {
        // Байткод инструкций: 37
        // Вызовы методов: com.google.common.primitives.Chars$CharArrayAsList.toCharArray, java.util.Collection.toArray, com.google.common.base.Preconditions.checkNotNull, java.lang.Character.charValue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.util.List asList(char[] arg0) {
        // Байткод инструкций: 11
        // Вызовы методов: java.util.Collections.emptyList, com.google.common.primitives.Chars$CharArrayAsList.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static int access$000(char[] arg0, char arg1, int arg2, int arg3) {
        // Байткод инструкций: 6
        // Вызовы методов: com.google.common.primitives.Chars.indexOf
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    static int access$100(char[] arg0, char arg1, int arg2, int arg3) {
        // Байткод инструкций: 6
        // Вызовы методов: com.google.common.primitives.Chars.lastIndexOf
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

}
