package org.lwjgl.system;

// Декомпилировано с демаппингом из: org/lwjgl/system/Platform.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public abstract enum Platform extends java.lang.Enum {

    // ========== ПОЛЯ ==========
    public static final org.lwjgl.system.Platform LINUX;
    public static final org.lwjgl.system.Platform MACOSX;
    public static final org.lwjgl.system.Platform WINDOWS;
    private static final org.lwjgl.system.Platform current;
    private final java.lang.String name;
    private static final org.lwjgl.system.Platform[] $VALUES;

    // ========== МЕТОДЫ ==========

    public static org.lwjgl.system.Platform[] values() {
        // Байткод инструкций: 4
        // Вызовы методов: [Lorg.lwjgl.system.Platform;.clone
        // Доступ к полям: org.lwjgl.system.Platform.$VALUES
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static org.lwjgl.system.Platform valueOf(java.lang.String arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: java.lang.Enum.valueOf
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private Platform(java.lang.String arg0, int arg1, java.lang.String arg2) {
        // Байткод инструкций: 8
        // Вызовы методов: java.lang.Enum.<init>
        // Доступ к полям: org.lwjgl.system.Platform.name
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.String getName() {
        // Байткод инструкций: 3
        // Доступ к полям: org.lwjgl.system.Platform.name
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    abstract java.lang.String mapLibraryName(java.lang.String arg0);

    public static org.lwjgl.system.Platform get() {
        // Байткод инструкций: 2
        // Доступ к полям: org.lwjgl.system.Platform.current
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.lang.String mapLibraryNameBundled(java.lang.String arg0) {
        // Байткод инструкций: 15
        // Строковые константы: "32"
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString
        // Доступ к полям: org.lwjgl.system.Pointer.BITS64
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    Platform(java.lang.String arg0, int arg1, java.lang.String arg2, org.lwjgl.system.Platform$1 arg3) {
        // Байткод инструкций: 6
        // Вызовы методов: org.lwjgl.system.Platform.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
