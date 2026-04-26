package com.viaversion.viaversion.rewriter.meta;

// Декомпилировано с демаппингом из: com/viaversion/viaversion/rewriter/meta/MetaHandlerEvent.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public abstract interface MetaHandlerEvent {

    // ========== МЕТОДЫ ==========

    public abstract com.viaversion.viaversion.api.connection.UserConnection user();

    public abstract int entityId();

    public abstract com.viaversion.viaversion.api.minecraft.entities.EntityType entityType();

    public int index() {
        // Байткод инструкций: 4
        // Вызовы методов: com.viaversion.viaversion.rewriter.meta.MetaHandlerEvent.meta, com.viaversion.viaversion.api.minecraft.metadata.Metadata.id
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public void setIndex(int arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.viaversion.viaversion.rewriter.meta.MetaHandlerEvent.meta, com.viaversion.viaversion.api.minecraft.metadata.Metadata.setId
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public abstract com.viaversion.viaversion.api.minecraft.metadata.Metadata meta();

    public abstract void cancel();

    public abstract boolean cancelled();

    public abstract com.viaversion.viaversion.api.minecraft.metadata.Metadata metaAtIndex(int arg0);

    public abstract java.util.List metadataList();

    public abstract java.util.List extraMeta();

    public abstract void createExtraMeta(com.viaversion.viaversion.api.minecraft.metadata.Metadata arg0);

}
