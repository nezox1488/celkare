package baritone.utils;

// Декомпилировано с демаппингом из: baritone/utils/IRenderer.class
// Версия Java: 60
// Обфусцированные имена заменены на читаемые

public abstract interface IRenderer {

    // ========== ПОЛЯ ==========
    public static final switch.qQ buffer;
    public static final switch.rM tessellator;
    public static final switch.BV renderManager;
    public static final baritone.api.Settings settings;

    // ========== МЕТОДЫ ==========

    public static void drawAABB(switch.finally arg0, switch.acz arg1) {
        // Байткод инструкций: 335
        // Вызовы методов: switch.BV.super, switch.BV.protected, switch.BV.class, switch.acz.class, switch.finally.class и другие...
        // Доступ к полям: baritone.utils.IRenderer.renderManager, baritone.utils.IRenderer.buffer, switch.oI.default, switch.acz.instanceof, switch.acz.class
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void startLines(java.awt.Color arg0, float arg1, float arg2, boolean arg3) {
        // Байткод инструкций: 21
        // Вызовы методов: org.lwjgl.opengl.GL11.glEnable, com.mojang.blaze3d.systems.RenderSystem.enableBlend, com.mojang.blaze3d.systems.RenderSystem.blendFuncSeparate, baritone.utils.IRenderer.glColor, com.mojang.blaze3d.systems.RenderSystem.lineWidth
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void startLines(java.awt.Color arg0, float arg1, boolean arg2) {
        // Байткод инструкций: 6
        // Числовые константы: 0.4
        // Вызовы методов: baritone.utils.IRenderer.startLines
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void drawAABB(switch.finally arg0, switch.acz arg1, double arg2) {
        // Байткод инструкций: 8
        // Вызовы методов: switch.acz.volatile, baritone.utils.IRenderer.drawAABB
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void endLines(boolean arg0) {
        // Байткод инструкций: 11
        // Вызовы методов: com.mojang.blaze3d.systems.RenderSystem.enableDepthTest, com.mojang.blaze3d.systems.RenderSystem.depthMask, com.mojang.blaze3d.systems.RenderSystem.enableTexture, com.mojang.blaze3d.systems.RenderSystem.disableBlend, org.lwjgl.opengl.GL11.glDisable
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void glColor(java.awt.Color arg0, float arg1) {
        // Байткод инструкций: 16
        // Вызовы методов: java.awt.Color.getColorComponents, com.mojang.blaze3d.systems.RenderSystem.color4f
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
