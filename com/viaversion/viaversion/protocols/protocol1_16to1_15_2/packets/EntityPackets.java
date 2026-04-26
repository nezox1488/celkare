package com.viaversion.viaversion.protocols.protocol1_16to1_15_2.packets;

// Декомпилировано с демаппингом из: com/viaversion/viaversion/protocols/protocol1_16to1_15_2/packets/EntityPackets.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public class EntityPackets {

    // ========== ПОЛЯ ==========
    private static final com.viaversion.viaversion.api.protocol.remapper.PacketHandler DIMENSION_HANDLER;
    public static final com.viaversion.viaversion.libs.opennbt.tag.builtin.CompoundTag DIMENSIONS_TAG;
    private static final java.lang.String[] WORLD_NAMES;

    // ========== МЕТОДЫ ==========

    public EntityPackets() {
        // Байткод инструкций: 3
        // Вызовы методов: java.lang.Object.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static com.viaversion.viaversion.libs.opennbt.tag.builtin.CompoundTag createOverworldEntry() {
        // Байткод инструкций: 24
        // Строковые константы: "name", "minecraft:overworld", "has_ceiling"
        // Вызовы методов: com.viaversion.viaversion.libs.opennbt.tag.builtin.CompoundTag.<init>, com.viaversion.viaversion.libs.opennbt.tag.builtin.StringTag.<init>, com.viaversion.viaversion.libs.opennbt.tag.builtin.CompoundTag.put, com.viaversion.viaversion.libs.opennbt.tag.builtin.ByteTag.<init>, com.viaversion.viaversion.protocols.protocol1_16to1_15_2.packets.EntityPackets.addSharedOverwaldEntries
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static com.viaversion.viaversion.libs.opennbt.tag.builtin.CompoundTag createOverworldCavesEntry() {
        // Байткод инструкций: 24
        // Строковые константы: "name", "minecraft:overworld_caves", "has_ceiling"
        // Вызовы методов: com.viaversion.viaversion.libs.opennbt.tag.builtin.CompoundTag.<init>, com.viaversion.viaversion.libs.opennbt.tag.builtin.StringTag.<init>, com.viaversion.viaversion.libs.opennbt.tag.builtin.CompoundTag.put, com.viaversion.viaversion.libs.opennbt.tag.builtin.ByteTag.<init>, com.viaversion.viaversion.protocols.protocol1_16to1_15_2.packets.EntityPackets.addSharedOverwaldEntries
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static void addSharedOverwaldEntries(com.viaversion.viaversion.libs.opennbt.tag.builtin.CompoundTag arg0) {
        // Байткод инструкций: 89
        // Строковые константы: "piglin_safe", "natural", "ambient_light" и еще 9
        // Вызовы методов: com.viaversion.viaversion.libs.opennbt.tag.builtin.ByteTag.<init>, com.viaversion.viaversion.libs.opennbt.tag.builtin.CompoundTag.put, com.viaversion.viaversion.libs.opennbt.tag.builtin.FloatTag.<init>, com.viaversion.viaversion.libs.opennbt.tag.builtin.StringTag.<init>, com.viaversion.viaversion.libs.opennbt.tag.builtin.IntTag.<init> и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static com.viaversion.viaversion.libs.opennbt.tag.builtin.CompoundTag createNetherEntry() {
        // Байткод инструкций: 118
        // Строковые константы: "piglin_safe", "natural", "ambient_light" и еще 13
        // Числовые константы: 0.1, 18000
        // Вызовы методов: com.viaversion.viaversion.libs.opennbt.tag.builtin.CompoundTag.<init>, com.viaversion.viaversion.libs.opennbt.tag.builtin.ByteTag.<init>, com.viaversion.viaversion.libs.opennbt.tag.builtin.CompoundTag.put, com.viaversion.viaversion.libs.opennbt.tag.builtin.FloatTag.<init>, com.viaversion.viaversion.libs.opennbt.tag.builtin.StringTag.<init> и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static com.viaversion.viaversion.libs.opennbt.tag.builtin.CompoundTag createEndEntry() {
        // Байткод инструкций: 118
        // Строковые константы: "piglin_safe", "natural", "ambient_light" и еще 13
        // Числовые константы: 6000
        // Вызовы методов: com.viaversion.viaversion.libs.opennbt.tag.builtin.CompoundTag.<init>, com.viaversion.viaversion.libs.opennbt.tag.builtin.ByteTag.<init>, com.viaversion.viaversion.libs.opennbt.tag.builtin.CompoundTag.put, com.viaversion.viaversion.libs.opennbt.tag.builtin.FloatTag.<init>, com.viaversion.viaversion.libs.opennbt.tag.builtin.StringTag.<init> и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static void register(com.viaversion.viaversion.protocols.protocol1_16to1_15_2.Protocol1_16To1_15_2 arg0) {
        // Байткод инструкций: 57
        // Вызовы методов: com.viaversion.viaversion.protocols.protocol1_16to1_15_2.Protocol1_16To1_15_2.get, com.viaversion.viaversion.protocols.protocol1_16to1_15_2.packets.EntityPackets$1.<init>, com.viaversion.viaversion.protocols.protocol1_16to1_15_2.Protocol1_16To1_15_2.registerClientbound, com.viaversion.viaversion.protocols.protocol1_16to1_15_2.metadata.MetadataRewriter1_16To1_15_2.registerTrackerWithData, com.viaversion.viaversion.protocols.protocol1_16to1_15_2.metadata.MetadataRewriter1_16To1_15_2.registerTracker и другие...
        // Доступ к полям: com.viaversion.viaversion.protocols.protocol1_15to1_14_4.ClientboundPackets1_15.SPAWN_GLOBAL_ENTITY, com.viaversion.viaversion.protocols.protocol1_16to1_15_2.ClientboundPackets1_16.SPAWN_ENTITY, com.viaversion.viaversion.protocols.protocol1_15to1_14_4.ClientboundPackets1_15.SPAWN_ENTITY, com.viaversion.viaversion.api.minecraft.entities.Entity1_16Types.FALLING_BLOCK, com.viaversion.viaversion.protocols.protocol1_15to1_14_4.ClientboundPackets1_15.SPAWN_MOB
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static void lambda$static$0(com.viaversion.viaversion.api.protocol.packet.PacketWrapper arg0) throws java.lang.Exception {
        // Байткод инструкций: 70
        // Строковые константы: "minecraft:the_nether", "minecraft:overworld", "minecraft:the_end" и еще 2
        // Вызовы методов: com.viaversion.viaversion.api.Via.getConfig, com.viaversion.viaversion.api.configuration.ViaVersionConfig.get1_16WorldNamesMap, com.viaversion.viaversion.api.protocol.packet.PacketWrapper.user, com.viaversion.viaversion.api.connection.UserConnection.get, com.viaversion.viaversion.api.protocol.packet.PacketWrapper.read и другие...
        // Доступ к полям: com.viaversion.viaversion.api.type.Type.INT, com.viaversion.viaversion.api.type.Type.STRING
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static com.viaversion.viaversion.api.protocol.remapper.PacketHandler access$000() {
        // Байткод инструкций: 2
        // Доступ к полям: com.viaversion.viaversion.protocols.protocol1_16to1_15_2.packets.EntityPackets.DIMENSION_HANDLER
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static java.lang.String[] access$100() {
        // Байткод инструкций: 2
        // Доступ к полям: com.viaversion.viaversion.protocols.protocol1_16to1_15_2.packets.EntityPackets.WORLD_NAMES
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
