package org.apache.logging.log4j.core.config;

// Декомпилировано с демаппингом из: org/apache/logging/log4j/core/config/OrderComparator.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public class OrderComparator implements java.util.Comparator, java.io.Serializable {

    // ========== ПОЛЯ ==========
    private static final long serialVersionUID = 1;
    private static final java.util.Comparator INSTANCE;

    // ========== МЕТОДЫ ==========

    public OrderComparator() {
        // Байткод инструкций: 3
        // Вызовы методов: java.lang.Object.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static java.util.Comparator getInstance() {
        // Байткод инструкций: 2
        // Доступ к полям: org.apache.logging.log4j.core.config.OrderComparator.INSTANCE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int compare(java.lang.Class arg0, java.lang.Class arg1) {
        // Байткод инструкций: 40
        // Строковые константы: "lhs", "rhs"
        // Вызовы методов: java.util.Objects.requireNonNull, java.lang.Class.getAnnotation, org.apache.logging.log4j.core.config.Order.value, java.lang.Integer.signum
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int compare(java.lang.Object arg0, java.lang.Object arg1) {
        // Байткод инструкций: 7
        // Вызовы методов: org.apache.logging.log4j.core.config.OrderComparator.compare
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

}
