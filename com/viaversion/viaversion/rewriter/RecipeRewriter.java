package com.viaversion.viaversion.rewriter;

// Декомпилировано с демаппингом из: com/viaversion/viaversion/rewriter/RecipeRewriter.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public abstract class RecipeRewriter {

    // ========== ПОЛЯ ==========
    protected final com.viaversion.viaversion.api.protocol.Protocol protocol;
    protected final java.util.Map recipeHandlers;

    // ========== МЕТОДЫ ==========

    protected RecipeRewriter(com.viaversion.viaversion.api.protocol.Protocol arg0) {
        // Байткод инструкций: 11
        // Вызовы методов: java.lang.Object.<init>, java.util.HashMap.<init>
        // Доступ к полям: com.viaversion.viaversion.rewriter.RecipeRewriter.recipeHandlers, com.viaversion.viaversion.rewriter.RecipeRewriter.protocol
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void handle(com.viaversion.viaversion.api.protocol.packet.PacketWrapper arg0, java.lang.String arg1) throws java.lang.Exception {
        // Байткод инструкций: 13
        // Вызовы методов: java.util.Map.get, com.viaversion.viaversion.rewriter.RecipeRewriter$RecipeConsumer.accept
        // Доступ к полям: com.viaversion.viaversion.rewriter.RecipeRewriter.recipeHandlers
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void registerDefaultHandler(com.viaversion.viaversion.api.protocol.packet.ClientboundPacketType arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: com.viaversion.viaversion.rewriter.RecipeRewriter$1.<init>, com.viaversion.viaversion.api.protocol.Protocol.registerClientbound
        // Доступ к полям: com.viaversion.viaversion.rewriter.RecipeRewriter.protocol
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void rewrite(com.viaversion.viaversion.api.minecraft.item.Item arg0) {
        // Байткод инструкций: 12
        // Вызовы методов: com.viaversion.viaversion.api.protocol.Protocol.getItemRewriter, com.viaversion.viaversion.api.rewriter.ItemRewriter.handleItemToClient
        // Доступ к полям: com.viaversion.viaversion.rewriter.RecipeRewriter.protocol
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
