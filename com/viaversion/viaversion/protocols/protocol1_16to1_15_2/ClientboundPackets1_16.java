package com.viaversion.viaversion.protocols.protocol1_16to1_15_2;

// Декомпилировано с демаппингом из: com/viaversion/viaversion/protocols/protocol1_16to1_15_2/ClientboundPackets1_16.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public final enum ClientboundPackets1_16 extends java.lang.Enum implements com.viaversion.viaversion.api.protocol.packet.ClientboundPacketType {

    // ========== ПОЛЯ ==========
    public static final com.viaversion.viaversion.protocols.protocol1_16to1_15_2.ClientboundPackets1_16 SPAWN_ENTITY;
    public static final com.viaversion.viaversion.protocols.protocol1_16to1_15_2.ClientboundPackets1_16 SPAWN_EXPERIENCE_ORB;
    public static final com.viaversion.viaversion.protocols.protocol1_16to1_15_2.ClientboundPackets1_16 SPAWN_MOB;
    public static final com.viaversion.viaversion.protocols.protocol1_16to1_15_2.ClientboundPackets1_16 SPAWN_PAINTING;
    public static final com.viaversion.viaversion.protocols.protocol1_16to1_15_2.ClientboundPackets1_16 SPAWN_PLAYER;
    public static final com.viaversion.viaversion.protocols.protocol1_16to1_15_2.ClientboundPackets1_16 ENTITY_ANIMATION;
    public static final com.viaversion.viaversion.protocols.protocol1_16to1_15_2.ClientboundPackets1_16 STATISTICS;
    public static final com.viaversion.viaversion.protocols.protocol1_16to1_15_2.ClientboundPackets1_16 ACKNOWLEDGE_PLAYER_DIGGING;
    public static final com.viaversion.viaversion.protocols.protocol1_16to1_15_2.ClientboundPackets1_16 BLOCK_BREAK_ANIMATION;
    public static final com.viaversion.viaversion.protocols.protocol1_16to1_15_2.ClientboundPackets1_16 BLOCK_ENTITY_DATA;
    public static final com.viaversion.viaversion.protocols.protocol1_16to1_15_2.ClientboundPackets1_16 BLOCK_ACTION;
    public static final com.viaversion.viaversion.protocols.protocol1_16to1_15_2.ClientboundPackets1_16 BLOCK_CHANGE;
    public static final com.viaversion.viaversion.protocols.protocol1_16to1_15_2.ClientboundPackets1_16 BOSSBAR;
    public static final com.viaversion.viaversion.protocols.protocol1_16to1_15_2.ClientboundPackets1_16 SERVER_DIFFICULTY;
    public static final com.viaversion.viaversion.protocols.protocol1_16to1_15_2.ClientboundPackets1_16 CHAT_MESSAGE;
    public static final com.viaversion.viaversion.protocols.protocol1_16to1_15_2.ClientboundPackets1_16 MULTI_BLOCK_CHANGE;
    public static final com.viaversion.viaversion.protocols.protocol1_16to1_15_2.ClientboundPackets1_16 TAB_COMPLETE;
    public static final com.viaversion.viaversion.protocols.protocol1_16to1_15_2.ClientboundPackets1_16 DECLARE_COMMANDS;
    public static final com.viaversion.viaversion.protocols.protocol1_16to1_15_2.ClientboundPackets1_16 WINDOW_CONFIRMATION;
    public static final com.viaversion.viaversion.protocols.protocol1_16to1_15_2.ClientboundPackets1_16 CLOSE_WINDOW;
    public static final com.viaversion.viaversion.protocols.protocol1_16to1_15_2.ClientboundPackets1_16 WINDOW_ITEMS;
    public static final com.viaversion.viaversion.protocols.protocol1_16to1_15_2.ClientboundPackets1_16 WINDOW_PROPERTY;
    public static final com.viaversion.viaversion.protocols.protocol1_16to1_15_2.ClientboundPackets1_16 SET_SLOT;
    public static final com.viaversion.viaversion.protocols.protocol1_16to1_15_2.ClientboundPackets1_16 COOLDOWN;
    public static final com.viaversion.viaversion.protocols.protocol1_16to1_15_2.ClientboundPackets1_16 PLUGIN_MESSAGE;
    public static final com.viaversion.viaversion.protocols.protocol1_16to1_15_2.ClientboundPackets1_16 NAMED_SOUND;
    public static final com.viaversion.viaversion.protocols.protocol1_16to1_15_2.ClientboundPackets1_16 DISCONNECT;
    public static final com.viaversion.viaversion.protocols.protocol1_16to1_15_2.ClientboundPackets1_16 ENTITY_STATUS;
    public static final com.viaversion.viaversion.protocols.protocol1_16to1_15_2.ClientboundPackets1_16 EXPLOSION;
    public static final com.viaversion.viaversion.protocols.protocol1_16to1_15_2.ClientboundPackets1_16 UNLOAD_CHUNK;
    public static final com.viaversion.viaversion.protocols.protocol1_16to1_15_2.ClientboundPackets1_16 GAME_EVENT;
    public static final com.viaversion.viaversion.protocols.protocol1_16to1_15_2.ClientboundPackets1_16 OPEN_HORSE_WINDOW;
    public static final com.viaversion.viaversion.protocols.protocol1_16to1_15_2.ClientboundPackets1_16 KEEP_ALIVE;
    public static final com.viaversion.viaversion.protocols.protocol1_16to1_15_2.ClientboundPackets1_16 CHUNK_DATA;
    public static final com.viaversion.viaversion.protocols.protocol1_16to1_15_2.ClientboundPackets1_16 EFFECT;
    public static final com.viaversion.viaversion.protocols.protocol1_16to1_15_2.ClientboundPackets1_16 SPAWN_PARTICLE;
    public static final com.viaversion.viaversion.protocols.protocol1_16to1_15_2.ClientboundPackets1_16 UPDATE_LIGHT;
    public static final com.viaversion.viaversion.protocols.protocol1_16to1_15_2.ClientboundPackets1_16 JOIN_GAME;
    public static final com.viaversion.viaversion.protocols.protocol1_16to1_15_2.ClientboundPackets1_16 MAP_DATA;
    public static final com.viaversion.viaversion.protocols.protocol1_16to1_15_2.ClientboundPackets1_16 TRADE_LIST;
    public static final com.viaversion.viaversion.protocols.protocol1_16to1_15_2.ClientboundPackets1_16 ENTITY_POSITION;
    public static final com.viaversion.viaversion.protocols.protocol1_16to1_15_2.ClientboundPackets1_16 ENTITY_POSITION_AND_ROTATION;
    public static final com.viaversion.viaversion.protocols.protocol1_16to1_15_2.ClientboundPackets1_16 ENTITY_ROTATION;
    public static final com.viaversion.viaversion.protocols.protocol1_16to1_15_2.ClientboundPackets1_16 ENTITY_MOVEMENT;
    public static final com.viaversion.viaversion.protocols.protocol1_16to1_15_2.ClientboundPackets1_16 VEHICLE_MOVE;
    public static final com.viaversion.viaversion.protocols.protocol1_16to1_15_2.ClientboundPackets1_16 OPEN_BOOK;
    public static final com.viaversion.viaversion.protocols.protocol1_16to1_15_2.ClientboundPackets1_16 OPEN_WINDOW;
    public static final com.viaversion.viaversion.protocols.protocol1_16to1_15_2.ClientboundPackets1_16 OPEN_SIGN_EDITOR;
    public static final com.viaversion.viaversion.protocols.protocol1_16to1_15_2.ClientboundPackets1_16 CRAFT_RECIPE_RESPONSE;
    public static final com.viaversion.viaversion.protocols.protocol1_16to1_15_2.ClientboundPackets1_16 PLAYER_ABILITIES;
    public static final com.viaversion.viaversion.protocols.protocol1_16to1_15_2.ClientboundPackets1_16 COMBAT_EVENT;
    public static final com.viaversion.viaversion.protocols.protocol1_16to1_15_2.ClientboundPackets1_16 PLAYER_INFO;
    public static final com.viaversion.viaversion.protocols.protocol1_16to1_15_2.ClientboundPackets1_16 FACE_PLAYER;
    public static final com.viaversion.viaversion.protocols.protocol1_16to1_15_2.ClientboundPackets1_16 PLAYER_POSITION;
    public static final com.viaversion.viaversion.protocols.protocol1_16to1_15_2.ClientboundPackets1_16 UNLOCK_RECIPES;
    public static final com.viaversion.viaversion.protocols.protocol1_16to1_15_2.ClientboundPackets1_16 DESTROY_ENTITIES;
    public static final com.viaversion.viaversion.protocols.protocol1_16to1_15_2.ClientboundPackets1_16 REMOVE_ENTITY_EFFECT;
    public static final com.viaversion.viaversion.protocols.protocol1_16to1_15_2.ClientboundPackets1_16 RESOURCE_PACK;
    public static final com.viaversion.viaversion.protocols.protocol1_16to1_15_2.ClientboundPackets1_16 RESPAWN;
    public static final com.viaversion.viaversion.protocols.protocol1_16to1_15_2.ClientboundPackets1_16 ENTITY_HEAD_LOOK;
    public static final com.viaversion.viaversion.protocols.protocol1_16to1_15_2.ClientboundPackets1_16 SELECT_ADVANCEMENTS_TAB;
    public static final com.viaversion.viaversion.protocols.protocol1_16to1_15_2.ClientboundPackets1_16 WORLD_BORDER;
    public static final com.viaversion.viaversion.protocols.protocol1_16to1_15_2.ClientboundPackets1_16 CAMERA;
    public static final com.viaversion.viaversion.protocols.protocol1_16to1_15_2.ClientboundPackets1_16 HELD_ITEM_CHANGE;
    public static final com.viaversion.viaversion.protocols.protocol1_16to1_15_2.ClientboundPackets1_16 UPDATE_VIEW_POSITION;
    public static final com.viaversion.viaversion.protocols.protocol1_16to1_15_2.ClientboundPackets1_16 UPDATE_VIEW_DISTANCE;
    public static final com.viaversion.viaversion.protocols.protocol1_16to1_15_2.ClientboundPackets1_16 SPAWN_POSITION;
    public static final com.viaversion.viaversion.protocols.protocol1_16to1_15_2.ClientboundPackets1_16 DISPLAY_SCOREBOARD;
    public static final com.viaversion.viaversion.protocols.protocol1_16to1_15_2.ClientboundPackets1_16 ENTITY_METADATA;
    public static final com.viaversion.viaversion.protocols.protocol1_16to1_15_2.ClientboundPackets1_16 ATTACH_ENTITY;
    public static final com.viaversion.viaversion.protocols.protocol1_16to1_15_2.ClientboundPackets1_16 ENTITY_VELOCITY;
    public static final com.viaversion.viaversion.protocols.protocol1_16to1_15_2.ClientboundPackets1_16 ENTITY_EQUIPMENT;
    public static final com.viaversion.viaversion.protocols.protocol1_16to1_15_2.ClientboundPackets1_16 SET_EXPERIENCE;
    public static final com.viaversion.viaversion.protocols.protocol1_16to1_15_2.ClientboundPackets1_16 UPDATE_HEALTH;
    public static final com.viaversion.viaversion.protocols.protocol1_16to1_15_2.ClientboundPackets1_16 SCOREBOARD_OBJECTIVE;
    public static final com.viaversion.viaversion.protocols.protocol1_16to1_15_2.ClientboundPackets1_16 SET_PASSENGERS;
    public static final com.viaversion.viaversion.protocols.protocol1_16to1_15_2.ClientboundPackets1_16 TEAMS;
    public static final com.viaversion.viaversion.protocols.protocol1_16to1_15_2.ClientboundPackets1_16 UPDATE_SCORE;
    public static final com.viaversion.viaversion.protocols.protocol1_16to1_15_2.ClientboundPackets1_16 TIME_UPDATE;
    public static final com.viaversion.viaversion.protocols.protocol1_16to1_15_2.ClientboundPackets1_16 TITLE;
    public static final com.viaversion.viaversion.protocols.protocol1_16to1_15_2.ClientboundPackets1_16 ENTITY_SOUND;
    public static final com.viaversion.viaversion.protocols.protocol1_16to1_15_2.ClientboundPackets1_16 SOUND;
    public static final com.viaversion.viaversion.protocols.protocol1_16to1_15_2.ClientboundPackets1_16 STOP_SOUND;
    public static final com.viaversion.viaversion.protocols.protocol1_16to1_15_2.ClientboundPackets1_16 TAB_LIST;
    public static final com.viaversion.viaversion.protocols.protocol1_16to1_15_2.ClientboundPackets1_16 NBT_QUERY;
    public static final com.viaversion.viaversion.protocols.protocol1_16to1_15_2.ClientboundPackets1_16 COLLECT_ITEM;
    public static final com.viaversion.viaversion.protocols.protocol1_16to1_15_2.ClientboundPackets1_16 ENTITY_TELEPORT;
    public static final com.viaversion.viaversion.protocols.protocol1_16to1_15_2.ClientboundPackets1_16 ADVANCEMENTS;
    public static final com.viaversion.viaversion.protocols.protocol1_16to1_15_2.ClientboundPackets1_16 ENTITY_PROPERTIES;
    public static final com.viaversion.viaversion.protocols.protocol1_16to1_15_2.ClientboundPackets1_16 ENTITY_EFFECT;
    public static final com.viaversion.viaversion.protocols.protocol1_16to1_15_2.ClientboundPackets1_16 DECLARE_RECIPES;
    public static final com.viaversion.viaversion.protocols.protocol1_16to1_15_2.ClientboundPackets1_16 TAGS;
    private static final com.viaversion.viaversion.protocols.protocol1_16to1_15_2.ClientboundPackets1_16[] $VALUES;

    // ========== МЕТОДЫ ==========

    public static com.viaversion.viaversion.protocols.protocol1_16to1_15_2.ClientboundPackets1_16[] values() {
        // Байткод инструкций: 4
        // Вызовы методов: [Lcom.viaversion.viaversion.protocols.protocol1_16to1_15_2.ClientboundPackets1_16;.clone
        // Доступ к полям: com.viaversion.viaversion.protocols.protocol1_16to1_15_2.ClientboundPackets1_16.$VALUES
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.viaversion.viaversion.protocols.protocol1_16to1_15_2.ClientboundPackets1_16 valueOf(java.lang.String arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: java.lang.Enum.valueOf
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private ClientboundPackets1_16(java.lang.String arg0, int arg1) {
        // Байткод инструкций: 5
        // Вызовы методов: java.lang.Enum.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int getId() {
        // Байткод инструкций: 3
        // Вызовы методов: com.viaversion.viaversion.protocols.protocol1_16to1_15_2.ClientboundPackets1_16.ordinal
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public java.lang.String getName() {
        // Байткод инструкций: 3
        // Вызовы методов: com.viaversion.viaversion.protocols.protocol1_16to1_15_2.ClientboundPackets1_16.name
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
