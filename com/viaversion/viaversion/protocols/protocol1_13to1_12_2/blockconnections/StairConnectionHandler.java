package com.viaversion.viaversion.protocols.protocol1_13to1_12_2.blockconnections;

// Декомпилировано с демаппингом из: com/viaversion/viaversion/protocols/protocol1_13to1_12_2/blockconnections/StairConnectionHandler.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public class StairConnectionHandler extends com.viaversion.viaversion.protocols.protocol1_13to1_12_2.blockconnections.ConnectionHandler {

    // ========== ПОЛЯ ==========
    private static final java.util.Map stairDataMap;
    private static final java.util.Map connectedBlocks;

    // ========== МЕТОДЫ ==========

    public StairConnectionHandler() {
        // Байткод инструкций: 3
        // Вызовы методов: com.viaversion.viaversion.protocols.protocol1_13to1_12_2.blockconnections.ConnectionHandler.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static com.viaversion.viaversion.protocols.protocol1_13to1_12_2.blockconnections.ConnectionData$ConnectorInitAction init() {
        // Байткод инструкций: 80
        // Строковые константы: "minecraft:oak_stairs", "minecraft:cobblestone_stairs", "minecraft:brick_stairs" и еще 14
        // Вызовы методов: java.util.LinkedList.<init>, java.util.List.add, com.viaversion.viaversion.protocols.protocol1_13to1_12_2.blockconnections.StairConnectionHandler.<init> и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static short getStates(com.viaversion.viaversion.protocols.protocol1_13to1_12_2.blockconnections.StairConnectionHandler$StairData arg0) {
        // Байткод инструкций: 38
        // Вызовы методов: com.viaversion.viaversion.protocols.protocol1_13to1_12_2.blockconnections.StairConnectionHandler$StairData.isBottom, com.viaversion.viaversion.protocols.protocol1_13to1_12_2.blockconnections.StairConnectionHandler$StairData.getShape, com.viaversion.viaversion.protocols.protocol1_13to1_12_2.blockconnections.StairConnectionHandler$StairData.getType, com.viaversion.viaversion.protocols.protocol1_13to1_12_2.blockconnections.StairConnectionHandler$StairData.getFacing, com.viaversion.viaversion.api.minecraft.BlockFace.ordinal
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int connect(com.viaversion.viaversion.api.connection.UserConnection arg0, com.viaversion.viaversion.api.minecraft.Position arg1, int arg2) {
        // Байткод инструкций: 65
        // Вызовы методов: java.lang.Integer.valueOf, java.util.Map.get, com.viaversion.viaversion.protocols.protocol1_13to1_12_2.blockconnections.StairConnectionHandler$StairData.isBottom, com.viaversion.viaversion.protocols.protocol1_13to1_12_2.blockconnections.StairConnectionHandler.getShape, com.viaversion.viaversion.protocols.protocol1_13to1_12_2.blockconnections.StairConnectionHandler$StairData.getType и другие...
        // Доступ к полям: com.viaversion.viaversion.protocols.protocol1_13to1_12_2.blockconnections.StairConnectionHandler.stairDataMap, com.viaversion.viaversion.protocols.protocol1_13to1_12_2.blockconnections.StairConnectionHandler.connectedBlocks
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private int getShape(com.viaversion.viaversion.api.connection.UserConnection arg0, com.viaversion.viaversion.api.minecraft.Position arg1, com.viaversion.viaversion.protocols.protocol1_13to1_12_2.blockconnections.StairConnectionHandler$StairData arg2) {
        // Байткод инструкций: 97
        // Вызовы методов: com.viaversion.viaversion.protocols.protocol1_13to1_12_2.blockconnections.StairConnectionHandler$StairData.getFacing, com.viaversion.viaversion.api.minecraft.Position.getRelative, com.viaversion.viaversion.protocols.protocol1_13to1_12_2.blockconnections.StairConnectionHandler.getBlockData, java.lang.Integer.valueOf, java.util.Map.get и другие...
        // Доступ к полям: com.viaversion.viaversion.protocols.protocol1_13to1_12_2.blockconnections.StairConnectionHandler.stairDataMap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private boolean checkOpposite(com.viaversion.viaversion.api.connection.UserConnection arg0, com.viaversion.viaversion.protocols.protocol1_13to1_12_2.blockconnections.StairConnectionHandler$StairData arg1, com.viaversion.viaversion.api.minecraft.Position arg2, com.viaversion.viaversion.api.minecraft.BlockFace arg3) {
        // Байткод инструкций: 30
        // Вызовы методов: com.viaversion.viaversion.api.minecraft.Position.getRelative, com.viaversion.viaversion.protocols.protocol1_13to1_12_2.blockconnections.StairConnectionHandler.getBlockData, java.lang.Integer.valueOf, java.util.Map.get, com.viaversion.viaversion.protocols.protocol1_13to1_12_2.blockconnections.StairConnectionHandler$StairData.getFacing
        // Доступ к полям: com.viaversion.viaversion.protocols.protocol1_13to1_12_2.blockconnections.StairConnectionHandler.stairDataMap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private com.viaversion.viaversion.api.minecraft.BlockFace rotateAntiClockwise(com.viaversion.viaversion.api.minecraft.BlockFace arg0) {
        // Байткод инструкций: 20
        // Вызовы методов: com.viaversion.viaversion.api.minecraft.BlockFace.ordinal
        // Доступ к полям: com.viaversion.viaversion.protocols.protocol1_13to1_12_2.blockconnections.StairConnectionHandler$1.$SwitchMap$com$viaversion$viaversion$api$minecraft$BlockFace, com.viaversion.viaversion.api.minecraft.BlockFace.WEST, com.viaversion.viaversion.api.minecraft.BlockFace.EAST, com.viaversion.viaversion.api.minecraft.BlockFace.NORTH, com.viaversion.viaversion.api.minecraft.BlockFace.SOUTH
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static void lambda$init$0(java.util.List arg0, com.viaversion.viaversion.protocols.protocol1_13to1_12_2.blockconnections.StairConnectionHandler arg1, com.viaversion.viaversion.protocols.protocol1_13to1_12_2.blockconnections.WrappedBlockData arg2) {
        // Байткод инструкций: 134
        // Строковые константы: "waterlogged", "true", "shape" и еще 8
        // Вызовы методов: com.viaversion.viaversion.protocols.protocol1_13to1_12_2.blockconnections.WrappedBlockData.getMinecraftKey, java.util.List.indexOf, com.viaversion.viaversion.protocols.protocol1_13to1_12_2.blockconnections.WrappedBlockData.getValue, java.lang.String.equals, java.lang.String.hashCode и другие...
        // Доступ к полям: java.util.Locale.ROOT, com.viaversion.viaversion.protocols.protocol1_13to1_12_2.blockconnections.StairConnectionHandler.stairDataMap, com.viaversion.viaversion.protocols.protocol1_13to1_12_2.blockconnections.StairConnectionHandler.connectedBlocks, com.viaversion.viaversion.protocols.protocol1_13to1_12_2.blockconnections.ConnectionData.connectionHandlerMap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
