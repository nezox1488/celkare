package javafx.scene;

// Декомпилировано с демаппингом из: javafx/scene/CssStyleHelper.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

final class CssStyleHelper {

    // ========== ПОЛЯ ==========
    private static final com.sun.javafx.logging.PlatformLogger LOGGER;
    private static final java.lang.ref.WeakReference EMPTY_NODE;
    private java.lang.ref.WeakReference firstStyleableAncestor;
    private javafx.scene.CssStyleHelper$CacheContainer cacheContainer;
    private boolean resetInProgress;
    private com.sun.javafx.css.PseudoClassState triggerStates;
    private boolean transitionStateInProgress;
    private static final java.util.Set NULL_PSEUDO_CLASS_STATE;
    private static final javafx.css.CssMetaData dummyFontProperty;
    static final boolean $assertionsDisabled;

    // ========== МЕТОДЫ ==========

    private CssStyleHelper() {
        // Байткод инструкций: 22
        // Вызовы методов: java.lang.Object.<init>, com.sun.javafx.css.PseudoClassState.<init>
        // Доступ к полям: javafx.scene.CssStyleHelper.EMPTY_NODE, javafx.scene.CssStyleHelper.firstStyleableAncestor, javafx.scene.CssStyleHelper.resetInProgress, javafx.scene.CssStyleHelper.triggerStates, javafx.scene.CssStyleHelper.transitionStateInProgress
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static javafx.scene.CssStyleHelper createStyleHelper(javafx.scene.Node arg0) {
        // Байткод инструкций: 157
        // Вызовы методов: javafx.css.Styleable.getStyleableParent, com.sun.javafx.css.StyleManager.getInstance, javafx.scene.Node.getSubScene, com.sun.javafx.css.StyleManager.findMatchingStyles, javafx.scene.CssStyleHelper.canReuseStyleHelper и другие...
        // Доступ к полям: javafx.scene.Node.styleHelper, javafx.scene.CssStyleHelper.cacheContainer, javafx.scene.CssStyleHelper$CacheContainer.fontSizeCache, javafx.scene.CssStyleHelper$CacheContainer.forceSlowpath, javafx.scene.CssStyleHelper.triggerStates
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static void updateParentTriggerStates(javafx.css.Styleable arg0, int arg1, com.sun.javafx.css.PseudoClassState[] arg2) {
        // Байткод инструкций: 61
        // Вызовы методов: javafx.css.Styleable.getStyleableParent, com.sun.javafx.css.PseudoClassState.size, javafx.scene.CssStyleHelper.<init>, javafx.scene.CssStyleHelper.findFirstStyleableAncestor, java.lang.ref.WeakReference.<init> и другие...
        // Доступ к полям: javafx.scene.Node.styleHelper, javafx.scene.CssStyleHelper.firstStyleableAncestor, javafx.scene.CssStyleHelper.triggerStates
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private boolean isUserSetFont(javafx.css.Styleable arg0) {
        // Байткод инструкций: 57
        // Вызовы методов: javafx.css.CssMetaData.getStyleableProperty, javafx.css.StyleableProperty.getStyleOrigin, java.lang.ref.WeakReference.get, javafx.scene.CssStyleHelper.getStyleHelper, javafx.scene.CssStyleHelper.isUserSetFont и другие...
        // Доступ к полям: javafx.scene.CssStyleHelper.cacheContainer, javafx.scene.CssStyleHelper$CacheContainer.fontProp, javafx.css.StyleOrigin.USER, javafx.scene.CssStyleHelper.firstStyleableAncestor
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private static javafx.scene.CssStyleHelper getStyleHelper(javafx.scene.Node arg0) {
        // Байткод инструкций: 9
        // Доступ к полям: javafx.scene.Node.styleHelper
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static javafx.scene.Node findFirstStyleableAncestor(javafx.css.Styleable arg0) {
        // Байткод инструкций: 27
        // Вызовы методов: javafx.css.Styleable.getStyleableParent
        // Доступ к полям: javafx.scene.Node.styleHelper
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static boolean isTrue(javafx.beans.value.WritableValue arg0) {
        // Байткод инструкций: 13
        // Вызовы методов: javafx.beans.value.WritableValue.getValue, java.lang.Boolean.booleanValue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private static void setTrue(javafx.beans.value.WritableValue arg0) {
        // Байткод инструкций: 8
        // Вызовы методов: java.lang.Boolean.valueOf, javafx.beans.value.WritableValue.setValue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static boolean canReuseStyleHelper(javafx.scene.Node arg0, com.sun.javafx.css.StyleMap arg1) {
        // Байткод инструкций: 108
        // Вызовы методов: javafx.scene.CssStyleHelper.getStyleMap, javafx.scene.CssStyleHelper.findFirstStyleableAncestor, java.lang.ref.WeakReference.<init>, javafx.scene.Node.getStyleableParent, java.lang.ref.WeakReference.get и другие...
        // Доступ к полям: javafx.scene.Node.styleHelper, javafx.scene.CssStyleHelper.firstStyleableAncestor, javafx.scene.CssStyleHelper.cacheContainer, javafx.scene.CssStyleHelper$CacheContainer.styleCacheKey
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private void resetToInitialValues(javafx.css.Styleable arg0) {
        // Байткод инструкций: 74
        // Вызовы методов: java.util.Map.isEmpty, java.util.Map.entrySet, java.util.HashSet.<init>, java.util.Map.clear, java.util.Set.iterator и другие...
        // Доступ к полям: javafx.scene.CssStyleHelper.cacheContainer, javafx.scene.CssStyleHelper$CacheContainer.cssSetProperties, javafx.scene.CssStyleHelper.resetInProgress, javafx.css.StyleOrigin.USER
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private com.sun.javafx.css.StyleMap getStyleMap(javafx.css.Styleable arg0) {
        // Байткод инструкций: 14
        // Вызовы методов: javafx.scene.CssStyleHelper$CacheContainer.getStyleMap
        // Доступ к полям: javafx.scene.CssStyleHelper.cacheContainer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    boolean pseudoClassStateChanged(javafx.css.PseudoClass arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.sun.javafx.css.PseudoClassState.contains
        // Доступ к полям: javafx.scene.CssStyleHelper.triggerStates
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private java.util.Set[] getTransitionStates(javafx.scene.Node arg0) {
        // Байткод инструкций: 81
        // Вызовы методов: javafx.scene.Node.getParent, com.sun.javafx.css.PseudoClassState.<init>, java.util.Set.addAll, java.util.Set.retainAll, java.lang.System.arraycopy и другие...
        // Доступ к полям: javafx.scene.CssStyleHelper.cacheContainer, javafx.scene.Node.styleHelper, javafx.scene.Node.pseudoClassStates, javafx.scene.CssStyleHelper.triggerStates
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    void recalculateRelativeSizeProperties(javafx.scene.Node arg0, javafx.scene.text.Font arg1) {
        // Байткод инструкций: 281
        // Строковые константы: "-fx-font", "-fx-font-size", "Failed to recalculate and set ..."
        // Вызовы методов: javafx.scene.CssStyleHelper.getStyleMap, com.sun.javafx.css.StyleMap.isEmpty, javafx.scene.CssStyleHelper.getTransitionStates, com.sun.javafx.css.CalculatedValue.<init>, javafx.scene.Node.getCssMetaData и другие...
        // Доступ к полям: javafx.scene.CssStyleHelper.transitionStateInProgress, javafx.scene.CssStyleHelper.resetInProgress, javafx.scene.CssStyleHelper.cacheContainer, com.sun.javafx.css.CalculatedValue.SKIP, javafx.css.StyleOrigin.USER
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    void transitionToState(javafx.scene.Node arg0) {
        // Байткод инструкций: 497
        // Строковые константы: "-fx-font", "Failed to set css [%s] on [%s]...", "Could not reset [%s] on [%s] d..."
        // Вызовы методов: javafx.scene.CssStyleHelper.getStyleMap, javafx.scene.Node.reapplyCSS, com.sun.javafx.css.StyleMap.isEmpty, com.sun.javafx.css.StyleManager.getInstance, javafx.scene.Node.getSubScene и другие...
        // Доступ к полям: javafx.scene.CssStyleHelper.cacheContainer, javafx.scene.CssStyleHelper$CacheContainer.styleCacheKey, javafx.scene.CssStyleHelper$CacheContainer.fontSizeCache, com.sun.javafx.css.CalculatedValue.SKIP, javafx.scene.CssStyleHelper$CacheContainer.forceSlowpath
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private com.sun.javafx.css.CascadingStyle getStyle(javafx.css.Styleable arg0, java.lang.String arg1, com.sun.javafx.css.StyleMap arg2, java.util.Set arg3) {
        // Байткод инструкций: 84
        // Вызовы методов: com.sun.javafx.css.StyleMap.isEmpty, com.sun.javafx.css.StyleMap.getCascadingStyles, java.util.Map.isEmpty, java.util.Map.get, java.util.List.isEmpty и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private com.sun.javafx.css.CalculatedValue lookup(javafx.css.Styleable arg0, javafx.css.CssMetaData arg1, com.sun.javafx.css.StyleMap arg2, java.util.Set arg3, javafx.css.Styleable arg4, com.sun.javafx.css.CalculatedValue arg5) {
        // Байткод инструкций: 256
        // Строковые константы: "caught: ", "inherit"
        // Вызовы методов: javafx.css.CssMetaData.getConverter, javafx.css.converter.FontConverter.getInstance, javafx.css.CssMetaData.getProperty, javafx.scene.CssStyleHelper.lookupFont, javafx.scene.CssStyleHelper.getStyle и другие...
        // Доступ к полям: com.sun.javafx.css.CalculatedValue.SKIP, javafx.scene.CssStyleHelper.LOGGER, com.sun.javafx.logging.PlatformLogger$Level.WARNING, javafx.css.StyleOrigin.USER_AGENT, javafx.css.StyleOrigin.USER
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private com.sun.javafx.css.CalculatedValue handleNoStyleFound(javafx.css.Styleable arg0, javafx.css.CssMetaData arg1, com.sun.javafx.css.StyleMap arg2, java.util.Set arg3, javafx.css.Styleable arg4, com.sun.javafx.css.CalculatedValue arg5) {
        // Байткод инструкций: 48
        // Вызовы методов: javafx.css.CssMetaData.isInherits, javafx.css.CssMetaData.getStyleableProperty, javafx.css.StyleableProperty.getStyleOrigin, javafx.css.CssMetaData.getProperty, javafx.scene.CssStyleHelper.getInheritedStyle
        // Доступ к полям: javafx.css.StyleOrigin.USER, com.sun.javafx.css.CalculatedValue.SKIP
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private com.sun.javafx.css.CascadingStyle getInheritedStyle(javafx.css.Styleable arg0, java.lang.String arg1) {
        // Байткод инструкций: 51
        // Строковые константы: "inherit"
        // Вызовы методов: java.lang.ref.WeakReference.get, javafx.scene.CssStyleHelper.getStyleHelper, javafx.scene.CssStyleHelper.getStyleMap, javafx.scene.CssStyleHelper.getStyle, com.sun.javafx.css.CascadingStyle.getParsedValue и другие...
        // Доступ к полям: javafx.scene.Node.styleHelper, javafx.scene.CssStyleHelper.firstStyleableAncestor, javafx.scene.Node.pseudoClassStates
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private com.sun.javafx.css.CascadingStyle resolveRef(javafx.css.Styleable arg0, java.lang.String arg1, com.sun.javafx.css.StyleMap arg2, java.util.Set arg3) {
        // Байткод инструкций: 67
        // Вызовы методов: javafx.scene.CssStyleHelper.getStyle, java.util.Set.size, javafx.scene.CssStyleHelper.resolveRef, java.lang.ref.WeakReference.get, javafx.scene.CssStyleHelper.getStyleHelper и другие...
        // Доступ к полям: javafx.scene.CssStyleHelper.NULL_PSEUDO_CLASS_STATE, javafx.scene.Node.styleHelper, javafx.scene.CssStyleHelper.firstStyleableAncestor, javafx.scene.Node.pseudoClassStates
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private javafx.css.ParsedValue resolveLookups(javafx.css.Styleable arg0, javafx.css.ParsedValue arg1, com.sun.javafx.css.StyleMap arg2, java.util.Set arg3, javafx.beans.property.ObjectProperty arg4, java.util.Set arg5) {
        // Байткод инструкций: 234
        // Вызовы методов: javafx.css.ParsedValue.isLookup, javafx.css.ParsedValue.getValue, java.lang.String.toLowerCase, javafx.scene.CssStyleHelper.resolveRef, com.sun.javafx.css.CascadingStyle.getParsedValue и другие...
        // Доступ к полям: java.util.Locale.ROOT, javafx.scene.CssStyleHelper.LOGGER, com.sun.javafx.logging.PlatformLogger$Level.WARNING
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private java.lang.String getUnresolvedLookup(javafx.css.ParsedValue arg0) {
        // Байткод инструкций: 99
        // Вызовы методов: javafx.css.ParsedValue.getValue, javafx.css.ParsedValue.isLookup, javafx.scene.CssStyleHelper.getUnresolvedLookup и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private java.lang.String formatUnresolvedLookupMessage(javafx.css.Styleable arg0, javafx.css.CssMetaData arg1, javafx.css.Style arg2, javafx.css.ParsedValue arg3, java.lang.ClassCastException arg4) {
        // Байткод инструкций: 112
        // Строковые константы: "Could not resolve '", "'", " while resolving lookups for '" и еще 8
        // Вызовы методов: javafx.css.ParsedValue.isContainsLookups, javafx.scene.CssStyleHelper.getUnresolvedLookup, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, javafx.css.CssMetaData.getProperty и другие...
        // Доступ к полям: javafx.css.StyleOrigin.INLINE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private java.lang.String formatExceptionMessage(javafx.css.Styleable arg0, javafx.css.CssMetaData arg1, javafx.css.Style arg2, java.lang.Exception arg3) {
        // Байткод инструкций: 94
        // Строковые константы: "Caught ", "'", " while calculating value for '" и еще 6
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.String.valueOf, javafx.css.CssMetaData.getProperty, javafx.css.Style.getDeclaration и другие...
        // Доступ к полям: javafx.css.StyleOrigin.INLINE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private com.sun.javafx.css.CalculatedValue calculateValue(com.sun.javafx.css.CascadingStyle arg0, javafx.css.Styleable arg1, javafx.css.CssMetaData arg2, com.sun.javafx.css.StyleMap arg3, java.util.Set arg4, javafx.css.Styleable arg5, com.sun.javafx.css.CalculatedValue arg6) {
        // Байткод инструкций: 360
        // Строковые константы: "null", "none", "-fx-font" и еще 3
        // Вызовы методов: com.sun.javafx.css.CascadingStyle.getParsedValue, javafx.css.ParsedValue.getValue, java.lang.String.equals, com.sun.javafx.css.CascadingStyle.getOrigin, javafx.beans.property.SimpleObjectProperty.<init> и другие...
        // Доступ к полям: javafx.scene.CssStyleHelper.LOGGER, com.sun.javafx.logging.PlatformLogger$Level.WARNING, com.sun.javafx.css.CalculatedValue.SKIP
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private com.sun.javafx.css.CalculatedValue getCachedFont(javafx.css.Styleable arg0) {
        // Байткод инструкций: 79
        // Строковые константы: "-fx-font"
        // Вызовы методов: javafx.scene.Node.getStyleableParent, javafx.scene.CssStyleHelper.getCachedFont, java.util.Map.isEmpty, javafx.scene.CssStyleHelper.getTransitionStates, javafx.scene.text.Font.getDefault и другие...
        // Доступ к полям: javafx.scene.Node.styleHelper, javafx.scene.CssStyleHelper.cacheContainer, javafx.scene.CssStyleHelper$CacheContainer.fontSizeCache, com.sun.javafx.css.CalculatedValue.SKIP
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    javafx.scene.text.FontPosture getFontPosture(javafx.scene.text.Font arg0) {
        // Байткод инструкций: 19
        // Строковые константы: "italic"
        // Вызовы методов: javafx.scene.text.Font.getName, java.lang.String.toLowerCase, java.lang.String.contains
        // Доступ к полям: javafx.scene.text.FontPosture.REGULAR, java.util.Locale.ROOT, javafx.scene.text.FontPosture.ITALIC
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    javafx.scene.text.FontWeight getFontWeight(javafx.scene.text.Font arg0) {
        // Байткод инструкций: 89
        // Строковые константы: "bold", "extra", "ultra" и еще 8
        // Вызовы методов: javafx.scene.text.Font.getName, java.lang.String.toLowerCase, java.lang.String.contains и другие...
        // Доступ к полям: javafx.scene.text.FontWeight.NORMAL, java.util.Locale.ROOT, javafx.scene.text.FontWeight.EXTRA_BOLD, javafx.scene.text.FontWeight.SEMI_BOLD, javafx.scene.text.FontWeight.BOLD
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    java.lang.String getFontFamily(javafx.scene.text.Font arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: javafx.scene.text.Font.getDefault, javafx.scene.text.Font.getFamily
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    javafx.scene.text.Font deriveFont(javafx.scene.text.Font arg0, java.lang.String arg1, javafx.scene.text.FontWeight arg2, javafx.scene.text.FontPosture arg3, double arg4) {
        // Байткод инструкций: 50
        // Вызовы методов: javafx.scene.CssStyleHelper.getFontFamily, com.sun.javafx.util.Utils.stripQuotes, javafx.scene.CssStyleHelper.getFontWeight, javafx.scene.CssStyleHelper.getFontPosture, javafx.scene.text.Font.getSize
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    com.sun.javafx.css.CalculatedValue lookupFont(javafx.css.Styleable arg0, java.lang.String arg1, com.sun.javafx.css.StyleMap arg2, com.sun.javafx.css.CalculatedValue arg3) {
        // Байткод инструкций: 603
        // Строковые константы: "inherit", "-size", "-size" и еще 6
        // Числовые константы: -1.0
        // Вызовы методов: javafx.css.Styleable.getPseudoClassStates, javafx.css.CssMetaData.getStyleableProperty, javafx.css.StyleableProperty.getStyleOrigin, javafx.css.StyleableProperty.getValue, javafx.scene.text.Font.getDefault и другие...
        // Доступ к полям: javafx.scene.Node.pseudoClassStates, javafx.scene.CssStyleHelper.cacheContainer, javafx.scene.CssStyleHelper$CacheContainer.fontProp, javafx.css.StyleOrigin.USER, javafx.scene.Node.styleHelper
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private com.sun.javafx.css.CascadingStyle lookupInheritedFontProperty(javafx.css.Styleable arg0, java.lang.String arg1, com.sun.javafx.css.StyleMap arg2, int arg3, com.sun.javafx.css.CascadingStyle arg4) {
        // Байткод инструкций: 76
        // Строковые константы: "inherit"
        // Вызовы методов: javafx.css.Styleable.getStyleableParent, javafx.scene.CssStyleHelper.getStyleMap, javafx.scene.CssStyleHelper.getStyle, com.sun.javafx.css.CascadingStyle.compareTo, com.sun.javafx.css.CascadingStyle.getParsedValue и другие...
        // Доступ к полям: javafx.scene.Node.styleHelper, javafx.scene.Node.pseudoClassStates
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static java.util.List getMatchingStyles(javafx.css.Styleable arg0, javafx.css.CssMetaData arg1) {
        // Байткод инструкций: 31
        // Вызовы методов: java.util.Collections.emptyList, javafx.scene.CssStyleHelper.createStyleHelper, javafx.scene.CssStyleHelper.getMatchingStyles
        // Доступ к полям: javafx.scene.Node.styleHelper
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static java.util.Map getMatchingStyles(java.util.Map arg0, javafx.scene.Node arg1) {
        // Байткод инструкций: 79
        // Вызовы методов: javafx.scene.CssStyleHelper.createStyleHelper, java.util.HashMap.<init>, javafx.scene.Node.getCssMetaData, java.util.List.iterator, java.util.Iterator.hasNext и другие...
        // Доступ к полям: javafx.scene.Node.styleHelper
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private java.util.List getMatchingStyles(javafx.css.Styleable arg0, javafx.css.CssMetaData arg1, boolean arg2) {
        // Байткод инструкций: 75
        // Вызовы методов: java.util.ArrayList.<init>, javafx.scene.CssStyleHelper.getMatchingStyles, javafx.css.CssMetaData.getSubProperties, java.util.List.size, java.util.List.get и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void getMatchingStyles(javafx.css.Styleable arg0, javafx.css.CssMetaData arg1, java.util.List arg2, boolean arg3) {
        // Байткод инструкций: 127
        // Вызовы методов: javafx.css.CssMetaData.getProperty, javafx.scene.CssStyleHelper.getStyleMap, javafx.scene.CssStyleHelper.getStyle, java.util.List.add, com.sun.javafx.css.CascadingStyle.getParsedValue и другие...
        // Доступ к полям: javafx.scene.Node.pseudoClassStates, javafx.scene.Node.styleHelper
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void getMatchingLookupStyles(javafx.css.Styleable arg0, javafx.css.ParsedValue arg1, java.util.List arg2, boolean arg3) {
        // Байткод инструкций: 203
        // Вызовы методов: javafx.css.ParsedValue.isLookup, javafx.css.ParsedValue.getValue, javafx.scene.CssStyleHelper.getStyleMap, com.sun.javafx.css.StyleMap.isEmpty, java.util.List.size и другие...
        // Доступ к полям: javafx.scene.Node.styleHelper, javafx.scene.Node.pseudoClassStates
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
