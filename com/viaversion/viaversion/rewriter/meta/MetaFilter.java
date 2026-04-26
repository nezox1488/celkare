package com.viaversion.viaversion.rewriter.meta;

// Декомпилировано с демаппингом из: com/viaversion/viaversion/rewriter/meta/MetaFilter.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public class MetaFilter {

    // ========== ПОЛЯ ==========
    private final com.viaversion.viaversion.rewriter.meta.MetaHandler handler;
    private final com.viaversion.viaversion.api.minecraft.entities.EntityType type;
    private final int index;
    private final boolean filterFamily;

    // ========== МЕТОДЫ ==========

    public MetaFilter(com.viaversion.viaversion.api.minecraft.entities.EntityType arg0, boolean arg1, int arg2, com.viaversion.viaversion.rewriter.meta.MetaHandler arg3) {
        // Байткод инструкций: 19
        // Строковые константы: "MetaHandler cannot be null"
        // Вызовы методов: java.lang.Object.<init>, com.google.common.base.Preconditions.checkNotNull
        // Доступ к полям: com.viaversion.viaversion.rewriter.meta.MetaFilter.type, com.viaversion.viaversion.rewriter.meta.MetaFilter.filterFamily, com.viaversion.viaversion.rewriter.meta.MetaFilter.index, com.viaversion.viaversion.rewriter.meta.MetaFilter.handler
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int index() {
        // Байткод инструкций: 3
        // Доступ к полям: com.viaversion.viaversion.rewriter.meta.MetaFilter.index
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public com.viaversion.viaversion.api.minecraft.entities.EntityType type() {
        // Байткод инструкций: 3
        // Доступ к полям: com.viaversion.viaversion.rewriter.meta.MetaFilter.type
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.viaversion.viaversion.rewriter.meta.MetaHandler handler() {
        // Байткод инструкций: 3
        // Доступ к полям: com.viaversion.viaversion.rewriter.meta.MetaFilter.handler
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean filterFamily() {
        // Байткод инструкций: 3
        // Доступ к полям: com.viaversion.viaversion.rewriter.meta.MetaFilter.filterFamily
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean isFiltered(com.viaversion.viaversion.api.minecraft.entities.EntityType arg0, com.viaversion.viaversion.api.minecraft.metadata.Metadata arg1) {
        // Байткод инструкций: 24
        // Вызовы методов: com.viaversion.viaversion.api.minecraft.metadata.Metadata.id, com.viaversion.viaversion.rewriter.meta.MetaFilter.matchesType
        // Доступ к полям: com.viaversion.viaversion.rewriter.meta.MetaFilter.index, com.viaversion.viaversion.rewriter.meta.MetaFilter.type
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private boolean matchesType(com.viaversion.viaversion.api.minecraft.entities.EntityType arg0) {
        // Байткод инструкций: 23
        // Вызовы методов: com.viaversion.viaversion.api.minecraft.entities.EntityType.isOrHasParent
        // Доступ к полям: com.viaversion.viaversion.rewriter.meta.MetaFilter.filterFamily, com.viaversion.viaversion.rewriter.meta.MetaFilter.type
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean equals(java.lang.Object arg0) {
        // Байткод инструкций: 51
        // Вызовы методов: java.lang.Object.getClass, java.lang.Object.equals, java.util.Objects.equals и другие...
        // Доступ к полям: com.viaversion.viaversion.rewriter.meta.MetaFilter.index, com.viaversion.viaversion.rewriter.meta.MetaFilter.filterFamily, com.viaversion.viaversion.rewriter.meta.MetaFilter.handler, com.viaversion.viaversion.rewriter.meta.MetaFilter.type
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public int hashCode() {
        // Байткод инструкций: 41
        // Вызовы методов: java.lang.Object.hashCode
        // Доступ к полям: com.viaversion.viaversion.rewriter.meta.MetaFilter.handler, com.viaversion.viaversion.rewriter.meta.MetaFilter.type, com.viaversion.viaversion.rewriter.meta.MetaFilter.index, com.viaversion.viaversion.rewriter.meta.MetaFilter.filterFamily
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public java.lang.String toString() {
        // Байткод инструкций: 27
        // Строковые константы: "MetaFilter{type=", ", filterFamily=", ", index=" и еще 1
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString
        // Доступ к полям: com.viaversion.viaversion.rewriter.meta.MetaFilter.type, com.viaversion.viaversion.rewriter.meta.MetaFilter.filterFamily, com.viaversion.viaversion.rewriter.meta.MetaFilter.index, com.viaversion.viaversion.rewriter.meta.MetaFilter.handler
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
