package com.viaversion.viaversion.libs.kyori.adventure.text;

// Декомпилировано с демаппингом из: com/viaversion/viaversion/libs/kyori/adventure/text/JoinConfiguration.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public abstract interface JoinConfiguration implements com.viaversion.viaversion.libs.kyori.adventure.util.Buildable, com.viaversion.viaversion.libs.kyori.examination.Examinable {

    // ========== МЕТОДЫ ==========

    public static com.viaversion.viaversion.libs.kyori.adventure.text.JoinConfiguration$Builder builder() {
        // Байткод инструкций: 4
        // Вызовы методов: com.viaversion.viaversion.libs.kyori.adventure.text.JoinConfigurationImpl$BuilderImpl.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.viaversion.viaversion.libs.kyori.adventure.text.JoinConfiguration noSeparators() {
        // Байткод инструкций: 2
        // Доступ к полям: com.viaversion.viaversion.libs.kyori.adventure.text.JoinConfigurationImpl.NULL
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.viaversion.viaversion.libs.kyori.adventure.text.JoinConfiguration newlines() {
        // Байткод инструкций: 2
        // Доступ к полям: com.viaversion.viaversion.libs.kyori.adventure.text.JoinConfigurationImpl.STANDARD_NEW_LINES
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.viaversion.viaversion.libs.kyori.adventure.text.JoinConfiguration commas(boolean arg0) {
        // Байткод инструкций: 8
        // Доступ к полям: com.viaversion.viaversion.libs.kyori.adventure.text.JoinConfigurationImpl.STANDARD_COMMA_SPACE_SEPARATED, com.viaversion.viaversion.libs.kyori.adventure.text.JoinConfigurationImpl.STANDARD_COMMA_SEPARATED
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.viaversion.viaversion.libs.kyori.adventure.text.JoinConfiguration arrayLike() {
        // Байткод инструкций: 2
        // Доступ к полям: com.viaversion.viaversion.libs.kyori.adventure.text.JoinConfigurationImpl.STANDARD_ARRAY_LIKE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.viaversion.viaversion.libs.kyori.adventure.text.JoinConfiguration separator(com.viaversion.viaversion.libs.kyori.adventure.text.ComponentLike arg0) {
        // Байткод инструкций: 11
        // Вызовы методов: com.viaversion.viaversion.libs.kyori.adventure.text.JoinConfiguration.builder, com.viaversion.viaversion.libs.kyori.adventure.text.JoinConfiguration$Builder.separator, com.viaversion.viaversion.libs.kyori.adventure.text.JoinConfiguration$Builder.build
        // Доступ к полям: com.viaversion.viaversion.libs.kyori.adventure.text.JoinConfigurationImpl.NULL
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.viaversion.viaversion.libs.kyori.adventure.text.JoinConfiguration separators(com.viaversion.viaversion.libs.kyori.adventure.text.ComponentLike arg0, com.viaversion.viaversion.libs.kyori.adventure.text.ComponentLike arg1) {
        // Байткод инструкций: 15
        // Вызовы методов: com.viaversion.viaversion.libs.kyori.adventure.text.JoinConfiguration.builder, com.viaversion.viaversion.libs.kyori.adventure.text.JoinConfiguration$Builder.separator, com.viaversion.viaversion.libs.kyori.adventure.text.JoinConfiguration$Builder.lastSeparator, com.viaversion.viaversion.libs.kyori.adventure.text.JoinConfiguration$Builder.build
        // Доступ к полям: com.viaversion.viaversion.libs.kyori.adventure.text.JoinConfigurationImpl.NULL
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public abstract com.viaversion.viaversion.libs.kyori.adventure.text.Component prefix();

    public abstract com.viaversion.viaversion.libs.kyori.adventure.text.Component suffix();

    public abstract com.viaversion.viaversion.libs.kyori.adventure.text.Component separator();

    public abstract com.viaversion.viaversion.libs.kyori.adventure.text.Component lastSeparator();

    public abstract com.viaversion.viaversion.libs.kyori.adventure.text.Component lastSeparatorIfSerial();

    public abstract java.util.function.Function convertor();

    public abstract java.util.function.Predicate predicate();

    public abstract com.viaversion.viaversion.libs.kyori.adventure.text.format.Style parentStyle();

}
