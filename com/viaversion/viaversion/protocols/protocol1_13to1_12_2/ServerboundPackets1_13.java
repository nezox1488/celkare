package com.viaversion.viaversion.protocols.protocol1_13to1_12_2;

// Декомпилировано с демаппингом из: com/viaversion/viaversion/protocols/protocol1_13to1_12_2/ServerboundPackets1_13.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public final enum ServerboundPackets1_13 extends java.lang.Enum implements com.viaversion.viaversion.api.protocol.packet.ServerboundPacketType {

    // ========== ПОЛЯ ==========
    public static final com.viaversion.viaversion.protocols.protocol1_13to1_12_2.ServerboundPackets1_13 TELEPORT_CONFIRM;
    public static final com.viaversion.viaversion.protocols.protocol1_13to1_12_2.ServerboundPackets1_13 QUERY_BLOCK_NBT;
    public static final com.viaversion.viaversion.protocols.protocol1_13to1_12_2.ServerboundPackets1_13 CHAT_MESSAGE;
    public static final com.viaversion.viaversion.protocols.protocol1_13to1_12_2.ServerboundPackets1_13 CLIENT_STATUS;
    public static final com.viaversion.viaversion.protocols.protocol1_13to1_12_2.ServerboundPackets1_13 CLIENT_SETTINGS;
    public static final com.viaversion.viaversion.protocols.protocol1_13to1_12_2.ServerboundPackets1_13 TAB_COMPLETE;
    public static final com.viaversion.viaversion.protocols.protocol1_13to1_12_2.ServerboundPackets1_13 WINDOW_CONFIRMATION;
    public static final com.viaversion.viaversion.protocols.protocol1_13to1_12_2.ServerboundPackets1_13 CLICK_WINDOW_BUTTON;
    public static final com.viaversion.viaversion.protocols.protocol1_13to1_12_2.ServerboundPackets1_13 CLICK_WINDOW;
    public static final com.viaversion.viaversion.protocols.protocol1_13to1_12_2.ServerboundPackets1_13 CLOSE_WINDOW;
    public static final com.viaversion.viaversion.protocols.protocol1_13to1_12_2.ServerboundPackets1_13 PLUGIN_MESSAGE;
    public static final com.viaversion.viaversion.protocols.protocol1_13to1_12_2.ServerboundPackets1_13 EDIT_BOOK;
    public static final com.viaversion.viaversion.protocols.protocol1_13to1_12_2.ServerboundPackets1_13 ENTITY_NBT_REQUEST;
    public static final com.viaversion.viaversion.protocols.protocol1_13to1_12_2.ServerboundPackets1_13 INTERACT_ENTITY;
    public static final com.viaversion.viaversion.protocols.protocol1_13to1_12_2.ServerboundPackets1_13 KEEP_ALIVE;
    public static final com.viaversion.viaversion.protocols.protocol1_13to1_12_2.ServerboundPackets1_13 PLAYER_MOVEMENT;
    public static final com.viaversion.viaversion.protocols.protocol1_13to1_12_2.ServerboundPackets1_13 PLAYER_POSITION;
    public static final com.viaversion.viaversion.protocols.protocol1_13to1_12_2.ServerboundPackets1_13 PLAYER_POSITION_AND_ROTATION;
    public static final com.viaversion.viaversion.protocols.protocol1_13to1_12_2.ServerboundPackets1_13 PLAYER_ROTATION;
    public static final com.viaversion.viaversion.protocols.protocol1_13to1_12_2.ServerboundPackets1_13 VEHICLE_MOVE;
    public static final com.viaversion.viaversion.protocols.protocol1_13to1_12_2.ServerboundPackets1_13 STEER_BOAT;
    public static final com.viaversion.viaversion.protocols.protocol1_13to1_12_2.ServerboundPackets1_13 PICK_ITEM;
    public static final com.viaversion.viaversion.protocols.protocol1_13to1_12_2.ServerboundPackets1_13 CRAFT_RECIPE_REQUEST;
    public static final com.viaversion.viaversion.protocols.protocol1_13to1_12_2.ServerboundPackets1_13 PLAYER_ABILITIES;
    public static final com.viaversion.viaversion.protocols.protocol1_13to1_12_2.ServerboundPackets1_13 PLAYER_DIGGING;
    public static final com.viaversion.viaversion.protocols.protocol1_13to1_12_2.ServerboundPackets1_13 ENTITY_ACTION;
    public static final com.viaversion.viaversion.protocols.protocol1_13to1_12_2.ServerboundPackets1_13 STEER_VEHICLE;
    public static final com.viaversion.viaversion.protocols.protocol1_13to1_12_2.ServerboundPackets1_13 RECIPE_BOOK_DATA;
    public static final com.viaversion.viaversion.protocols.protocol1_13to1_12_2.ServerboundPackets1_13 RENAME_ITEM;
    public static final com.viaversion.viaversion.protocols.protocol1_13to1_12_2.ServerboundPackets1_13 RESOURCE_PACK_STATUS;
    public static final com.viaversion.viaversion.protocols.protocol1_13to1_12_2.ServerboundPackets1_13 ADVANCEMENT_TAB;
    public static final com.viaversion.viaversion.protocols.protocol1_13to1_12_2.ServerboundPackets1_13 SELECT_TRADE;
    public static final com.viaversion.viaversion.protocols.protocol1_13to1_12_2.ServerboundPackets1_13 SET_BEACON_EFFECT;
    public static final com.viaversion.viaversion.protocols.protocol1_13to1_12_2.ServerboundPackets1_13 HELD_ITEM_CHANGE;
    public static final com.viaversion.viaversion.protocols.protocol1_13to1_12_2.ServerboundPackets1_13 UPDATE_COMMAND_BLOCK;
    public static final com.viaversion.viaversion.protocols.protocol1_13to1_12_2.ServerboundPackets1_13 UPDATE_COMMAND_BLOCK_MINECART;
    public static final com.viaversion.viaversion.protocols.protocol1_13to1_12_2.ServerboundPackets1_13 CREATIVE_INVENTORY_ACTION;
    public static final com.viaversion.viaversion.protocols.protocol1_13to1_12_2.ServerboundPackets1_13 UPDATE_STRUCTURE_BLOCK;
    public static final com.viaversion.viaversion.protocols.protocol1_13to1_12_2.ServerboundPackets1_13 UPDATE_SIGN;
    public static final com.viaversion.viaversion.protocols.protocol1_13to1_12_2.ServerboundPackets1_13 ANIMATION;
    public static final com.viaversion.viaversion.protocols.protocol1_13to1_12_2.ServerboundPackets1_13 SPECTATE;
    public static final com.viaversion.viaversion.protocols.protocol1_13to1_12_2.ServerboundPackets1_13 PLAYER_BLOCK_PLACEMENT;
    public static final com.viaversion.viaversion.protocols.protocol1_13to1_12_2.ServerboundPackets1_13 USE_ITEM;
    private static final com.viaversion.viaversion.protocols.protocol1_13to1_12_2.ServerboundPackets1_13[] $VALUES;

    // ========== МЕТОДЫ ==========

    public static com.viaversion.viaversion.protocols.protocol1_13to1_12_2.ServerboundPackets1_13[] values() {
        // Байткод инструкций: 4
        // Вызовы методов: [Lcom.viaversion.viaversion.protocols.protocol1_13to1_12_2.ServerboundPackets1_13;.clone
        // Доступ к полям: com.viaversion.viaversion.protocols.protocol1_13to1_12_2.ServerboundPackets1_13.$VALUES
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.viaversion.viaversion.protocols.protocol1_13to1_12_2.ServerboundPackets1_13 valueOf(java.lang.String arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: java.lang.Enum.valueOf
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private ServerboundPackets1_13(java.lang.String arg0, int arg1) {
        // Байткод инструкций: 5
        // Вызовы методов: java.lang.Enum.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int getId() {
        // Байткод инструкций: 3
        // Вызовы методов: com.viaversion.viaversion.protocols.protocol1_13to1_12_2.ServerboundPackets1_13.ordinal
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public java.lang.String getName() {
        // Байткод инструкций: 3
        // Вызовы методов: com.viaversion.viaversion.protocols.protocol1_13to1_12_2.ServerboundPackets1_13.name
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
