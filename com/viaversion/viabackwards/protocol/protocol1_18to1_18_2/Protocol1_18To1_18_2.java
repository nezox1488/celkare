package com.viaversion.viabackwards.protocol.protocol1_18to1_18_2;

// Декомпилировано с демаппингом из: com/viaversion/viabackwards/protocol/protocol1_18to1_18_2/Protocol1_18To1_18_2.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public final class Protocol1_18To1_18_2 extends com.viaversion.viabackwards.api.BackwardsProtocol {

    // ========== МЕТОДЫ ==========

    public Protocol1_18To1_18_2() {
        // Байткод инструкций: 7
        // Вызовы методов: com.viaversion.viabackwards.api.BackwardsProtocol.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void registerPackets() {
        // Байткод инструкций: 39
        // Вызовы методов: com.viaversion.viabackwards.protocol.protocol1_18to1_18_2.data.CommandRewriter1_18_2.<init>, com.viaversion.viabackwards.protocol.protocol1_18to1_18_2.data.CommandRewriter1_18_2.registerDeclareCommands, com.viaversion.viabackwards.protocol.protocol1_18to1_18_2.Protocol1_18To1_18_2$1.<init>, com.viaversion.viabackwards.protocol.protocol1_18to1_18_2.Protocol1_18To1_18_2.registerClientbound, com.viaversion.viabackwards.protocol.protocol1_18to1_18_2.Protocol1_18To1_18_2$2.<init>
        // Доступ к полям: com.viaversion.viaversion.protocols.protocol1_18to1_17_1.ClientboundPackets1_18.DECLARE_COMMANDS, com.viaversion.viaversion.protocols.protocol1_18to1_17_1.ClientboundPackets1_18.ENTITY_EFFECT, com.viaversion.viaversion.protocols.protocol1_18to1_17_1.ClientboundPackets1_18.REMOVE_ENTITY_EFFECT, com.viaversion.viaversion.protocols.protocol1_18to1_17_1.ClientboundPackets1_18.JOIN_GAME, com.viaversion.viaversion.protocols.protocol1_18to1_17_1.ClientboundPackets1_18.RESPAWN
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void removeTagPrefix(com.viaversion.viaversion.libs.opennbt.tag.builtin.CompoundTag arg0) {
        // Байткод инструкций: 18
        // Строковые константы: "infiniburn"
        // Вызовы методов: com.viaversion.viaversion.libs.opennbt.tag.builtin.CompoundTag.get, com.viaversion.viaversion.libs.opennbt.tag.builtin.StringTag.getValue, java.lang.String.substring, com.viaversion.viaversion.libs.opennbt.tag.builtin.StringTag.setValue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static void lambda$registerPackets$0(com.viaversion.viaversion.api.protocol.packet.PacketWrapper arg0) throws java.lang.Exception {
        // Байткод инструкций: 38
        // Строковые константы: "Cannot send entity effect id ", " to old client"
        // Вызовы методов: com.viaversion.viaversion.api.protocol.packet.PacketWrapper.read, java.lang.Integer.intValue, com.viaversion.viaversion.api.Via.getConfig, com.viaversion.viaversion.api.configuration.ViaVersionConfig.isSuppressConversionWarnings, com.viaversion.viabackwards.ViaBackwards.getPlatform
        // Доступ к полям: com.viaversion.viaversion.api.type.Type.VAR_INT, com.viaversion.viaversion.api.type.Type.BYTE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static void access$000(com.viaversion.viabackwards.protocol.protocol1_18to1_18_2.Protocol1_18To1_18_2 arg0, com.viaversion.viaversion.libs.opennbt.tag.builtin.CompoundTag arg1) {
        // Байткод инструкций: 4
        // Вызовы методов: com.viaversion.viabackwards.protocol.protocol1_18to1_18_2.Protocol1_18To1_18_2.removeTagPrefix
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
