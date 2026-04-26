package com.google.common.collect;

// Декомпилировано с демаппингом из: com/google/common/collect/ImmutableEnumSet$EnumSerializedForm.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

class ImmutableEnumSet$EnumSerializedForm implements java.io.Serializable {

    // ========== ПОЛЯ ==========
    final java.util.EnumSet delegate;
    private static final long serialVersionUID = 0;

    // ========== МЕТОДЫ ==========

    ImmutableEnumSet$EnumSerializedForm(java.util.EnumSet arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: com.google.common.collect.ImmutableEnumSet$EnumSerializedForm.delegate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    java.lang.Object readResolve() {
        // Байткод инструкций: 8
        // Вызовы методов: java.util.EnumSet.clone, com.google.common.collect.ImmutableEnumSet.<init>
        // Доступ к полям: com.google.common.collect.ImmutableEnumSet$EnumSerializedForm.delegate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
