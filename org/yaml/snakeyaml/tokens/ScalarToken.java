package org.yaml.snakeyaml.tokens;

// Декомпилировано с демаппингом из: org/yaml/snakeyaml/tokens/ScalarToken.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public final class ScalarToken extends org.yaml.snakeyaml.tokens.Token {

    // ========== ПОЛЯ ==========
    private final java.lang.String value;
    private final boolean plain;
    private final org.yaml.snakeyaml.DumperOptions$ScalarStyle style;

    // ========== МЕТОДЫ ==========

    public ScalarToken(java.lang.String arg0, org.yaml.snakeyaml.error.Mark arg1, org.yaml.snakeyaml.error.Mark arg2, boolean arg3) {
        // Байткод инструкций: 8
        // Вызовы методов: org.yaml.snakeyaml.tokens.ScalarToken.<init>
        // Доступ к полям: org.yaml.snakeyaml.DumperOptions$ScalarStyle.PLAIN
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public ScalarToken(java.lang.String arg0, boolean arg1, org.yaml.snakeyaml.error.Mark arg2, org.yaml.snakeyaml.error.Mark arg3, org.yaml.snakeyaml.DumperOptions$ScalarStyle arg4) {
        // Байткод инструкций: 22
        // Строковые константы: "Style must be provided."
        // Вызовы методов: org.yaml.snakeyaml.tokens.Token.<init>, java.lang.NullPointerException.<init>
        // Доступ к полям: org.yaml.snakeyaml.tokens.ScalarToken.value, org.yaml.snakeyaml.tokens.ScalarToken.plain, org.yaml.snakeyaml.tokens.ScalarToken.style
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean getPlain() {
        // Байткод инструкций: 3
        // Доступ к полям: org.yaml.snakeyaml.tokens.ScalarToken.plain
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public java.lang.String getValue() {
        // Байткод инструкций: 3
        // Доступ к полям: org.yaml.snakeyaml.tokens.ScalarToken.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.yaml.snakeyaml.DumperOptions$ScalarStyle getStyle() {
        // Байткод инструкций: 3
        // Доступ к полям: org.yaml.snakeyaml.tokens.ScalarToken.style
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.yaml.snakeyaml.tokens.Token$ID getTokenId() {
        // Байткод инструкций: 2
        // Доступ к полям: org.yaml.snakeyaml.tokens.Token$ID.Scalar
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
