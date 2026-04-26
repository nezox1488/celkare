package com.viaversion.viaversion.protocols.protocol1_13to1_12_2.packets;

// Декомпилировано с демаппингом из: com/viaversion/viaversion/protocols/protocol1_13to1_12_2/packets/WorldPackets.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public class WorldPackets {

    // ========== ПОЛЯ ==========
    private static final com.viaversion.viaversion.libs.fastutil.ints.IntSet VALID_BIOMES;

    // ========== МЕТОДЫ ==========

    public WorldPackets() {
        // Байткод инструкций: 3
        // Вызовы методов: java.lang.Object.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void register(com.viaversion.viaversion.api.protocol.Protocol arg0) {
        // Байткод инструкций: 61
        // Вызовы методов: com.viaversion.viaversion.protocols.protocol1_13to1_12_2.packets.WorldPackets$1.<init>, com.viaversion.viaversion.api.protocol.Protocol.registerClientbound, com.viaversion.viaversion.protocols.protocol1_13to1_12_2.packets.WorldPackets$2.<init>, com.viaversion.viaversion.protocols.protocol1_13to1_12_2.packets.WorldPackets$3.<init>, com.viaversion.viaversion.protocols.protocol1_13to1_12_2.packets.WorldPackets$4.<init> и другие...
        // Доступ к полям: com.viaversion.viaversion.protocols.protocol1_12_1to1_12.ClientboundPackets1_12_1.SPAWN_PAINTING, com.viaversion.viaversion.protocols.protocol1_12_1to1_12.ClientboundPackets1_12_1.BLOCK_ENTITY_DATA, com.viaversion.viaversion.protocols.protocol1_12_1to1_12.ClientboundPackets1_12_1.BLOCK_ACTION, com.viaversion.viaversion.protocols.protocol1_12_1to1_12.ClientboundPackets1_12_1.BLOCK_CHANGE, com.viaversion.viaversion.protocols.protocol1_12_1to1_12.ClientboundPackets1_12_1.MULTI_BLOCK_CHANGE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static int toNewId(int arg0) {
        // Байткод инструкций: 69
        // Строковые константы: "Missing block ", "Missing block completely "
        // Вызовы методов: com.viaversion.viaversion.protocols.protocol1_13to1_12_2.data.MappingData.getBlockMappings, com.viaversion.viaversion.api.data.Mappings.getNewId, com.viaversion.viaversion.api.Via.getConfig, com.viaversion.viaversion.api.configuration.ViaVersionConfig.isSuppressConversionWarnings, com.viaversion.viaversion.api.Via.getManager и другие...
        // Доступ к полям: com.viaversion.viaversion.protocols.protocol1_13to1_12_2.Protocol1_13To1_12_2.MAPPINGS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private static int checkStorage(com.viaversion.viaversion.api.connection.UserConnection arg0, com.viaversion.viaversion.api.minecraft.Position arg1, int arg2) {
        // Байткод инструкций: 51
        // Вызовы методов: com.viaversion.viaversion.api.connection.UserConnection.get, com.viaversion.viaversion.protocols.protocol1_13to1_12_2.storage.BlockStorage.contains, com.viaversion.viaversion.protocols.protocol1_13to1_12_2.storage.BlockStorage.get, com.viaversion.viaversion.protocols.protocol1_13to1_12_2.storage.BlockStorage$ReplacementData.getOriginal, com.viaversion.viaversion.protocols.protocol1_13to1_12_2.storage.BlockStorage$ReplacementData.getReplacement и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    static int access$000(com.viaversion.viaversion.api.connection.UserConnection arg0, com.viaversion.viaversion.api.minecraft.Position arg1, int arg2) {
        // Байткод инструкций: 5
        // Вызовы методов: com.viaversion.viaversion.protocols.protocol1_13to1_12_2.packets.WorldPackets.checkStorage
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    static com.viaversion.viaversion.libs.fastutil.ints.IntSet access$100() {
        // Байткод инструкций: 2
        // Доступ к полям: com.viaversion.viaversion.protocols.protocol1_13to1_12_2.packets.WorldPackets.VALID_BIOMES
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
