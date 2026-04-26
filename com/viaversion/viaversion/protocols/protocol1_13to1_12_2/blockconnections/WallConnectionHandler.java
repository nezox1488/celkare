package com.viaversion.viaversion.protocols.protocol1_13to1_12_2.blockconnections;

// Декомпилировано с демаппингом из: com/viaversion/viaversion/protocols/protocol1_13to1_12_2/blockconnections/WallConnectionHandler.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public class WallConnectionHandler extends com.viaversion.viaversion.protocols.protocol1_13to1_12_2.blockconnections.AbstractFenceConnectionHandler {

    // ========== ПОЛЯ ==========
    private static final com.viaversion.viaversion.api.minecraft.BlockFace[] BLOCK_FACES;
    private static final int[] OPPOSITES;

    // ========== МЕТОДЫ ==========

    static java.util.List init() {
        // Байткод инструкций: 25
        // Строковые константы: "cobbleWallConnections", "minecraft:cobblestone_wall", "cobbleWallConnections" и еще 1
        // Вызовы методов: java.util.ArrayList.<init>, com.viaversion.viaversion.protocols.protocol1_13to1_12_2.blockconnections.WallConnectionHandler.<init>, com.viaversion.viaversion.protocols.protocol1_13to1_12_2.blockconnections.WallConnectionHandler.getInitAction, java.util.List.add
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public WallConnectionHandler(java.lang.String arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: com.viaversion.viaversion.protocols.protocol1_13to1_12_2.blockconnections.AbstractFenceConnectionHandler.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected byte getStates(com.viaversion.viaversion.protocols.protocol1_13to1_12_2.blockconnections.WrappedBlockData arg0) {
        // Байткод инструкций: 18
        // Строковые константы: "up", "true"
        // Вызовы методов: com.viaversion.viaversion.protocols.protocol1_13to1_12_2.blockconnections.AbstractFenceConnectionHandler.getStates, com.viaversion.viaversion.protocols.protocol1_13to1_12_2.blockconnections.WrappedBlockData.getValue, java.lang.String.equals
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    protected byte getStates(com.viaversion.viaversion.api.connection.UserConnection arg0, com.viaversion.viaversion.api.minecraft.Position arg1, int arg2) {
        // Байткод инструкций: 19
        // Вызовы методов: com.viaversion.viaversion.protocols.protocol1_13to1_12_2.blockconnections.AbstractFenceConnectionHandler.getStates, com.viaversion.viaversion.protocols.protocol1_13to1_12_2.blockconnections.WallConnectionHandler.up
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public boolean method2(com.viaversion.viaversion.api.connection.UserConnection arg0, com.viaversion.viaversion.api.minecraft.Position arg1) {
        // Байткод инструкций: 65
        // Вызовы методов: com.viaversion.viaversion.api.minecraft.Position.getRelative, com.viaversion.viaversion.protocols.protocol1_13to1_12_2.blockconnections.WallConnectionHandler.getBlockData, com.viaversion.viaversion.protocols.protocol1_13to1_12_2.blockconnections.WallConnectionHandler.isWall, com.viaversion.viaversion.protocols.protocol1_13to1_12_2.blockconnections.WallConnectionHandler.getBlockFaces и другие...
        // Доступ к полям: com.viaversion.viaversion.api.minecraft.BlockFace.BOTTOM, com.viaversion.viaversion.api.minecraft.BlockFace.TOP, com.viaversion.viaversion.protocols.protocol1_13to1_12_2.blockconnections.WallConnectionHandler.BLOCK_FACES, com.viaversion.viaversion.protocols.protocol1_13to1_12_2.blockconnections.WallConnectionHandler.OPPOSITES
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private int getBlockFaces(com.viaversion.viaversion.api.connection.UserConnection arg0, com.viaversion.viaversion.api.minecraft.Position arg1) {
        // Байткод инструкций: 32
        // Вызовы методов: com.viaversion.viaversion.api.minecraft.Position.getRelative, com.viaversion.viaversion.protocols.protocol1_13to1_12_2.blockconnections.WallConnectionHandler.getBlockData, com.viaversion.viaversion.protocols.protocol1_13to1_12_2.blockconnections.WallConnectionHandler.isWall
        // Доступ к полям: com.viaversion.viaversion.protocols.protocol1_13to1_12_2.blockconnections.WallConnectionHandler.BLOCK_FACES
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private boolean isWall(int arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: com.viaversion.viaversion.protocols.protocol1_13to1_12_2.blockconnections.WallConnectionHandler.getBlockStates, java.lang.Integer.valueOf, java.util.Set.contains
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

}
