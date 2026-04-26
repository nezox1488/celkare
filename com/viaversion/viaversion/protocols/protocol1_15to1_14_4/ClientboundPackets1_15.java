package com.viaversion.viaversion.protocols.protocol1_15to1_14_4;

// Декомпилировано с демаппингом из: com/viaversion/viaversion/protocols/protocol1_15to1_14_4/ClientboundPackets1_15.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public final enum ClientboundPackets1_15 extends java.lang.Enum implements com.viaversion.viaversion.api.protocol.packet.ClientboundPacketType {

    // ========== ПОЛЯ ==========
    public static final com.viaversion.viaversion.protocols.protocol1_15to1_14_4.ClientboundPackets1_15 SPAWN_ENTITY;
    public static final com.viaversion.viaversion.protocols.protocol1_15to1_14_4.ClientboundPackets1_15 SPAWN_EXPERIENCE_ORB;
    public static final com.viaversion.viaversion.protocols.protocol1_15to1_14_4.ClientboundPackets1_15 SPAWN_GLOBAL_ENTITY;
    public static final com.viaversion.viaversion.protocols.protocol1_15to1_14_4.ClientboundPackets1_15 SPAWN_MOB;
    public static final com.viaversion.viaversion.protocols.protocol1_15to1_14_4.ClientboundPackets1_15 SPAWN_PAINTING;
    public static final com.viaversion.viaversion.protocols.protocol1_15to1_14_4.ClientboundPackets1_15 SPAWN_PLAYER;
    public static final com.viaversion.viaversion.protocols.protocol1_15to1_14_4.ClientboundPackets1_15 ENTITY_ANIMATION;
    public static final com.viaversion.viaversion.protocols.protocol1_15to1_14_4.ClientboundPackets1_15 STATISTICS;
    public static final com.viaversion.viaversion.protocols.protocol1_15to1_14_4.ClientboundPackets1_15 ACKNOWLEDGE_PLAYER_DIGGING;
    public static final com.viaversion.viaversion.protocols.protocol1_15to1_14_4.ClientboundPackets1_15 BLOCK_BREAK_ANIMATION;
    public static final com.viaversion.viaversion.protocols.protocol1_15to1_14_4.ClientboundPackets1_15 BLOCK_ENTITY_DATA;
    public static final com.viaversion.viaversion.protocols.protocol1_15to1_14_4.ClientboundPackets1_15 BLOCK_ACTION;
    public static final com.viaversion.viaversion.protocols.protocol1_15to1_14_4.ClientboundPackets1_15 BLOCK_CHANGE;
    public static final com.viaversion.viaversion.protocols.protocol1_15to1_14_4.ClientboundPackets1_15 BOSSBAR;
    public static final com.viaversion.viaversion.protocols.protocol1_15to1_14_4.ClientboundPackets1_15 SERVER_DIFFICULTY;
    public static final com.viaversion.viaversion.protocols.protocol1_15to1_14_4.ClientboundPackets1_15 CHAT_MESSAGE;
    public static final com.viaversion.viaversion.protocols.protocol1_15to1_14_4.ClientboundPackets1_15 MULTI_BLOCK_CHANGE;
    public static final com.viaversion.viaversion.protocols.protocol1_15to1_14_4.ClientboundPackets1_15 TAB_COMPLETE;
    public static final com.viaversion.viaversion.protocols.protocol1_15to1_14_4.ClientboundPackets1_15 DECLARE_COMMANDS;
    public static final com.viaversion.viaversion.protocols.protocol1_15to1_14_4.ClientboundPackets1_15 WINDOW_CONFIRMATION;
    public static final com.viaversion.viaversion.protocols.protocol1_15to1_14_4.ClientboundPackets1_15 CLOSE_WINDOW;
    public static final com.viaversion.viaversion.protocols.protocol1_15to1_14_4.ClientboundPackets1_15 WINDOW_ITEMS;
    public static final com.viaversion.viaversion.protocols.protocol1_15to1_14_4.ClientboundPackets1_15 WINDOW_PROPERTY;
    public static final com.viaversion.viaversion.protocols.protocol1_15to1_14_4.ClientboundPackets1_15 SET_SLOT;
    public static final com.viaversion.viaversion.protocols.protocol1_15to1_14_4.ClientboundPackets1_15 COOLDOWN;
    public static final com.viaversion.viaversion.protocols.protocol1_15to1_14_4.ClientboundPackets1_15 PLUGIN_MESSAGE;
    public static final com.viaversion.viaversion.protocols.protocol1_15to1_14_4.ClientboundPackets1_15 NAMED_SOUND;
    public static final com.viaversion.viaversion.protocols.protocol1_15to1_14_4.ClientboundPackets1_15 DISCONNECT;
    public static final com.viaversion.viaversion.protocols.protocol1_15to1_14_4.ClientboundPackets1_15 ENTITY_STATUS;
    public static final com.viaversion.viaversion.protocols.protocol1_15to1_14_4.ClientboundPackets1_15 EXPLOSION;
    public static final com.viaversion.viaversion.protocols.protocol1_15to1_14_4.ClientboundPackets1_15 UNLOAD_CHUNK;
    public static final com.viaversion.viaversion.protocols.protocol1_15to1_14_4.ClientboundPackets1_15 GAME_EVENT;
    public static final com.viaversion.viaversion.protocols.protocol1_15to1_14_4.ClientboundPackets1_15 OPEN_HORSE_WINDOW;
    public static final com.viaversion.viaversion.protocols.protocol1_15to1_14_4.ClientboundPackets1_15 KEEP_ALIVE;
    public static final com.viaversion.viaversion.protocols.protocol1_15to1_14_4.ClientboundPackets1_15 CHUNK_DATA;
    public static final com.viaversion.viaversion.protocols.protocol1_15to1_14_4.ClientboundPackets1_15 EFFECT;
    public static final com.viaversion.viaversion.protocols.protocol1_15to1_14_4.ClientboundPackets1_15 SPAWN_PARTICLE;
    public static final com.viaversion.viaversion.protocols.protocol1_15to1_14_4.ClientboundPackets1_15 UPDATE_LIGHT;
    public static final com.viaversion.viaversion.protocols.protocol1_15to1_14_4.ClientboundPackets1_15 JOIN_GAME;
    public static final com.viaversion.viaversion.protocols.protocol1_15to1_14_4.ClientboundPackets1_15 MAP_DATA;
    public static final com.viaversion.viaversion.protocols.protocol1_15to1_14_4.ClientboundPackets1_15 TRADE_LIST;
    public static final com.viaversion.viaversion.protocols.protocol1_15to1_14_4.ClientboundPackets1_15 ENTITY_POSITION;
    public static final com.viaversion.viaversion.protocols.protocol1_15to1_14_4.ClientboundPackets1_15 ENTITY_POSITION_AND_ROTATION;
    public static final com.viaversion.viaversion.protocols.protocol1_15to1_14_4.ClientboundPackets1_15 ENTITY_ROTATION;
    public static final com.viaversion.viaversion.protocols.protocol1_15to1_14_4.ClientboundPackets1_15 ENTITY_MOVEMENT;
    public static final com.viaversion.viaversion.protocols.protocol1_15to1_14_4.ClientboundPackets1_15 VEHICLE_MOVE;
    public static final com.viaversion.viaversion.protocols.protocol1_15to1_14_4.ClientboundPackets1_15 OPEN_BOOK;
    public static final com.viaversion.viaversion.protocols.protocol1_15to1_14_4.ClientboundPackets1_15 OPEN_WINDOW;
    public static final com.viaversion.viaversion.protocols.protocol1_15to1_14_4.ClientboundPackets1_15 OPEN_SIGN_EDITOR;
    public static final com.viaversion.viaversion.protocols.protocol1_15to1_14_4.ClientboundPackets1_15 CRAFT_RECIPE_RESPONSE;
    public static final com.viaversion.viaversion.protocols.protocol1_15to1_14_4.ClientboundPackets1_15 PLAYER_ABILITIES;
    public static final com.viaversion.viaversion.protocols.protocol1_15to1_14_4.ClientboundPackets1_15 COMBAT_EVENT;
    public static final com.viaversion.viaversion.protocols.protocol1_15to1_14_4.ClientboundPackets1_15 PLAYER_INFO;
    public static final com.viaversion.viaversion.protocols.protocol1_15to1_14_4.ClientboundPackets1_15 FACE_PLAYER;
    public static final com.viaversion.viaversion.protocols.protocol1_15to1_14_4.ClientboundPackets1_15 PLAYER_POSITION;
    public static final com.viaversion.viaversion.protocols.protocol1_15to1_14_4.ClientboundPackets1_15 UNLOCK_RECIPES;
    public static final com.viaversion.viaversion.protocols.protocol1_15to1_14_4.ClientboundPackets1_15 DESTROY_ENTITIES;
    public static final com.viaversion.viaversion.protocols.protocol1_15to1_14_4.ClientboundPackets1_15 REMOVE_ENTITY_EFFECT;
    public static final com.viaversion.viaversion.protocols.protocol1_15to1_14_4.ClientboundPackets1_15 RESOURCE_PACK;
    public static final com.viaversion.viaversion.protocols.protocol1_15to1_14_4.ClientboundPackets1_15 RESPAWN;
    public static final com.viaversion.viaversion.protocols.protocol1_15to1_14_4.ClientboundPackets1_15 ENTITY_HEAD_LOOK;
    public static final com.viaversion.viaversion.protocols.protocol1_15to1_14_4.ClientboundPackets1_15 SELECT_ADVANCEMENTS_TAB;
    public static final com.viaversion.viaversion.protocols.protocol1_15to1_14_4.ClientboundPackets1_15 WORLD_BORDER;
    public static final com.viaversion.viaversion.protocols.protocol1_15to1_14_4.ClientboundPackets1_15 CAMERA;
    public static final com.viaversion.viaversion.protocols.protocol1_15to1_14_4.ClientboundPackets1_15 HELD_ITEM_CHANGE;
    public static final com.viaversion.viaversion.protocols.protocol1_15to1_14_4.ClientboundPackets1_15 UPDATE_VIEW_POSITION;
    public static final com.viaversion.viaversion.protocols.protocol1_15to1_14_4.ClientboundPackets1_15 UPDATE_VIEW_DISTANCE;
    public static final com.viaversion.viaversion.protocols.protocol1_15to1_14_4.ClientboundPackets1_15 DISPLAY_SCOREBOARD;
    public static final com.viaversion.viaversion.protocols.protocol1_15to1_14_4.ClientboundPackets1_15 ENTITY_METADATA;
    public static final com.viaversion.viaversion.protocols.protocol1_15to1_14_4.ClientboundPackets1_15 ATTACH_ENTITY;
    public static final com.viaversion.viaversion.protocols.protocol1_15to1_14_4.ClientboundPackets1_15 ENTITY_VELOCITY;
    public static final com.viaversion.viaversion.protocols.protocol1_15to1_14_4.ClientboundPackets1_15 ENTITY_EQUIPMENT;
    public static final com.viaversion.viaversion.protocols.protocol1_15to1_14_4.ClientboundPackets1_15 SET_EXPERIENCE;
    public static final com.viaversion.viaversion.protocols.protocol1_15to1_14_4.ClientboundPackets1_15 UPDATE_HEALTH;
    public static final com.viaversion.viaversion.protocols.protocol1_15to1_14_4.ClientboundPackets1_15 SCOREBOARD_OBJECTIVE;
    public static final com.viaversion.viaversion.protocols.protocol1_15to1_14_4.ClientboundPackets1_15 SET_PASSENGERS;
    public static final com.viaversion.viaversion.protocols.protocol1_15to1_14_4.ClientboundPackets1_15 TEAMS;
    public static final com.viaversion.viaversion.protocols.protocol1_15to1_14_4.ClientboundPackets1_15 UPDATE_SCORE;
    public static final com.viaversion.viaversion.protocols.protocol1_15to1_14_4.ClientboundPackets1_15 SPAWN_POSITION;
    public static final com.viaversion.viaversion.protocols.protocol1_15to1_14_4.ClientboundPackets1_15 TIME_UPDATE;
    public static final com.viaversion.viaversion.protocols.protocol1_15to1_14_4.ClientboundPackets1_15 TITLE;
    public static final com.viaversion.viaversion.protocols.protocol1_15to1_14_4.ClientboundPackets1_15 ENTITY_SOUND;
    public static final com.viaversion.viaversion.protocols.protocol1_15to1_14_4.ClientboundPackets1_15 SOUND;
    public static final com.viaversion.viaversion.protocols.protocol1_15to1_14_4.ClientboundPackets1_15 STOP_SOUND;
    public static final com.viaversion.viaversion.protocols.protocol1_15to1_14_4.ClientboundPackets1_15 TAB_LIST;
    public static final com.viaversion.viaversion.protocols.protocol1_15to1_14_4.ClientboundPackets1_15 NBT_QUERY;
    public static final com.viaversion.viaversion.protocols.protocol1_15to1_14_4.ClientboundPackets1_15 COLLECT_ITEM;
    public static final com.viaversion.viaversion.protocols.protocol1_15to1_14_4.ClientboundPackets1_15 ENTITY_TELEPORT;
    public static final com.viaversion.viaversion.protocols.protocol1_15to1_14_4.ClientboundPackets1_15 ADVANCEMENTS;
    public static final com.viaversion.viaversion.protocols.protocol1_15to1_14_4.ClientboundPackets1_15 ENTITY_PROPERTIES;
    public static final com.viaversion.viaversion.protocols.protocol1_15to1_14_4.ClientboundPackets1_15 ENTITY_EFFECT;
    public static final com.viaversion.viaversion.protocols.protocol1_15to1_14_4.ClientboundPackets1_15 DECLARE_RECIPES;
    public static final com.viaversion.viaversion.protocols.protocol1_15to1_14_4.ClientboundPackets1_15 TAGS;
    private static final com.viaversion.viaversion.protocols.protocol1_15to1_14_4.ClientboundPackets1_15[] $VALUES;

    // ========== МЕТОДЫ ==========

    public static com.viaversion.viaversion.protocols.protocol1_15to1_14_4.ClientboundPackets1_15[] values() {
        // Байткод инструкций: 4
        // Вызовы методов: [Lcom.viaversion.viaversion.protocols.protocol1_15to1_14_4.ClientboundPackets1_15;.clone
        // Доступ к полям: com.viaversion.viaversion.protocols.protocol1_15to1_14_4.ClientboundPackets1_15.$VALUES
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.viaversion.viaversion.protocols.protocol1_15to1_14_4.ClientboundPackets1_15 valueOf(java.lang.String arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: java.lang.Enum.valueOf
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private ClientboundPackets1_15(java.lang.String arg0, int arg1) {
        // Байткод инструкций: 5
        // Вызовы методов: java.lang.Enum.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int getId() {
        // Байткод инструкций: 3
        // Вызовы методов: com.viaversion.viaversion.protocols.protocol1_15to1_14_4.ClientboundPackets1_15.ordinal
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public java.lang.String getName() {
        // Байткод инструкций: 3
        // Вызовы методов: com.viaversion.viaversion.protocols.protocol1_15to1_14_4.ClientboundPackets1_15.name
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
