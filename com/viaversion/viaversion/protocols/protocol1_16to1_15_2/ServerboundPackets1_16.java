package com.viaversion.viaversion.protocols.protocol1_16to1_15_2;

// Декомпилировано с демаппингом из: com/viaversion/viaversion/protocols/protocol1_16to1_15_2/ServerboundPackets1_16.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public final enum ServerboundPackets1_16 extends java.lang.Enum implements com.viaversion.viaversion.api.protocol.packet.ServerboundPacketType {

    // ========== ПОЛЯ ==========
    public static final com.viaversion.viaversion.protocols.protocol1_16to1_15_2.ServerboundPackets1_16 TELEPORT_CONFIRM;
    public static final com.viaversion.viaversion.protocols.protocol1_16to1_15_2.ServerboundPackets1_16 QUERY_BLOCK_NBT;
    public static final com.viaversion.viaversion.protocols.protocol1_16to1_15_2.ServerboundPackets1_16 SET_DIFFICULTY;
    public static final com.viaversion.viaversion.protocols.protocol1_16to1_15_2.ServerboundPackets1_16 CHAT_MESSAGE;
    public static final com.viaversion.viaversion.protocols.protocol1_16to1_15_2.ServerboundPackets1_16 CLIENT_STATUS;
    public static final com.viaversion.viaversion.protocols.protocol1_16to1_15_2.ServerboundPackets1_16 CLIENT_SETTINGS;
    public static final com.viaversion.viaversion.protocols.protocol1_16to1_15_2.ServerboundPackets1_16 TAB_COMPLETE;
    public static final com.viaversion.viaversion.protocols.protocol1_16to1_15_2.ServerboundPackets1_16 WINDOW_CONFIRMATION;
    public static final com.viaversion.viaversion.protocols.protocol1_16to1_15_2.ServerboundPackets1_16 CLICK_WINDOW_BUTTON;
    public static final com.viaversion.viaversion.protocols.protocol1_16to1_15_2.ServerboundPackets1_16 CLICK_WINDOW;
    public static final com.viaversion.viaversion.protocols.protocol1_16to1_15_2.ServerboundPackets1_16 CLOSE_WINDOW;
    public static final com.viaversion.viaversion.protocols.protocol1_16to1_15_2.ServerboundPackets1_16 PLUGIN_MESSAGE;
    public static final com.viaversion.viaversion.protocols.protocol1_16to1_15_2.ServerboundPackets1_16 EDIT_BOOK;
    public static final com.viaversion.viaversion.protocols.protocol1_16to1_15_2.ServerboundPackets1_16 ENTITY_NBT_REQUEST;
    public static final com.viaversion.viaversion.protocols.protocol1_16to1_15_2.ServerboundPackets1_16 INTERACT_ENTITY;
    public static final com.viaversion.viaversion.protocols.protocol1_16to1_15_2.ServerboundPackets1_16 GENERATE_JIGSAW;
    public static final com.viaversion.viaversion.protocols.protocol1_16to1_15_2.ServerboundPackets1_16 KEEP_ALIVE;
    public static final com.viaversion.viaversion.protocols.protocol1_16to1_15_2.ServerboundPackets1_16 LOCK_DIFFICULTY;
    public static final com.viaversion.viaversion.protocols.protocol1_16to1_15_2.ServerboundPackets1_16 PLAYER_POSITION;
    public static final com.viaversion.viaversion.protocols.protocol1_16to1_15_2.ServerboundPackets1_16 PLAYER_POSITION_AND_ROTATION;
    public static final com.viaversion.viaversion.protocols.protocol1_16to1_15_2.ServerboundPackets1_16 PLAYER_ROTATION;
    public static final com.viaversion.viaversion.protocols.protocol1_16to1_15_2.ServerboundPackets1_16 PLAYER_MOVEMENT;
    public static final com.viaversion.viaversion.protocols.protocol1_16to1_15_2.ServerboundPackets1_16 VEHICLE_MOVE;
    public static final com.viaversion.viaversion.protocols.protocol1_16to1_15_2.ServerboundPackets1_16 STEER_BOAT;
    public static final com.viaversion.viaversion.protocols.protocol1_16to1_15_2.ServerboundPackets1_16 PICK_ITEM;
    public static final com.viaversion.viaversion.protocols.protocol1_16to1_15_2.ServerboundPackets1_16 CRAFT_RECIPE_REQUEST;
    public static final com.viaversion.viaversion.protocols.protocol1_16to1_15_2.ServerboundPackets1_16 PLAYER_ABILITIES;
    public static final com.viaversion.viaversion.protocols.protocol1_16to1_15_2.ServerboundPackets1_16 PLAYER_DIGGING;
    public static final com.viaversion.viaversion.protocols.protocol1_16to1_15_2.ServerboundPackets1_16 ENTITY_ACTION;
    public static final com.viaversion.viaversion.protocols.protocol1_16to1_15_2.ServerboundPackets1_16 STEER_VEHICLE;
    public static final com.viaversion.viaversion.protocols.protocol1_16to1_15_2.ServerboundPackets1_16 RECIPE_BOOK_DATA;
    public static final com.viaversion.viaversion.protocols.protocol1_16to1_15_2.ServerboundPackets1_16 RENAME_ITEM;
    public static final com.viaversion.viaversion.protocols.protocol1_16to1_15_2.ServerboundPackets1_16 RESOURCE_PACK_STATUS;
    public static final com.viaversion.viaversion.protocols.protocol1_16to1_15_2.ServerboundPackets1_16 ADVANCEMENT_TAB;
    public static final com.viaversion.viaversion.protocols.protocol1_16to1_15_2.ServerboundPackets1_16 SELECT_TRADE;
    public static final com.viaversion.viaversion.protocols.protocol1_16to1_15_2.ServerboundPackets1_16 SET_BEACON_EFFECT;
    public static final com.viaversion.viaversion.protocols.protocol1_16to1_15_2.ServerboundPackets1_16 HELD_ITEM_CHANGE;
    public static final com.viaversion.viaversion.protocols.protocol1_16to1_15_2.ServerboundPackets1_16 UPDATE_COMMAND_BLOCK;
    public static final com.viaversion.viaversion.protocols.protocol1_16to1_15_2.ServerboundPackets1_16 UPDATE_COMMAND_BLOCK_MINECART;
    public static final com.viaversion.viaversion.protocols.protocol1_16to1_15_2.ServerboundPackets1_16 CREATIVE_INVENTORY_ACTION;
    public static final com.viaversion.viaversion.protocols.protocol1_16to1_15_2.ServerboundPackets1_16 UPDATE_JIGSAW_BLOCK;
    public static final com.viaversion.viaversion.protocols.protocol1_16to1_15_2.ServerboundPackets1_16 UPDATE_STRUCTURE_BLOCK;
    public static final com.viaversion.viaversion.protocols.protocol1_16to1_15_2.ServerboundPackets1_16 UPDATE_SIGN;
    public static final com.viaversion.viaversion.protocols.protocol1_16to1_15_2.ServerboundPackets1_16 ANIMATION;
    public static final com.viaversion.viaversion.protocols.protocol1_16to1_15_2.ServerboundPackets1_16 SPECTATE;
    public static final com.viaversion.viaversion.protocols.protocol1_16to1_15_2.ServerboundPackets1_16 PLAYER_BLOCK_PLACEMENT;
    public static final com.viaversion.viaversion.protocols.protocol1_16to1_15_2.ServerboundPackets1_16 USE_ITEM;
    private static final com.viaversion.viaversion.protocols.protocol1_16to1_15_2.ServerboundPackets1_16[] $VALUES;

    // ========== МЕТОДЫ ==========

    public static com.viaversion.viaversion.protocols.protocol1_16to1_15_2.ServerboundPackets1_16[] values() {
        // Байткод инструкций: 4
        // Вызовы методов: [Lcom.viaversion.viaversion.protocols.protocol1_16to1_15_2.ServerboundPackets1_16;.clone
        // Доступ к полям: com.viaversion.viaversion.protocols.protocol1_16to1_15_2.ServerboundPackets1_16.$VALUES
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.viaversion.viaversion.protocols.protocol1_16to1_15_2.ServerboundPackets1_16 valueOf(java.lang.String arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: java.lang.Enum.valueOf
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private ServerboundPackets1_16(java.lang.String arg0, int arg1) {
        // Байткод инструкций: 5
        // Вызовы методов: java.lang.Enum.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int getId() {
        // Байткод инструкций: 3
        // Вызовы методов: com.viaversion.viaversion.protocols.protocol1_16to1_15_2.ServerboundPackets1_16.ordinal
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public java.lang.String getName() {
        // Байткод инструкций: 3
        // Вызовы методов: com.viaversion.viaversion.protocols.protocol1_16to1_15_2.ServerboundPackets1_16.name
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
