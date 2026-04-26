package baritone.api;

// Декомпилировано с демаппингом из: baritone/api/Settings.class
// Версия Java: 60
// Обфусцированные имена заменены на читаемые

public final class Settings {

    // ========== ПОЛЯ ==========
    public final java.util.List allSettings;
    public final baritone.api.Settings$Setting blockReachDistance;
    public final baritone.api.Settings$Setting chatControl;
    public final baritone.api.Settings$Setting pathCutoffFactor;
    public final baritone.api.Settings$Setting colorMostRecentConsidered;
    public final baritone.api.Settings$Setting allowDownward;
    public final baritone.api.Settings$Setting cancelOnGoalInvalidation;
    public final baritone.api.Settings$Setting renderPathIgnoreDepth;
    public final baritone.api.Settings$Setting allowOnlyExposedOresDistance;
    public final baritone.api.Settings$Setting layerOrder;
    public final baritone.api.Settings$Setting followRadius;
    public final baritone.api.Settings$Setting renderSelectionBoxes;
    public final baritone.api.Settings$Setting cutoffAtLoadBoundary;
    public final baritone.api.Settings$Setting allowSprint;
    public final baritone.api.Settings$Setting legitMineIncludeDiagonals;
    public final baritone.api.Settings$Setting autoTool;
    public final baritone.api.Settings$Setting disconnectOnArrival;
    public final baritone.api.Settings$Setting assumeSafeWalk;
    public final baritone.api.Settings$Setting blockBreakAdditionalPenalty;
    public final baritone.api.Settings$Setting exploreMaintainY;
    public final baritone.api.Settings$Setting pruneRegionsFromRAM;
    public final baritone.api.Settings$Setting ticksBetweenInventoryMoves;
    public final baritone.api.Settings$Setting doBedWaypoints;
    public final baritone.api.Settings$Setting avoidance;
    public final baritone.api.Settings$Setting cachedChunksOpacity;
    public final baritone.api.Settings$Setting buildRepeatCount;
    public final baritone.api.Settings$Setting breakCorrectBlockPenaltyMultiplier;
    public final baritone.api.Settings$Setting incorrectSize;
    public final baritone.api.Settings$Setting notificationOnFarmFail;
    public final baritone.api.Settings$Setting buildIgnoreExisting;
    public final baritone.api.Settings$Setting maxFallHeightNoWater;
    public final baritone.api.Settings$Setting renderSelectionIgnoreDepth;
    public final baritone.api.Settings$Setting breakFromAbove;
    public final baritone.api.Settings$Setting buildIgnoreProperties;
    public final baritone.api.Settings$Setting colorCurrentPath;
    public final baritone.api.Settings$Setting slowPathTimeDelayMS;
    public final baritone.api.Settings$Setting blocksToDisallowBreaking;
    public final baritone.api.Settings$Setting renderPathAsLine;
    public final baritone.api.Settings$Setting mineDropLoiterDurationMSThanksLouca;
    public final baritone.api.Settings$Setting colorSelection;
    public final baritone.api.Settings$Setting antiCheatCompatibility;
    public final baritone.api.Settings$Setting sprintAscends;
    public final baritone.api.Settings$Setting chunkPackerQueueMaxSize;
    public final baritone.api.Settings$Setting fadePath;
    public final baritone.api.Settings$Setting costHeuristic;
    public final baritone.api.Settings$Setting allowWaterBucketFall;
    public final java.util.Map byLowerName;
    public final baritone.api.Settings$Setting colorNextPath;
    public final baritone.api.Settings$Setting enterPortal;
    public final baritone.api.Settings$Setting mobAvoidanceRadius;
    public final baritone.api.Settings$Setting notifier;
    public final baritone.api.Settings$Setting buildOnlySelection;
    public final baritone.api.Settings$Setting renderGoal;
    public final baritone.api.Settings$Setting verboseCommandExceptions;
    public final baritone.api.Settings$Setting allowParkour;
    public final baritone.api.Settings$Setting notificationOnPathComplete;
    public final baritone.api.Settings$Setting blockPlacementPenalty;
    public final baritone.api.Settings$Setting renderSelection;
    public final baritone.api.Settings$Setting allowBreakAnyway;
    public final baritone.api.Settings$Setting itemSaver;
    public final baritone.api.Settings$Setting mapArtMode;
    public final baritone.api.Settings$Setting doDeathWaypoints;
    public final baritone.api.Settings$Setting startAtLayer;
    public final baritone.api.Settings$Setting distanceTrim;
    public final baritone.api.Settings$Setting schematicFallbackExtension;
    public final baritone.api.Settings$Setting preferSilkTouch;
    public final baritone.api.Settings$Setting buildInLayers;
    public final baritone.api.Settings$Setting mobSpawnerAvoidanceRadius;
    public final baritone.api.Settings$Setting chatDebug;
    public final baritone.api.Settings$Setting rightClickContainerOnArrival;
    public final baritone.api.Settings$Setting selectionLineWidth;
    public final baritone.api.Settings$Setting logAsToast;
    public final baritone.api.Settings$Setting allowVines;
    public final baritone.api.Settings$Setting mobAvoidanceCoefficient;
    public final baritone.api.Settings$Setting strictLiquidCheck;
    public final baritone.api.Settings$Setting considerPotionEffects;
    public final baritone.api.Settings$Setting schematicOrientationX;
    public final baritone.api.Settings$Setting remainWithExistingLookDirection;
    public final baritone.api.Settings$Setting exploreChunkSetMinimumSize;
    public final baritone.api.Settings$Setting renderGoalXZBeacon;
    public final baritone.api.Settings$Setting minimumImprovementRepropagation;
    public final baritone.api.Settings$Setting pathingMapLoadFactor;
    public final baritone.api.Settings$Setting colorBestPathSoFar;
    public final baritone.api.Settings$Setting pathingMapDefaultSize;
    public final baritone.api.Settings$Setting slowPathTimeoutMS;
    public final baritone.api.Settings$Setting maxFallHeightBucket;
    public final baritone.api.Settings$Setting schematicOrientationZ;
    public final baritone.api.Settings$Setting costVerificationLookahead;
    public final java.util.Map settingTypes;
    public final baritone.api.Settings$Setting allowParkourPlace;
    public final baritone.api.Settings$Setting maxYLevelWhileMining;
    public final baritone.api.Settings$Setting renderGoalAnimated;
    public final baritone.api.Settings$Setting allowDiagonalDescend;
    public final baritone.api.Settings$Setting assumeStep;
    public final baritone.api.Settings$Setting buildRepeat;
    public final baritone.api.Settings$Setting itemSaverThreshold;
    public final baritone.api.Settings$Setting censorCoordinates;
    public final baritone.api.Settings$Setting prefix;
    public final baritone.api.Settings$Setting slowPath;
    public final baritone.api.Settings$Setting useSwordToMine;
    public final baritone.api.Settings$Setting replantCrops;
    public final baritone.api.Settings$Setting notificationOnExploreFinished;
    public final baritone.api.Settings$Setting randomLooking;
    public final baritone.api.Settings$Setting desktopNotifications;
    public final baritone.api.Settings$Setting primaryTimeoutMS;
    public final baritone.api.Settings$Setting failureTimeoutMS;
    public final baritone.api.Settings$Setting autoEating;
    public final baritone.api.Settings$Setting buildValidSubstitutes;
    public final baritone.api.Settings$Setting backtrackCostFavoringCoefficient;
    public final baritone.api.Settings$Setting pathCutoffMinimumLength;
    public final baritone.api.Settings$Setting internalMiningAirException;
    public final baritone.api.Settings$Setting walkOnWaterOnePenalty;
    public final baritone.api.Settings$Setting followOffsetDirection;
    public final baritone.api.Settings$Setting acceptableThrowawayItems;
    public final baritone.api.Settings$Setting allowBreak;
    public final baritone.api.Settings$Setting buildRepeatSneaky;
    public final baritone.api.Settings$Setting simplifyUnloadedYCoord;
    public final baritone.api.Settings$Setting allowDiagonalAscend;
    public final baritone.api.Settings$Setting allowWalkOnBottomSlab;
    public final baritone.api.Settings$Setting schematicOrientationY;
    public final baritone.api.Settings$Setting blockFreeLook;
    public final baritone.api.Settings$Setting colorBlocksToWalkInto;
    public final baritone.api.Settings$Setting blocksToAvoidBreaking;
    public final baritone.api.Settings$Setting movementTimeoutTicks;
    public final baritone.api.Settings$Setting skipFailedLayers;
    public final baritone.api.Settings$Setting blacklistClosestOnFailure;
    public final baritone.api.Settings$Setting colorSelectionPos2;
    public final baritone.api.Settings$Setting goalBreakFromAbove;
    public final baritone.api.Settings$Setting goalRenderLineWidthPixels;
    public final baritone.api.Settings$Setting backfill;
    public final baritone.api.Settings$Setting pathHistoryCutoffAmount;
    public final baritone.api.Settings$Setting allowPlace;
    public final baritone.api.Settings$Setting selectionOpacity;
    public final baritone.api.Settings$Setting freeLook;
    public final baritone.api.Settings$Setting legitMineYLevel;
    public final baritone.api.Settings$Setting assumeExternalAutoTool;
    public final baritone.api.Settings$Setting allowOnlyExposedOres;
    public final baritone.api.Settings$Setting overshootTraverse;
    public final baritone.api.Settings$Setting renderSelectionBoxesIgnoreDepth;
    public final baritone.api.Settings$Setting colorBlocksToPlace;
    public final baritone.api.Settings$Setting colorBlocksToBreak;
    public final baritone.api.Settings$Setting minYLevelWhileMining;
    public final baritone.api.Settings$Setting notificationOnBuildFinished;
    public final baritone.api.Settings$Setting prefixControl;
    public final baritone.api.Settings$Setting cachedChunksExpirySeconds;
    public final baritone.api.Settings$Setting splicePath;
    public final baritone.api.Settings$Setting chatControlAnyway;
    public final baritone.api.Settings$Setting notificationOnMineFail;
    public final baritone.api.Settings$Setting censorRanCommands;
    public final baritone.api.Settings$Setting allowOvershootDiagonalDescend;
    public final baritone.api.Settings$Setting renderPath;
    public final baritone.api.Settings$Setting axisHeight;
    public final baritone.api.Settings$Setting assumeWalkOnWater;
    public final baritone.api.Settings$Setting echoCommands;
    public final baritone.api.Settings$Setting maxCachedWorldScanCount;
    public final baritone.api.Settings$Setting colorGoalBox;
    public final baritone.api.Settings$Setting okIfAir;
    public final baritone.api.Settings$Setting exploreForBlocks;
    public final baritone.api.Settings$Setting pathThroughCachedOnly;
    public final baritone.api.Settings$Setting pathRenderLineWidthPixels;
    public final baritone.api.Settings$Setting maxCostIncrease;
    public final baritone.api.Settings$Setting chunkCaching;
    public final baritone.api.Settings$Setting allowJumpAt256;
    public final baritone.api.Settings$Setting colorSelectionPos1;
    public final baritone.api.Settings$Setting shortBaritonePrefix;
    public final baritone.api.Settings$Setting renderCachedChunks;
    public final baritone.api.Settings$Setting disableCompletionCheck;
    public final baritone.api.Settings$Setting inventoryMoveOnlyIfStationary;
    public final baritone.api.Settings$Setting planAheadPrimaryTimeoutMS;
    public final baritone.api.Settings$Setting replantNetherWart;
    public final baritone.api.Settings$Setting toastTimer;
    public final baritone.api.Settings$Setting layerHeight;
    public final baritone.api.Settings$Setting allowParkourAscend;
    public final baritone.api.Settings$Setting pathingMaxChunkBorderFetch;
    public final baritone.api.Settings$Setting okIfWater;
    public final baritone.api.Settings$Setting planAheadFailureTimeoutMS;
    public final baritone.api.Settings$Setting sprintInWater;
    public final baritone.api.Settings$Setting assumeWalkOnLava;
    public final baritone.api.Settings$Setting buildSubstitutes;
    public final baritone.api.Settings$Setting repackOnAnyBlockChange;
    public final baritone.api.Settings$Setting extendCacheOnThreshold;
    public final baritone.api.Settings$Setting jumpPenalty;
    public final baritone.api.Settings$Setting buildSkipBlocks;
    public final baritone.api.Settings$Setting rightClickSpeed;
    public final baritone.api.Settings$Setting builderTickScanRadius;
    public final baritone.api.Settings$Setting forceInternalMining;
    public final baritone.api.Settings$Setting walkWhileBreaking;
    public final baritone.api.Settings$Setting avoidBreakingMultiplier;
    public final baritone.api.Settings$Setting blocksToAvoid;
    public final baritone.api.Settings$Setting renderGoalIgnoreDepth;
    public final baritone.api.Settings$Setting mineGoalUpdateInterval;
    public final baritone.api.Settings$Setting maxPathHistoryLength;
    public final baritone.api.Settings$Setting avoidUpdatingFallingBlocks;
    public final baritone.api.Settings$Setting buildIgnoreDirection;
    public final baritone.api.Settings$Setting legitMine;
    public final baritone.api.Settings$Setting worldExploringChunkOffset;
    public final baritone.api.Settings$Setting allowInventory;
    public final baritone.api.Settings$Setting logger;
    public final baritone.api.Settings$Setting followOffsetDistance;
    public final baritone.api.Settings$Setting buildIgnoreBlocks;
    public final baritone.api.Settings$Setting mobSpawnerAvoidanceCoefficient;
    public final baritone.api.Settings$Setting yLevelBoxSize;
    public final baritone.api.Settings$Setting mineScanDroppedItems;
    public final baritone.api.Settings$Setting renderSelectionCorners;
    public final baritone.api.Settings$Setting planningTickLookahead;
    public final baritone.api.Settings$Setting colorInvertedGoalBox;
    public final baritone.api.Settings$Setting pauseMiningForFallingBlocks;

    // ========== МЕТОДЫ ==========

    private static void lambda$new$0(switch.adZ arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: switch.vm.ES, switch.nC.finally, switch.gu.float
        // Доступ к полям: switch.vm.volatile
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.util.List getAllValuesByType(java.lang.Class arg0) {
        // Байткод инструкций: 30
        // Вызовы методов: java.util.ArrayList.<init>, java.util.List.iterator, java.util.Iterator.hasNext, java.util.Iterator.next, baritone.api.Settings$Setting.getValueClass
        // Доступ к полям: baritone.api.Settings.allSettings
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    Settings() {
        // Байткод инструкций: 1793
        // Строковые константы: ".", "schematic", "Duplicate setting name"
        // Числовые константы: 20.0, 2.0, 2.0, 3.0, 0.1 и еще 22
        // Вызовы методов: java.lang.Object.<init>, java.lang.Boolean.valueOf, baritone.api.Settings$Setting.<init>, java.util.ArrayList.<init>, java.lang.Integer.valueOf и другие...
        // Доступ к полям: baritone.api.Settings.autoEating, baritone.api.Settings.allowBreak, baritone.api.Settings.allowBreakAnyway, baritone.api.Settings.allowSprint, baritone.api.Settings.allowPlace
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
