package org.yaml.snakeyaml;

// Декомпилировано с демаппингом из: org/yaml/snakeyaml/Yaml$2.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

class Yaml$2 implements java.util.Iterator {

    // ========== ПОЛЯ ==========
    final org.yaml.snakeyaml.composer.Composer val$composer;
    final org.yaml.snakeyaml.Yaml this$0;

    // ========== МЕТОДЫ ==========

    Yaml$2(org.yaml.snakeyaml.Yaml arg0, org.yaml.snakeyaml.composer.Composer arg1) {
        // Байткод инструкций: 9
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: org.yaml.snakeyaml.Yaml$2.this$0, org.yaml.snakeyaml.Yaml$2.val$composer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean hasNext() {
        // Байткод инструкций: 4
        // Вызовы методов: org.yaml.snakeyaml.composer.Composer.checkNode
        // Доступ к полям: org.yaml.snakeyaml.Yaml$2.val$composer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public org.yaml.snakeyaml.nodes.Node next() {
        // Байткод инструкций: 14
        // Строковые константы: "No Node is available."
        // Вызовы методов: org.yaml.snakeyaml.composer.Composer.getNode, java.util.NoSuchElementException.<init>
        // Доступ к полям: org.yaml.snakeyaml.Yaml$2.val$composer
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
        // Вызовы методов: org.yaml.snakeyaml.Yaml$2.next
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
