package com.sun.jna.platform;

// Декомпилировано с демаппингом из: com/sun/jna/platform/WindowUtils$NativeWindowUtils.class
// Версия Java: 49
// Обфусцированные имена заменены на читаемые

public abstract class WindowUtils$NativeWindowUtils {

    // ========== МЕТОДЫ ==========

    public WindowUtils$NativeWindowUtils() {
        // Байткод инструкций: 3
        // Вызовы методов: java.lang.Object.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected java.awt.Window getWindow(java.awt.Component arg0) {
        // Байткод инструкций: 11
        // Вызовы методов: javax.swing.SwingUtilities.getWindowAncestor
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected void whenDisplayable(java.awt.Component arg0, java.lang.Runnable arg1) {
        // Байткод инструкций: 35
        // Вызовы методов: java.awt.Component.isDisplayable, java.awt.Component.isVisible, java.lang.Runnable.run, com.sun.jna.platform.WindowUtils$NativeWindowUtils.getWindow, com.sun.jna.platform.WindowUtils$NativeWindowUtils$1.<init>
        // Доступ к полям: com.sun.jna.platform.WindowUtils$Holder.requiresVisible
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected java.awt.image.Raster toRaster(java.awt.Shape arg0) {
        // Байткод инструкций: 61
        // Вызовы методов: java.awt.Shape.getBounds, java.awt.image.BufferedImage.<init>, java.awt.image.BufferedImage.createGraphics, java.awt.Graphics2D.setColor, java.awt.Graphics2D.fillRect и другие...
        // Доступ к полям: com.sun.jna.platform.WindowUtils.MASK_NONE, java.awt.Rectangle.width, java.awt.Rectangle.height, java.awt.Rectangle.x, java.awt.Rectangle.y
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected java.awt.image.Raster toRaster(java.awt.Component arg0, javax.swing.Icon arg1) {
        // Байткод инструкций: 52
        // Вызовы методов: javax.swing.Icon.getIconWidth, javax.swing.Icon.getIconHeight, java.awt.Rectangle.<init>, java.awt.image.BufferedImage.<init>, java.awt.image.BufferedImage.createGraphics и другие...
        // Доступ к полям: java.awt.Rectangle.width, java.awt.Rectangle.height, java.awt.AlphaComposite.Clear, java.awt.AlphaComposite.SrcOver
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected java.awt.Shape toShape(java.awt.image.Raster arg0) {
        // Байткод инструкций: 21
        // Вызовы методов: java.awt.Rectangle.<init>, java.awt.geom.Area.<init>, com.sun.jna.platform.WindowUtils$NativeWindowUtils$3.<init>, com.sun.jna.platform.RasterRangesUtils.outputOccupiedRanges
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void setWindowAlpha(java.awt.Window arg0, float arg1) {
        // Байткод инструкций: 1
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean isWindowAlphaSupported() {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public java.awt.GraphicsConfiguration getAlphaCompatibleGraphicsConfiguration() {
        // Байткод инструкций: 8
        // Вызовы методов: java.awt.GraphicsEnvironment.getLocalGraphicsEnvironment, java.awt.GraphicsEnvironment.getDefaultScreenDevice, java.awt.GraphicsDevice.getDefaultConfiguration
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void setWindowTransparent(java.awt.Window arg0, boolean arg1) {
        // Байткод инструкций: 1
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void setDoubleBuffered(java.awt.Component arg0, boolean arg1) {
        // Байткод инструкций: 43
        // Вызовы методов: javax.swing.JComponent.setDoubleBuffered, javax.swing.JRootPane.setDoubleBuffered, java.awt.Container.getComponents, com.sun.jna.platform.WindowUtils$NativeWindowUtils.setDoubleBuffered
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void setLayersTransparent(java.awt.Window arg0, boolean arg1) {
        // Байткод инструкций: 129
        // Строковые константы: "transparent-old-opaque", "transparent-old-opaque", "transparent-old-opaque" и еще 9
        // Вызовы методов: java.awt.Color.<init>, javax.swing.RootPaneContainer.getRootPane, javax.swing.JRootPane.getLayeredPane, javax.swing.JRootPane.getContentPane, javax.swing.JLayeredPane.isOpaque и другие...
        // Доступ к полям: java.lang.Boolean.TRUE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void setMask(java.awt.Component arg0, java.awt.image.Raster arg1) {
        // Байткод инструкций: 5
        // Строковые константы: "Window masking is not availabl..."
        // Вызовы методов: java.lang.UnsupportedOperationException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void setWindowMask(java.awt.Component arg0, java.awt.image.Raster arg1) {
        // Байткод инструкций: 21
        // Строковые константы: "Component must be heavyweight:..."
        // Вызовы методов: java.awt.Component.isLightweight, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.lang.IllegalArgumentException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setWindowMask(java.awt.Component arg0, java.awt.Shape arg1) {
        // Байткод инструкций: 7
        // Вызовы методов: com.sun.jna.platform.WindowUtils$NativeWindowUtils.toRaster, com.sun.jna.platform.WindowUtils$NativeWindowUtils.setWindowMask
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setWindowMask(java.awt.Component arg0, javax.swing.Icon arg1) {
        // Байткод инструкций: 8
        // Вызовы методов: com.sun.jna.platform.WindowUtils$NativeWindowUtils.toRaster, com.sun.jna.platform.WindowUtils$NativeWindowUtils.setWindowMask
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void setForceHeavyweightPopups(java.awt.Window arg0, boolean arg1) {
        // Байткод инструкций: 47
        // Строковые константы: "jna.force_hw_popups", "true"
        // Вызовы методов: java.awt.Window.getOwnedWindows, java.awt.Window.dispose, java.lang.System.getProperty, java.lang.Boolean.valueOf, java.lang.Boolean.booleanValue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
