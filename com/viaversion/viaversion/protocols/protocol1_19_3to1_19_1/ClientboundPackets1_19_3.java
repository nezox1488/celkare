package com.viaversion.viaversion.protocols.protocol1_19_3to1_19_1;

// Декомпилировано с демаппингом из: com/viaversion/viaversion/protocols/protocol1_19_3to1_19_1/ClientboundPackets1_19_3.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public final enum ClientboundPackets1_19_3 extends java.lang.Enum implements com.viaversion.viaversion.api.protocol.packet.ClientboundPacketType {

    // ========== ПОЛЯ ==========
    public static final com.viaversion.viaversion.protocols.protocol1_19_3to1_19_1.ClientboundPackets1_19_3 SPAWN_ENTITY;
    public static final com.viaversion.viaversion.protocols.protocol1_19_3to1_19_1.ClientboundPackets1_19_3 SPAWN_EXPERIENCE_ORB;
    public static final com.viaversion.viaversion.protocols.protocol1_19_3to1_19_1.ClientboundPackets1_19_3 SPAWN_PLAYER;
    public static final com.viaversion.viaversion.protocols.protocol1_19_3to1_19_1.ClientboundPackets1_19_3 ENTITY_ANIMATION;
    public static final com.viaversion.viaversion.protocols.protocol1_19_3to1_19_1.ClientboundPackets1_19_3 STATISTICS;
    public static final com.viaversion.viaversion.protocols.protocol1_19_3to1_19_1.ClientboundPackets1_19_3 BLOCK_CHANGED_ACK;
    public static final com.viaversion.viaversion.protocols.protocol1_19_3to1_19_1.ClientboundPackets1_19_3 BLOCK_BREAK_ANIMATION;
    public static final com.viaversion.viaversion.protocols.protocol1_19_3to1_19_1.ClientboundPackets1_19_3 BLOCK_ENTITY_DATA;
    public static final com.viaversion.viaversion.protocols.protocol1_19_3to1_19_1.ClientboundPackets1_19_3 BLOCK_ACTION;
    public static final com.viaversion.viaversion.protocols.protocol1_19_3to1_19_1.ClientboundPackets1_19_3 BLOCK_CHANGE;
    public static final com.viaversion.viaversion.protocols.protocol1_19_3to1_19_1.ClientboundPackets1_19_3 BOSSBAR;
    public static final com.viaversion.viaversion.protocols.protocol1_19_3to1_19_1.ClientboundPackets1_19_3 SERVER_DIFFICULTY;
    public static final com.viaversion.viaversion.protocols.protocol1_19_3to1_19_1.ClientboundPackets1_19_3 CLEAR_TITLES;
    public static final com.viaversion.viaversion.protocols.protocol1_19_3to1_19_1.ClientboundPackets1_19_3 TAB_COMPLETE;
    public static final com.viaversion.viaversion.protocols.protocol1_19_3to1_19_1.ClientboundPackets1_19_3 DECLARE_COMMANDS;
    public static final com.viaversion.viaversion.protocols.protocol1_19_3to1_19_1.ClientboundPackets1_19_3 CLOSE_WINDOW;
    public static final com.viaversion.viaversion.protocols.protocol1_19_3to1_19_1.ClientboundPackets1_19_3 WINDOW_ITEMS;
    public static final com.viaversion.viaversion.protocols.protocol1_19_3to1_19_1.ClientboundPackets1_19_3 WINDOW_PROPERTY;
    public static final com.viaversion.viaversion.protocols.protocol1_19_3to1_19_1.ClientboundPackets1_19_3 SET_SLOT;
    public static final com.viaversion.viaversion.protocols.protocol1_19_3to1_19_1.ClientboundPackets1_19_3 COOLDOWN;
    public static final com.viaversion.viaversion.protocols.protocol1_19_3to1_19_1.ClientboundPackets1_19_3 CUSTOM_CHAT_COMPLETIONS;
    public static final com.viaversion.viaversion.protocols.protocol1_19_3to1_19_1.ClientboundPackets1_19_3 PLUGIN_MESSAGE;
    public static final com.viaversion.viaversion.protocols.protocol1_19_3to1_19_1.ClientboundPackets1_19_3 DELETE_CHAT_MESSAGE;
    public static final com.viaversion.viaversion.protocols.protocol1_19_3to1_19_1.ClientboundPackets1_19_3 DISCONNECT;
    public static final com.viaversion.viaversion.protocols.protocol1_19_3to1_19_1.ClientboundPackets1_19_3 DISGUISED_CHAT;
    public static final com.viaversion.viaversion.protocols.protocol1_19_3to1_19_1.ClientboundPackets1_19_3 ENTITY_STATUS;
    public static final com.viaversion.viaversion.protocols.protocol1_19_3to1_19_1.ClientboundPackets1_19_3 EXPLOSION;
    public static final com.viaversion.viaversion.protocols.protocol1_19_3to1_19_1.ClientboundPackets1_19_3 UNLOAD_CHUNK;
    public static final com.viaversion.viaversion.protocols.protocol1_19_3to1_19_1.ClientboundPackets1_19_3 GAME_EVENT;
    public static final com.viaversion.viaversion.protocols.protocol1_19_3to1_19_1.ClientboundPackets1_19_3 OPEN_HORSE_WINDOW;
    public static final com.viaversion.viaversion.protocols.protocol1_19_3to1_19_1.ClientboundPackets1_19_3 WORLD_BORDER_INIT;
    public static final com.viaversion.viaversion.protocols.protocol1_19_3to1_19_1.ClientboundPackets1_19_3 KEEP_ALIVE;
    public static final com.viaversion.viaversion.protocols.protocol1_19_3to1_19_1.ClientboundPackets1_19_3 CHUNK_DATA;
    public static final com.viaversion.viaversion.protocols.protocol1_19_3to1_19_1.ClientboundPackets1_19_3 EFFECT;
    public static final com.viaversion.viaversion.protocols.protocol1_19_3to1_19_1.ClientboundPackets1_19_3 SPAWN_PARTICLE;
    public static final com.viaversion.viaversion.protocols.protocol1_19_3to1_19_1.ClientboundPackets1_19_3 UPDATE_LIGHT;
    public static final com.viaversion.viaversion.protocols.protocol1_19_3to1_19_1.ClientboundPackets1_19_3 JOIN_GAME;
    public static final com.viaversion.viaversion.protocols.protocol1_19_3to1_19_1.ClientboundPackets1_19_3 MAP_DATA;
    public static final com.viaversion.viaversion.protocols.protocol1_19_3to1_19_1.ClientboundPackets1_19_3 TRADE_LIST;
    public static final com.viaversion.viaversion.protocols.protocol1_19_3to1_19_1.ClientboundPackets1_19_3 ENTITY_POSITION;
    public static final com.viaversion.viaversion.protocols.protocol1_19_3to1_19_1.ClientboundPackets1_19_3 ENTITY_POSITION_AND_ROTATION;
    public static final com.viaversion.viaversion.protocols.protocol1_19_3to1_19_1.ClientboundPackets1_19_3 ENTITY_ROTATION;
    public static final com.viaversion.viaversion.protocols.protocol1_19_3to1_19_1.ClientboundPackets1_19_3 VEHICLE_MOVE;
    public static final com.viaversion.viaversion.protocols.protocol1_19_3to1_19_1.ClientboundPackets1_19_3 OPEN_BOOK;
    public static final com.viaversion.viaversion.protocols.protocol1_19_3to1_19_1.ClientboundPackets1_19_3 OPEN_WINDOW;
    public static final com.viaversion.viaversion.protocols.protocol1_19_3to1_19_1.ClientboundPackets1_19_3 OPEN_SIGN_EDITOR;
    public static final com.viaversion.viaversion.protocols.protocol1_19_3to1_19_1.ClientboundPackets1_19_3 PING;
    public static final com.viaversion.viaversion.protocols.protocol1_19_3to1_19_1.ClientboundPackets1_19_3 CRAFT_RECIPE_RESPONSE;
    public static final com.viaversion.viaversion.protocols.protocol1_19_3to1_19_1.ClientboundPackets1_19_3 PLAYER_ABILITIES;
    public static final com.viaversion.viaversion.protocols.protocol1_19_3to1_19_1.ClientboundPackets1_19_3 PLAYER_CHAT;
    public static final com.viaversion.viaversion.protocols.protocol1_19_3to1_19_1.ClientboundPackets1_19_3 COMBAT_END;
    public static final com.viaversion.viaversion.protocols.protocol1_19_3to1_19_1.ClientboundPackets1_19_3 COMBAT_ENTER;
    public static final com.viaversion.viaversion.protocols.protocol1_19_3to1_19_1.ClientboundPackets1_19_3 COMBAT_KILL;
    public static final com.viaversion.viaversion.protocols.protocol1_19_3to1_19_1.ClientboundPackets1_19_3 PLAYER_INFO_REMOVE;
    public static final com.viaversion.viaversion.protocols.protocol1_19_3to1_19_1.ClientboundPackets1_19_3 PLAYER_INFO_UPDATE;
    public static final com.viaversion.viaversion.protocols.protocol1_19_3to1_19_1.ClientboundPackets1_19_3 FACE_PLAYER;
    public static final com.viaversion.viaversion.protocols.protocol1_19_3to1_19_1.ClientboundPackets1_19_3 PLAYER_POSITION;
    public static final com.viaversion.viaversion.protocols.protocol1_19_3to1_19_1.ClientboundPackets1_19_3 UNLOCK_RECIPES;
    public static final com.viaversion.viaversion.protocols.protocol1_19_3to1_19_1.ClientboundPackets1_19_3 REMOVE_ENTITIES;
    public static final com.viaversion.viaversion.protocols.protocol1_19_3to1_19_1.ClientboundPackets1_19_3 REMOVE_ENTITY_EFFECT;
    public static final com.viaversion.viaversion.protocols.protocol1_19_3to1_19_1.ClientboundPackets1_19_3 RESOURCE_PACK;
    public static final com.viaversion.viaversion.protocols.protocol1_19_3to1_19_1.ClientboundPackets1_19_3 RESPAWN;
    public static final com.viaversion.viaversion.protocols.protocol1_19_3to1_19_1.ClientboundPackets1_19_3 ENTITY_HEAD_LOOK;
    public static final com.viaversion.viaversion.protocols.protocol1_19_3to1_19_1.ClientboundPackets1_19_3 MULTI_BLOCK_CHANGE;
    public static final com.viaversion.viaversion.protocols.protocol1_19_3to1_19_1.ClientboundPackets1_19_3 SELECT_ADVANCEMENTS_TAB;
    public static final com.viaversion.viaversion.protocols.protocol1_19_3to1_19_1.ClientboundPackets1_19_3 SERVER_DATA;
    public static final com.viaversion.viaversion.protocols.protocol1_19_3to1_19_1.ClientboundPackets1_19_3 ACTIONBAR;
    public static final com.viaversion.viaversion.protocols.protocol1_19_3to1_19_1.ClientboundPackets1_19_3 WORLD_BORDER_CENTER;
    public static final com.viaversion.viaversion.protocols.protocol1_19_3to1_19_1.ClientboundPackets1_19_3 WORLD_BORDER_LERP_SIZE;
    public static final com.viaversion.viaversion.protocols.protocol1_19_3to1_19_1.ClientboundPackets1_19_3 WORLD_BORDER_SIZE;
    public static final com.viaversion.viaversion.protocols.protocol1_19_3to1_19_1.ClientboundPackets1_19_3 WORLD_BORDER_WARNING_DELAY;
    public static final com.viaversion.viaversion.protocols.protocol1_19_3to1_19_1.ClientboundPackets1_19_3 WORLD_BORDER_WARNING_DISTANCE;
    public static final com.viaversion.viaversion.protocols.protocol1_19_3to1_19_1.ClientboundPackets1_19_3 CAMERA;
    public static final com.viaversion.viaversion.protocols.protocol1_19_3to1_19_1.ClientboundPackets1_19_3 HELD_ITEM_CHANGE;
    public static final com.viaversion.viaversion.protocols.protocol1_19_3to1_19_1.ClientboundPackets1_19_3 UPDATE_VIEW_POSITION;
    public static final com.viaversion.viaversion.protocols.protocol1_19_3to1_19_1.ClientboundPackets1_19_3 UPDATE_VIEW_DISTANCE;
    public static final com.viaversion.viaversion.protocols.protocol1_19_3to1_19_1.ClientboundPackets1_19_3 SPAWN_POSITION;
    public static final com.viaversion.viaversion.protocols.protocol1_19_3to1_19_1.ClientboundPackets1_19_3 DISPLAY_SCOREBOARD;
    public static final com.viaversion.viaversion.protocols.protocol1_19_3to1_19_1.ClientboundPackets1_19_3 ENTITY_METADATA;
    public static final com.viaversion.viaversion.protocols.protocol1_19_3to1_19_1.ClientboundPackets1_19_3 ATTACH_ENTITY;
    public static final com.viaversion.viaversion.protocols.protocol1_19_3to1_19_1.ClientboundPackets1_19_3 ENTITY_VELOCITY;
    public static final com.viaversion.viaversion.protocols.protocol1_19_3to1_19_1.ClientboundPackets1_19_3 ENTITY_EQUIPMENT;
    public static final com.viaversion.viaversion.protocols.protocol1_19_3to1_19_1.ClientboundPackets1_19_3 SET_EXPERIENCE;
    public static final com.viaversion.viaversion.protocols.protocol1_19_3to1_19_1.ClientboundPackets1_19_3 UPDATE_HEALTH;
    public static final com.viaversion.viaversion.protocols.protocol1_19_3to1_19_1.ClientboundPackets1_19_3 SCOREBOARD_OBJECTIVE;
    public static final com.viaversion.viaversion.protocols.protocol1_19_3to1_19_1.ClientboundPackets1_19_3 SET_PASSENGERS;
    public static final com.viaversion.viaversion.protocols.protocol1_19_3to1_19_1.ClientboundPackets1_19_3 TEAMS;
    public static final com.viaversion.viaversion.protocols.protocol1_19_3to1_19_1.ClientboundPackets1_19_3 UPDATE_SCORE;
    public static final com.viaversion.viaversion.protocols.protocol1_19_3to1_19_1.ClientboundPackets1_19_3 SET_SIMULATION_DISTANCE;
    public static final com.viaversion.viaversion.protocols.protocol1_19_3to1_19_1.ClientboundPackets1_19_3 TITLE_SUBTITLE;
    public static final com.viaversion.viaversion.protocols.protocol1_19_3to1_19_1.ClientboundPackets1_19_3 TIME_UPDATE;
    public static final com.viaversion.viaversion.protocols.protocol1_19_3to1_19_1.ClientboundPackets1_19_3 TITLE_TEXT;
    public static final com.viaversion.viaversion.protocols.protocol1_19_3to1_19_1.ClientboundPackets1_19_3 TITLE_TIMES;
    public static final com.viaversion.viaversion.protocols.protocol1_19_3to1_19_1.ClientboundPackets1_19_3 ENTITY_SOUND;
    public static final com.viaversion.viaversion.protocols.protocol1_19_3to1_19_1.ClientboundPackets1_19_3 SOUND;
    public static final com.viaversion.viaversion.protocols.protocol1_19_3to1_19_1.ClientboundPackets1_19_3 STOP_SOUND;
    public static final com.viaversion.viaversion.protocols.protocol1_19_3to1_19_1.ClientboundPackets1_19_3 SYSTEM_CHAT;
    public static final com.viaversion.viaversion.protocols.protocol1_19_3to1_19_1.ClientboundPackets1_19_3 TAB_LIST;
    public static final com.viaversion.viaversion.protocols.protocol1_19_3to1_19_1.ClientboundPackets1_19_3 NBT_QUERY;
    public static final com.viaversion.viaversion.protocols.protocol1_19_3to1_19_1.ClientboundPackets1_19_3 COLLECT_ITEM;
    public static final com.viaversion.viaversion.protocols.protocol1_19_3to1_19_1.ClientboundPackets1_19_3 ENTITY_TELEPORT;
    public static final com.viaversion.viaversion.protocols.protocol1_19_3to1_19_1.ClientboundPackets1_19_3 ADVANCEMENTS;
    public static final com.viaversion.viaversion.protocols.protocol1_19_3to1_19_1.ClientboundPackets1_19_3 ENTITY_PROPERTIES;
    public static final com.viaversion.viaversion.protocols.protocol1_19_3to1_19_1.ClientboundPackets1_19_3 UPDATE_ENABLED_FEATURES;
    public static final com.viaversion.viaversion.protocols.protocol1_19_3to1_19_1.ClientboundPackets1_19_3 ENTITY_EFFECT;
    public static final com.viaversion.viaversion.protocols.protocol1_19_3to1_19_1.ClientboundPackets1_19_3 DECLARE_RECIPES;
    public static final com.viaversion.viaversion.protocols.protocol1_19_3to1_19_1.ClientboundPackets1_19_3 TAGS;
    private static final com.viaversion.viaversion.protocols.protocol1_19_3to1_19_1.ClientboundPackets1_19_3[] $VALUES;

    // ========== МЕТОДЫ ==========

    public static com.viaversion.viaversion.protocols.protocol1_19_3to1_19_1.ClientboundPackets1_19_3[] values() {
        // Байткод инструкций: 4
        // Вызовы методов: [Lcom.viaversion.viaversion.protocols.protocol1_19_3to1_19_1.ClientboundPackets1_19_3;.clone
        // Доступ к полям: com.viaversion.viaversion.protocols.protocol1_19_3to1_19_1.ClientboundPackets1_19_3.$VALUES
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.viaversion.viaversion.protocols.protocol1_19_3to1_19_1.ClientboundPackets1_19_3 valueOf(java.lang.String arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: java.lang.Enum.valueOf
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private ClientboundPackets1_19_3(java.lang.String arg0, int arg1) {
        // Байткод инструкций: 5
        // Вызовы методов: java.lang.Enum.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int getId() {
        // Байткод инструкций: 3
        // Вызовы методов: com.viaversion.viaversion.protocols.protocol1_19_3to1_19_1.ClientboundPackets1_19_3.ordinal
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public java.lang.String getName() {
        // Байткод инструкций: 3
        // Вызовы методов: com.viaversion.viaversion.protocols.protocol1_19_3to1_19_1.ClientboundPackets1_19_3.name
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
