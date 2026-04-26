package org.apache.logging.log4j.core.jackson;

// Декомпилировано с демаппингом из: org/apache/logging/log4j/core/jackson/MarkerMixIn.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

abstract class MarkerMixIn implements org.apache.logging.log4j.Marker {

    // ========== ПОЛЯ ==========
    private static final long serialVersionUID = 1;

    // ========== МЕТОДЫ ==========

    MarkerMixIn(java.lang.String arg0) {
        // Байткод инструкций: 3
        // Вызовы методов: java.lang.Object.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public abstract java.lang.String getName();

    public abstract org.apache.logging.log4j.Marker[] getParents();

}
