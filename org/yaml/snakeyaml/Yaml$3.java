package org.yaml.snakeyaml;

// Декомпилировано с демаппингом из: org/yaml/snakeyaml/Yaml$3.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

class Yaml$3 implements java.util.Iterator {

    // ========== ПОЛЯ ==========
    final org.yaml.snakeyaml.parser.Parser val$parser;
    final org.yaml.snakeyaml.Yaml this$0;

    // ========== МЕТОДЫ ==========

    Yaml$3(org.yaml.snakeyaml.Yaml arg0, org.yaml.snakeyaml.parser.Parser arg1) {
        // Байткод инструкций: 9
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: org.yaml.snakeyaml.Yaml$3.this$0, org.yaml.snakeyaml.Yaml$3.val$parser
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean hasNext() {
        // Байткод инструкций: 10
        // Вызовы методов: org.yaml.snakeyaml.parser.Parser.peekEvent
        // Доступ к полям: org.yaml.snakeyaml.Yaml$3.val$parser
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public org.yaml.snakeyaml.events.Event next() {
        // Байткод инструкций: 14
        // Строковые константы: "No Event is available."
        // Вызовы методов: org.yaml.snakeyaml.parser.Parser.getEvent, java.util.NoSuchElementException.<init>
        // Доступ к полям: org.yaml.snakeyaml.Yaml$3.val$parser
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void remove() {
        // Байткод инструкций: 4
        // Вызовы методов: java.lang.UnsupportedOperationException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.Object next() {
        // Байткод инструкций: 3
        // Вызовы методов: org.yaml.snakeyaml.Yaml$3.next
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
