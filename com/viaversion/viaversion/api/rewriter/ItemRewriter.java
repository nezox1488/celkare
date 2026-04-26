package com.viaversion.viaversion.api.rewriter;

// Декомпилировано с демаппингом из: com/viaversion/viaversion/api/rewriter/ItemRewriter.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public abstract interface ItemRewriter implements com.viaversion.viaversion.api.rewriter.Rewriter {

    // ========== МЕТОДЫ ==========

    public abstract com.viaversion.viaversion.api.minecraft.item.Item handleItemToClient(com.viaversion.viaversion.api.minecraft.item.Item arg0);

    public abstract com.viaversion.viaversion.api.minecraft.item.Item handleItemToServer(com.viaversion.viaversion.api.minecraft.item.Item arg0);

}
