package com.google.common.hash;

// Декомпилировано с демаппингом из: com/google/common/hash/Funnels$StringCharsetFunnel$SerializedForm.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

class Funnels$StringCharsetFunnel$SerializedForm implements java.io.Serializable {

    // ========== ПОЛЯ ==========
    private final java.lang.String charsetCanonicalName;
    private static final long serialVersionUID = 0;

    // ========== МЕТОДЫ ==========

    Funnels$StringCharsetFunnel$SerializedForm(java.nio.charset.Charset arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: java.lang.Object.<init>, java.nio.charset.Charset.name
        // Доступ к полям: com.google.common.hash.Funnels$StringCharsetFunnel$SerializedForm.charsetCanonicalName
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private java.lang.Object readResolve() {
        // Байткод инструкций: 5
        // Вызовы методов: java.nio.charset.Charset.forName, com.google.common.hash.Funnels.stringFunnel
        // Доступ к полям: com.google.common.hash.Funnels$StringCharsetFunnel$SerializedForm.charsetCanonicalName
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
