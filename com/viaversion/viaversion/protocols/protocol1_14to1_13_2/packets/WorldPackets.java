package com.viaversion.viaversion.protocols.protocol1_14to1_13_2.packets;

// Декомпилировано с демаппингом из: com/viaversion/viaversion/protocols/protocol1_14to1_13_2/packets/WorldPackets.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public class WorldPackets {

    // ========== ПОЛЯ ==========
    public static final int SERVERSIDE_VIEW_DISTANCE = 64;
    private static final byte[] FULL_LIGHT;
    public static int air;
    public static int voidAir;
    public static int caveAir;

    // ========== МЕТОДЫ ==========

    public WorldPackets() {
        // Байткод инструкций: 3
        // Вызовы методов: java.lang.Object.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void register(com.viaversion.viaversion.protocols.protocol1_14to1_13_2.Protocol1_14To1_13_2 arg0) {
        // Байткод инструкций: 81
        // Вызовы методов: com.viaversion.viaversion.rewriter.BlockRewriter.<init>, com.viaversion.viaversion.protocols.protocol1_14to1_13_2.packets.WorldPackets$1.<init>, com.viaversion.viaversion.protocols.protocol1_14to1_13_2.Protocol1_14To1_13_2.registerClientbound, com.viaversion.viaversion.protocols.protocol1_14to1_13_2.packets.WorldPackets$2.<init>, com.viaversion.viaversion.protocols.protocol1_14to1_13_2.packets.WorldPackets$3.<init> и другие...
        // Доступ к полям: com.viaversion.viaversion.protocols.protocol1_13to1_12_2.ClientboundPackets1_13.BLOCK_BREAK_ANIMATION, com.viaversion.viaversion.protocols.protocol1_13to1_12_2.ClientboundPackets1_13.BLOCK_ENTITY_DATA, com.viaversion.viaversion.protocols.protocol1_13to1_12_2.ClientboundPackets1_13.BLOCK_ACTION, com.viaversion.viaversion.protocols.protocol1_13to1_12_2.ClientboundPackets1_13.BLOCK_CHANGE, com.viaversion.viaversion.protocols.protocol1_13to1_12_2.ClientboundPackets1_13.SERVER_DIFFICULTY
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static void sendViewDistancePacket(com.viaversion.viaversion.api.connection.UserConnection arg0) throws java.lang.Exception {
        // Байткод инструкций: 14
        // Вызовы методов: com.viaversion.viaversion.api.protocol.packet.PacketWrapper.create, java.lang.Integer.valueOf, com.viaversion.viaversion.api.protocol.packet.PacketWrapper.write, com.viaversion.viaversion.api.protocol.packet.PacketWrapper.send
        // Доступ к полям: com.viaversion.viaversion.protocols.protocol1_14to1_13_2.ClientboundPackets1_14.UPDATE_VIEW_DISTANCE, com.viaversion.viaversion.api.type.Type.VAR_INT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static long[] encodeHeightMap(int[] arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: com.viaversion.viaversion.util.CompactArrayUtil.createCompactArray
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static void setNonFullLight(com.viaversion.viaversion.api.minecraft.chunks.Chunk arg0, com.viaversion.viaversion.api.minecraft.chunks.ChunkSection arg1, int arg2, int arg3, int arg4, int arg5) {
        // Байткод инструкций: 213
        // Вызовы методов: com.viaversion.viaversion.api.minecraft.BlockFace.values, com.viaversion.viaversion.api.minecraft.chunks.ChunkSection.getLight, com.viaversion.viaversion.api.minecraft.chunks.ChunkSectionLight.getSkyLightNibbleArray, com.viaversion.viaversion.api.minecraft.chunks.ChunkSectionLight.getBlockLightNibbleArray, com.viaversion.viaversion.api.minecraft.BlockFace.modX и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static long getChunkIndex(int arg0, int arg1) {
        // Байткод инструкций: 12
        // Числовые константы: 67108863, 67108863
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    private static long lambda$encodeHeightMap$0(int[] arg0, int arg1) {
        // Байткод инструкций: 5
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    static void access$000(com.viaversion.viaversion.api.minecraft.chunks.Chunk arg0, com.viaversion.viaversion.api.minecraft.chunks.ChunkSection arg1, int arg2, int arg3, int arg4, int arg5) {
        // Байткод инструкций: 8
        // Вызовы методов: com.viaversion.viaversion.protocols.protocol1_14to1_13_2.packets.WorldPackets.setNonFullLight
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static long[] access$100(int[] arg0) {
        // Байткод инструкций: 3
        // Вызовы методов: com.viaversion.viaversion.protocols.protocol1_14to1_13_2.packets.WorldPackets.encodeHeightMap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static byte[] access$200() {
        // Байткод инструкций: 2
        // Доступ к полям: com.viaversion.viaversion.protocols.protocol1_14to1_13_2.packets.WorldPackets.FULL_LIGHT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
