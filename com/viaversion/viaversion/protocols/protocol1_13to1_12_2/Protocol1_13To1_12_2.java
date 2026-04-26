package com.viaversion.viaversion.protocols.protocol1_13to1_12_2;

// Декомпилировано с демаппингом из: com/viaversion/viaversion/protocols/protocol1_13to1_12_2/Protocol1_13To1_12_2.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public class Protocol1_13To1_12_2 extends com.viaversion.viaversion.api.protocol.AbstractProtocol {

    // ========== ПОЛЯ ==========
    public static final com.viaversion.viaversion.protocols.protocol1_13to1_12_2.data.MappingData MAPPINGS;
    private static final java.util.Map SCOREBOARD_TEAM_NAME_REWRITE;
    private static final java.util.Set FORMATTING_CODES;
    private final com.viaversion.viaversion.api.rewriter.EntityRewriter entityRewriter;
    private final com.viaversion.viaversion.api.rewriter.ItemRewriter itemRewriter;
    private final com.viaversion.viaversion.rewriter.ComponentRewriter componentRewriter;
    public static final com.viaversion.viaversion.api.protocol.remapper.PacketHandler POS_TO_3_INT;
    public static final com.viaversion.viaversion.api.protocol.remapper.PacketHandler SEND_DECLARE_COMMANDS_AND_TAGS;

    // ========== МЕТОДЫ ==========

    public Protocol1_13To1_12_2() {
        // Байткод инструкций: 25
        // Вызовы методов: com.viaversion.viaversion.api.protocol.AbstractProtocol.<init>, com.viaversion.viaversion.protocols.protocol1_13to1_12_2.metadata.MetadataRewriter1_13To1_12_2.<init>, com.viaversion.viaversion.protocols.protocol1_13to1_12_2.packets.InventoryPackets.<init>, com.viaversion.viaversion.protocols.protocol1_13to1_12_2.data.ComponentRewriter1_13.<init>
        // Доступ к полям: com.viaversion.viaversion.protocols.protocol1_13to1_12_2.Protocol1_13To1_12_2.entityRewriter, com.viaversion.viaversion.protocols.protocol1_13to1_12_2.Protocol1_13To1_12_2.itemRewriter, com.viaversion.viaversion.protocols.protocol1_13to1_12_2.Protocol1_13To1_12_2.componentRewriter
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void registerPackets() {
        // Байткод инструкций: 248
        // Вызовы методов: com.viaversion.viaversion.api.rewriter.EntityRewriter.register, com.viaversion.viaversion.api.rewriter.ItemRewriter.register, com.viaversion.viaversion.protocols.protocol1_13to1_12_2.packets.EntityPackets.register, com.viaversion.viaversion.protocols.protocol1_13to1_12_2.packets.WorldPackets.register, com.viaversion.viaversion.protocols.protocol1_13to1_12_2.Protocol1_13To1_12_2$1.<init> и другие...
        // Доступ к полям: com.viaversion.viaversion.protocols.protocol1_13to1_12_2.Protocol1_13To1_12_2.entityRewriter, com.viaversion.viaversion.protocols.protocol1_13to1_12_2.Protocol1_13To1_12_2.itemRewriter, com.viaversion.viaversion.api.protocol.packet.State.LOGIN, com.viaversion.viaversion.api.protocol.packet.State.STATUS, com.viaversion.viaversion.protocols.protocol1_12_1to1_12.ClientboundPackets1_12_1.STATISTICS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void onMappingDataLoaded() {
        // Байткод инструкций: 20
        // Вызовы методов: com.viaversion.viaversion.protocols.protocol1_13to1_12_2.blockconnections.ConnectionData.init, com.viaversion.viaversion.protocols.protocol1_13to1_12_2.data.RecipeData.init, com.viaversion.viaversion.protocols.protocol1_13to1_12_2.data.BlockIdData.init, com.viaversion.viaversion.api.type.types.minecraft.ParticleType.filler, com.viaversion.viaversion.api.type.types.minecraft.ParticleType$ParticleTypeFiller.reader
        // Доступ к полям: com.viaversion.viaversion.api.type.types.version.Types1_13.PARTICLE, com.viaversion.viaversion.api.type.types.minecraft.ParticleType$Readers.BLOCK, com.viaversion.viaversion.api.type.types.minecraft.ParticleType$Readers.DUST, com.viaversion.viaversion.api.type.types.minecraft.ParticleType$Readers.ITEM
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void init(com.viaversion.viaversion.api.connection.UserConnection arg0) {
        // Байткод инструкций: 46
        // Вызовы методов: java.lang.Object.getClass, com.viaversion.viaversion.data.entity.EntityTrackerBase.<init>, com.viaversion.viaversion.api.connection.UserConnection.addEntityTracker, com.viaversion.viaversion.protocols.protocol1_13to1_12_2.storage.TabCompleteTracker.<init>, com.viaversion.viaversion.api.connection.UserConnection.put
        // Доступ к полям: com.viaversion.viaversion.api.minecraft.entities.Entity1_13Types$EntityType.PLAYER
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void register(com.viaversion.viaversion.api.platform.providers.ViaProviders arg0) {
        // Байткод инструкций: 13
        // Вызовы методов: com.viaversion.viaversion.protocols.protocol1_13to1_12_2.providers.BlockEntityProvider.<init>, com.viaversion.viaversion.api.platform.providers.ViaProviders.register, com.viaversion.viaversion.protocols.protocol1_13to1_12_2.providers.PaintingProvider.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public char getLastColorChar(java.lang.String arg0) {
        // Байткод инструкций: 45
        // Вызовы методов: java.lang.String.length, java.lang.String.charAt, com.viaversion.viaversion.util.ChatColorUtil.isColorCode, java.lang.Character.valueOf, java.util.Set.contains
        // Доступ к полям: com.viaversion.viaversion.protocols.protocol1_13to1_12_2.Protocol1_13To1_12_2.FORMATTING_CODES
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return '\0';
    }

    protected java.lang.String rewriteTeamMemberName(java.lang.String arg0) {
        // Байткод инструкций: 46
        // Вызовы методов: com.viaversion.viaversion.util.ChatColorUtil.stripColor, java.lang.String.isEmpty, java.lang.StringBuilder.<init>, java.lang.String.length, java.lang.String.charAt
        // Доступ к полям: com.viaversion.viaversion.protocols.protocol1_13to1_12_2.Protocol1_13To1_12_2.SCOREBOARD_TEAM_NAME_REWRITE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static int[] toPrimitive(java.lang.Integer[] arg0) {
        // Байткод инструкций: 23
        // Вызовы методов: java.lang.Integer.intValue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.viaversion.viaversion.protocols.protocol1_13to1_12_2.data.MappingData getMappingData() {
        // Байткод инструкций: 2
        // Доступ к полям: com.viaversion.viaversion.protocols.protocol1_13to1_12_2.Protocol1_13To1_12_2.MAPPINGS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.viaversion.viaversion.api.rewriter.EntityRewriter getEntityRewriter() {
        // Байткод инструкций: 3
        // Доступ к полям: com.viaversion.viaversion.protocols.protocol1_13to1_12_2.Protocol1_13To1_12_2.entityRewriter
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.viaversion.viaversion.api.rewriter.ItemRewriter getItemRewriter() {
        // Байткод инструкций: 3
        // Доступ к полям: com.viaversion.viaversion.protocols.protocol1_13to1_12_2.Protocol1_13To1_12_2.itemRewriter
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.viaversion.viaversion.rewriter.ComponentRewriter getComponentRewriter() {
        // Байткод инструкций: 3
        // Доступ к полям: com.viaversion.viaversion.protocols.protocol1_13to1_12_2.Protocol1_13To1_12_2.componentRewriter
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.viaversion.viaversion.api.data.MappingData getMappingData() {
        // Байткод инструкций: 3
        // Вызовы методов: com.viaversion.viaversion.protocols.protocol1_13to1_12_2.Protocol1_13To1_12_2.getMappingData
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static void lambda$static$3(com.viaversion.viaversion.api.protocol.packet.PacketWrapper arg0) throws java.lang.Exception {
        // Байткод инструкций: 13
        // Вызовы методов: com.viaversion.viaversion.api.protocol.packet.PacketWrapper.create, com.viaversion.viaversion.api.protocol.packet.PacketWrapper.scheduleSend
        // Доступ к полям: com.viaversion.viaversion.protocols.protocol1_13to1_12_2.ClientboundPackets1_13.DECLARE_COMMANDS, com.viaversion.viaversion.protocols.protocol1_13to1_12_2.ClientboundPackets1_13.TAGS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static void lambda$null$2(com.viaversion.viaversion.api.protocol.packet.PacketWrapper arg0) throws java.lang.Exception {
        // Байткод инструкций: 103
        // Вызовы методов: com.viaversion.viaversion.protocols.protocol1_13to1_12_2.data.MappingData.getBlockTags, java.util.Map.size, java.lang.Integer.valueOf, com.viaversion.viaversion.api.protocol.packet.PacketWrapper.write, java.util.Map.entrySet и другие...
        // Доступ к полям: com.viaversion.viaversion.api.type.Type.VAR_INT, com.viaversion.viaversion.protocols.protocol1_13to1_12_2.Protocol1_13To1_12_2.MAPPINGS, com.viaversion.viaversion.api.type.Type.STRING, com.viaversion.viaversion.api.type.Type.VAR_INT_ARRAY_PRIMITIVE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static void lambda$null$1(com.viaversion.viaversion.api.protocol.packet.PacketWrapper arg0) throws java.lang.Exception {
        // Байткод инструкций: 52
        // Строковые константы: "args", "brigadier:string", "minecraft:ask_server"
        // Вызовы методов: java.lang.Integer.valueOf, com.viaversion.viaversion.api.protocol.packet.PacketWrapper.write, java.lang.Byte.valueOf и другие...
        // Доступ к полям: com.viaversion.viaversion.api.type.Type.VAR_INT, com.viaversion.viaversion.api.type.Type.BYTE, com.viaversion.viaversion.api.type.Type.VAR_INT_ARRAY_PRIMITIVE, com.viaversion.viaversion.api.type.Type.STRING
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static void lambda$static$0(com.viaversion.viaversion.api.protocol.packet.PacketWrapper arg0) throws java.lang.Exception {
        // Байткод инструкций: 24
        // Вызовы методов: com.viaversion.viaversion.api.protocol.packet.PacketWrapper.read, com.viaversion.viaversion.api.minecraft.Position.x, java.lang.Integer.valueOf, com.viaversion.viaversion.api.protocol.packet.PacketWrapper.write, com.viaversion.viaversion.api.minecraft.Position.y
        // Доступ к полям: com.viaversion.viaversion.api.type.Type.POSITION, com.viaversion.viaversion.api.type.Type.INT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static com.viaversion.viaversion.rewriter.ComponentRewriter access$000(com.viaversion.viaversion.protocols.protocol1_13to1_12_2.Protocol1_13To1_12_2 arg0) {
        // Байткод инструкций: 3
        // Доступ к полям: com.viaversion.viaversion.protocols.protocol1_13to1_12_2.Protocol1_13To1_12_2.componentRewriter
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static com.viaversion.viaversion.api.rewriter.ItemRewriter access$100(com.viaversion.viaversion.protocols.protocol1_13to1_12_2.Protocol1_13To1_12_2 arg0) {
        // Байткод инструкций: 3
        // Доступ к полям: com.viaversion.viaversion.protocols.protocol1_13to1_12_2.Protocol1_13To1_12_2.itemRewriter
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
