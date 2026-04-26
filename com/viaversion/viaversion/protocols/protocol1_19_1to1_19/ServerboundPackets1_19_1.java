package com.viaversion.viaversion.protocols.protocol1_19_1to1_19;

// Декомпилировано с демаппингом из: com/viaversion/viaversion/protocols/protocol1_19_1to1_19/ServerboundPackets1_19_1.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public final enum ServerboundPackets1_19_1 extends java.lang.Enum implements com.viaversion.viaversion.api.protocol.packet.ServerboundPacketType {

    // ========== ПОЛЯ ==========
    public static final com.viaversion.viaversion.protocols.protocol1_19_1to1_19.ServerboundPackets1_19_1 TELEPORT_CONFIRM;
    public static final com.viaversion.viaversion.protocols.protocol1_19_1to1_19.ServerboundPackets1_19_1 QUERY_BLOCK_NBT;
    public static final com.viaversion.viaversion.protocols.protocol1_19_1to1_19.ServerboundPackets1_19_1 SET_DIFFICULTY;
    public static final com.viaversion.viaversion.protocols.protocol1_19_1to1_19.ServerboundPackets1_19_1 CHAT_ACK;
    public static final com.viaversion.viaversion.protocols.protocol1_19_1to1_19.ServerboundPackets1_19_1 CHAT_COMMAND;
    public static final com.viaversion.viaversion.protocols.protocol1_19_1to1_19.ServerboundPackets1_19_1 CHAT_MESSAGE;
    public static final com.viaversion.viaversion.protocols.protocol1_19_1to1_19.ServerboundPackets1_19_1 CHAT_PREVIEW;
    public static final com.viaversion.viaversion.protocols.protocol1_19_1to1_19.ServerboundPackets1_19_1 CLIENT_STATUS;
    public static final com.viaversion.viaversion.protocols.protocol1_19_1to1_19.ServerboundPackets1_19_1 CLIENT_SETTINGS;
    public static final com.viaversion.viaversion.protocols.protocol1_19_1to1_19.ServerboundPackets1_19_1 TAB_COMPLETE;
    public static final com.viaversion.viaversion.protocols.protocol1_19_1to1_19.ServerboundPackets1_19_1 CLICK_WINDOW_BUTTON;
    public static final com.viaversion.viaversion.protocols.protocol1_19_1to1_19.ServerboundPackets1_19_1 CLICK_WINDOW;
    public static final com.viaversion.viaversion.protocols.protocol1_19_1to1_19.ServerboundPackets1_19_1 CLOSE_WINDOW;
    public static final com.viaversion.viaversion.protocols.protocol1_19_1to1_19.ServerboundPackets1_19_1 PLUGIN_MESSAGE;
    public static final com.viaversion.viaversion.protocols.protocol1_19_1to1_19.ServerboundPackets1_19_1 EDIT_BOOK;
    public static final com.viaversion.viaversion.protocols.protocol1_19_1to1_19.ServerboundPackets1_19_1 ENTITY_NBT_REQUEST;
    public static final com.viaversion.viaversion.protocols.protocol1_19_1to1_19.ServerboundPackets1_19_1 INTERACT_ENTITY;
    public static final com.viaversion.viaversion.protocols.protocol1_19_1to1_19.ServerboundPackets1_19_1 GENERATE_JIGSAW;
    public static final com.viaversion.viaversion.protocols.protocol1_19_1to1_19.ServerboundPackets1_19_1 KEEP_ALIVE;
    public static final com.viaversion.viaversion.protocols.protocol1_19_1to1_19.ServerboundPackets1_19_1 LOCK_DIFFICULTY;
    public static final com.viaversion.viaversion.protocols.protocol1_19_1to1_19.ServerboundPackets1_19_1 PLAYER_POSITION;
    public static final com.viaversion.viaversion.protocols.protocol1_19_1to1_19.ServerboundPackets1_19_1 PLAYER_POSITION_AND_ROTATION;
    public static final com.viaversion.viaversion.protocols.protocol1_19_1to1_19.ServerboundPackets1_19_1 PLAYER_ROTATION;
    public static final com.viaversion.viaversion.protocols.protocol1_19_1to1_19.ServerboundPackets1_19_1 PLAYER_MOVEMENT;
    public static final com.viaversion.viaversion.protocols.protocol1_19_1to1_19.ServerboundPackets1_19_1 VEHICLE_MOVE;
    public static final com.viaversion.viaversion.protocols.protocol1_19_1to1_19.ServerboundPackets1_19_1 STEER_BOAT;
    public static final com.viaversion.viaversion.protocols.protocol1_19_1to1_19.ServerboundPackets1_19_1 PICK_ITEM;
    public static final com.viaversion.viaversion.protocols.protocol1_19_1to1_19.ServerboundPackets1_19_1 CRAFT_RECIPE_REQUEST;
    public static final com.viaversion.viaversion.protocols.protocol1_19_1to1_19.ServerboundPackets1_19_1 PLAYER_ABILITIES;
    public static final com.viaversion.viaversion.protocols.protocol1_19_1to1_19.ServerboundPackets1_19_1 PLAYER_DIGGING;
    public static final com.viaversion.viaversion.protocols.protocol1_19_1to1_19.ServerboundPackets1_19_1 ENTITY_ACTION;
    public static final com.viaversion.viaversion.protocols.protocol1_19_1to1_19.ServerboundPackets1_19_1 STEER_VEHICLE;
    public static final com.viaversion.viaversion.protocols.protocol1_19_1to1_19.ServerboundPackets1_19_1 PONG;
    public static final com.viaversion.viaversion.protocols.protocol1_19_1to1_19.ServerboundPackets1_19_1 RECIPE_BOOK_DATA;
    public static final com.viaversion.viaversion.protocols.protocol1_19_1to1_19.ServerboundPackets1_19_1 SEEN_RECIPE;
    public static final com.viaversion.viaversion.protocols.protocol1_19_1to1_19.ServerboundPackets1_19_1 RENAME_ITEM;
    public static final com.viaversion.viaversion.protocols.protocol1_19_1to1_19.ServerboundPackets1_19_1 RESOURCE_PACK_STATUS;
    public static final com.viaversion.viaversion.protocols.protocol1_19_1to1_19.ServerboundPackets1_19_1 ADVANCEMENT_TAB;
    public static final com.viaversion.viaversion.protocols.protocol1_19_1to1_19.ServerboundPackets1_19_1 SELECT_TRADE;
    public static final com.viaversion.viaversion.protocols.protocol1_19_1to1_19.ServerboundPackets1_19_1 SET_BEACON_EFFECT;
    public static final com.viaversion.viaversion.protocols.protocol1_19_1to1_19.ServerboundPackets1_19_1 HELD_ITEM_CHANGE;
    public static final com.viaversion.viaversion.protocols.protocol1_19_1to1_19.ServerboundPackets1_19_1 UPDATE_COMMAND_BLOCK;
    public static final com.viaversion.viaversion.protocols.protocol1_19_1to1_19.ServerboundPackets1_19_1 UPDATE_COMMAND_BLOCK_MINECART;
    public static final com.viaversion.viaversion.protocols.protocol1_19_1to1_19.ServerboundPackets1_19_1 CREATIVE_INVENTORY_ACTION;
    public static final com.viaversion.viaversion.protocols.protocol1_19_1to1_19.ServerboundPackets1_19_1 UPDATE_JIGSAW_BLOCK;
    public static final com.viaversion.viaversion.protocols.protocol1_19_1to1_19.ServerboundPackets1_19_1 UPDATE_STRUCTURE_BLOCK;
    public static final com.viaversion.viaversion.protocols.protocol1_19_1to1_19.ServerboundPackets1_19_1 UPDATE_SIGN;
    public static final com.viaversion.viaversion.protocols.protocol1_19_1to1_19.ServerboundPackets1_19_1 ANIMATION;
    public static final com.viaversion.viaversion.protocols.protocol1_19_1to1_19.ServerboundPackets1_19_1 SPECTATE;
    public static final com.viaversion.viaversion.protocols.protocol1_19_1to1_19.ServerboundPackets1_19_1 PLAYER_BLOCK_PLACEMENT;
    public static final com.viaversion.viaversion.protocols.protocol1_19_1to1_19.ServerboundPackets1_19_1 USE_ITEM;
    private static final com.viaversion.viaversion.protocols.protocol1_19_1to1_19.ServerboundPackets1_19_1[] $VALUES;

    // ========== МЕТОДЫ ==========

    public static com.viaversion.viaversion.protocols.protocol1_19_1to1_19.ServerboundPackets1_19_1[] values() {
        // Байткод инструкций: 4
        // Вызовы методов: [Lcom.viaversion.viaversion.protocols.protocol1_19_1to1_19.ServerboundPackets1_19_1;.clone
        // Доступ к полям: com.viaversion.viaversion.protocols.protocol1_19_1to1_19.ServerboundPackets1_19_1.$VALUES
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.viaversion.viaversion.protocols.protocol1_19_1to1_19.ServerboundPackets1_19_1 valueOf(java.lang.String arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: java.lang.Enum.valueOf
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private ServerboundPackets1_19_1(java.lang.String arg0, int arg1) {
        // Байткод инструкций: 5
        // Вызовы методов: java.lang.Enum.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int getId() {
        // Байткод инструкций: 3
        // Вызовы методов: com.viaversion.viaversion.protocols.protocol1_19_1to1_19.ServerboundPackets1_19_1.ordinal
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public java.lang.String getName() {
        // Байткод инструкций: 3
        // Вызовы методов: com.viaversion.viaversion.protocols.protocol1_19_1to1_19.ServerboundPackets1_19_1.name
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
