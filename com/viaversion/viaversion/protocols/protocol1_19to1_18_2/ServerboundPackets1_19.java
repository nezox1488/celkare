package com.viaversion.viaversion.protocols.protocol1_19to1_18_2;

// Декомпилировано с демаппингом из: com/viaversion/viaversion/protocols/protocol1_19to1_18_2/ServerboundPackets1_19.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public final enum ServerboundPackets1_19 extends java.lang.Enum implements com.viaversion.viaversion.api.protocol.packet.ServerboundPacketType {

    // ========== ПОЛЯ ==========
    public static final com.viaversion.viaversion.protocols.protocol1_19to1_18_2.ServerboundPackets1_19 TELEPORT_CONFIRM;
    public static final com.viaversion.viaversion.protocols.protocol1_19to1_18_2.ServerboundPackets1_19 QUERY_BLOCK_NBT;
    public static final com.viaversion.viaversion.protocols.protocol1_19to1_18_2.ServerboundPackets1_19 SET_DIFFICULTY;
    public static final com.viaversion.viaversion.protocols.protocol1_19to1_18_2.ServerboundPackets1_19 CHAT_COMMAND;
    public static final com.viaversion.viaversion.protocols.protocol1_19to1_18_2.ServerboundPackets1_19 CHAT_MESSAGE;
    public static final com.viaversion.viaversion.protocols.protocol1_19to1_18_2.ServerboundPackets1_19 CHAT_PREVIEW;
    public static final com.viaversion.viaversion.protocols.protocol1_19to1_18_2.ServerboundPackets1_19 CLIENT_STATUS;
    public static final com.viaversion.viaversion.protocols.protocol1_19to1_18_2.ServerboundPackets1_19 CLIENT_SETTINGS;
    public static final com.viaversion.viaversion.protocols.protocol1_19to1_18_2.ServerboundPackets1_19 TAB_COMPLETE;
    public static final com.viaversion.viaversion.protocols.protocol1_19to1_18_2.ServerboundPackets1_19 CLICK_WINDOW_BUTTON;
    public static final com.viaversion.viaversion.protocols.protocol1_19to1_18_2.ServerboundPackets1_19 CLICK_WINDOW;
    public static final com.viaversion.viaversion.protocols.protocol1_19to1_18_2.ServerboundPackets1_19 CLOSE_WINDOW;
    public static final com.viaversion.viaversion.protocols.protocol1_19to1_18_2.ServerboundPackets1_19 PLUGIN_MESSAGE;
    public static final com.viaversion.viaversion.protocols.protocol1_19to1_18_2.ServerboundPackets1_19 EDIT_BOOK;
    public static final com.viaversion.viaversion.protocols.protocol1_19to1_18_2.ServerboundPackets1_19 ENTITY_NBT_REQUEST;
    public static final com.viaversion.viaversion.protocols.protocol1_19to1_18_2.ServerboundPackets1_19 INTERACT_ENTITY;
    public static final com.viaversion.viaversion.protocols.protocol1_19to1_18_2.ServerboundPackets1_19 GENERATE_JIGSAW;
    public static final com.viaversion.viaversion.protocols.protocol1_19to1_18_2.ServerboundPackets1_19 KEEP_ALIVE;
    public static final com.viaversion.viaversion.protocols.protocol1_19to1_18_2.ServerboundPackets1_19 LOCK_DIFFICULTY;
    public static final com.viaversion.viaversion.protocols.protocol1_19to1_18_2.ServerboundPackets1_19 PLAYER_POSITION;
    public static final com.viaversion.viaversion.protocols.protocol1_19to1_18_2.ServerboundPackets1_19 PLAYER_POSITION_AND_ROTATION;
    public static final com.viaversion.viaversion.protocols.protocol1_19to1_18_2.ServerboundPackets1_19 PLAYER_ROTATION;
    public static final com.viaversion.viaversion.protocols.protocol1_19to1_18_2.ServerboundPackets1_19 PLAYER_MOVEMENT;
    public static final com.viaversion.viaversion.protocols.protocol1_19to1_18_2.ServerboundPackets1_19 VEHICLE_MOVE;
    public static final com.viaversion.viaversion.protocols.protocol1_19to1_18_2.ServerboundPackets1_19 STEER_BOAT;
    public static final com.viaversion.viaversion.protocols.protocol1_19to1_18_2.ServerboundPackets1_19 PICK_ITEM;
    public static final com.viaversion.viaversion.protocols.protocol1_19to1_18_2.ServerboundPackets1_19 CRAFT_RECIPE_REQUEST;
    public static final com.viaversion.viaversion.protocols.protocol1_19to1_18_2.ServerboundPackets1_19 PLAYER_ABILITIES;
    public static final com.viaversion.viaversion.protocols.protocol1_19to1_18_2.ServerboundPackets1_19 PLAYER_DIGGING;
    public static final com.viaversion.viaversion.protocols.protocol1_19to1_18_2.ServerboundPackets1_19 ENTITY_ACTION;
    public static final com.viaversion.viaversion.protocols.protocol1_19to1_18_2.ServerboundPackets1_19 STEER_VEHICLE;
    public static final com.viaversion.viaversion.protocols.protocol1_19to1_18_2.ServerboundPackets1_19 PONG;
    public static final com.viaversion.viaversion.protocols.protocol1_19to1_18_2.ServerboundPackets1_19 RECIPE_BOOK_DATA;
    public static final com.viaversion.viaversion.protocols.protocol1_19to1_18_2.ServerboundPackets1_19 SEEN_RECIPE;
    public static final com.viaversion.viaversion.protocols.protocol1_19to1_18_2.ServerboundPackets1_19 RENAME_ITEM;
    public static final com.viaversion.viaversion.protocols.protocol1_19to1_18_2.ServerboundPackets1_19 RESOURCE_PACK_STATUS;
    public static final com.viaversion.viaversion.protocols.protocol1_19to1_18_2.ServerboundPackets1_19 ADVANCEMENT_TAB;
    public static final com.viaversion.viaversion.protocols.protocol1_19to1_18_2.ServerboundPackets1_19 SELECT_TRADE;
    public static final com.viaversion.viaversion.protocols.protocol1_19to1_18_2.ServerboundPackets1_19 SET_BEACON_EFFECT;
    public static final com.viaversion.viaversion.protocols.protocol1_19to1_18_2.ServerboundPackets1_19 HELD_ITEM_CHANGE;
    public static final com.viaversion.viaversion.protocols.protocol1_19to1_18_2.ServerboundPackets1_19 UPDATE_COMMAND_BLOCK;
    public static final com.viaversion.viaversion.protocols.protocol1_19to1_18_2.ServerboundPackets1_19 UPDATE_COMMAND_BLOCK_MINECART;
    public static final com.viaversion.viaversion.protocols.protocol1_19to1_18_2.ServerboundPackets1_19 CREATIVE_INVENTORY_ACTION;
    public static final com.viaversion.viaversion.protocols.protocol1_19to1_18_2.ServerboundPackets1_19 UPDATE_JIGSAW_BLOCK;
    public static final com.viaversion.viaversion.protocols.protocol1_19to1_18_2.ServerboundPackets1_19 UPDATE_STRUCTURE_BLOCK;
    public static final com.viaversion.viaversion.protocols.protocol1_19to1_18_2.ServerboundPackets1_19 UPDATE_SIGN;
    public static final com.viaversion.viaversion.protocols.protocol1_19to1_18_2.ServerboundPackets1_19 ANIMATION;
    public static final com.viaversion.viaversion.protocols.protocol1_19to1_18_2.ServerboundPackets1_19 SPECTATE;
    public static final com.viaversion.viaversion.protocols.protocol1_19to1_18_2.ServerboundPackets1_19 PLAYER_BLOCK_PLACEMENT;
    public static final com.viaversion.viaversion.protocols.protocol1_19to1_18_2.ServerboundPackets1_19 USE_ITEM;
    private static final com.viaversion.viaversion.protocols.protocol1_19to1_18_2.ServerboundPackets1_19[] $VALUES;

    // ========== МЕТОДЫ ==========

    public static com.viaversion.viaversion.protocols.protocol1_19to1_18_2.ServerboundPackets1_19[] values() {
        // Байткод инструкций: 4
        // Вызовы методов: [Lcom.viaversion.viaversion.protocols.protocol1_19to1_18_2.ServerboundPackets1_19;.clone
        // Доступ к полям: com.viaversion.viaversion.protocols.protocol1_19to1_18_2.ServerboundPackets1_19.$VALUES
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.viaversion.viaversion.protocols.protocol1_19to1_18_2.ServerboundPackets1_19 valueOf(java.lang.String arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: java.lang.Enum.valueOf
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private ServerboundPackets1_19(java.lang.String arg0, int arg1) {
        // Байткод инструкций: 5
        // Вызовы методов: java.lang.Enum.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int getId() {
        // Байткод инструкций: 3
        // Вызовы методов: com.viaversion.viaversion.protocols.protocol1_19to1_18_2.ServerboundPackets1_19.ordinal
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public java.lang.String getName() {
        // Байткод инструкций: 3
        // Вызовы методов: com.viaversion.viaversion.protocols.protocol1_19to1_18_2.ServerboundPackets1_19.name
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
