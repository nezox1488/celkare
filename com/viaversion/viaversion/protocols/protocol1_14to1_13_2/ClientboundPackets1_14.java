package com.viaversion.viaversion.protocols.protocol1_14to1_13_2;

// Декомпилировано с демаппингом из: com/viaversion/viaversion/protocols/protocol1_14to1_13_2/ClientboundPackets1_14.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public final enum ClientboundPackets1_14 extends java.lang.Enum implements com.viaversion.viaversion.api.protocol.packet.ClientboundPacketType {

    // ========== ПОЛЯ ==========
    public static final com.viaversion.viaversion.protocols.protocol1_14to1_13_2.ClientboundPackets1_14 SPAWN_ENTITY;
    public static final com.viaversion.viaversion.protocols.protocol1_14to1_13_2.ClientboundPackets1_14 SPAWN_EXPERIENCE_ORB;
    public static final com.viaversion.viaversion.protocols.protocol1_14to1_13_2.ClientboundPackets1_14 SPAWN_GLOBAL_ENTITY;
    public static final com.viaversion.viaversion.protocols.protocol1_14to1_13_2.ClientboundPackets1_14 SPAWN_MOB;
    public static final com.viaversion.viaversion.protocols.protocol1_14to1_13_2.ClientboundPackets1_14 SPAWN_PAINTING;
    public static final com.viaversion.viaversion.protocols.protocol1_14to1_13_2.ClientboundPackets1_14 SPAWN_PLAYER;
    public static final com.viaversion.viaversion.protocols.protocol1_14to1_13_2.ClientboundPackets1_14 ENTITY_ANIMATION;
    public static final com.viaversion.viaversion.protocols.protocol1_14to1_13_2.ClientboundPackets1_14 STATISTICS;
    public static final com.viaversion.viaversion.protocols.protocol1_14to1_13_2.ClientboundPackets1_14 BLOCK_BREAK_ANIMATION;
    public static final com.viaversion.viaversion.protocols.protocol1_14to1_13_2.ClientboundPackets1_14 BLOCK_ENTITY_DATA;
    public static final com.viaversion.viaversion.protocols.protocol1_14to1_13_2.ClientboundPackets1_14 BLOCK_ACTION;
    public static final com.viaversion.viaversion.protocols.protocol1_14to1_13_2.ClientboundPackets1_14 BLOCK_CHANGE;
    public static final com.viaversion.viaversion.protocols.protocol1_14to1_13_2.ClientboundPackets1_14 BOSSBAR;
    public static final com.viaversion.viaversion.protocols.protocol1_14to1_13_2.ClientboundPackets1_14 SERVER_DIFFICULTY;
    public static final com.viaversion.viaversion.protocols.protocol1_14to1_13_2.ClientboundPackets1_14 CHAT_MESSAGE;
    public static final com.viaversion.viaversion.protocols.protocol1_14to1_13_2.ClientboundPackets1_14 MULTI_BLOCK_CHANGE;
    public static final com.viaversion.viaversion.protocols.protocol1_14to1_13_2.ClientboundPackets1_14 TAB_COMPLETE;
    public static final com.viaversion.viaversion.protocols.protocol1_14to1_13_2.ClientboundPackets1_14 DECLARE_COMMANDS;
    public static final com.viaversion.viaversion.protocols.protocol1_14to1_13_2.ClientboundPackets1_14 WINDOW_CONFIRMATION;
    public static final com.viaversion.viaversion.protocols.protocol1_14to1_13_2.ClientboundPackets1_14 CLOSE_WINDOW;
    public static final com.viaversion.viaversion.protocols.protocol1_14to1_13_2.ClientboundPackets1_14 WINDOW_ITEMS;
    public static final com.viaversion.viaversion.protocols.protocol1_14to1_13_2.ClientboundPackets1_14 WINDOW_PROPERTY;
    public static final com.viaversion.viaversion.protocols.protocol1_14to1_13_2.ClientboundPackets1_14 SET_SLOT;
    public static final com.viaversion.viaversion.protocols.protocol1_14to1_13_2.ClientboundPackets1_14 COOLDOWN;
    public static final com.viaversion.viaversion.protocols.protocol1_14to1_13_2.ClientboundPackets1_14 PLUGIN_MESSAGE;
    public static final com.viaversion.viaversion.protocols.protocol1_14to1_13_2.ClientboundPackets1_14 NAMED_SOUND;
    public static final com.viaversion.viaversion.protocols.protocol1_14to1_13_2.ClientboundPackets1_14 DISCONNECT;
    public static final com.viaversion.viaversion.protocols.protocol1_14to1_13_2.ClientboundPackets1_14 ENTITY_STATUS;
    public static final com.viaversion.viaversion.protocols.protocol1_14to1_13_2.ClientboundPackets1_14 EXPLOSION;
    public static final com.viaversion.viaversion.protocols.protocol1_14to1_13_2.ClientboundPackets1_14 UNLOAD_CHUNK;
    public static final com.viaversion.viaversion.protocols.protocol1_14to1_13_2.ClientboundPackets1_14 GAME_EVENT;
    public static final com.viaversion.viaversion.protocols.protocol1_14to1_13_2.ClientboundPackets1_14 OPEN_HORSE_WINDOW;
    public static final com.viaversion.viaversion.protocols.protocol1_14to1_13_2.ClientboundPackets1_14 KEEP_ALIVE;
    public static final com.viaversion.viaversion.protocols.protocol1_14to1_13_2.ClientboundPackets1_14 CHUNK_DATA;
    public static final com.viaversion.viaversion.protocols.protocol1_14to1_13_2.ClientboundPackets1_14 EFFECT;
    public static final com.viaversion.viaversion.protocols.protocol1_14to1_13_2.ClientboundPackets1_14 SPAWN_PARTICLE;
    public static final com.viaversion.viaversion.protocols.protocol1_14to1_13_2.ClientboundPackets1_14 UPDATE_LIGHT;
    public static final com.viaversion.viaversion.protocols.protocol1_14to1_13_2.ClientboundPackets1_14 JOIN_GAME;
    public static final com.viaversion.viaversion.protocols.protocol1_14to1_13_2.ClientboundPackets1_14 MAP_DATA;
    public static final com.viaversion.viaversion.protocols.protocol1_14to1_13_2.ClientboundPackets1_14 TRADE_LIST;
    public static final com.viaversion.viaversion.protocols.protocol1_14to1_13_2.ClientboundPackets1_14 ENTITY_POSITION;
    public static final com.viaversion.viaversion.protocols.protocol1_14to1_13_2.ClientboundPackets1_14 ENTITY_POSITION_AND_ROTATION;
    public static final com.viaversion.viaversion.protocols.protocol1_14to1_13_2.ClientboundPackets1_14 ENTITY_ROTATION;
    public static final com.viaversion.viaversion.protocols.protocol1_14to1_13_2.ClientboundPackets1_14 ENTITY_MOVEMENT;
    public static final com.viaversion.viaversion.protocols.protocol1_14to1_13_2.ClientboundPackets1_14 VEHICLE_MOVE;
    public static final com.viaversion.viaversion.protocols.protocol1_14to1_13_2.ClientboundPackets1_14 OPEN_BOOK;
    public static final com.viaversion.viaversion.protocols.protocol1_14to1_13_2.ClientboundPackets1_14 OPEN_WINDOW;
    public static final com.viaversion.viaversion.protocols.protocol1_14to1_13_2.ClientboundPackets1_14 OPEN_SIGN_EDITOR;
    public static final com.viaversion.viaversion.protocols.protocol1_14to1_13_2.ClientboundPackets1_14 CRAFT_RECIPE_RESPONSE;
    public static final com.viaversion.viaversion.protocols.protocol1_14to1_13_2.ClientboundPackets1_14 PLAYER_ABILITIES;
    public static final com.viaversion.viaversion.protocols.protocol1_14to1_13_2.ClientboundPackets1_14 COMBAT_EVENT;
    public static final com.viaversion.viaversion.protocols.protocol1_14to1_13_2.ClientboundPackets1_14 PLAYER_INFO;
    public static final com.viaversion.viaversion.protocols.protocol1_14to1_13_2.ClientboundPackets1_14 FACE_PLAYER;
    public static final com.viaversion.viaversion.protocols.protocol1_14to1_13_2.ClientboundPackets1_14 PLAYER_POSITION;
    public static final com.viaversion.viaversion.protocols.protocol1_14to1_13_2.ClientboundPackets1_14 UNLOCK_RECIPES;
    public static final com.viaversion.viaversion.protocols.protocol1_14to1_13_2.ClientboundPackets1_14 DESTROY_ENTITIES;
    public static final com.viaversion.viaversion.protocols.protocol1_14to1_13_2.ClientboundPackets1_14 REMOVE_ENTITY_EFFECT;
    public static final com.viaversion.viaversion.protocols.protocol1_14to1_13_2.ClientboundPackets1_14 RESOURCE_PACK;
    public static final com.viaversion.viaversion.protocols.protocol1_14to1_13_2.ClientboundPackets1_14 RESPAWN;
    public static final com.viaversion.viaversion.protocols.protocol1_14to1_13_2.ClientboundPackets1_14 ENTITY_HEAD_LOOK;
    public static final com.viaversion.viaversion.protocols.protocol1_14to1_13_2.ClientboundPackets1_14 SELECT_ADVANCEMENTS_TAB;
    public static final com.viaversion.viaversion.protocols.protocol1_14to1_13_2.ClientboundPackets1_14 WORLD_BORDER;
    public static final com.viaversion.viaversion.protocols.protocol1_14to1_13_2.ClientboundPackets1_14 CAMERA;
    public static final com.viaversion.viaversion.protocols.protocol1_14to1_13_2.ClientboundPackets1_14 HELD_ITEM_CHANGE;
    public static final com.viaversion.viaversion.protocols.protocol1_14to1_13_2.ClientboundPackets1_14 UPDATE_VIEW_POSITION;
    public static final com.viaversion.viaversion.protocols.protocol1_14to1_13_2.ClientboundPackets1_14 UPDATE_VIEW_DISTANCE;
    public static final com.viaversion.viaversion.protocols.protocol1_14to1_13_2.ClientboundPackets1_14 DISPLAY_SCOREBOARD;
    public static final com.viaversion.viaversion.protocols.protocol1_14to1_13_2.ClientboundPackets1_14 ENTITY_METADATA;
    public static final com.viaversion.viaversion.protocols.protocol1_14to1_13_2.ClientboundPackets1_14 ATTACH_ENTITY;
    public static final com.viaversion.viaversion.protocols.protocol1_14to1_13_2.ClientboundPackets1_14 ENTITY_VELOCITY;
    public static final com.viaversion.viaversion.protocols.protocol1_14to1_13_2.ClientboundPackets1_14 ENTITY_EQUIPMENT;
    public static final com.viaversion.viaversion.protocols.protocol1_14to1_13_2.ClientboundPackets1_14 SET_EXPERIENCE;
    public static final com.viaversion.viaversion.protocols.protocol1_14to1_13_2.ClientboundPackets1_14 UPDATE_HEALTH;
    public static final com.viaversion.viaversion.protocols.protocol1_14to1_13_2.ClientboundPackets1_14 SCOREBOARD_OBJECTIVE;
    public static final com.viaversion.viaversion.protocols.protocol1_14to1_13_2.ClientboundPackets1_14 SET_PASSENGERS;
    public static final com.viaversion.viaversion.protocols.protocol1_14to1_13_2.ClientboundPackets1_14 TEAMS;
    public static final com.viaversion.viaversion.protocols.protocol1_14to1_13_2.ClientboundPackets1_14 UPDATE_SCORE;
    public static final com.viaversion.viaversion.protocols.protocol1_14to1_13_2.ClientboundPackets1_14 SPAWN_POSITION;
    public static final com.viaversion.viaversion.protocols.protocol1_14to1_13_2.ClientboundPackets1_14 TIME_UPDATE;
    public static final com.viaversion.viaversion.protocols.protocol1_14to1_13_2.ClientboundPackets1_14 TITLE;
    public static final com.viaversion.viaversion.protocols.protocol1_14to1_13_2.ClientboundPackets1_14 ENTITY_SOUND;
    public static final com.viaversion.viaversion.protocols.protocol1_14to1_13_2.ClientboundPackets1_14 SOUND;
    public static final com.viaversion.viaversion.protocols.protocol1_14to1_13_2.ClientboundPackets1_14 STOP_SOUND;
    public static final com.viaversion.viaversion.protocols.protocol1_14to1_13_2.ClientboundPackets1_14 TAB_LIST;
    public static final com.viaversion.viaversion.protocols.protocol1_14to1_13_2.ClientboundPackets1_14 NBT_QUERY;
    public static final com.viaversion.viaversion.protocols.protocol1_14to1_13_2.ClientboundPackets1_14 COLLECT_ITEM;
    public static final com.viaversion.viaversion.protocols.protocol1_14to1_13_2.ClientboundPackets1_14 ENTITY_TELEPORT;
    public static final com.viaversion.viaversion.protocols.protocol1_14to1_13_2.ClientboundPackets1_14 ADVANCEMENTS;
    public static final com.viaversion.viaversion.protocols.protocol1_14to1_13_2.ClientboundPackets1_14 ENTITY_PROPERTIES;
    public static final com.viaversion.viaversion.protocols.protocol1_14to1_13_2.ClientboundPackets1_14 ENTITY_EFFECT;
    public static final com.viaversion.viaversion.protocols.protocol1_14to1_13_2.ClientboundPackets1_14 DECLARE_RECIPES;
    public static final com.viaversion.viaversion.protocols.protocol1_14to1_13_2.ClientboundPackets1_14 TAGS;
    public static final com.viaversion.viaversion.protocols.protocol1_14to1_13_2.ClientboundPackets1_14 ACKNOWLEDGE_PLAYER_DIGGING;
    private static final com.viaversion.viaversion.protocols.protocol1_14to1_13_2.ClientboundPackets1_14[] $VALUES;

    // ========== МЕТОДЫ ==========

    public static com.viaversion.viaversion.protocols.protocol1_14to1_13_2.ClientboundPackets1_14[] values() {
        // Байткод инструкций: 4
        // Вызовы методов: [Lcom.viaversion.viaversion.protocols.protocol1_14to1_13_2.ClientboundPackets1_14;.clone
        // Доступ к полям: com.viaversion.viaversion.protocols.protocol1_14to1_13_2.ClientboundPackets1_14.$VALUES
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.viaversion.viaversion.protocols.protocol1_14to1_13_2.ClientboundPackets1_14 valueOf(java.lang.String arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: java.lang.Enum.valueOf
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private ClientboundPackets1_14(java.lang.String arg0, int arg1) {
        // Байткод инструкций: 5
        // Вызовы методов: java.lang.Enum.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int getId() {
        // Байткод инструкций: 3
        // Вызовы методов: com.viaversion.viaversion.protocols.protocol1_14to1_13_2.ClientboundPackets1_14.ordinal
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public java.lang.String getName() {
        // Байткод инструкций: 3
        // Вызовы методов: com.viaversion.viaversion.protocols.protocol1_14to1_13_2.ClientboundPackets1_14.name
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
