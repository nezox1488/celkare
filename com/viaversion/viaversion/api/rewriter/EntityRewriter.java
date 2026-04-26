package com.viaversion.viaversion.api.rewriter;

// Декомпилировано с демаппингом из: com/viaversion/viaversion/api/rewriter/EntityRewriter.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public abstract interface EntityRewriter implements com.viaversion.viaversion.api.rewriter.Rewriter {

    // ========== МЕТОДЫ ==========

    public abstract com.viaversion.viaversion.api.minecraft.entities.EntityType typeFromId(int arg0);

    public com.viaversion.viaversion.api.minecraft.entities.EntityType objectTypeFromId(int arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: com.viaversion.viaversion.api.rewriter.EntityRewriter.typeFromId
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public abstract int newEntityId(int arg0);

    public abstract void handleMetadata(int arg0, java.util.List arg1, com.viaversion.viaversion.api.connection.UserConnection arg2);

    public com.viaversion.viaversion.api.data.entity.EntityTracker tracker(com.viaversion.viaversion.api.connection.UserConnection arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: com.viaversion.viaversion.api.rewriter.EntityRewriter.protocol, java.lang.Object.getClass, com.viaversion.viaversion.api.connection.UserConnection.getEntityTracker
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
