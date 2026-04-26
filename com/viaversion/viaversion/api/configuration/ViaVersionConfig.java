package com.viaversion.viaversion.api.configuration;

// Декомпилировано с демаппингом из: com/viaversion/viaversion/api/configuration/ViaVersionConfig.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public abstract interface ViaVersionConfig {

    // ========== МЕТОДЫ ==========

    public abstract boolean isCheckForUpdates();

    public abstract void setCheckForUpdates(boolean arg0);

    public abstract boolean isPreventCollision();

    public abstract boolean isNewEffectIndicator();

    public abstract boolean isShowNewDeathMessages();

    public abstract boolean isSuppressMetadataErrors();

    public abstract boolean isShieldBlocking();

    public abstract boolean isNoDelayShieldBlocking();

    public abstract boolean isShowShieldWhenSwordInHand();

    public abstract boolean isHologramPatch();

    public abstract boolean isPistonAnimationPatch();

    public abstract boolean isBossbarPatch();

    public abstract boolean isBossbarAntiflicker();

    public abstract double getHologramYOffset();

    public abstract boolean isAutoTeam();

    public abstract int getMaxPPS();

    public abstract java.lang.String getMaxPPSKickMessage();

    public abstract int getTrackingPeriod();

    public abstract int getWarningPPS();

    public abstract int getMaxWarnings();

    public abstract java.lang.String getMaxWarningsKickMessage();

    public abstract boolean isAntiXRay();

    public abstract boolean isSendSupportedVersions();

    public abstract boolean isSimulatePlayerTick();

    public abstract boolean isItemCache();

    public abstract boolean isNMSPlayerTicking();

    public abstract boolean isReplacePistons();

    public abstract int getPistonReplacementId();

    public abstract boolean isChunkBorderFix();

    public abstract boolean isForceJsonTransform();

    public abstract boolean is1_12NBTArrayFix();

    public abstract boolean is1_13TeamColourFix();

    public abstract boolean is1_12QuickMoveActionFix();

    public abstract com.viaversion.viaversion.api.protocol.version.BlockedProtocolVersions blockedProtocolVersions();

    public com.viaversion.viaversion.libs.fastutil.ints.IntSet getBlockedProtocols() {
        // Байткод инструкций: 4
        // Вызовы методов: com.viaversion.viaversion.api.configuration.ViaVersionConfig.blockedProtocolVersions, com.viaversion.viaversion.api.protocol.version.BlockedProtocolVersions.singleBlockedVersions
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public abstract java.lang.String getBlockedDisconnectMsg();

    public abstract java.lang.String getReloadDisconnectMsg();

    public abstract boolean isSuppressConversionWarnings();

    public abstract boolean isDisable1_13AutoComplete();

    public abstract boolean isMinimizeCooldown();

    public abstract boolean isServersideBlockConnections();

    public abstract java.lang.String getBlockConnectionMethod();

    public abstract boolean isReduceBlockStorageMemory();

    public abstract boolean isStemWhenBlockAbove();

    public abstract boolean isVineClimbFix();

    public abstract boolean isSnowCollisionFix();

    public abstract boolean isInfestedBlocksFix();

    public abstract int get1_13TabCompleteDelay();

    public abstract boolean isTruncate1_14Books();

    public abstract boolean isLeftHandedHandling();

    public abstract boolean is1_9HitboxFix();

    public abstract boolean is1_14HitboxFix();

    public abstract boolean isNonFullBlockLightFix();

    public abstract boolean is1_14HealthNaNFix();

    public abstract boolean is1_15InstantRespawn();

    public abstract boolean isIgnoreLong1_16ChannelNames();

    public abstract boolean isForcedUse1_17ResourcePack();

    public abstract com.viaversion.viaversion.libs.gson.JsonElement get1_17ResourcePackPrompt();

    public abstract com.viaversion.viaversion.api.minecraft.WorldIdentifiers get1_16WorldNamesMap();

    public abstract boolean cache1_17Light();

    public abstract java.lang.String chatTypeFormat(java.lang.String arg0);

}
