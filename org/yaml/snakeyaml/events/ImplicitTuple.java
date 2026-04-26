package org.yaml.snakeyaml.events;

// Декомпилировано с демаппингом из: org/yaml/snakeyaml/events/ImplicitTuple.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public class ImplicitTuple {

    // ========== ПОЛЯ ==========
    private final boolean plain;
    private final boolean nonPlain;

    // ========== МЕТОДЫ ==========

    public ImplicitTuple(boolean arg0, boolean arg1) {
        // Байткод инструкций: 9
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: org.yaml.snakeyaml.events.ImplicitTuple.plain, org.yaml.snakeyaml.events.ImplicitTuple.nonPlain
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean canOmitTagInPlainScalar() {
        // Байткод инструкций: 3
        // Доступ к полям: org.yaml.snakeyaml.events.ImplicitTuple.plain
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean canOmitTagInNonPlainScalar() {
        // Байткод инструкций: 3
        // Доступ к полям: org.yaml.snakeyaml.events.ImplicitTuple.nonPlain
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean bothFalse() {
        // Байткод инструкций: 12
        // Доступ к полям: org.yaml.snakeyaml.events.ImplicitTuple.plain, org.yaml.snakeyaml.events.ImplicitTuple.nonPlain
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public java.lang.String toString() {
        // Байткод инструкций: 17
        // Строковые константы: "implicit=[", ", ", "]"
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString
        // Доступ к полям: org.yaml.snakeyaml.events.ImplicitTuple.plain, org.yaml.snakeyaml.events.ImplicitTuple.nonPlain
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
