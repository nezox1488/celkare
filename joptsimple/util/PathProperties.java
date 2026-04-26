package joptsimple.util;

// Декомпилировано с демаппингом из: joptsimple/util/PathProperties.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public abstract enum PathProperties extends java.lang.Enum {

    // ========== ПОЛЯ ==========
    public static final joptsimple.util.PathProperties FILE_EXISTING;
    public static final joptsimple.util.PathProperties DIRECTORY_EXISTING;
    public static final joptsimple.util.PathProperties NOT_EXISTING;
    public static final joptsimple.util.PathProperties FILE_OVERWRITABLE;
    public static final joptsimple.util.PathProperties READABLE;
    public static final joptsimple.util.PathProperties WRITABLE;
    private final java.lang.String messageKey;
    private static final joptsimple.util.PathProperties[] $VALUES;

    // ========== МЕТОДЫ ==========

    public static joptsimple.util.PathProperties[] values() {
        // Байткод инструкций: 4
        // Вызовы методов: [Ljoptsimple.util.PathProperties;.clone
        // Доступ к полям: joptsimple.util.PathProperties.$VALUES
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static joptsimple.util.PathProperties valueOf(java.lang.String arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: java.lang.Enum.valueOf
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private PathProperties(java.lang.String arg0, int arg1, java.lang.String arg2) {
        // Байткод инструкций: 8
        // Вызовы методов: java.lang.Enum.<init>
        // Доступ к полям: joptsimple.util.PathProperties.messageKey
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    abstract boolean accept(java.nio.file.Path arg0);

    java.lang.String getMessageKey() {
        // Байткод инструкций: 3
        // Доступ к полям: joptsimple.util.PathProperties.messageKey
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    PathProperties(java.lang.String arg0, int arg1, java.lang.String arg2, joptsimple.util.PathProperties$1 arg3) {
        // Байткод инструкций: 6
        // Вызовы методов: joptsimple.util.PathProperties.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
