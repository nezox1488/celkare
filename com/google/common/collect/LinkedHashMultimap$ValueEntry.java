package com.google.common.collect;

// Декомпилировано с демаппингом из: com/google/common/collect/LinkedHashMultimap$ValueEntry.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

final class LinkedHashMultimap$ValueEntry extends com.google.common.collect.ImmutableEntry implements com.google.common.collect.LinkedHashMultimap$ValueSetLink {

    // ========== ПОЛЯ ==========
    final int smearedValueHash;
    com.google.common.collect.LinkedHashMultimap$ValueEntry nextInValueBucket;
    com.google.common.collect.LinkedHashMultimap$ValueSetLink predecessorInValueSet;
    com.google.common.collect.LinkedHashMultimap$ValueSetLink successorInValueSet;
    com.google.common.collect.LinkedHashMultimap$ValueEntry predecessorInMultimap;
    com.google.common.collect.LinkedHashMultimap$ValueEntry successorInMultimap;

    // ========== МЕТОДЫ ==========

    LinkedHashMultimap$ValueEntry(java.lang.Object arg0, java.lang.Object arg1, int arg2, com.google.common.collect.LinkedHashMultimap$ValueEntry arg3) {
        // Байткод инструкций: 11
        // Вызовы методов: com.google.common.collect.ImmutableEntry.<init>
        // Доступ к полям: com.google.common.collect.LinkedHashMultimap$ValueEntry.smearedValueHash, com.google.common.collect.LinkedHashMultimap$ValueEntry.nextInValueBucket
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    boolean matchesValue(java.lang.Object arg0, int arg1) {
        // Байткод инструкций: 15
        // Вызовы методов: com.google.common.collect.LinkedHashMultimap$ValueEntry.getValue, com.google.common.base.Objects.equal
        // Доступ к полям: com.google.common.collect.LinkedHashMultimap$ValueEntry.smearedValueHash
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public com.google.common.collect.LinkedHashMultimap$ValueSetLink getPredecessorInValueSet() {
        // Байткод инструкций: 3
        // Доступ к полям: com.google.common.collect.LinkedHashMultimap$ValueEntry.predecessorInValueSet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.google.common.collect.LinkedHashMultimap$ValueSetLink getSuccessorInValueSet() {
        // Байткод инструкций: 3
        // Доступ к полям: com.google.common.collect.LinkedHashMultimap$ValueEntry.successorInValueSet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void setPredecessorInValueSet(com.google.common.collect.LinkedHashMultimap$ValueSetLink arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: com.google.common.collect.LinkedHashMultimap$ValueEntry.predecessorInValueSet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setSuccessorInValueSet(com.google.common.collect.LinkedHashMultimap$ValueSetLink arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: com.google.common.collect.LinkedHashMultimap$ValueEntry.successorInValueSet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public com.google.common.collect.LinkedHashMultimap$ValueEntry getPredecessorInMultimap() {
        // Байткод инструкций: 3
        // Доступ к полям: com.google.common.collect.LinkedHashMultimap$ValueEntry.predecessorInMultimap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.google.common.collect.LinkedHashMultimap$ValueEntry getSuccessorInMultimap() {
        // Байткод инструкций: 3
        // Доступ к полям: com.google.common.collect.LinkedHashMultimap$ValueEntry.successorInMultimap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void setSuccessorInMultimap(com.google.common.collect.LinkedHashMultimap$ValueEntry arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: com.google.common.collect.LinkedHashMultimap$ValueEntry.successorInMultimap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setPredecessorInMultimap(com.google.common.collect.LinkedHashMultimap$ValueEntry arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: com.google.common.collect.LinkedHashMultimap$ValueEntry.predecessorInMultimap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
