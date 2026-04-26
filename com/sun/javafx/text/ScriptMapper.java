package com.sun.javafx.text;

// Декомпилировано с демаппингом из: com/sun/javafx/text/ScriptMapper.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

public class ScriptMapper {

    // ========== ПОЛЯ ==========
    public static final int INVALID = -1;
    public static final int COMMON = 0;
    public static final int INHERITED = 1;
    public static final int LATN = 25;
    private static final int UNKNOWN = 103;
    private static int cache;
    private static final int MIN_LAYOUT_CHARCODE = 768;
    private static final int MAX_LAYOUT_CHARCODE = 8303;
    private static int[] data;
    private static final int dataPower = 512;
    private static final int dataExtra;
    private static final int CHAR_START = 0;
    private static final int CHAR_LIMIT;

    // ========== МЕТОДЫ ==========

    public ScriptMapper() {
        // Байткод инструкций: 3
        // Вызовы методов: java.lang.Object.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static synchronized int getScript(int arg0) {
        // Байткод инструкций: 68
        // Доступ к полям: com.sun.javafx.text.ScriptMapper.data, com.sun.javafx.text.ScriptMapper.cache, com.sun.javafx.text.ScriptMapper.CHAR_LIMIT, com.sun.javafx.text.ScriptMapper.dataExtra
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static boolean isComplexCharCode(int arg0) {
        // Байткод инструкций: 114
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

}
