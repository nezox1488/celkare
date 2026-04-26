package org.yaml.snakeyaml.tokens;

// Декомпилировано с демаппингом из: org/yaml/snakeyaml/tokens/Token.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public abstract class Token {

    // ========== ПОЛЯ ==========
    private final org.yaml.snakeyaml.error.Mark startMark;
    private final org.yaml.snakeyaml.error.Mark endMark;

    // ========== МЕТОДЫ ==========

    public Token(org.yaml.snakeyaml.error.Mark arg0, org.yaml.snakeyaml.error.Mark arg1) {
        // Байткод инструкций: 20
        // Строковые константы: "Token requires marks."
        // Вызовы методов: java.lang.Object.<init>, org.yaml.snakeyaml.error.YAMLException.<init>
        // Доступ к полям: org.yaml.snakeyaml.tokens.Token.startMark, org.yaml.snakeyaml.tokens.Token.endMark
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public org.yaml.snakeyaml.error.Mark getStartMark() {
        // Байткод инструкций: 3
        // Доступ к полям: org.yaml.snakeyaml.tokens.Token.startMark
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.yaml.snakeyaml.error.Mark getEndMark() {
        // Байткод инструкций: 3
        // Доступ к полям: org.yaml.snakeyaml.tokens.Token.endMark
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public abstract org.yaml.snakeyaml.tokens.Token$ID getTokenId();

}
