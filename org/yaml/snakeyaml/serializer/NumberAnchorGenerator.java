package org.yaml.snakeyaml.serializer;

// Декомпилировано с демаппингом из: org/yaml/snakeyaml/serializer/NumberAnchorGenerator.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public class NumberAnchorGenerator implements org.yaml.snakeyaml.serializer.AnchorGenerator {

    // ========== ПОЛЯ ==========
    private int lastAnchorId;

    // ========== МЕТОДЫ ==========

    public NumberAnchorGenerator(int arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: org.yaml.snakeyaml.serializer.NumberAnchorGenerator.lastAnchorId
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.String nextAnchor(org.yaml.snakeyaml.nodes.Node arg0) {
        // Байткод инструкций: 32
        // Строковые константы: "id"
        // Вызовы методов: java.text.NumberFormat.getNumberInstance, java.text.NumberFormat.setMinimumIntegerDigits, java.text.NumberFormat.setMaximumFractionDigits, java.text.NumberFormat.setGroupingUsed, java.text.NumberFormat.format
        // Доступ к полям: org.yaml.snakeyaml.serializer.NumberAnchorGenerator.lastAnchorId
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
