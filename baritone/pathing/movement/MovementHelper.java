package baritone.pathing.movement;

// Декомпилировано с демаппингом из: baritone/pathing/movement/MovementHelper.class
// Версия Java: 60
// Обфусцированные имена заменены на читаемые

public abstract interface MovementHelper implements baritone.api.pathing.movement.ActionCosts, baritone.api.utils.Helper {

    // ========== МЕТОДЫ ==========

    public static boolean isLava(switch.sP arg0) {
        // Байткод инструкций: 17
        // Вызовы методов: switch.sP.finally, switch.tH.transient
        // Доступ к полям: switch.KF.instanceof, switch.KF.transient
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static boolean isGatePassable(baritone.api.utils.IPlayerContext arg0, switch.acA arg1, switch.acA arg2) {
        // Байткод инструкций: 24
        // Вызовы методов: switch.acA.equals, baritone.utils.BlockStateInterface.get, switch.sP.default, switch.sP.float, java.lang.Boolean.booleanValue
        // Доступ к полям: switch.zp.long
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static boolean fullyPassablePosition(baritone.utils.BlockStateInterface arg0, int arg1, int arg2, int arg3, switch.sP arg4) {
        // Байткод инструкций: 12
        // Вызовы методов: switch.acA$class.class, switch.sP.class
        // Доступ к полям: baritone.utils.BlockStateInterface.access, baritone.utils.BlockStateInterface.isPassableBlockPos, switch.TD.volatile
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static void switchToBestToolFor(baritone.api.utils.IPlayerContext arg0, switch.sP arg1) {
        // Байткод инструкций: 14
        // Вызовы методов: baritone.api.utils.IPlayerContext.player, baritone.utils.ToolSet.<init>, baritone.api.BaritoneAPI.getSettings, java.lang.Boolean.booleanValue, baritone.pathing.movement.MovementHelper.switchToBestToolFor
        // Доступ к полям: baritone.api.Settings.preferSilkTouch, baritone.api.Settings$Setting.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static boolean isWater(baritone.api.utils.IPlayerContext arg0, switch.acA arg1) {
        // Байткод инструкций: 5
        // Вызовы методов: baritone.utils.BlockStateInterface.get, baritone.pathing.movement.MovementHelper.isWater
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static void switchToBestToolFor(baritone.api.utils.IPlayerContext arg0, switch.sP arg1, baritone.utils.ToolSet arg2, boolean arg3) {
        // Байткод инструкций: 31
        // Вызовы методов: baritone.Baritone.settings, java.lang.Boolean.booleanValue, baritone.api.utils.IPlayerContext.player, switch.sP.default, baritone.utils.ToolSet.getBestSlot
        // Доступ к полям: baritone.api.Settings.autoTool, baritone.api.Settings$Setting.value, baritone.api.Settings.assumeExternalAutoTool, switch.qs.this, switch.Ys.class
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static boolean canPlaceAgainst(baritone.api.utils.IPlayerContext arg0, switch.acA arg1) {
        // Байткод инструкций: 7
        // Вызовы методов: baritone.utils.BlockStateInterface.<init>, baritone.pathing.movement.MovementHelper.canPlaceAgainst
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static boolean canWalkThrough(baritone.pathing.movement.CalculationContext arg0, int arg1, int arg2, int arg3) {
        // Байткод инструкций: 14
        // Вызовы методов: baritone.pathing.movement.CalculationContext.get, baritone.pathing.precompute.PrecomputedData.canWalkThrough
        // Доступ к полям: baritone.pathing.movement.CalculationContext.precomputedData, baritone.pathing.movement.CalculationContext.bsi
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static baritone.pathing.movement.MovementHelper$PlaceResult attemptToPlaceABlock(baritone.pathing.movement.MovementState arg0, baritone.api.IBaritone arg1, switch.acA arg2, boolean arg3, boolean arg4) {
        // Байткод инструкций: 250
        // Строковые константы: "bb pls get me some blocks. dir..."
        // Числовые константы: 0.5, 0.5, 0.5, 0.5
        // Вызовы методов: baritone.api.IBaritone.getPlayerContext, baritone.api.utils.RotationUtils.reachable, java.util.Optional.isPresent, java.util.Optional.get, baritone.pathing.movement.MovementState$MovementTarget.<init> и другие...
        // Доступ к полям: baritone.pathing.movement.Movement.HORIZONTALS_BUT_ALSO_DOWN_____SO_EVERY_DIRECTION_EXCEPT_UP, baritone.api.utils.Helper.HELPER, baritone.api.pathing.movement.MovementStatus.UNREACHABLE, baritone.pathing.movement.MovementHelper$PlaceResult.NO_OPTION, switch.acN$class.float
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static boolean canWalkThrough(baritone.utils.BlockStateInterface arg0, int arg1, int arg2, int arg3) {
        // Байткод инструкций: 11
        // Вызовы методов: baritone.utils.BlockStateInterface.get0, baritone.pathing.movement.MovementHelper.canWalkThrough
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static boolean canWalkOn(baritone.api.utils.IPlayerContext arg0, switch.acA arg1) {
        // Байткод инструкций: 12
        // Вызовы методов: baritone.utils.BlockStateInterface.<init>, switch.acA.getX, switch.acA.getY, switch.acA.getZ, baritone.pathing.movement.MovementHelper.canWalkOn
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static boolean possiblyFlowing(switch.sP arg0) {
        // Байткод инструкций: 19
        // Вызовы методов: switch.sP.finally, switch.tH.transient, switch.Cu.class
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static boolean canWalkThrough(baritone.api.utils.IPlayerContext arg0, baritone.api.utils.BetterBlockPos arg1) {
        // Байткод инструкций: 12
        // Вызовы методов: baritone.utils.BlockStateInterface.<init>, baritone.pathing.movement.MovementHelper.canWalkThrough
        // Доступ к полям: baritone.api.utils.BetterBlockPos.x, baritone.api.utils.BetterBlockPos.y, baritone.api.utils.BetterBlockPos.z
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static boolean canWalkThrough(baritone.utils.BlockStateInterface arg0, int arg1, int arg2, int arg3, switch.sP arg4) {
        // Байткод инструкций: 22
        // Вызовы методов: baritone.pathing.movement.MovementHelper.canWalkThroughBlockState, baritone.pathing.movement.MovementHelper.canWalkThroughPosition
        // Доступ к полям: baritone.pathing.precompute.Ternary.YES, baritone.pathing.precompute.Ternary.NO
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static boolean isLiquid(baritone.api.utils.IPlayerContext arg0, switch.acA arg1) {
        // Байткод инструкций: 5
        // Вызовы методов: baritone.utils.BlockStateInterface.get, baritone.pathing.movement.MovementHelper.isLiquid
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static boolean canPlaceAgainst(baritone.utils.BlockStateInterface arg0, int arg1, int arg2, int arg3) {
        // Байткод инструкций: 11
        // Вызовы методов: baritone.utils.BlockStateInterface.get0, baritone.pathing.movement.MovementHelper.canPlaceAgainst
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static baritone.pathing.precompute.Ternary canWalkOnBlockState(switch.sP arg0) {
        // Байткод инструкций: 116
        // Вызовы методов: switch.sP.default, baritone.pathing.movement.MovementHelper.isBlockNormalCube, baritone.Baritone.settings, java.lang.Boolean.booleanValue, baritone.pathing.movement.MovementHelper.isWater и другие...
        // Доступ к полям: switch.wy.fT, switch.wy.VE, switch.wy.mN, baritone.pathing.precompute.Ternary.YES, switch.wy.SZ
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static boolean isWater(switch.sP arg0) {
        // Байткод инструкций: 17
        // Вызовы методов: switch.sP.finally, switch.tH.transient
        // Доступ к полям: switch.KF.volatile, switch.KF.float
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static boolean canWalkOnPosition(baritone.utils.BlockStateInterface arg0, int arg1, int arg2, int arg3, switch.sP arg4) {
        // Байткод инструкций: 87
        // Вызовы методов: switch.sP.default, baritone.pathing.movement.MovementHelper.isWater, baritone.utils.BlockStateInterface.get0, baritone.pathing.movement.MovementHelper.isFlowing, switch.sP.finally и другие...
        // Доступ к полям: switch.wy.id, switch.KF.float, baritone.api.Settings.assumeWalkOnWater, baritone.api.Settings$Setting.value, baritone.api.Settings.assumeWalkOnLava
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static boolean canWalkOn(baritone.api.utils.IPlayerContext arg0, baritone.api.utils.BetterBlockPos arg1, switch.sP arg2) {
        // Байткод инструкций: 13
        // Вызовы методов: baritone.utils.BlockStateInterface.<init>, baritone.pathing.movement.MovementHelper.canWalkOn
        // Доступ к полям: baritone.api.utils.BetterBlockPos.x, baritone.api.utils.BetterBlockPos.y, baritone.api.utils.BetterBlockPos.z
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static boolean avoidWalkingInto(switch.sP arg0) {
        // Байткод инструкций: 35
        // Вызовы методов: switch.sP.default, switch.sP.finally, switch.tH.protected
        // Доступ к полям: switch.wy.fT, switch.wy.py, switch.wy.Zq, switch.wy.pn, switch.wy.It
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static boolean isBlockNormalCube(switch.sP arg0) {
        // Байткод инструкций: 30
        // Вызовы методов: switch.sP.default, switch.sP.catch, switch.zC.class
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static boolean canUseFrostWalker(baritone.pathing.movement.CalculationContext arg0, switch.sP arg1) {
        // Байткод инструкций: 19
        // Вызовы методов: switch.sP.continue, switch.sP.float, java.lang.Integer.intValue
        // Доступ к полям: baritone.pathing.movement.CalculationContext.frostWalker, switch.Nn.void, switch.uT.while
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static boolean canUseFrostWalker(baritone.api.utils.IPlayerContext arg0, switch.acA arg1) {
        // Байткод инструкций: 24
        // Вызовы методов: baritone.utils.BlockStateInterface.get, baritone.api.utils.IPlayerContext.player, switch.Ad.float, switch.sP.continue, switch.sP.float
        // Доступ к полям: switch.Nn.void, switch.uT.while
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static boolean canWalkThrough(baritone.pathing.movement.CalculationContext arg0, int arg1, int arg2, int arg3, switch.sP arg4) {
        // Байткод инструкций: 10
        // Вызовы методов: baritone.pathing.precompute.PrecomputedData.canWalkThrough
        // Доступ к полям: baritone.pathing.movement.CalculationContext.precomputedData, baritone.pathing.movement.CalculationContext.bsi
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static boolean fullyPassable(baritone.pathing.movement.CalculationContext arg0, int arg1, int arg2, int arg3) {
        // Байткод инструкций: 11
        // Вызовы методов: baritone.pathing.movement.CalculationContext.get, baritone.pathing.movement.MovementHelper.fullyPassable
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static boolean avoidBreaking(baritone.utils.BlockStateInterface arg0, int arg1, int arg2, int arg3, switch.sP arg4) {
        // Байткод инструкций: 77
        // Вызовы методов: baritone.utils.pathing.BetterWorldBorder.canPlaceAt, switch.sP.default, baritone.Baritone.settings, java.util.List.contains, baritone.pathing.movement.MovementHelper.avoidAdjacentBreaking и другие...
        // Доступ к полям: baritone.utils.BlockStateInterface.worldBorder, baritone.api.Settings.blocksToDisallowBreaking, baritone.api.Settings$Setting.value, switch.wy.wz
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static boolean isFlowing(int arg0, int arg1, int arg2, switch.sP arg3, baritone.utils.BlockStateInterface arg4) {
        // Байткод инструкций: 62
        // Вызовы методов: switch.sP.finally, switch.tH.transient, switch.Cu.class, baritone.utils.BlockStateInterface.get0, baritone.pathing.movement.MovementHelper.possiblyFlowing и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static boolean mustBeSolidToWalkOn(baritone.pathing.movement.CalculationContext arg0, int arg1, int arg2, int arg3, switch.sP arg4) {
        // Байткод инструкций: 101
        // Вызовы методов: switch.sP.default, switch.sP.finally, switch.tH.protected, switch.sP.float, java.lang.Boolean.booleanValue и другие...
        // Доступ к полям: switch.wy.SZ, switch.wy.iO, switch.Mm.while, switch.rc.volatile, switch.bp.boolean
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static void moveTowards(baritone.api.utils.IPlayerContext arg0, baritone.pathing.movement.MovementState arg1, switch.acA arg2) {
        // Байткод инструкций: 29
        // Вызовы методов: baritone.api.utils.IPlayerContext.playerHead, baritone.api.utils.VecUtils.getBlockPosCenter, baritone.api.utils.IPlayerContext.playerRotations, baritone.api.utils.RotationUtils.calcRotationFromVec3d, baritone.api.utils.Rotation.yaw
        // Доступ к полям: switch.yL.continue, baritone.api.utils.input.Input.MOVE_FORWARD
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static boolean canWalkOn(baritone.utils.BlockStateInterface arg0, int arg1, int arg2, int arg3, switch.sP arg4) {
        // Байткод инструкций: 22
        // Вызовы методов: baritone.pathing.movement.MovementHelper.canWalkOnBlockState, baritone.pathing.movement.MovementHelper.canWalkOnPosition
        // Доступ к полям: baritone.pathing.precompute.Ternary.YES, baritone.pathing.precompute.Ternary.NO
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static boolean canWalkOn(baritone.utils.BlockStateInterface arg0, int arg1, int arg2, int arg3) {
        // Байткод инструкций: 11
        // Вызовы методов: baritone.utils.BlockStateInterface.get0, baritone.pathing.movement.MovementHelper.canWalkOn
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static boolean canWalkOn(baritone.pathing.movement.CalculationContext arg0, int arg1, int arg2, int arg3, switch.sP arg4) {
        // Байткод инструкций: 10
        // Вызовы методов: baritone.pathing.precompute.PrecomputedData.canWalkOn
        // Доступ к полям: baritone.pathing.movement.CalculationContext.precomputedData, baritone.pathing.movement.CalculationContext.bsi
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static baritone.pathing.precompute.Ternary canWalkThroughBlockState(switch.sP arg0) {
        // Байткод инструкций: 140
        // Вызовы методов: switch.sP.default, baritone.Baritone.settings, java.util.List.contains, switch.sP.finally, switch.tH.protected и другие...
        // Доступ к полям: baritone.pathing.precompute.Ternary.YES, switch.wy.gd, switch.wy.It, switch.wy.pn, switch.wy.fH
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static boolean isReplaceable(int arg0, int arg1, int arg2, switch.sP arg3, baritone.utils.BlockStateInterface arg4) {
        // Байткод инструкций: 48
        // Вызовы методов: switch.sP.default, baritone.utils.BlockStateInterface.worldContainsLoadedChunk, switch.sP.float, java.lang.Integer.intValue, switch.sP.continue
        // Доступ к полям: switch.JG.boolean, switch.wy.iQ, switch.wy.ih
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static boolean canWalkOn(baritone.api.utils.IPlayerContext arg0, baritone.api.utils.BetterBlockPos arg1) {
        // Байткод инструкций: 12
        // Вызовы методов: baritone.utils.BlockStateInterface.<init>, baritone.pathing.movement.MovementHelper.canWalkOn
        // Доступ к полям: baritone.api.utils.BetterBlockPos.x, baritone.api.utils.BetterBlockPos.y, baritone.api.utils.BetterBlockPos.z
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static boolean isReplacable(int arg0, int arg1, int arg2, switch.sP arg3, baritone.utils.BlockStateInterface arg4) {
        // Байткод инструкций: 7
        // Вызовы методов: baritone.pathing.movement.MovementHelper.isReplaceable
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static boolean canPlaceAgainst(baritone.utils.BlockStateInterface arg0, switch.acA arg1) {
        // Байткод инструкций: 9
        // Вызовы методов: switch.acA.getX, switch.acA.getY, switch.acA.getZ, baritone.pathing.movement.MovementHelper.canPlaceAgainst
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static boolean isHorizontalBlockPassable(switch.acA arg0, switch.sP arg1, switch.acA arg2, switch.Rd arg3) {
        // Байткод инструкций: 68
        // Вызовы методов: switch.acA.equals, switch.sP.float, switch.FV.super, java.lang.Boolean.booleanValue, switch.acA.north и другие...
        // Доступ к полям: switch.Ea.iP, switch.FV$class.volatile, switch.FV$class.float
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static boolean avoidAdjacentBreaking(baritone.utils.BlockStateInterface arg0, int arg1, int arg2, int arg3, boolean arg4) {
        // Байткод инструкций: 85
        // Вызовы методов: baritone.utils.BlockStateInterface.get0, switch.sP.default, baritone.Baritone.settings, java.lang.Boolean.booleanValue, switch.to.else и другие...
        // Доступ к полям: baritone.api.Settings.avoidUpdatingFallingBlocks, baritone.api.Settings$Setting.value, baritone.api.Settings.strictLiquidCheck, switch.uT.while
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static boolean canPlaceAgainst(baritone.utils.BlockStateInterface arg0, int arg1, int arg2, int arg3, switch.sP arg4) {
        // Байткод инструкций: 27
        // Вызовы методов: baritone.utils.pathing.BetterWorldBorder.canPlaceAt, baritone.pathing.movement.MovementHelper.isBlockNormalCube, switch.sP.default
        // Доступ к полям: baritone.utils.BlockStateInterface.worldBorder, switch.wy.Dn
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static boolean fullyPassable(baritone.api.utils.IPlayerContext arg0, switch.acA arg1) {
        // Байткод инструкций: 33
        // Вызовы методов: baritone.api.utils.IPlayerContext.world, switch.afp.getBlockState, baritone.pathing.movement.MovementHelper.fullyPassableBlockState, baritone.utils.BlockStateInterface.<init>, switch.acA.getX
        // Доступ к полям: baritone.pathing.precompute.Ternary.YES, baritone.pathing.precompute.Ternary.NO
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static boolean isTransparent(switch.zC arg0) {
        // Байткод инструкций: 16
        // Доступ к полям: switch.wy.FY, switch.wy.lC
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static boolean canWalkThroughPosition(baritone.utils.BlockStateInterface arg0, int arg1, int arg2, int arg3, switch.sP arg4) {
        // Байткод инструкций: 102
        // Вызовы методов: switch.sP.default, baritone.pathing.movement.MovementHelper.canWalkOn, baritone.utils.BlockStateInterface.worldContainsLoadedChunk, switch.sP.float, java.lang.Integer.intValue и другие...
        // Доступ к полям: switch.JG.boolean, baritone.api.Settings.assumeWalkOnWater, baritone.api.Settings$Setting.value, baritone.utils.BlockStateInterface.access, switch.acA.ZERO
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static double getMiningDurationTicks(baritone.pathing.movement.CalculationContext arg0, int arg1, int arg2, int arg3, boolean arg4) {
        // Байткод инструкций: 12
        // Вызовы методов: baritone.pathing.movement.CalculationContext.get, baritone.pathing.movement.MovementHelper.getMiningDurationTicks
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public static boolean isBottomSlab(switch.sP arg0) {
        // Байткод инструкций: 15
        // Вызовы методов: switch.sP.default, switch.sP.float
        // Доступ к полям: switch.Mm.while, switch.rc.volatile
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static double getMiningDurationTicks(baritone.pathing.movement.CalculationContext arg0, int arg1, int arg2, int arg3, switch.sP arg4, boolean arg5) {
        // Байткод инструкций: 96
        // Числовые константы: 1000000.0, 1000000.0, 1000000.0, 1000000.0, 1000000.0
        // Вызовы методов: baritone.pathing.movement.MovementHelper.canWalkThrough, switch.sP.finally, switch.tH.protected, baritone.pathing.movement.CalculationContext.breakCostMultiplierAt, baritone.pathing.movement.MovementHelper.avoidBreaking и другие...
        // Доступ к полям: baritone.pathing.movement.CalculationContext.bsi, baritone.pathing.movement.CalculationContext.toolSet, baritone.pathing.movement.CalculationContext.breakBlockAdditionalCost
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public static boolean fullyPassable(baritone.pathing.movement.CalculationContext arg0, int arg1, int arg2, int arg3, switch.sP arg4) {
        // Байткод инструкций: 10
        // Вызовы методов: baritone.pathing.precompute.PrecomputedData.fullyPassable
        // Доступ к полям: baritone.pathing.movement.CalculationContext.precomputedData, baritone.pathing.movement.CalculationContext.bsi
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static baritone.pathing.precompute.Ternary fullyPassableBlockState(switch.sP arg0) {
        // Байткод инструкций: 82
        // Вызовы методов: switch.sP.default, switch.sP.finally, switch.tH.protected, switch.sP.class, switch.zC.public и другие...
        // Доступ к полям: baritone.pathing.precompute.Ternary.YES, switch.wy.gd, switch.wy.It, switch.wy.iO, switch.wy.SZ
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static boolean canWalkOn(baritone.pathing.movement.CalculationContext arg0, int arg1, int arg2, int arg3) {
        // Байткод инструкций: 11
        // Вызовы методов: baritone.pathing.movement.CalculationContext.get, baritone.pathing.movement.MovementHelper.canWalkOn
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static boolean isLiquid(switch.sP arg0) {
        // Байткод инструкций: 10
        // Вызовы методов: switch.sP.finally, switch.tH.protected
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static boolean isDoorPassable(baritone.api.utils.IPlayerContext arg0, switch.acA arg1, switch.acA arg2) {
        // Байткод инструкций: 24
        // Вызовы методов: switch.acA.equals, baritone.utils.BlockStateInterface.get, switch.sP.default, baritone.pathing.movement.MovementHelper.isHorizontalBlockPassable
        // Доступ к полям: switch.Nu.continue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

}
