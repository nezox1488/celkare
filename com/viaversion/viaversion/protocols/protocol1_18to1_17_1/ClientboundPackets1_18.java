package com.viaversion.viaversion.protocols.protocol1_18to1_17_1;

// Декомпилировано с демаппингом из: com/viaversion/viaversion/protocols/protocol1_18to1_17_1/ClientboundPackets1_18.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public final enum ClientboundPackets1_18 extends java.lang.Enum implements com.viaversion.viaversion.api.protocol.packet.ClientboundPacketType {

    // ========== ПОЛЯ ==========
    public static final com.viaversion.viaversion.protocols.protocol1_18to1_17_1.ClientboundPackets1_18 SPAWN_ENTITY;
    public static final com.viaversion.viaversion.protocols.protocol1_18to1_17_1.ClientboundPackets1_18 SPAWN_EXPERIENCE_ORB;
    public static final com.viaversion.viaversion.protocols.protocol1_18to1_17_1.ClientboundPackets1_18 SPAWN_MOB;
    public static final com.viaversion.viaversion.protocols.protocol1_18to1_17_1.ClientboundPackets1_18 SPAWN_PAINTING;
    public static final com.viaversion.viaversion.protocols.protocol1_18to1_17_1.ClientboundPackets1_18 SPAWN_PLAYER;
    public static final com.viaversion.viaversion.protocols.protocol1_18to1_17_1.ClientboundPackets1_18 ADD_VIBRATION_SIGNAL;
    public static final com.viaversion.viaversion.protocols.protocol1_18to1_17_1.ClientboundPackets1_18 ENTITY_ANIMATION;
    public static final com.viaversion.viaversion.protocols.protocol1_18to1_17_1.ClientboundPackets1_18 STATISTICS;
    public static final com.viaversion.viaversion.protocols.protocol1_18to1_17_1.ClientboundPackets1_18 ACKNOWLEDGE_PLAYER_DIGGING;
    public static final com.viaversion.viaversion.protocols.protocol1_18to1_17_1.ClientboundPackets1_18 BLOCK_BREAK_ANIMATION;
    public static final com.viaversion.viaversion.protocols.protocol1_18to1_17_1.ClientboundPackets1_18 BLOCK_ENTITY_DATA;
    public static final com.viaversion.viaversion.protocols.protocol1_18to1_17_1.ClientboundPackets1_18 BLOCK_ACTION;
    public static final com.viaversion.viaversion.protocols.protocol1_18to1_17_1.ClientboundPackets1_18 BLOCK_CHANGE;
    public static final com.viaversion.viaversion.protocols.protocol1_18to1_17_1.ClientboundPackets1_18 BOSSBAR;
    public static final com.viaversion.viaversion.protocols.protocol1_18to1_17_1.ClientboundPackets1_18 SERVER_DIFFICULTY;
    public static final com.viaversion.viaversion.protocols.protocol1_18to1_17_1.ClientboundPackets1_18 CHAT_MESSAGE;
    public static final com.viaversion.viaversion.protocols.protocol1_18to1_17_1.ClientboundPackets1_18 CLEAR_TITLES;
    public static final com.viaversion.viaversion.protocols.protocol1_18to1_17_1.ClientboundPackets1_18 TAB_COMPLETE;
    public static final com.viaversion.viaversion.protocols.protocol1_18to1_17_1.ClientboundPackets1_18 DECLARE_COMMANDS;
    public static final com.viaversion.viaversion.protocols.protocol1_18to1_17_1.ClientboundPackets1_18 CLOSE_WINDOW;
    public static final com.viaversion.viaversion.protocols.protocol1_18to1_17_1.ClientboundPackets1_18 WINDOW_ITEMS;
    public static final com.viaversion.viaversion.protocols.protocol1_18to1_17_1.ClientboundPackets1_18 WINDOW_PROPERTY;
    public static final com.viaversion.viaversion.protocols.protocol1_18to1_17_1.ClientboundPackets1_18 SET_SLOT;
    public static final com.viaversion.viaversion.protocols.protocol1_18to1_17_1.ClientboundPackets1_18 COOLDOWN;
    public static final com.viaversion.viaversion.protocols.protocol1_18to1_17_1.ClientboundPackets1_18 PLUGIN_MESSAGE;
    public static final com.viaversion.viaversion.protocols.protocol1_18to1_17_1.ClientboundPackets1_18 NAMED_SOUND;
    public static final com.viaversion.viaversion.protocols.protocol1_18to1_17_1.ClientboundPackets1_18 DISCONNECT;
    public static final com.viaversion.viaversion.protocols.protocol1_18to1_17_1.ClientboundPackets1_18 ENTITY_STATUS;
    public static final com.viaversion.viaversion.protocols.protocol1_18to1_17_1.ClientboundPackets1_18 EXPLOSION;
    public static final com.viaversion.viaversion.protocols.protocol1_18to1_17_1.ClientboundPackets1_18 UNLOAD_CHUNK;
    public static final com.viaversion.viaversion.protocols.protocol1_18to1_17_1.ClientboundPackets1_18 GAME_EVENT;
    public static final com.viaversion.viaversion.protocols.protocol1_18to1_17_1.ClientboundPackets1_18 OPEN_HORSE_WINDOW;
    public static final com.viaversion.viaversion.protocols.protocol1_18to1_17_1.ClientboundPackets1_18 WORLD_BORDER_INIT;
    public static final com.viaversion.viaversion.protocols.protocol1_18to1_17_1.ClientboundPackets1_18 KEEP_ALIVE;
    public static final com.viaversion.viaversion.protocols.protocol1_18to1_17_1.ClientboundPackets1_18 CHUNK_DATA;
    public static final com.viaversion.viaversion.protocols.protocol1_18to1_17_1.ClientboundPackets1_18 EFFECT;
    public static final com.viaversion.viaversion.protocols.protocol1_18to1_17_1.ClientboundPackets1_18 SPAWN_PARTICLE;
    public static final com.viaversion.viaversion.protocols.protocol1_18to1_17_1.ClientboundPackets1_18 UPDATE_LIGHT;
    public static final com.viaversion.viaversion.protocols.protocol1_18to1_17_1.ClientboundPackets1_18 JOIN_GAME;
    public static final com.viaversion.viaversion.protocols.protocol1_18to1_17_1.ClientboundPackets1_18 MAP_DATA;
    public static final com.viaversion.viaversion.protocols.protocol1_18to1_17_1.ClientboundPackets1_18 TRADE_LIST;
    public static final com.viaversion.viaversion.protocols.protocol1_18to1_17_1.ClientboundPackets1_18 ENTITY_POSITION;
    public static final com.viaversion.viaversion.protocols.protocol1_18to1_17_1.ClientboundPackets1_18 ENTITY_POSITION_AND_ROTATION;
    public static final com.viaversion.viaversion.protocols.protocol1_18to1_17_1.ClientboundPackets1_18 ENTITY_ROTATION;
    public static final com.viaversion.viaversion.protocols.protocol1_18to1_17_1.ClientboundPackets1_18 VEHICLE_MOVE;
    public static final com.viaversion.viaversion.protocols.protocol1_18to1_17_1.ClientboundPackets1_18 OPEN_BOOK;
    public static final com.viaversion.viaversion.protocols.protocol1_18to1_17_1.ClientboundPackets1_18 OPEN_WINDOW;
    public static final com.viaversion.viaversion.protocols.protocol1_18to1_17_1.ClientboundPackets1_18 OPEN_SIGN_EDITOR;
    public static final com.viaversion.viaversion.protocols.protocol1_18to1_17_1.ClientboundPackets1_18 PING;
    public static final com.viaversion.viaversion.protocols.protocol1_18to1_17_1.ClientboundPackets1_18 CRAFT_RECIPE_RESPONSE;
    public static final com.viaversion.viaversion.protocols.protocol1_18to1_17_1.ClientboundPackets1_18 PLAYER_ABILITIES;
    public static final com.viaversion.viaversion.protocols.protocol1_18to1_17_1.ClientboundPackets1_18 COMBAT_END;
    public static final com.viaversion.viaversion.protocols.protocol1_18to1_17_1.ClientboundPackets1_18 COMBAT_ENTER;
    public static final com.viaversion.viaversion.protocols.protocol1_18to1_17_1.ClientboundPackets1_18 COMBAT_KILL;
    public static final com.viaversion.viaversion.protocols.protocol1_18to1_17_1.ClientboundPackets1_18 PLAYER_INFO;
    public static final com.viaversion.viaversion.protocols.protocol1_18to1_17_1.ClientboundPackets1_18 FACE_PLAYER;
    public static final com.viaversion.viaversion.protocols.protocol1_18to1_17_1.ClientboundPackets1_18 PLAYER_POSITION;
    public static final com.viaversion.viaversion.protocols.protocol1_18to1_17_1.ClientboundPackets1_18 UNLOCK_RECIPES;
    public static final com.viaversion.viaversion.protocols.protocol1_18to1_17_1.ClientboundPackets1_18 REMOVE_ENTITIES;
    public static final com.viaversion.viaversion.protocols.protocol1_18to1_17_1.ClientboundPackets1_18 REMOVE_ENTITY_EFFECT;
    public static final com.viaversion.viaversion.protocols.protocol1_18to1_17_1.ClientboundPackets1_18 RESOURCE_PACK;
    public static final com.viaversion.viaversion.protocols.protocol1_18to1_17_1.ClientboundPackets1_18 RESPAWN;
    public static final com.viaversion.viaversion.protocols.protocol1_18to1_17_1.ClientboundPackets1_18 ENTITY_HEAD_LOOK;
    public static final com.viaversion.viaversion.protocols.protocol1_18to1_17_1.ClientboundPackets1_18 MULTI_BLOCK_CHANGE;
    public static final com.viaversion.viaversion.protocols.protocol1_18to1_17_1.ClientboundPackets1_18 SELECT_ADVANCEMENTS_TAB;
    public static final com.viaversion.viaversion.protocols.protocol1_18to1_17_1.ClientboundPackets1_18 ACTIONBAR;
    public static final com.viaversion.viaversion.protocols.protocol1_18to1_17_1.ClientboundPackets1_18 WORLD_BORDER_CENTER;
    public static final com.viaversion.viaversion.protocols.protocol1_18to1_17_1.ClientboundPackets1_18 WORLD_BORDER_LERP_SIZE;
    public static final com.viaversion.viaversion.protocols.protocol1_18to1_17_1.ClientboundPackets1_18 WORLD_BORDER_SIZE;
    public static final com.viaversion.viaversion.protocols.protocol1_18to1_17_1.ClientboundPackets1_18 WORLD_BORDER_WARNING_DELAY;
    public static final com.viaversion.viaversion.protocols.protocol1_18to1_17_1.ClientboundPackets1_18 WORLD_BORDER_WARNING_DISTANCE;
    public static final com.viaversion.viaversion.protocols.protocol1_18to1_17_1.ClientboundPackets1_18 CAMERA;
    public static final com.viaversion.viaversion.protocols.protocol1_18to1_17_1.ClientboundPackets1_18 HELD_ITEM_CHANGE;
    public static final com.viaversion.viaversion.protocols.protocol1_18to1_17_1.ClientboundPackets1_18 UPDATE_VIEW_POSITION;
    public static final com.viaversion.viaversion.protocols.protocol1_18to1_17_1.ClientboundPackets1_18 UPDATE_VIEW_DISTANCE;
    public static final com.viaversion.viaversion.protocols.protocol1_18to1_17_1.ClientboundPackets1_18 SPAWN_POSITION;
    public static final com.viaversion.viaversion.protocols.protocol1_18to1_17_1.ClientboundPackets1_18 DISPLAY_SCOREBOARD;
    public static final com.viaversion.viaversion.protocols.protocol1_18to1_17_1.ClientboundPackets1_18 ENTITY_METADATA;
    public static final com.viaversion.viaversion.protocols.protocol1_18to1_17_1.ClientboundPackets1_18 ATTACH_ENTITY;
    public static final com.viaversion.viaversion.protocols.protocol1_18to1_17_1.ClientboundPackets1_18 ENTITY_VELOCITY;
    public static final com.viaversion.viaversion.protocols.protocol1_18to1_17_1.ClientboundPackets1_18 ENTITY_EQUIPMENT;
    public static final com.viaversion.viaversion.protocols.protocol1_18to1_17_1.ClientboundPackets1_18 SET_EXPERIENCE;
    public static final com.viaversion.viaversion.protocols.protocol1_18to1_17_1.ClientboundPackets1_18 UPDATE_HEALTH;
    public static final com.viaversion.viaversion.protocols.protocol1_18to1_17_1.ClientboundPackets1_18 SCOREBOARD_OBJECTIVE;
    public static final com.viaversion.viaversion.protocols.protocol1_18to1_17_1.ClientboundPackets1_18 SET_PASSENGERS;
    public static final com.viaversion.viaversion.protocols.protocol1_18to1_17_1.ClientboundPackets1_18 TEAMS;
    public static final com.viaversion.viaversion.protocols.protocol1_18to1_17_1.ClientboundPackets1_18 UPDATE_SCORE;
    public static final com.viaversion.viaversion.protocols.protocol1_18to1_17_1.ClientboundPackets1_18 SET_SIMULATION_DISTANCE;
    public static final com.viaversion.viaversion.protocols.protocol1_18to1_17_1.ClientboundPackets1_18 TITLE_SUBTITLE;
    public static final com.viaversion.viaversion.protocols.protocol1_18to1_17_1.ClientboundPackets1_18 TIME_UPDATE;
    public static final com.viaversion.viaversion.protocols.protocol1_18to1_17_1.ClientboundPackets1_18 TITLE_TEXT;
    public static final com.viaversion.viaversion.protocols.protocol1_18to1_17_1.ClientboundPackets1_18 TITLE_TIMES;
    public static final com.viaversion.viaversion.protocols.protocol1_18to1_17_1.ClientboundPackets1_18 ENTITY_SOUND;
    public static final com.viaversion.viaversion.protocols.protocol1_18to1_17_1.ClientboundPackets1_18 SOUND;
    public static final com.viaversion.viaversion.protocols.protocol1_18to1_17_1.ClientboundPackets1_18 STOP_SOUND;
    public static final com.viaversion.viaversion.protocols.protocol1_18to1_17_1.ClientboundPackets1_18 TAB_LIST;
    public static final com.viaversion.viaversion.protocols.protocol1_18to1_17_1.ClientboundPackets1_18 NBT_QUERY;
    public static final com.viaversion.viaversion.protocols.protocol1_18to1_17_1.ClientboundPackets1_18 COLLECT_ITEM;
    public static final com.viaversion.viaversion.protocols.protocol1_18to1_17_1.ClientboundPackets1_18 ENTITY_TELEPORT;
    public static final com.viaversion.viaversion.protocols.protocol1_18to1_17_1.ClientboundPackets1_18 ADVANCEMENTS;
    public static final com.viaversion.viaversion.protocols.protocol1_18to1_17_1.ClientboundPackets1_18 ENTITY_PROPERTIES;
    public static final com.viaversion.viaversion.protocols.protocol1_18to1_17_1.ClientboundPackets1_18 ENTITY_EFFECT;
    public static final com.viaversion.viaversion.protocols.protocol1_18to1_17_1.ClientboundPackets1_18 DECLARE_RECIPES;
    public static final com.viaversion.viaversion.protocols.protocol1_18to1_17_1.ClientboundPackets1_18 TAGS;
    private static final com.viaversion.viaversion.protocols.protocol1_18to1_17_1.ClientboundPackets1_18[] $VALUES;

    // ========== МЕТОДЫ ==========

    public static com.viaversion.viaversion.protocols.protocol1_18to1_17_1.ClientboundPackets1_18[] values() {
        // Байткод инструкций: 4
        // Вызовы методов: [Lcom.viaversion.viaversion.protocols.protocol1_18to1_17_1.ClientboundPackets1_18;.clone
        // Доступ к полям: com.viaversion.viaversion.protocols.protocol1_18to1_17_1.ClientboundPackets1_18.$VALUES
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.viaversion.viaversion.protocols.protocol1_18to1_17_1.ClientboundPackets1_18 valueOf(java.lang.String arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: java.lang.Enum.valueOf
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private ClientboundPackets1_18(java.lang.String arg0, int arg1) {
        // Байткод инструкций: 5
        // Вызовы методов: java.lang.Enum.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int getId() {
        // Байткод инструкций: 3
        // Вызовы методов: com.viaversion.viaversion.protocols.protocol1_18to1_17_1.ClientboundPackets1_18.ordinal
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public java.lang.String getName() {
        // Байткод инструкций: 3
        // Вызовы методов: com.viaversion.viaversion.protocols.protocol1_18to1_17_1.ClientboundPackets1_18.name
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
