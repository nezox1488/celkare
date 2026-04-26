package com.viaversion.viaversion.util;

// Декомпилировано с демаппингом из: com/viaversion/viaversion/util/ChatColorUtil.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public class ChatColorUtil {

    // ========== ПОЛЯ ==========
    public static final java.lang.String ALL_CODES = "0123456789AaBbCcDdEeFfKkLlMmNnOoRrXx";
    public static final char COLOR_CHAR = 167;
    public static final java.util.regex.Pattern STRIP_COLOR_PATTERN;
    private static final com.viaversion.viaversion.libs.fastutil.ints.Int2IntMap COLOR_ORDINALS;
    private static int ordinalCounter;

    // ========== МЕТОДЫ ==========

    public ChatColorUtil() {
        // Байткод инструкций: 3
        // Вызовы методов: java.lang.Object.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static boolean isColorCode(char arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.ints.Int2IntMap.containsKey
        // Доступ к полям: com.viaversion.viaversion.util.ChatColorUtil.COLOR_ORDINALS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static int getColorOrdinal(char arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.ints.Int2IntMap.getOrDefault
        // Доступ к полям: com.viaversion.viaversion.util.ChatColorUtil.COLOR_ORDINALS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static java.lang.String translateAlternateColorCodes(java.lang.String arg0) {
        // Байткод инструкций: 50
        // Строковые константы: "0123456789AaBbCcDdEeFfKkLlMmNn..."
        // Вызовы методов: java.lang.String.toCharArray, java.lang.String.indexOf, java.lang.Character.toLowerCase, java.lang.String.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.lang.String stripColor(java.lang.String arg0) {
        // Байткод инструкций: 6
        // Строковые константы: ""
        // Вызовы методов: java.util.regex.Pattern.matcher, java.util.regex.Matcher.replaceAll
        // Доступ к полям: com.viaversion.viaversion.util.ChatColorUtil.STRIP_COLOR_PATTERN
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static void addColorOrdinal(int arg0, int arg1) {
        // Байткод инструкций: 12
        // Вызовы методов: com.viaversion.viaversion.util.ChatColorUtil.addColorOrdinal
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static void addColorOrdinal(int arg0) {
        // Байткод инструкций: 10
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.ints.Int2IntMap.put
        // Доступ к полям: com.viaversion.viaversion.util.ChatColorUtil.COLOR_ORDINALS, com.viaversion.viaversion.util.ChatColorUtil.ordinalCounter
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
