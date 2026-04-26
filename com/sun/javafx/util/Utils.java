package com.sun.javafx.util;

// Декомпилировано с демаппингом из: com/sun/javafx/util/Utils.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

public class Utils {

    // ========== ПОЛЯ ==========
    static final boolean $assertionsDisabled;

    // ========== МЕТОДЫ ==========

    public Utils() {
        // Байткод инструкций: 3
        // Вызовы методов: java.lang.Object.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static float clamp(float arg0, float arg1, float arg2) {
        // Байткод инструкций: 16
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public static int clamp(int arg0, int arg1, int arg2) {
        // Байткод инструкций: 14
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static double clamp(double arg0, double arg1, double arg2) {
        // Байткод инструкций: 16
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public static long clamp(long arg0, long arg1, long arg2) {
        // Байткод инструкций: 16
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public static double clampMin(double arg0, double arg1) {
        // Байткод инструкций: 9
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public static int clampMax(int arg0, int arg1) {
        // Байткод инструкций: 8
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static double nearest(double arg0, double arg1, double arg2) {
        // Байткод инструкций: 17
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public static java.lang.String stripQuotes(java.lang.String arg0) {
        // Байткод инструкций: 56
        // Вызовы методов: java.lang.String.length, java.lang.String.charAt, java.lang.String.substring и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.lang.String[] split(java.lang.String arg0, java.lang.String arg1) {
        // Байткод инструкций: 84
        // Вызовы методов: java.lang.String.length, java.util.ArrayList.<init>, java.lang.String.indexOf, java.lang.String.substring, java.util.List.add и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static boolean contains(java.lang.String arg0, java.lang.String arg1) {
        // Байткод инструкций: 37
        // Вызовы методов: java.lang.String.length, java.lang.String.indexOf
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static double calculateBrightness(javafx.scene.paint.Color arg0) {
        // Байткод инструкций: 15
        // Числовые константы: 0.3, 0.59, 0.11
        // Вызовы методов: javafx.scene.paint.Color.getRed, javafx.scene.paint.Color.getGreen, javafx.scene.paint.Color.getBlue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public static javafx.scene.paint.Color deriveColor(javafx.scene.paint.Color arg0, double arg1) {
        // Байткод инструкций: 207
        // Числовые константы: 0.85, 1.6, 0.6, 0.5, 0.9 и еще 9
        // Вызовы методов: com.sun.javafx.util.Utils.calculateBrightness, javafx.scene.paint.Color.getRed, javafx.scene.paint.Color.getGreen, javafx.scene.paint.Color.getBlue, com.sun.javafx.util.Utils.RGBtoHSB и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static javafx.scene.paint.Color interpolateLinear(double arg0, javafx.scene.paint.Color arg1, javafx.scene.paint.Color arg2) {
        // Байткод инструкций: 49
        // Вызовы методов: com.sun.javafx.util.Utils.convertSRGBtoLinearRGB, javafx.scene.paint.Color.getRed, javafx.scene.paint.Color.getGreen, javafx.scene.paint.Color.getBlue, javafx.scene.paint.Color.getOpacity
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static javafx.scene.paint.Color ladder(double arg0, javafx.scene.paint.Stop[] arg1) {
        // Байткод инструкций: 49
        // Вызовы методов: javafx.scene.paint.Stop.getOffset, javafx.scene.paint.Stop.getColor, com.sun.javafx.util.Utils.interpolateLinear
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static javafx.scene.paint.Color ladder(javafx.scene.paint.Color arg0, javafx.scene.paint.Stop[] arg1) {
        // Байткод инструкций: 5
        // Вызовы методов: com.sun.javafx.util.Utils.calculateBrightness, com.sun.javafx.util.Utils.ladder
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static double[] HSBtoRGB(double arg0, double arg1, double arg2) {
        // Байткод инструкций: 134
        // Числовые константы: 360.0, 360.0, 360.0, 360.0, 6.0
        // Вызовы методов: java.lang.Math.floor и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static double[] RGBtoHSB(double arg0, double arg1, double arg2) {
        // Байткод инструкций: 144
        // Числовые константы: 2.0, 4.0, 6.0, 360.0
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static javafx.scene.paint.Color convertSRGBtoLinearRGB(javafx.scene.paint.Color arg0) {
        // Байткод инструкций: 70
        // Числовые константы: 0.04045, 12.92, 0.055, 1.055, 2.4
        // Вызовы методов: javafx.scene.paint.Color.getRed, javafx.scene.paint.Color.getGreen, javafx.scene.paint.Color.getBlue, java.lang.Math.pow, javafx.scene.paint.Color.getOpacity и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static javafx.scene.paint.Color convertLinearRGBtoSRGB(javafx.scene.paint.Color arg0) {
        // Байткод инструкций: 70
        // Числовые константы: 0.0031308, 12.92, 1.055, 0.4166666666666667, 0.055
        // Вызовы методов: javafx.scene.paint.Color.getRed, javafx.scene.paint.Color.getGreen, javafx.scene.paint.Color.getBlue, java.lang.Math.pow, javafx.scene.paint.Color.getOpacity и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static double sum(double[] arg0) {
        // Байткод инструкций: 30
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public static javafx.geometry.Point2D pointRelativeTo(javafx.scene.Node arg0, javafx.scene.Node arg1, javafx.geometry.HPos arg2, javafx.geometry.VPos arg3, double arg4, double arg5, boolean arg6) {
        // Байткод инструкций: 18
        // Вызовы методов: javafx.scene.Node.getLayoutBounds, javafx.geometry.Bounds.getWidth, javafx.geometry.Bounds.getHeight, com.sun.javafx.util.Utils.pointRelativeTo
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static javafx.geometry.Point2D pointRelativeTo(javafx.scene.Node arg0, double arg1, double arg2, javafx.geometry.HPos arg3, javafx.geometry.VPos arg4, double arg5, double arg6, boolean arg7) {
        // Байткод инструкций: 89
        // Числовые константы: -1.0
        // Вызовы методов: com.sun.javafx.util.Utils.getBounds, javafx.scene.Node.getScene, javafx.scene.Node.getEffectiveNodeOrientation, com.sun.javafx.util.Utils.positionX, com.sun.javafx.util.Utils.positionY и другие...
        // Доступ к полям: javafx.geometry.NodeOrientation.RIGHT_TO_LEFT, javafx.geometry.HPos.LEFT, javafx.geometry.HPos.RIGHT, javafx.geometry.HPos.CENTER
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static javafx.geometry.Point2D pointRelativeTo(java.lang.Object arg0, double arg1, double arg2, double arg3, double arg4, javafx.geometry.HPos arg5, javafx.geometry.VPos arg6) {
        // Байткод инструкций: 139
        // Вызовы методов: com.sun.javafx.util.Utils.getBounds, com.sun.javafx.util.Utils.getScreen, com.sun.javafx.util.Utils.hasFullScreenStage, javafx.stage.Screen.getBounds, javafx.stage.Screen.getVisualBounds и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static double positionX(javafx.geometry.Bounds arg0, double arg1, javafx.geometry.HPos arg2) {
        // Байткод инструкций: 25
        // Вызовы методов: javafx.geometry.Bounds.getMinX, javafx.geometry.Bounds.getMaxX
        // Доступ к полям: javafx.geometry.HPos.CENTER, javafx.geometry.HPos.RIGHT, javafx.geometry.HPos.LEFT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    private static double positionY(javafx.geometry.Bounds arg0, double arg1, javafx.geometry.VPos arg2) {
        // Байткод инструкций: 25
        // Вызовы методов: javafx.geometry.Bounds.getMaxY, javafx.geometry.Bounds.getMinY
        // Доступ к полям: javafx.geometry.VPos.BOTTOM, javafx.geometry.VPos.CENTER, javafx.geometry.VPos.TOP
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    private static javafx.geometry.Bounds getBounds(java.lang.Object arg0) {
        // Байткод инструкций: 53
        // Вызовы методов: javafx.scene.Node.getLayoutBounds, javafx.scene.Node.localToScreen, javafx.geometry.BoundingBox.<init>, javafx.stage.Window.getX, javafx.stage.Window.getY и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static javafx.geometry.HPos getHPosOpposite(javafx.geometry.HPos arg0, javafx.geometry.VPos arg1) {
        // Байткод инструкций: 26
        // Доступ к полям: javafx.geometry.VPos.CENTER, javafx.geometry.HPos.LEFT, javafx.geometry.HPos.RIGHT, javafx.geometry.HPos.CENTER
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static javafx.geometry.VPos getVPosOpposite(javafx.geometry.HPos arg0, javafx.geometry.VPos arg1) {
        // Байткод инструкций: 32
        // Доступ к полям: javafx.geometry.HPos.CENTER, javafx.geometry.VPos.BASELINE, javafx.geometry.VPos.BOTTOM, javafx.geometry.VPos.TOP, javafx.geometry.VPos.CENTER
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static boolean hasFullScreenStage(javafx.stage.Screen arg0) {
        // Байткод инструкций: 42
        // Вызовы методов: java.security.AccessController.doPrivileged, java.util.List.iterator, java.util.Iterator.hasNext, java.util.Iterator.next, javafx.stage.Stage.isFullScreen
        // Доступ к полям: com.sun.javafx.FXPermissions.ACCESS_WINDOW_LIST_PERMISSION
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static boolean isQVGAScreen() {
        // Байткод инструкций: 31
        // Числовые константы: 320.0, 240.0, 240.0, 320.0
        // Вызовы методов: javafx.stage.Screen.getPrimary, javafx.stage.Screen.getBounds, javafx.geometry.Rectangle2D.getWidth, javafx.geometry.Rectangle2D.getHeight
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static javafx.stage.Screen getScreen(java.lang.Object arg0) {
        // Байткод инструкций: 18
        // Вызовы методов: com.sun.javafx.util.Utils.getBounds, javafx.geometry.Bounds.getMinX, javafx.geometry.Bounds.getMinY, javafx.geometry.Bounds.getWidth, javafx.geometry.Bounds.getHeight
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static javafx.stage.Screen getScreenForRectangle(javafx.geometry.Rectangle2D arg0) {
        // Байткод инструкций: 119
        // Числовые константы: 1.7976931348623157E308
        // Вызовы методов: javafx.stage.Screen.getScreens, javafx.geometry.Rectangle2D.getMinX, javafx.geometry.Rectangle2D.getMaxX, javafx.geometry.Rectangle2D.getMinY, javafx.geometry.Rectangle2D.getMaxY и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static javafx.stage.Screen getScreenForPoint(double arg0, double arg1) {
        // Байткод инструкций: 94
        // Числовые константы: 1.7976931348623157E308
        // Вызовы методов: javafx.stage.Screen.getScreens, java.util.List.iterator, java.util.Iterator.hasNext, java.util.Iterator.next, javafx.stage.Screen.getBounds и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static double getIntersectionLength(double arg0, double arg1, double arg2, double arg3) {
        // Байткод инструкций: 16
        // Вызовы методов: com.sun.javafx.util.Utils.getIntersectionLengthImpl
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    private static double getIntersectionLengthImpl(double arg0, double arg1, double arg2) {
        // Байткод инструкций: 21
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    private static double getOuterDistance(double arg0, double arg1, double arg2, double arg3) {
        // Байткод инструкций: 20
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    private static double getOuterDistance(double arg0, double arg1, double arg2) {
        // Байткод инструкций: 20
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public static void forceInit(java.lang.Class arg0) {
        // Байткод инструкций: 19
        // Вызовы методов: java.lang.Class.getName, java.lang.Class.getClassLoader, java.lang.Class.forName, java.lang.AssertionError.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static boolean assertionEnabled() {
        // Байткод инструкций: 15
        // Вызовы методов: java.lang.AssertionError.<init>
        // Доступ к полям: com.sun.javafx.util.Utils.$assertionsDisabled
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static boolean isWindows() {
        // Байткод инструкций: 2
        // Вызовы методов: com.sun.javafx.PlatformUtil.isWindows
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static boolean isMac() {
        // Байткод инструкций: 2
        // Вызовы методов: com.sun.javafx.PlatformUtil.isMac
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static boolean isUnix() {
        // Байткод инструкций: 2
        // Вызовы методов: com.sun.javafx.PlatformUtil.isUnix
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static java.lang.String convertUnicode(java.lang.String arg0) {
        // Байткод инструкций: 141
        // Строковые константы: "0123456789abcdef", "0123456789abcdef"
        // Вызовы методов: java.lang.String.toCharArray, java.lang.Character.digit, java.lang.String.charAt, java.lang.String.<init> и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static synchronized void loadNativeSwingLibrary() {
        // Байткод инструкций: 4
        // Вызовы методов: java.security.AccessController.doPrivileged
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static java.lang.Void lambda$loadNativeSwingLibrary$1() {
        // Байткод инструкций: 18
        // Строковые константы: "prism_common", "Loading Prism common native li...", "	succeeded."
        // Вызовы методов: java.io.PrintStream.println, com.sun.glass.utils.NativeLibLoader.loadLibrary
        // Доступ к полям: com.sun.prism.impl.PrismSettings.verbose, java.lang.System.out
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static java.util.List lambda$hasFullScreenStage$0() {
        // Байткод инструкций: 2
        // Вызовы методов: javafx.stage.Window.getWindows
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
