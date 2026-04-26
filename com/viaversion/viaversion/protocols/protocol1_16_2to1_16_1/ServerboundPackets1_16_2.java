package com.viaversion.viaversion.protocols.protocol1_16_2to1_16_1;

// Декомпилировано с демаппингом из: com/viaversion/viaversion/protocols/protocol1_16_2to1_16_1/ServerboundPackets1_16_2.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public final enum ServerboundPackets1_16_2 extends java.lang.Enum implements com.viaversion.viaversion.api.protocol.packet.ServerboundPacketType {

    // ========== ПОЛЯ ==========
    public static final com.viaversion.viaversion.protocols.protocol1_16_2to1_16_1.ServerboundPackets1_16_2 TELEPORT_CONFIRM;
    public static final com.viaversion.viaversion.protocols.protocol1_16_2to1_16_1.ServerboundPackets1_16_2 QUERY_BLOCK_NBT;
    public static final com.viaversion.viaversion.protocols.protocol1_16_2to1_16_1.ServerboundPackets1_16_2 SET_DIFFICULTY;
    public static final com.viaversion.viaversion.protocols.protocol1_16_2to1_16_1.ServerboundPackets1_16_2 CHAT_MESSAGE;
    public static final com.viaversion.viaversion.protocols.protocol1_16_2to1_16_1.ServerboundPackets1_16_2 CLIENT_STATUS;
    public static final com.viaversion.viaversion.protocols.protocol1_16_2to1_16_1.ServerboundPackets1_16_2 CLIENT_SETTINGS;
    public static final com.viaversion.viaversion.protocols.protocol1_16_2to1_16_1.ServerboundPackets1_16_2 TAB_COMPLETE;
    public static final com.viaversion.viaversion.protocols.protocol1_16_2to1_16_1.ServerboundPackets1_16_2 WINDOW_CONFIRMATION;
    public static final com.viaversion.viaversion.protocols.protocol1_16_2to1_16_1.ServerboundPackets1_16_2 CLICK_WINDOW_BUTTON;
    public static final com.viaversion.viaversion.protocols.protocol1_16_2to1_16_1.ServerboundPackets1_16_2 CLICK_WINDOW;
    public static final com.viaversion.viaversion.protocols.protocol1_16_2to1_16_1.ServerboundPackets1_16_2 CLOSE_WINDOW;
    public static final com.viaversion.viaversion.protocols.protocol1_16_2to1_16_1.ServerboundPackets1_16_2 PLUGIN_MESSAGE;
    public static final com.viaversion.viaversion.protocols.protocol1_16_2to1_16_1.ServerboundPackets1_16_2 EDIT_BOOK;
    public static final com.viaversion.viaversion.protocols.protocol1_16_2to1_16_1.ServerboundPackets1_16_2 ENTITY_NBT_REQUEST;
    public static final com.viaversion.viaversion.protocols.protocol1_16_2to1_16_1.ServerboundPackets1_16_2 INTERACT_ENTITY;
    public static final com.viaversion.viaversion.protocols.protocol1_16_2to1_16_1.ServerboundPackets1_16_2 GENERATE_JIGSAW;
    public static final com.viaversion.viaversion.protocols.protocol1_16_2to1_16_1.ServerboundPackets1_16_2 KEEP_ALIVE;
    public static final com.viaversion.viaversion.protocols.protocol1_16_2to1_16_1.ServerboundPackets1_16_2 LOCK_DIFFICULTY;
    public static final com.viaversion.viaversion.protocols.protocol1_16_2to1_16_1.ServerboundPackets1_16_2 PLAYER_POSITION;
    public static final com.viaversion.viaversion.protocols.protocol1_16_2to1_16_1.ServerboundPackets1_16_2 PLAYER_POSITION_AND_ROTATION;
    public static final com.viaversion.viaversion.protocols.protocol1_16_2to1_16_1.ServerboundPackets1_16_2 PLAYER_ROTATION;
    public static final com.viaversion.viaversion.protocols.protocol1_16_2to1_16_1.ServerboundPackets1_16_2 PLAYER_MOVEMENT;
    public static final com.viaversion.viaversion.protocols.protocol1_16_2to1_16_1.ServerboundPackets1_16_2 VEHICLE_MOVE;
    public static final com.viaversion.viaversion.protocols.protocol1_16_2to1_16_1.ServerboundPackets1_16_2 STEER_BOAT;
    public static final com.viaversion.viaversion.protocols.protocol1_16_2to1_16_1.ServerboundPackets1_16_2 PICK_ITEM;
    public static final com.viaversion.viaversion.protocols.protocol1_16_2to1_16_1.ServerboundPackets1_16_2 CRAFT_RECIPE_REQUEST;
    public static final com.viaversion.viaversion.protocols.protocol1_16_2to1_16_1.ServerboundPackets1_16_2 PLAYER_ABILITIES;
    public static final com.viaversion.viaversion.protocols.protocol1_16_2to1_16_1.ServerboundPackets1_16_2 PLAYER_DIGGING;
    public static final com.viaversion.viaversion.protocols.protocol1_16_2to1_16_1.ServerboundPackets1_16_2 ENTITY_ACTION;
    public static final com.viaversion.viaversion.protocols.protocol1_16_2to1_16_1.ServerboundPackets1_16_2 STEER_VEHICLE;
    public static final com.viaversion.viaversion.protocols.protocol1_16_2to1_16_1.ServerboundPackets1_16_2 RECIPE_BOOK_DATA;
    public static final com.viaversion.viaversion.protocols.protocol1_16_2to1_16_1.ServerboundPackets1_16_2 SEEN_RECIPE;
    public static final com.viaversion.viaversion.protocols.protocol1_16_2to1_16_1.ServerboundPackets1_16_2 RENAME_ITEM;
    public static final com.viaversion.viaversion.protocols.protocol1_16_2to1_16_1.ServerboundPackets1_16_2 RESOURCE_PACK_STATUS;
    public static final com.viaversion.viaversion.protocols.protocol1_16_2to1_16_1.ServerboundPackets1_16_2 ADVANCEMENT_TAB;
    public static final com.viaversion.viaversion.protocols.protocol1_16_2to1_16_1.ServerboundPackets1_16_2 SELECT_TRADE;
    public static final com.viaversion.viaversion.protocols.protocol1_16_2to1_16_1.ServerboundPackets1_16_2 SET_BEACON_EFFECT;
    public static final com.viaversion.viaversion.protocols.protocol1_16_2to1_16_1.ServerboundPackets1_16_2 HELD_ITEM_CHANGE;
    public static final com.viaversion.viaversion.protocols.protocol1_16_2to1_16_1.ServerboundPackets1_16_2 UPDATE_COMMAND_BLOCK;
    public static final com.viaversion.viaversion.protocols.protocol1_16_2to1_16_1.ServerboundPackets1_16_2 UPDATE_COMMAND_BLOCK_MINECART;
    public static final com.viaversion.viaversion.protocols.protocol1_16_2to1_16_1.ServerboundPackets1_16_2 CREATIVE_INVENTORY_ACTION;
    public static final com.viaversion.viaversion.protocols.protocol1_16_2to1_16_1.ServerboundPackets1_16_2 UPDATE_JIGSAW_BLOCK;
    public static final com.viaversion.viaversion.protocols.protocol1_16_2to1_16_1.ServerboundPackets1_16_2 UPDATE_STRUCTURE_BLOCK;
    public static final com.viaversion.viaversion.protocols.protocol1_16_2to1_16_1.ServerboundPackets1_16_2 UPDATE_SIGN;
    public static final com.viaversion.viaversion.protocols.protocol1_16_2to1_16_1.ServerboundPackets1_16_2 ANIMATION;
    public static final com.viaversion.viaversion.protocols.protocol1_16_2to1_16_1.ServerboundPackets1_16_2 SPECTATE;
    public static final com.viaversion.viaversion.protocols.protocol1_16_2to1_16_1.ServerboundPackets1_16_2 PLAYER_BLOCK_PLACEMENT;
    public static final com.viaversion.viaversion.protocols.protocol1_16_2to1_16_1.ServerboundPackets1_16_2 USE_ITEM;
    private static final com.viaversion.viaversion.protocols.protocol1_16_2to1_16_1.ServerboundPackets1_16_2[] $VALUES;

    // ========== МЕТОДЫ ==========

    public static com.viaversion.viaversion.protocols.protocol1_16_2to1_16_1.ServerboundPackets1_16_2[] values() {
        // Байткод инструкций: 4
        // Вызовы методов: [Lcom.viaversion.viaversion.protocols.protocol1_16_2to1_16_1.ServerboundPackets1_16_2;.clone
        // Доступ к полям: com.viaversion.viaversion.protocols.protocol1_16_2to1_16_1.ServerboundPackets1_16_2.$VALUES
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.viaversion.viaversion.protocols.protocol1_16_2to1_16_1.ServerboundPackets1_16_2 valueOf(java.lang.String arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: java.lang.Enum.valueOf
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private ServerboundPackets1_16_2(java.lang.String arg0, int arg1) {
        // Байткод инструкций: 5
        // Вызовы методов: java.lang.Enum.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int getId() {
        // Байткод инструкций: 3
        // Вызовы методов: com.viaversion.viaversion.protocols.protocol1_16_2to1_16_1.ServerboundPackets1_16_2.ordinal
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public java.lang.String getName() {
        // Байткод инструкций: 3
        // Вызовы методов: com.viaversion.viaversion.protocols.protocol1_16_2to1_16_1.ServerboundPackets1_16_2.name
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
