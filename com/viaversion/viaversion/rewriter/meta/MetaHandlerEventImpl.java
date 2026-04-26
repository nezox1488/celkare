package com.viaversion.viaversion.rewriter.meta;

// Декомпилировано с демаппингом из: com/viaversion/viaversion/rewriter/meta/MetaHandlerEventImpl.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public class MetaHandlerEventImpl implements com.viaversion.viaversion.rewriter.meta.MetaHandlerEvent {

    // ========== ПОЛЯ ==========
    private final com.viaversion.viaversion.api.connection.UserConnection connection;
    private final com.viaversion.viaversion.api.minecraft.entities.EntityType entityType;
    private final int entityId;
    private final java.util.List metadataList;
    private final com.viaversion.viaversion.api.minecraft.metadata.Metadata meta;
    private java.util.List extraData;
    private boolean cancel;

    // ========== МЕТОДЫ ==========

    public MetaHandlerEventImpl(com.viaversion.viaversion.api.connection.UserConnection arg0, com.viaversion.viaversion.api.minecraft.entities.EntityType arg1, int arg2, com.viaversion.viaversion.api.minecraft.metadata.Metadata arg3, java.util.List arg4) {
        // Байткод инструкций: 18
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: com.viaversion.viaversion.rewriter.meta.MetaHandlerEventImpl.connection, com.viaversion.viaversion.rewriter.meta.MetaHandlerEventImpl.entityType, com.viaversion.viaversion.rewriter.meta.MetaHandlerEventImpl.entityId, com.viaversion.viaversion.rewriter.meta.MetaHandlerEventImpl.meta, com.viaversion.viaversion.rewriter.meta.MetaHandlerEventImpl.metadataList
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public com.viaversion.viaversion.api.connection.UserConnection user() {
        // Байткод инструкций: 3
        // Доступ к полям: com.viaversion.viaversion.rewriter.meta.MetaHandlerEventImpl.connection
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int entityId() {
        // Байткод инструкций: 3
        // Доступ к полям: com.viaversion.viaversion.rewriter.meta.MetaHandlerEventImpl.entityId
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public com.viaversion.viaversion.api.minecraft.entities.EntityType entityType() {
        // Байткод инструкций: 3
        // Доступ к полям: com.viaversion.viaversion.rewriter.meta.MetaHandlerEventImpl.entityType
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.viaversion.viaversion.api.minecraft.metadata.Metadata meta() {
        // Байткод инструкций: 3
        // Доступ к полям: com.viaversion.viaversion.rewriter.meta.MetaHandlerEventImpl.meta
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void cancel() {
        // Байткод инструкций: 4
        // Доступ к полям: com.viaversion.viaversion.rewriter.meta.MetaHandlerEventImpl.cancel
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean cancelled() {
        // Байткод инструкций: 3
        // Доступ к полям: com.viaversion.viaversion.rewriter.meta.MetaHandlerEventImpl.cancel
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public com.viaversion.viaversion.api.minecraft.metadata.Metadata metaAtIndex(int arg0) {
        // Байткод инструкций: 23
        // Вызовы методов: java.util.List.iterator, java.util.Iterator.hasNext, java.util.Iterator.next, com.viaversion.viaversion.api.minecraft.metadata.Metadata.id
        // Доступ к полям: com.viaversion.viaversion.rewriter.meta.MetaHandlerEventImpl.metadataList
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.List metadataList() {
        // Байткод инструкций: 4
        // Вызовы методов: java.util.Collections.unmodifiableList
        // Доступ к полям: com.viaversion.viaversion.rewriter.meta.MetaHandlerEventImpl.metadataList
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.List extraMeta() {
        // Байткод инструкций: 3
        // Доступ к полям: com.viaversion.viaversion.rewriter.meta.MetaHandlerEventImpl.extraData
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void createExtraMeta(com.viaversion.viaversion.api.minecraft.metadata.Metadata arg0) {
        // Байткод инструкций: 18
        // Вызовы методов: java.util.ArrayList.<init>, java.util.List.add
        // Доступ к полям: com.viaversion.viaversion.rewriter.meta.MetaHandlerEventImpl.extraData
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
