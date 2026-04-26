package com.mojang.text2speech;

// Декомпилировано с демаппингом из: com/mojang/text2speech/Narrator.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public abstract interface Narrator {

    // ========== МЕТОДЫ ==========

    public abstract void say(java.lang.String arg0, boolean arg1);

    public abstract void clear();

    public abstract boolean active();

    public abstract void destroy();

    public static com.mojang.text2speech.Narrator getNarrator() {
        // Байткод инструкций: 65
        // Строковые константы: "os.name", "linux", ":" и еще 5
        // Вызовы методов: org.apache.logging.log4j.LogManager.getLogger, java.lang.System.getProperty, java.lang.String.toLowerCase, java.lang.String.contains, com.mojang.text2speech.Narrator.setJNAPath и другие...
        // Доступ к полям: java.util.Locale.ROOT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static void setJNAPath(java.lang.String arg0) {
        // Байткод инструкций: 30
        // Строковые константы: "jna.library.path", "jna.library.path", "./src/natives/resources/" и еще 3
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.System.getProperty, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.lang.System.setProperty
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
