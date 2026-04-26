package com.viaversion.viaversion.protocols.protocol1_17to1_16_4;

// Декомпилировано с демаппингом из: com/viaversion/viaversion/protocols/protocol1_17to1_16_4/ServerboundPackets1_17.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public final enum ServerboundPackets1_17 extends java.lang.Enum implements com.viaversion.viaversion.api.protocol.packet.ServerboundPacketType {

    // ========== ПОЛЯ ==========
    public static final com.viaversion.viaversion.protocols.protocol1_17to1_16_4.ServerboundPackets1_17 TELEPORT_CONFIRM;
    public static final com.viaversion.viaversion.protocols.protocol1_17to1_16_4.ServerboundPackets1_17 QUERY_BLOCK_NBT;
    public static final com.viaversion.viaversion.protocols.protocol1_17to1_16_4.ServerboundPackets1_17 SET_DIFFICULTY;
    public static final com.viaversion.viaversion.protocols.protocol1_17to1_16_4.ServerboundPackets1_17 CHAT_MESSAGE;
    public static final com.viaversion.viaversion.protocols.protocol1_17to1_16_4.ServerboundPackets1_17 CLIENT_STATUS;
    public static final com.viaversion.viaversion.protocols.protocol1_17to1_16_4.ServerboundPackets1_17 CLIENT_SETTINGS;
    public static final com.viaversion.viaversion.protocols.protocol1_17to1_16_4.ServerboundPackets1_17 TAB_COMPLETE;
    public static final com.viaversion.viaversion.protocols.protocol1_17to1_16_4.ServerboundPackets1_17 CLICK_WINDOW_BUTTON;
    public static final com.viaversion.viaversion.protocols.protocol1_17to1_16_4.ServerboundPackets1_17 CLICK_WINDOW;
    public static final com.viaversion.viaversion.protocols.protocol1_17to1_16_4.ServerboundPackets1_17 CLOSE_WINDOW;
    public static final com.viaversion.viaversion.protocols.protocol1_17to1_16_4.ServerboundPackets1_17 PLUGIN_MESSAGE;
    public static final com.viaversion.viaversion.protocols.protocol1_17to1_16_4.ServerboundPackets1_17 EDIT_BOOK;
    public static final com.viaversion.viaversion.protocols.protocol1_17to1_16_4.ServerboundPackets1_17 ENTITY_NBT_REQUEST;
    public static final com.viaversion.viaversion.protocols.protocol1_17to1_16_4.ServerboundPackets1_17 INTERACT_ENTITY;
    public static final com.viaversion.viaversion.protocols.protocol1_17to1_16_4.ServerboundPackets1_17 GENERATE_JIGSAW;
    public static final com.viaversion.viaversion.protocols.protocol1_17to1_16_4.ServerboundPackets1_17 KEEP_ALIVE;
    public static final com.viaversion.viaversion.protocols.protocol1_17to1_16_4.ServerboundPackets1_17 LOCK_DIFFICULTY;
    public static final com.viaversion.viaversion.protocols.protocol1_17to1_16_4.ServerboundPackets1_17 PLAYER_POSITION;
    public static final com.viaversion.viaversion.protocols.protocol1_17to1_16_4.ServerboundPackets1_17 PLAYER_POSITION_AND_ROTATION;
    public static final com.viaversion.viaversion.protocols.protocol1_17to1_16_4.ServerboundPackets1_17 PLAYER_ROTATION;
    public static final com.viaversion.viaversion.protocols.protocol1_17to1_16_4.ServerboundPackets1_17 PLAYER_MOVEMENT;
    public static final com.viaversion.viaversion.protocols.protocol1_17to1_16_4.ServerboundPackets1_17 VEHICLE_MOVE;
    public static final com.viaversion.viaversion.protocols.protocol1_17to1_16_4.ServerboundPackets1_17 STEER_BOAT;
    public static final com.viaversion.viaversion.protocols.protocol1_17to1_16_4.ServerboundPackets1_17 PICK_ITEM;
    public static final com.viaversion.viaversion.protocols.protocol1_17to1_16_4.ServerboundPackets1_17 CRAFT_RECIPE_REQUEST;
    public static final com.viaversion.viaversion.protocols.protocol1_17to1_16_4.ServerboundPackets1_17 PLAYER_ABILITIES;
    public static final com.viaversion.viaversion.protocols.protocol1_17to1_16_4.ServerboundPackets1_17 PLAYER_DIGGING;
    public static final com.viaversion.viaversion.protocols.protocol1_17to1_16_4.ServerboundPackets1_17 ENTITY_ACTION;
    public static final com.viaversion.viaversion.protocols.protocol1_17to1_16_4.ServerboundPackets1_17 STEER_VEHICLE;
    public static final com.viaversion.viaversion.protocols.protocol1_17to1_16_4.ServerboundPackets1_17 PONG;
    public static final com.viaversion.viaversion.protocols.protocol1_17to1_16_4.ServerboundPackets1_17 RECIPE_BOOK_DATA;
    public static final com.viaversion.viaversion.protocols.protocol1_17to1_16_4.ServerboundPackets1_17 SEEN_RECIPE;
    public static final com.viaversion.viaversion.protocols.protocol1_17to1_16_4.ServerboundPackets1_17 RENAME_ITEM;
    public static final com.viaversion.viaversion.protocols.protocol1_17to1_16_4.ServerboundPackets1_17 RESOURCE_PACK_STATUS;
    public static final com.viaversion.viaversion.protocols.protocol1_17to1_16_4.ServerboundPackets1_17 ADVANCEMENT_TAB;
    public static final com.viaversion.viaversion.protocols.protocol1_17to1_16_4.ServerboundPackets1_17 SELECT_TRADE;
    public static final com.viaversion.viaversion.protocols.protocol1_17to1_16_4.ServerboundPackets1_17 SET_BEACON_EFFECT;
    public static final com.viaversion.viaversion.protocols.protocol1_17to1_16_4.ServerboundPackets1_17 HELD_ITEM_CHANGE;
    public static final com.viaversion.viaversion.protocols.protocol1_17to1_16_4.ServerboundPackets1_17 UPDATE_COMMAND_BLOCK;
    public static final com.viaversion.viaversion.protocols.protocol1_17to1_16_4.ServerboundPackets1_17 UPDATE_COMMAND_BLOCK_MINECART;
    public static final com.viaversion.viaversion.protocols.protocol1_17to1_16_4.ServerboundPackets1_17 CREATIVE_INVENTORY_ACTION;
    public static final com.viaversion.viaversion.protocols.protocol1_17to1_16_4.ServerboundPackets1_17 UPDATE_JIGSAW_BLOCK;
    public static final com.viaversion.viaversion.protocols.protocol1_17to1_16_4.ServerboundPackets1_17 UPDATE_STRUCTURE_BLOCK;
    public static final com.viaversion.viaversion.protocols.protocol1_17to1_16_4.ServerboundPackets1_17 UPDATE_SIGN;
    public static final com.viaversion.viaversion.protocols.protocol1_17to1_16_4.ServerboundPackets1_17 ANIMATION;
    public static final com.viaversion.viaversion.protocols.protocol1_17to1_16_4.ServerboundPackets1_17 SPECTATE;
    public static final com.viaversion.viaversion.protocols.protocol1_17to1_16_4.ServerboundPackets1_17 PLAYER_BLOCK_PLACEMENT;
    public static final com.viaversion.viaversion.protocols.protocol1_17to1_16_4.ServerboundPackets1_17 USE_ITEM;
    private static final com.viaversion.viaversion.protocols.protocol1_17to1_16_4.ServerboundPackets1_17[] $VALUES;

    // ========== МЕТОДЫ ==========

    public static com.viaversion.viaversion.protocols.protocol1_17to1_16_4.ServerboundPackets1_17[] values() {
        // Байткод инструкций: 4
        // Вызовы методов: [Lcom.viaversion.viaversion.protocols.protocol1_17to1_16_4.ServerboundPackets1_17;.clone
        // Доступ к полям: com.viaversion.viaversion.protocols.protocol1_17to1_16_4.ServerboundPackets1_17.$VALUES
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.viaversion.viaversion.protocols.protocol1_17to1_16_4.ServerboundPackets1_17 valueOf(java.lang.String arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: java.lang.Enum.valueOf
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private ServerboundPackets1_17(java.lang.String arg0, int arg1) {
        // Байткод инструкций: 5
        // Вызовы методов: java.lang.Enum.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int getId() {
        // Байткод инструкций: 3
        // Вызовы методов: com.viaversion.viaversion.protocols.protocol1_17to1_16_4.ServerboundPackets1_17.ordinal
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public java.lang.String getName() {
        // Байткод инструкций: 3
        // Вызовы методов: com.viaversion.viaversion.protocols.protocol1_17to1_16_4.ServerboundPackets1_17.name
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
