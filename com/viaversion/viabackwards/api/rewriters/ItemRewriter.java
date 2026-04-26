package com.viaversion.viabackwards.api.rewriters;

// Декомпилировано с демаппингом из: com/viaversion/viabackwards/api/rewriters/ItemRewriter.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public abstract class ItemRewriter extends com.viaversion.viabackwards.api.rewriters.ItemRewriterBase {

    // ========== МЕТОДЫ ==========

    protected ItemRewriter(com.viaversion.viabackwards.api.BackwardsProtocol arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.viaversion.viabackwards.api.rewriters.ItemRewriterBase.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public com.viaversion.viaversion.api.minecraft.item.Item handleItemToClient(com.viaversion.viaversion.api.minecraft.item.Item arg0) {
        // Байткод инструкций: 203
        // Строковые константы: "display", "Name", "Name" и еще 7
        // Вызовы методов: com.viaversion.viaversion.api.minecraft.item.Item.tag, com.viaversion.viaversion.libs.opennbt.tag.builtin.CompoundTag.get, com.viaversion.viabackwards.api.BackwardsProtocol.getTranslatableRewriter, com.viaversion.viaversion.libs.opennbt.tag.builtin.StringTag.getValue, com.viaversion.viabackwards.api.rewriters.TranslatableRewriter.processText и другие...
        // Доступ к полям: com.viaversion.viabackwards.api.rewriters.ItemRewriter.protocol, com.viaversion.viabackwards.api.rewriters.ItemRewriter.nbtTagName
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.viaversion.viaversion.api.minecraft.item.Item handleItemToServer(com.viaversion.viaversion.api.minecraft.item.Item arg0) {
        // Байткод инструкций: 35
        // Строковые константы: "|id"
        // Вызовы методов: com.viaversion.viabackwards.api.rewriters.ItemRewriterBase.handleItemToServer, com.viaversion.viaversion.api.minecraft.item.Item.tag, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString
        // Доступ к полям: com.viaversion.viabackwards.api.rewriters.ItemRewriter.nbtTagName
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void registerAdvancements(com.viaversion.viaversion.api.protocol.packet.ClientboundPacketType arg0, com.viaversion.viaversion.api.type.Type arg1) {
        // Байткод инструкций: 11
        // Вызовы методов: com.viaversion.viabackwards.api.rewriters.ItemRewriter$1.<init>, com.viaversion.viabackwards.api.BackwardsProtocol.registerClientbound
        // Доступ к полям: com.viaversion.viabackwards.api.rewriters.ItemRewriter.protocol
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static com.viaversion.viaversion.api.protocol.Protocol access$000(com.viaversion.viabackwards.api.rewriters.ItemRewriter arg0) {
        // Байткод инструкций: 3
        // Доступ к полям: com.viaversion.viabackwards.api.rewriters.ItemRewriter.protocol
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
