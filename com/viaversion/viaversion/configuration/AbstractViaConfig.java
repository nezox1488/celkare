package com.viaversion.viaversion.configuration;

// Декомпилировано с демаппингом из: com/viaversion/viaversion/configuration/AbstractViaConfig.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public abstract class AbstractViaConfig extends com.viaversion.viaversion.util.Config implements com.viaversion.viaversion.api.configuration.ViaVersionConfig {

    // ========== ПОЛЯ ==========
    private boolean checkForUpdates;
    private boolean preventCollision;
    private boolean useNewEffectIndicator;
    private boolean useNewDeathmessages;
    private boolean suppressMetadataErrors;
    private boolean shieldBlocking;
    private boolean noDelayShieldBlocking;
    private boolean showShieldWhenSwordInHand;
    private boolean hologramPatch;
    private boolean pistonAnimationPatch;
    private boolean bossbarPatch;
    private boolean bossbarAntiFlicker;
    private double hologramOffset;
    private int maxPPS;
    private java.lang.String maxPPSKickMessage;
    private int trackingPeriod;
    private int warningPPS;
    private int maxPPSWarnings;
    private java.lang.String maxPPSWarningsKickMessage;
    private boolean sendSupportedVersions;
    private boolean simulatePlayerTick;
    private boolean itemCache;
    private boolean nmsPlayerTicking;
    private boolean replacePistons;
    private int pistonReplacementId;
    private boolean chunkBorderFix;
    private boolean autoTeam;
    private boolean forceJsonTransform;
    private boolean nbtArrayFix;
    private com.viaversion.viaversion.api.protocol.version.BlockedProtocolVersions blockedProtocolVersions;
    private java.lang.String blockedDisconnectMessage;
    private java.lang.String reloadDisconnectMessage;
    private boolean suppressConversionWarnings;
    private boolean disable1_13TabComplete;
    private boolean minimizeCooldown;
    private boolean teamColourFix;
    private boolean serversideBlockConnections;
    private boolean reduceBlockStorageMemory;
    private boolean flowerStemWhenBlockAbove;
    private boolean vineClimbFix;
    private boolean snowCollisionFix;
    private boolean infestedBlocksFix;
    private int tabCompleteDelay;
    private boolean truncate1_14Books;
    private boolean leftHandedHandling;
    private boolean fullBlockLightFix;
    private boolean healthNaNFix;
    private boolean instantRespawn;
    private boolean ignoreLongChannelNames;
    private boolean forcedUse1_17ResourcePack;
    private com.viaversion.viaversion.libs.gson.JsonElement resourcePack1_17PromptMessage;
    private com.viaversion.viaversion.api.minecraft.WorldIdentifiers map1_16WorldNames;
    private boolean cache1_17Light;
    private java.util.Map chatTypeFormats;

    // ========== МЕТОДЫ ==========

    protected AbstractViaConfig(java.io.File arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: com.viaversion.viaversion.util.Config.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void reloadConfig() {
        // Байткод инструкций: 5
        // Вызовы методов: com.viaversion.viaversion.util.Config.reloadConfig, com.viaversion.viaversion.configuration.AbstractViaConfig.loadFields
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void loadFields() {
        // Байткод инструкций: 349
        // Строковые константы: "checkforupdates", "prevent-collision", "use-new-effect-indicator" и еще 60
        // Числовые константы: -0.96
        // Вызовы методов: com.viaversion.viaversion.configuration.AbstractViaConfig.getBoolean, com.viaversion.viaversion.configuration.AbstractViaConfig.getDouble, com.viaversion.viaversion.configuration.AbstractViaConfig.getInt, com.viaversion.viaversion.configuration.AbstractViaConfig.getString, com.viaversion.viaversion.configuration.AbstractViaConfig.loadBlockedProtocolVersions и другие...
        // Доступ к полям: com.viaversion.viaversion.configuration.AbstractViaConfig.checkForUpdates, com.viaversion.viaversion.configuration.AbstractViaConfig.preventCollision, com.viaversion.viaversion.configuration.AbstractViaConfig.useNewEffectIndicator, com.viaversion.viaversion.configuration.AbstractViaConfig.useNewDeathmessages, com.viaversion.viaversion.configuration.AbstractViaConfig.suppressMetadataErrors
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private com.viaversion.viaversion.api.protocol.version.BlockedProtocolVersions loadBlockedProtocolVersions() {
        // Байткод инструкций: 169
        // Строковые константы: "block-protocols", "Invalid blocked version protoc...", "block-versions" и еще 7
        // Вызовы методов: com.viaversion.viaversion.configuration.AbstractViaConfig.getListSafe, com.viaversion.viaversion.libs.fastutil.ints.IntOpenHashSet.<init>, java.util.List.iterator, java.util.Iterator.hasNext, java.util.Iterator.next и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private com.viaversion.viaversion.api.protocol.version.ProtocolVersion protocolVersion(java.lang.String arg0) {
        // Байткод инструкций: 21
        // Строковые константы: "Unknown protocol version in bl..."
        // Вызовы методов: com.viaversion.viaversion.api.protocol.version.ProtocolVersion.getClosest, com.viaversion.viaversion.api.Via.getPlatform, com.viaversion.viaversion.api.platform.ViaPlatform.getLogger, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean isCheckForUpdates() {
        // Байткод инструкций: 3
        // Доступ к полям: com.viaversion.viaversion.configuration.AbstractViaConfig.checkForUpdates
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public void setCheckForUpdates(boolean arg0) {
        // Байткод инструкций: 9
        // Строковые константы: "checkforupdates"
        // Вызовы методов: java.lang.Boolean.valueOf, com.viaversion.viaversion.configuration.AbstractViaConfig.set
        // Доступ к полям: com.viaversion.viaversion.configuration.AbstractViaConfig.checkForUpdates
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean isPreventCollision() {
        // Байткод инструкций: 3
        // Доступ к полям: com.viaversion.viaversion.configuration.AbstractViaConfig.preventCollision
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean isNewEffectIndicator() {
        // Байткод инструкций: 3
        // Доступ к полям: com.viaversion.viaversion.configuration.AbstractViaConfig.useNewEffectIndicator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean isShowNewDeathMessages() {
        // Байткод инструкций: 3
        // Доступ к полям: com.viaversion.viaversion.configuration.AbstractViaConfig.useNewDeathmessages
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean isSuppressMetadataErrors() {
        // Байткод инструкций: 3
        // Доступ к полям: com.viaversion.viaversion.configuration.AbstractViaConfig.suppressMetadataErrors
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean isShieldBlocking() {
        // Байткод инструкций: 3
        // Доступ к полям: com.viaversion.viaversion.configuration.AbstractViaConfig.shieldBlocking
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean isNoDelayShieldBlocking() {
        // Байткод инструкций: 3
        // Доступ к полям: com.viaversion.viaversion.configuration.AbstractViaConfig.noDelayShieldBlocking
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean isShowShieldWhenSwordInHand() {
        // Байткод инструкций: 3
        // Доступ к полям: com.viaversion.viaversion.configuration.AbstractViaConfig.showShieldWhenSwordInHand
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean isHologramPatch() {
        // Байткод инструкций: 3
        // Доступ к полям: com.viaversion.viaversion.configuration.AbstractViaConfig.hologramPatch
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean isPistonAnimationPatch() {
        // Байткод инструкций: 3
        // Доступ к полям: com.viaversion.viaversion.configuration.AbstractViaConfig.pistonAnimationPatch
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean isBossbarPatch() {
        // Байткод инструкций: 3
        // Доступ к полям: com.viaversion.viaversion.configuration.AbstractViaConfig.bossbarPatch
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean isBossbarAntiflicker() {
        // Байткод инструкций: 3
        // Доступ к полям: com.viaversion.viaversion.configuration.AbstractViaConfig.bossbarAntiFlicker
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public double getHologramYOffset() {
        // Байткод инструкций: 3
        // Доступ к полям: com.viaversion.viaversion.configuration.AbstractViaConfig.hologramOffset
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public int getMaxPPS() {
        // Байткод инструкций: 3
        // Доступ к полям: com.viaversion.viaversion.configuration.AbstractViaConfig.maxPPS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public java.lang.String getMaxPPSKickMessage() {
        // Байткод инструкций: 3
        // Доступ к полям: com.viaversion.viaversion.configuration.AbstractViaConfig.maxPPSKickMessage
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int getTrackingPeriod() {
        // Байткод инструкций: 3
        // Доступ к полям: com.viaversion.viaversion.configuration.AbstractViaConfig.trackingPeriod
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int getWarningPPS() {
        // Байткод инструкций: 3
        // Доступ к полям: com.viaversion.viaversion.configuration.AbstractViaConfig.warningPPS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int getMaxWarnings() {
        // Байткод инструкций: 3
        // Доступ к полям: com.viaversion.viaversion.configuration.AbstractViaConfig.maxPPSWarnings
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public java.lang.String getMaxWarningsKickMessage() {
        // Байткод инструкций: 3
        // Доступ к полям: com.viaversion.viaversion.configuration.AbstractViaConfig.maxPPSWarningsKickMessage
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean isAntiXRay() {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean isSendSupportedVersions() {
        // Байткод инструкций: 3
        // Доступ к полям: com.viaversion.viaversion.configuration.AbstractViaConfig.sendSupportedVersions
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean isSimulatePlayerTick() {
        // Байткод инструкций: 3
        // Доступ к полям: com.viaversion.viaversion.configuration.AbstractViaConfig.simulatePlayerTick
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean isItemCache() {
        // Байткод инструкций: 3
        // Доступ к полям: com.viaversion.viaversion.configuration.AbstractViaConfig.itemCache
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean isNMSPlayerTicking() {
        // Байткод инструкций: 3
        // Доступ к полям: com.viaversion.viaversion.configuration.AbstractViaConfig.nmsPlayerTicking
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean isReplacePistons() {
        // Байткод инструкций: 3
        // Доступ к полям: com.viaversion.viaversion.configuration.AbstractViaConfig.replacePistons
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public int getPistonReplacementId() {
        // Байткод инструкций: 3
        // Доступ к полям: com.viaversion.viaversion.configuration.AbstractViaConfig.pistonReplacementId
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public boolean isChunkBorderFix() {
        // Байткод инструкций: 3
        // Доступ к полям: com.viaversion.viaversion.configuration.AbstractViaConfig.chunkBorderFix
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean isAutoTeam() {
        // Байткод инструкций: 12
        // Доступ к полям: com.viaversion.viaversion.configuration.AbstractViaConfig.preventCollision, com.viaversion.viaversion.configuration.AbstractViaConfig.autoTeam
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean isForceJsonTransform() {
        // Байткод инструкций: 3
        // Доступ к полям: com.viaversion.viaversion.configuration.AbstractViaConfig.forceJsonTransform
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean is1_12NBTArrayFix() {
        // Байткод инструкций: 3
        // Доступ к полям: com.viaversion.viaversion.configuration.AbstractViaConfig.nbtArrayFix
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean is1_12QuickMoveActionFix() {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public com.viaversion.viaversion.api.protocol.version.BlockedProtocolVersions blockedProtocolVersions() {
        // Байткод инструкций: 3
        // Доступ к полям: com.viaversion.viaversion.configuration.AbstractViaConfig.blockedProtocolVersions
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String getBlockedDisconnectMsg() {
        // Байткод инструкций: 3
        // Доступ к полям: com.viaversion.viaversion.configuration.AbstractViaConfig.blockedDisconnectMessage
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String getReloadDisconnectMsg() {
        // Байткод инструкций: 3
        // Доступ к полям: com.viaversion.viaversion.configuration.AbstractViaConfig.reloadDisconnectMessage
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean isMinimizeCooldown() {
        // Байткод инструкций: 3
        // Доступ к полям: com.viaversion.viaversion.configuration.AbstractViaConfig.minimizeCooldown
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean is1_13TeamColourFix() {
        // Байткод инструкций: 3
        // Доступ к полям: com.viaversion.viaversion.configuration.AbstractViaConfig.teamColourFix
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean isSuppressConversionWarnings() {
        // Байткод инструкций: 3
        // Доступ к полям: com.viaversion.viaversion.configuration.AbstractViaConfig.suppressConversionWarnings
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean isDisable1_13AutoComplete() {
        // Байткод инструкций: 3
        // Доступ к полям: com.viaversion.viaversion.configuration.AbstractViaConfig.disable1_13TabComplete
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean isServersideBlockConnections() {
        // Байткод инструкций: 3
        // Доступ к полям: com.viaversion.viaversion.configuration.AbstractViaConfig.serversideBlockConnections
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public java.lang.String getBlockConnectionMethod() {
        // Байткод инструкций: 2
        // Строковые константы: "packet"
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean isReduceBlockStorageMemory() {
        // Байткод инструкций: 3
        // Доступ к полям: com.viaversion.viaversion.configuration.AbstractViaConfig.reduceBlockStorageMemory
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean isStemWhenBlockAbove() {
        // Байткод инструкций: 3
        // Доступ к полям: com.viaversion.viaversion.configuration.AbstractViaConfig.flowerStemWhenBlockAbove
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean isVineClimbFix() {
        // Байткод инструкций: 3
        // Доступ к полям: com.viaversion.viaversion.configuration.AbstractViaConfig.vineClimbFix
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean isSnowCollisionFix() {
        // Байткод инструкций: 3
        // Доступ к полям: com.viaversion.viaversion.configuration.AbstractViaConfig.snowCollisionFix
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean isInfestedBlocksFix() {
        // Байткод инструкций: 3
        // Доступ к полям: com.viaversion.viaversion.configuration.AbstractViaConfig.infestedBlocksFix
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public int get1_13TabCompleteDelay() {
        // Байткод инструкций: 3
        // Доступ к полям: com.viaversion.viaversion.configuration.AbstractViaConfig.tabCompleteDelay
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public boolean isTruncate1_14Books() {
        // Байткод инструкций: 3
        // Доступ к полям: com.viaversion.viaversion.configuration.AbstractViaConfig.truncate1_14Books
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean isLeftHandedHandling() {
        // Байткод инструкций: 3
        // Доступ к полям: com.viaversion.viaversion.configuration.AbstractViaConfig.leftHandedHandling
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean is1_9HitboxFix() {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean is1_14HitboxFix() {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean isNonFullBlockLightFix() {
        // Байткод инструкций: 3
        // Доступ к полям: com.viaversion.viaversion.configuration.AbstractViaConfig.fullBlockLightFix
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean is1_14HealthNaNFix() {
        // Байткод инструкций: 3
        // Доступ к полям: com.viaversion.viaversion.configuration.AbstractViaConfig.healthNaNFix
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean is1_15InstantRespawn() {
        // Байткод инструкций: 3
        // Доступ к полям: com.viaversion.viaversion.configuration.AbstractViaConfig.instantRespawn
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean isIgnoreLong1_16ChannelNames() {
        // Байткод инструкций: 3
        // Доступ к полям: com.viaversion.viaversion.configuration.AbstractViaConfig.ignoreLongChannelNames
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean isForcedUse1_17ResourcePack() {
        // Байткод инструкций: 3
        // Доступ к полям: com.viaversion.viaversion.configuration.AbstractViaConfig.forcedUse1_17ResourcePack
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public com.viaversion.viaversion.libs.gson.JsonElement get1_17ResourcePackPrompt() {
        // Байткод инструкций: 3
        // Доступ к полям: com.viaversion.viaversion.configuration.AbstractViaConfig.resourcePack1_17PromptMessage
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.viaversion.viaversion.api.minecraft.WorldIdentifiers get1_16WorldNamesMap() {
        // Байткод инструкций: 3
        // Доступ к полям: com.viaversion.viaversion.configuration.AbstractViaConfig.map1_16WorldNames
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean cache1_17Light() {
        // Байткод инструкций: 3
        // Доступ к полям: com.viaversion.viaversion.configuration.AbstractViaConfig.cache1_17Light
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public java.lang.String chatTypeFormat(java.lang.String arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: java.util.Map.get
        // Доступ к полям: com.viaversion.viaversion.configuration.AbstractViaConfig.chatTypeFormats
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static boolean lambda$loadBlockedProtocolVersions$0(int arg0, int arg1, int arg2) {
        // Байткод инструкций: 41
        // Строковые константы: "Blocked protocol version ", "/", " already covered by upper or l..."
        // Вызовы методов: com.viaversion.viaversion.api.protocol.version.ProtocolVersion.getProtocol, com.viaversion.viaversion.api.Via.getPlatform, com.viaversion.viaversion.api.platform.ViaPlatform.getLogger, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

}
