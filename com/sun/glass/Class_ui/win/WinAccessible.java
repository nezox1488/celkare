package com.sun.glass.ui.win;

// Декомпилировано с демаппингом из: com/sun/glass/ui/win/WinAccessible.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

final class WinAccessible extends com.sun.glass.ui.Accessible {

    // ========== ПОЛЯ ==========
    private static int idCount;
    private static final int UIA_BoundingRectanglePropertyId = 30001;
    private static final int UIA_ProcessIdPropertyId = 30002;
    private static final int UIA_ControlTypePropertyId = 30003;
    private static final int UIA_LocalizedControlTypePropertyId = 30004;
    private static final int UIA_NamePropertyId = 30005;
    private static final int UIA_AcceleratorKeyPropertyId = 30006;
    private static final int UIA_AccessKeyPropertyId = 30007;
    private static final int UIA_HasKeyboardFocusPropertyId = 30008;
    private static final int UIA_IsKeyboardFocusablePropertyId = 30009;
    private static final int UIA_IsEnabledPropertyId = 30010;
    private static final int UIA_AutomationIdPropertyId = 30011;
    private static final int UIA_ClassNamePropertyId = 30012;
    private static final int UIA_HelpTextPropertyId = 30013;
    private static final int UIA_ClickablePointPropertyId = 30014;
    private static final int UIA_CulturePropertyId = 30015;
    private static final int UIA_IsControlElementPropertyId = 30016;
    private static final int UIA_IsContentElementPropertyId = 30017;
    private static final int UIA_LabeledByPropertyId = 30018;
    private static final int UIA_IsPasswordPropertyId = 30019;
    private static final int UIA_NativeWindowHandlePropertyId = 30020;
    private static final int UIA_ItemTypePropertyId = 30021;
    private static final int UIA_IsOffscreenPropertyId = 30022;
    private static final int UIA_OrientationPropertyId = 30023;
    private static final int UIA_FrameworkIdPropertyId = 30024;
    private static final int UIA_ValueValuePropertyId = 30045;
    private static final int UIA_RangeValueValuePropertyId = 30047;
    private static final int UIA_ExpandCollapseExpandCollapseStatePropertyId = 30070;
    private static final int UIA_ToggleToggleStatePropertyId = 30086;
    private static final int UIA_AriaRolePropertyId = 30101;
    private static final int UIA_ProviderDescriptionPropertyId = 30107;
    private static final int UIA_InvokePatternId = 10000;
    private static final int UIA_SelectionPatternId = 10001;
    private static final int UIA_ValuePatternId = 10002;
    private static final int UIA_RangeValuePatternId = 10003;
    private static final int UIA_ScrollPatternId = 10004;
    private static final int UIA_ExpandCollapsePatternId = 10005;
    private static final int UIA_GridPatternId = 10006;
    private static final int UIA_GridItemPatternId = 10007;
    private static final int UIA_SelectionItemPatternId = 10010;
    private static final int UIA_TablePatternId = 10012;
    private static final int UIA_TableItemPatternId = 10013;
    private static final int UIA_TextPatternId = 10014;
    private static final int UIA_TogglePatternId = 10015;
    private static final int UIA_TransformPatternId = 10016;
    private static final int UIA_ScrollItemPatternId = 10017;
    private static final int UIA_ItemContainerPatternId = 10019;
    private static final int UIA_ButtonControlTypeId = 50000;
    private static final int UIA_CheckBoxControlTypeId = 50002;
    private static final int UIA_ComboBoxControlTypeId = 50003;
    private static final int UIA_EditControlTypeId = 50004;
    private static final int UIA_HyperlinkControlTypeId = 50005;
    private static final int UIA_ImageControlTypeId = 50006;
    private static final int UIA_ListItemControlTypeId = 50007;
    private static final int UIA_ListControlTypeId = 50008;
    private static final int UIA_MenuControlTypeId = 50009;
    private static final int UIA_MenuBarControlTypeId = 50010;
    private static final int UIA_MenuItemControlTypeId = 50011;
    private static final int UIA_ProgressBarControlTypeId = 50012;
    private static final int UIA_RadioButtonControlTypeId = 50013;
    private static final int UIA_ScrollBarControlTypeId = 50014;
    private static final int UIA_SliderControlTypeId = 50015;
    private static final int UIA_SpinnerControlTypeId = 50016;
    private static final int UIA_TabControlTypeId = 50018;
    private static final int UIA_TabItemControlTypeId = 50019;
    private static final int UIA_TextControlTypeId = 50020;
    private static final int UIA_ToolBarControlTypeId = 50021;
    private static final int UIA_TreeControlTypeId = 50023;
    private static final int UIA_TreeItemControlTypeId = 50024;
    private static final int UIA_GroupControlTypeId = 50026;
    private static final int UIA_ThumbControlTypeId = 50027;
    private static final int UIA_DataGridControlTypeId = 50028;
    private static final int UIA_DataItemControlTypeId = 50029;
    private static final int UIA_SplitButtonControlTypeId = 50031;
    private static final int UIA_WindowControlTypeId = 50032;
    private static final int UIA_PaneControlTypeId = 50033;
    private static final int UIA_TableControlTypeId = 50036;
    private static final int NavigateDirection_Parent = 0;
    private static final int NavigateDirection_NextSibling = 1;
    private static final int NavigateDirection_PreviousSibling = 2;
    private static final int NavigateDirection_FirstChild = 3;
    private static final int NavigateDirection_LastChild = 4;
    private static final int RowOrColumnMajor_RowMajor = 0;
    private static final int RowOrColumnMajor_ColumnMajor = 1;
    private static final int RowOrColumnMajor_Indeterminate = 2;
    private static final int UIA_MenuOpenedEventId = 20003;
    private static final int UIA_AutomationPropertyChangedEventId = 20004;
    private static final int UIA_AutomationFocusChangedEventId = 20005;
    private static final int UIA_MenuClosedEventId = 20007;
    private static final int UIA_SelectionItem_ElementRemovedFromSelectionEventId = 20011;
    private static final int UIA_SelectionItem_ElementSelectedEventId = 20012;
    private static final int UIA_Text_TextSelectionChangedEventId = 20014;
    private static final int UIA_Text_TextChangedEventId = 20015;
    private static final int UIA_MenuModeStartEventId = 20018;
    private static final int UIA_MenuModeEndEventId = 20019;
    private static final int SupportedTextSelection_None = 0;
    private static final int SupportedTextSelection_Single = 1;
    private static final int SupportedTextSelection_Multiple = 2;
    private static final int ExpandCollapseState_Collapsed = 0;
    private static final int ExpandCollapseState_Expanded = 1;
    private static final int ExpandCollapseState_PartiallyExpanded = 2;
    private static final int ExpandCollapseState_LeafNode = 3;
    private static final int ScrollAmount_LargeDecrement = 0;
    private static final int ScrollAmount_SmallDecrement = 1;
    private static final int ScrollAmount_NoAmount = 2;
    private static final int ScrollAmount_LargeIncrement = 3;
    private static final int ScrollAmount_SmallIncrement = 4;
    private static final int UIA_ScrollPatternNoScroll = -1;
    private static final int ToggleState_Off = 0;
    private static final int ToggleState_On = 1;
    private static final int ToggleState_Indeterminate = 2;
    private static final int UiaAppendRuntimeId = 3;
    private long peer;
    private int field4;
    private com.sun.glass.ui.win.WinTextRangeProvider documentRange;
    private com.sun.glass.ui.win.WinTextRangeProvider selectionRange;
    private int lastIndex;

    // ========== МЕТОДЫ ==========

    private static native void _initIDs();

    private native long _createGlassAccessible();

    private native void _destroyGlassAccessible(long arg0);

    private static native long UiaRaiseAutomationEvent(long arg0, int arg1);

    private static native long UiaRaiseAutomationPropertyChangedEvent(long arg0, int arg1, com.sun.glass.ui.win.WinVariant arg2, com.sun.glass.ui.win.WinVariant arg3);

    private static native boolean UiaClientsAreListening();

    WinAccessible() {
        // Байткод инструкций: 28
        // Строковые константы: "could not create platform acce..."
        // Вызовы методов: com.sun.glass.ui.Accessible.<init>, com.sun.glass.ui.win.WinAccessible._createGlassAccessible, java.lang.RuntimeException.<init>
        // Доступ к полям: com.sun.glass.ui.win.WinAccessible.lastIndex, com.sun.glass.ui.win.WinAccessible.peer, com.sun.glass.ui.win.WinAccessible.idCount, com.sun.glass.ui.win.WinAccessible.id
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void dispose() {
        // Байткод инструкций: 36
        // Вызовы методов: com.sun.glass.ui.Accessible.dispose, com.sun.glass.ui.win.WinTextRangeProvider.dispose, com.sun.glass.ui.win.WinAccessible._destroyGlassAccessible
        // Доступ к полям: com.sun.glass.ui.win.WinAccessible.selectionRange, com.sun.glass.ui.win.WinAccessible.documentRange, com.sun.glass.ui.win.WinAccessible.peer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void sendNotification(javafx.scene.AccessibleAttribute arg0) {
        // Байткод инструкций: 421
        // Строковые константы: ""
        // Вызовы методов: com.sun.glass.ui.win.WinAccessible.isDisposed, javafx.scene.AccessibleAttribute.ordinal, com.sun.glass.ui.win.WinAccessible.getView, com.sun.glass.ui.win.WinAccessible.GetFocus, com.sun.glass.ui.win.WinAccessible.UiaRaiseAutomationEvent и другие...
        // Доступ к полям: com.sun.glass.ui.win.WinAccessible$1.$SwitchMap$javafx$scene$AccessibleAttribute, javafx.scene.AccessibleAttribute.FOCUS_NODE, javafx.scene.AccessibleAttribute.SCENE, javafx.scene.AccessibleAttribute.FOCUS_ITEM, javafx.scene.AccessibleAttribute.ROLE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void notifyToggleState() {
        // Байткод инструкций: 31
        // Вызовы методов: com.sun.glass.ui.win.WinAccessible.get_ToggleState, com.sun.glass.ui.win.WinVariant.<init>, com.sun.glass.ui.win.WinAccessible.UiaRaiseAutomationPropertyChangedEvent
        // Доступ к полям: com.sun.glass.ui.win.WinVariant.vt, com.sun.glass.ui.win.WinVariant.lVal, com.sun.glass.ui.win.WinAccessible.peer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected long getNativeAccessible() {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.glass.ui.win.WinAccessible.peer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    private com.sun.glass.ui.Accessible getContainer() {
        // Байткод инструкций: 53
        // Вызовы методов: com.sun.glass.ui.win.WinAccessible.isDisposed, com.sun.glass.ui.win.WinAccessible.getAttribute, javafx.scene.AccessibleRole.ordinal, com.sun.glass.ui.win.WinAccessible.getContainerAccessible и другие...
        // Доступ к полям: javafx.scene.AccessibleAttribute.ROLE, com.sun.glass.ui.win.WinAccessible$1.$SwitchMap$javafx$scene$AccessibleRole, javafx.scene.AccessibleRole.TABLE_VIEW, javafx.scene.AccessibleRole.LIST_VIEW, javafx.scene.AccessibleRole.TAB_PANE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private int getControlType() {
        // Байткод инструкций: 117
        // Числовые константы: 50026, 50009, 50011, 50000, 50031 и еще 27
        // Вызовы методов: com.sun.glass.ui.win.WinAccessible.getAttribute, javafx.scene.AccessibleRole.ordinal, com.sun.glass.ui.win.WinAccessible.getView и другие...
        // Доступ к полям: javafx.scene.AccessibleAttribute.ROLE, com.sun.glass.ui.win.WinAccessible$1.$SwitchMap$javafx$scene$AccessibleRole
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private java.util.List getUnignoredChildren(com.sun.glass.ui.win.WinAccessible arg0) {
        // Байткод инструкций: 25
        // Вызовы методов: javafx.collections.FXCollections.emptyObservableList, com.sun.glass.ui.win.WinAccessible.getAttribute, javafx.collections.ObservableList.stream, java.util.stream.Stream.filter, java.util.stream.Collectors.toList
        // Доступ к полям: javafx.scene.AccessibleAttribute.CHILDREN
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private com.sun.glass.ui.Accessible getRow() {
        // Байткод инструкций: 53
        // Вызовы методов: com.sun.glass.ui.win.WinAccessible.getAttribute, java.lang.Integer.intValue, com.sun.glass.ui.win.WinAccessible.getContainer, com.sun.glass.ui.Accessible.getAttribute, com.sun.glass.ui.win.WinAccessible.getAccessible и другие...
        // Доступ к полям: javafx.scene.AccessibleAttribute.COLUMN_INDEX, javafx.scene.AccessibleAttribute.ROW_INDEX, javafx.scene.AccessibleAttribute.ROW_AT_INDEX
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void changeSelection(boolean arg0, boolean arg1) {
        // Байткод инструкций: 149
        // Вызовы методов: com.sun.glass.ui.win.WinAccessible.getAttribute, com.sun.glass.ui.win.WinAccessible.getContainer, javafx.scene.AccessibleRole.ordinal, com.sun.glass.ui.Accessible.getAttribute, javafx.collections.FXCollections.observableArrayList и другие...
        // Доступ к полям: javafx.scene.AccessibleAttribute.ROLE, com.sun.glass.ui.win.WinAccessible$1.$SwitchMap$javafx$scene$AccessibleRole, javafx.scene.AccessibleAttribute.INDEX, javafx.scene.AccessibleAttribute.ITEM_AT_INDEX, javafx.scene.AccessibleAttribute.ROW_AT_INDEX
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private long GetPatternProvider(int arg0) {
        // Байткод инструкций: 309
        // Вызовы методов: com.sun.glass.ui.win.WinAccessible.isDisposed, com.sun.glass.ui.win.WinAccessible.getAttribute, javafx.scene.AccessibleRole.ordinal, com.sun.glass.ui.win.WinAccessible.getNativeAccessible и другие...
        // Доступ к полям: javafx.scene.AccessibleAttribute.ROLE, com.sun.glass.ui.win.WinAccessible$1.$SwitchMap$javafx$scene$AccessibleRole
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    private long get_HostRawElementProvider() {
        // Байткод инструкций: 18
        // Вызовы методов: com.sun.glass.ui.win.WinAccessible.isDisposed, com.sun.glass.ui.win.WinAccessible.getView, com.sun.glass.ui.View.getNativeView
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    private com.sun.glass.ui.win.WinVariant GetPropertyValue(int arg0) {
        // Байткод инструкций: 438
        // Строковые константы: "Shortcut", "Ctrl", "increment" и еще 4
        // Вызовы методов: com.sun.glass.ui.win.WinAccessible.isDisposed, com.sun.glass.ui.win.WinAccessible.getControlType, com.sun.glass.ui.win.WinVariant.<init>, com.sun.glass.ui.win.WinAccessible.getAttribute, java.lang.String.toLowerCase и другие...
        // Доступ к полям: com.sun.glass.ui.win.WinVariant.vt, com.sun.glass.ui.win.WinVariant.lVal, javafx.scene.AccessibleAttribute.MNEMONIC, com.sun.glass.ui.win.WinVariant.bstrVal, javafx.scene.AccessibleAttribute.ACCELERATOR
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private float[] get_BoundingRectangle() {
        // Байткод инструкций: 51
        // Вызовы методов: com.sun.glass.ui.win.WinAccessible.isDisposed, com.sun.glass.ui.win.WinAccessible.getView, com.sun.glass.ui.win.WinAccessible.getAttribute, javafx.geometry.Bounds.getMinX, javafx.geometry.Bounds.getMinY и другие...
        // Доступ к полям: javafx.scene.AccessibleAttribute.BOUNDS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private long get_FragmentRoot() {
        // Байткод инструкций: 35
        // Вызовы методов: com.sun.glass.ui.win.WinAccessible.isDisposed, com.sun.glass.ui.win.WinAccessible.getAttribute, com.sun.glass.ui.win.WinAccessible.getAccessible, com.sun.glass.ui.win.WinAccessible.getNativeAccessible
        // Доступ к полям: javafx.scene.AccessibleAttribute.SCENE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    private long[] GetEmbeddedFragmentRoots() {
        // Байткод инструкций: 8
        // Вызовы методов: com.sun.glass.ui.win.WinAccessible.isDisposed
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private int[] GetRuntimeId() {
        // Байткод инструкций: 24
        // Вызовы методов: com.sun.glass.ui.win.WinAccessible.isDisposed, com.sun.glass.ui.win.WinAccessible.getView
        // Доступ к полям: com.sun.glass.ui.win.WinAccessible.id
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private long NavigateListView(com.sun.glass.ui.win.WinAccessible arg0, int arg1) {
        // Байткод инструкций: 116
        // Вызовы методов: com.sun.glass.ui.win.WinAccessible.getContainer, com.sun.glass.ui.Accessible.getAttribute, java.lang.Integer.intValue, com.sun.glass.ui.win.WinAccessible.getAttribute, java.lang.Integer.valueOf и другие...
        // Доступ к полям: javafx.scene.AccessibleAttribute.ITEM_COUNT, javafx.scene.AccessibleAttribute.INDEX, javafx.scene.AccessibleAttribute.ITEM_AT_INDEX
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    private long Navigate(int arg0) {
        // Байткод инструкций: 382
        // Вызовы методов: com.sun.glass.ui.win.WinAccessible.isDisposed, com.sun.glass.ui.win.WinAccessible.getAttribute, com.sun.glass.ui.win.WinAccessible.getView, com.sun.glass.ui.win.WinAccessible.getContainer, com.sun.glass.ui.win.WinAccessible.getNativeAccessible и другие...
        // Доступ к полям: javafx.scene.AccessibleAttribute.ROLE, javafx.scene.AccessibleRole.TREE_ITEM, javafx.scene.AccessibleAttribute.TREE_ITEM_PARENT, javafx.scene.AccessibleAttribute.PARENT, javafx.scene.AccessibleAttribute.SCENE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    private void SetFocus() {
        // Байткод инструкций: 11
        // Вызовы методов: com.sun.glass.ui.win.WinAccessible.isDisposed, com.sun.glass.ui.win.WinAccessible.executeAction
        // Доступ к полям: javafx.scene.AccessibleAction.REQUEST_FOCUS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private long ElementProviderFromPoint(double arg0, double arg1) {
        // Байткод инструкций: 25
        // Вызовы методов: com.sun.glass.ui.win.WinAccessible.isDisposed, javafx.geometry.Point2D.<init>, com.sun.glass.ui.win.WinAccessible.getAttribute, com.sun.glass.ui.win.WinAccessible.getNativeAccessible
        // Доступ к полям: javafx.scene.AccessibleAttribute.NODE_AT_POINT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    private long GetFocus() {
        // Байткод инструкций: 38
        // Вызовы методов: com.sun.glass.ui.win.WinAccessible.isDisposed, com.sun.glass.ui.win.WinAccessible.getAttribute, com.sun.glass.ui.win.WinAccessible.getAccessible, com.sun.glass.ui.Accessible.getAttribute, com.sun.glass.ui.win.WinAccessible.getNativeAccessible
        // Доступ к полям: javafx.scene.AccessibleAttribute.FOCUS_NODE, javafx.scene.AccessibleAttribute.FOCUS_ITEM
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    private void AdviseEventAdded(int arg0, long arg1) {
        // Байткод инструкций: 1
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void AdviseEventRemoved(int arg0, long arg1) {
        // Байткод инструкций: 1
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void Invoke() {
        // Байткод инструкций: 11
        // Вызовы методов: com.sun.glass.ui.win.WinAccessible.isDisposed, com.sun.glass.ui.win.WinAccessible.executeAction
        // Доступ к полям: javafx.scene.AccessibleAction.FIRE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private long[] GetSelection() {
        // Байткод инструкций: 159
        // Вызовы методов: com.sun.glass.ui.win.WinAccessible.isDisposed, com.sun.glass.ui.win.WinAccessible.getAttribute, javafx.scene.AccessibleRole.ordinal, javafx.collections.ObservableList.stream, java.util.stream.Stream.mapToLong и другие...
        // Доступ к полям: javafx.scene.AccessibleAttribute.ROLE, com.sun.glass.ui.win.WinAccessible$1.$SwitchMap$javafx$scene$AccessibleRole, javafx.scene.AccessibleAttribute.SELECTED_ITEMS, javafx.scene.AccessibleAttribute.FOCUS_ITEM, com.sun.glass.ui.win.WinAccessible.selectionRange
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private boolean get_CanSelectMultiple() {
        // Байткод инструкций: 32
        // Вызовы методов: com.sun.glass.ui.win.WinAccessible.isDisposed, com.sun.glass.ui.win.WinAccessible.getAttribute, javafx.scene.AccessibleRole.ordinal, java.lang.Boolean.equals
        // Доступ к полям: javafx.scene.AccessibleAttribute.ROLE, com.sun.glass.ui.win.WinAccessible$1.$SwitchMap$javafx$scene$AccessibleRole, java.lang.Boolean.TRUE, javafx.scene.AccessibleAttribute.MULTIPLE_SELECTION
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private boolean get_IsSelectionRequired() {
        // Байткод инструкций: 8
        // Вызовы методов: com.sun.glass.ui.win.WinAccessible.isDisposed
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private void SetValue(double arg0) {
        // Байткод инструкций: 33
        // Вызовы методов: com.sun.glass.ui.win.WinAccessible.isDisposed, com.sun.glass.ui.win.WinAccessible.getAttribute, javafx.scene.AccessibleRole.ordinal, java.lang.Double.valueOf, com.sun.glass.ui.win.WinAccessible.executeAction
        // Доступ к полям: javafx.scene.AccessibleAttribute.ROLE, com.sun.glass.ui.win.WinAccessible$1.$SwitchMap$javafx$scene$AccessibleRole, javafx.scene.AccessibleAction.SET_VALUE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private double get_Value() {
        // Байткод инструкций: 33
        // Вызовы методов: com.sun.glass.ui.win.WinAccessible.isDisposed, com.sun.glass.ui.win.WinAccessible.getAttribute, java.lang.Boolean.equals, java.lang.Double.doubleValue
        // Доступ к полям: java.lang.Boolean.TRUE, javafx.scene.AccessibleAttribute.INDETERMINATE, javafx.scene.AccessibleAttribute.VALUE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    private boolean get_IsReadOnly() {
        // Байткод инструкций: 38
        // Вызовы методов: com.sun.glass.ui.win.WinAccessible.isDisposed, com.sun.glass.ui.win.WinAccessible.getAttribute, javafx.scene.AccessibleRole.ordinal, java.lang.Boolean.equals
        // Доступ к полям: javafx.scene.AccessibleAttribute.ROLE, com.sun.glass.ui.win.WinAccessible$1.$SwitchMap$javafx$scene$AccessibleRole, java.lang.Boolean.FALSE, javafx.scene.AccessibleAttribute.EDITABLE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private double get_Maximum() {
        // Байткод инструкций: 22
        // Вызовы методов: com.sun.glass.ui.win.WinAccessible.isDisposed, com.sun.glass.ui.win.WinAccessible.getAttribute, java.lang.Double.doubleValue
        // Доступ к полям: javafx.scene.AccessibleAttribute.MAX_VALUE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    private double get_Minimum() {
        // Байткод инструкций: 22
        // Вызовы методов: com.sun.glass.ui.win.WinAccessible.isDisposed, com.sun.glass.ui.win.WinAccessible.getAttribute, java.lang.Double.doubleValue
        // Доступ к полям: javafx.scene.AccessibleAttribute.MIN_VALUE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    private double get_LargeChange() {
        // Байткод инструкций: 8
        // Числовые константы: 10.0
        // Вызовы методов: com.sun.glass.ui.win.WinAccessible.isDisposed
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    private double get_SmallChange() {
        // Байткод инструкций: 8
        // Числовые константы: 3.0
        // Вызовы методов: com.sun.glass.ui.win.WinAccessible.isDisposed
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    private void SetValueString(java.lang.String arg0) {
        // Байткод инструкций: 32
        // Вызовы методов: com.sun.glass.ui.win.WinAccessible.isDisposed, com.sun.glass.ui.win.WinAccessible.getAttribute, javafx.scene.AccessibleRole.ordinal, com.sun.glass.ui.win.WinAccessible.executeAction
        // Доступ к полям: javafx.scene.AccessibleAttribute.ROLE, com.sun.glass.ui.win.WinAccessible$1.$SwitchMap$javafx$scene$AccessibleRole, javafx.scene.AccessibleAction.SET_TEXT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private java.lang.String get_ValueString() {
        // Байткод инструкций: 13
        // Вызовы методов: com.sun.glass.ui.win.WinAccessible.isDisposed, com.sun.glass.ui.win.WinAccessible.getAttribute
        // Доступ к полям: javafx.scene.AccessibleAttribute.TEXT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void Select() {
        // Байткод инструкций: 41
        // Вызовы методов: com.sun.glass.ui.win.WinAccessible.isDisposed, com.sun.glass.ui.win.WinAccessible.getAttribute, javafx.scene.AccessibleRole.ordinal, com.sun.glass.ui.win.WinAccessible.executeAction, com.sun.glass.ui.win.WinAccessible.changeSelection
        // Доступ к полям: javafx.scene.AccessibleAttribute.ROLE, com.sun.glass.ui.win.WinAccessible$1.$SwitchMap$javafx$scene$AccessibleRole, javafx.scene.AccessibleAction.REQUEST_FOCUS, javafx.scene.AccessibleAction.FIRE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void AddToSelection() {
        // Байткод инструкций: 10
        // Вызовы методов: com.sun.glass.ui.win.WinAccessible.isDisposed, com.sun.glass.ui.win.WinAccessible.changeSelection
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void RemoveFromSelection() {
        // Байткод инструкций: 10
        // Вызовы методов: com.sun.glass.ui.win.WinAccessible.isDisposed, com.sun.glass.ui.win.WinAccessible.changeSelection
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private boolean get_IsSelected() {
        // Байткод инструкций: 14
        // Вызовы методов: com.sun.glass.ui.win.WinAccessible.isDisposed, com.sun.glass.ui.win.WinAccessible.getAttribute, java.lang.Boolean.equals
        // Доступ к полям: java.lang.Boolean.TRUE, javafx.scene.AccessibleAttribute.SELECTED
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private long get_SelectionContainer() {
        // Байткод инструкций: 19
        // Вызовы методов: com.sun.glass.ui.win.WinAccessible.isDisposed, com.sun.glass.ui.win.WinAccessible.getContainer, com.sun.glass.ui.win.WinAccessible.getNativeAccessible
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    private long[] GetVisibleRanges() {
        // Байткод инструкций: 14
        // Вызовы методов: com.sun.glass.ui.win.WinAccessible.isDisposed, com.sun.glass.ui.win.WinAccessible.get_DocumentRange
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private long RangeFromChild(long arg0) {
        // Байткод инструкций: 8
        // Вызовы методов: com.sun.glass.ui.win.WinAccessible.isDisposed
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    private long RangeFromPoint(double arg0, double arg1) {
        // Байткод инструкций: 40
        // Вызовы методов: com.sun.glass.ui.win.WinAccessible.isDisposed, javafx.geometry.Point2D.<init>, com.sun.glass.ui.win.WinAccessible.getAttribute, com.sun.glass.ui.win.WinTextRangeProvider.<init>, java.lang.Integer.intValue
        // Доступ к полям: javafx.scene.AccessibleAttribute.OFFSET_AT_POINT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    private long get_DocumentRange() {
        // Байткод инструкций: 38
        // Вызовы методов: com.sun.glass.ui.win.WinAccessible.isDisposed, com.sun.glass.ui.win.WinTextRangeProvider.<init>, com.sun.glass.ui.win.WinAccessible.getAttribute, java.lang.String.length, com.sun.glass.ui.win.WinTextRangeProvider.setRange
        // Доступ к полям: com.sun.glass.ui.win.WinAccessible.documentRange, javafx.scene.AccessibleAttribute.TEXT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    private int get_SupportedTextSelection() {
        // Байткод инструкций: 8
        // Вызовы методов: com.sun.glass.ui.win.WinAccessible.isDisposed
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private int get_ColumnCount() {
        // Байткод инструкций: 22
        // Вызовы методов: com.sun.glass.ui.win.WinAccessible.isDisposed, com.sun.glass.ui.win.WinAccessible.getAttribute, java.lang.Integer.intValue
        // Доступ к полям: javafx.scene.AccessibleAttribute.COLUMN_COUNT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private int get_RowCount() {
        // Байткод инструкций: 22
        // Вызовы методов: com.sun.glass.ui.win.WinAccessible.isDisposed, com.sun.glass.ui.win.WinAccessible.getAttribute, java.lang.Integer.intValue
        // Доступ к полям: javafx.scene.AccessibleAttribute.ROW_COUNT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private long GetItem(int arg0, int arg1) {
        // Байткод инструкций: 27
        // Вызовы методов: com.sun.glass.ui.win.WinAccessible.isDisposed, java.lang.Integer.valueOf, com.sun.glass.ui.win.WinAccessible.getAttribute, com.sun.glass.ui.win.WinAccessible.getNativeAccessible
        // Доступ к полям: javafx.scene.AccessibleAttribute.CELL_AT_ROW_COLUMN
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    private int get_Column() {
        // Байткод инструкций: 22
        // Вызовы методов: com.sun.glass.ui.win.WinAccessible.isDisposed, com.sun.glass.ui.win.WinAccessible.getAttribute, java.lang.Integer.intValue
        // Доступ к полям: javafx.scene.AccessibleAttribute.COLUMN_INDEX
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private int get_ColumnSpan() {
        // Байткод инструкций: 8
        // Вызовы методов: com.sun.glass.ui.win.WinAccessible.isDisposed
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private long get_ContainingGrid() {
        // Байткод инструкций: 19
        // Вызовы методов: com.sun.glass.ui.win.WinAccessible.isDisposed, com.sun.glass.ui.win.WinAccessible.getContainer, com.sun.glass.ui.win.WinAccessible.getNativeAccessible
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    private int get_Row() {
        // Байткод инструкций: 50
        // Вызовы методов: com.sun.glass.ui.win.WinAccessible.isDisposed, com.sun.glass.ui.win.WinAccessible.getAttribute, javafx.scene.AccessibleRole.ordinal, java.lang.Integer.intValue
        // Доступ к полям: javafx.scene.AccessibleAttribute.ROLE, com.sun.glass.ui.win.WinAccessible$1.$SwitchMap$javafx$scene$AccessibleRole, javafx.scene.AccessibleAttribute.INDEX, javafx.scene.AccessibleAttribute.ROW_INDEX
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private int get_RowSpan() {
        // Байткод инструкций: 8
        // Вызовы методов: com.sun.glass.ui.win.WinAccessible.isDisposed
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private long[] GetColumnHeaders() {
        // Байткод инструкций: 8
        // Вызовы методов: com.sun.glass.ui.win.WinAccessible.isDisposed
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private long[] GetRowHeaders() {
        // Байткод инструкций: 8
        // Вызовы методов: com.sun.glass.ui.win.WinAccessible.isDisposed
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private int get_RowOrColumnMajor() {
        // Байткод инструкций: 8
        // Вызовы методов: com.sun.glass.ui.win.WinAccessible.isDisposed
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private long[] GetColumnHeaderItems() {
        // Байткод инструкций: 51
        // Вызовы методов: com.sun.glass.ui.win.WinAccessible.isDisposed, com.sun.glass.ui.win.WinAccessible.getAttribute, com.sun.glass.ui.win.WinAccessible.getContainer, com.sun.glass.ui.Accessible.getAttribute, com.sun.glass.ui.win.WinAccessible.getNativeAccessible и другие...
        // Доступ к полям: javafx.scene.AccessibleAttribute.COLUMN_INDEX, javafx.scene.AccessibleAttribute.COLUMN_AT_INDEX
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private long[] GetRowHeaderItems() {
        // Байткод инструкций: 8
        // Вызовы методов: com.sun.glass.ui.win.WinAccessible.isDisposed
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void Toggle() {
        // Байткод инструкций: 11
        // Вызовы методов: com.sun.glass.ui.win.WinAccessible.isDisposed, com.sun.glass.ui.win.WinAccessible.executeAction
        // Доступ к полям: javafx.scene.AccessibleAction.FIRE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private int get_ToggleState() {
        // Байткод инструкций: 33
        // Вызовы методов: com.sun.glass.ui.win.WinAccessible.isDisposed, com.sun.glass.ui.win.WinAccessible.getAttribute, java.lang.Boolean.equals
        // Доступ к полям: java.lang.Boolean.TRUE, javafx.scene.AccessibleAttribute.INDETERMINATE, javafx.scene.AccessibleAttribute.SELECTED
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private void Collapse() {
        // Байткод инструкций: 56
        // Вызовы методов: com.sun.glass.ui.win.WinAccessible.isDisposed, com.sun.glass.ui.win.WinAccessible.getAttribute, com.sun.glass.ui.win.WinAccessible.getAccessible, com.sun.glass.ui.Accessible.executeAction, com.sun.glass.ui.win.WinAccessible.getRow и другие...
        // Доступ к полям: javafx.scene.AccessibleAttribute.ROLE, javafx.scene.AccessibleRole.TOOL_BAR, javafx.scene.AccessibleAttribute.OVERFLOW_BUTTON, javafx.scene.AccessibleAction.FIRE, javafx.scene.AccessibleRole.TREE_TABLE_CELL
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void Expand() {
        // Байткод инструкций: 56
        // Вызовы методов: com.sun.glass.ui.win.WinAccessible.isDisposed, com.sun.glass.ui.win.WinAccessible.getAttribute, com.sun.glass.ui.win.WinAccessible.getAccessible, com.sun.glass.ui.Accessible.executeAction, com.sun.glass.ui.win.WinAccessible.getRow и другие...
        // Доступ к полям: javafx.scene.AccessibleAttribute.ROLE, javafx.scene.AccessibleRole.TOOL_BAR, javafx.scene.AccessibleAttribute.OVERFLOW_BUTTON, javafx.scene.AccessibleAction.FIRE, javafx.scene.AccessibleRole.TREE_TABLE_CELL
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private int get_ExpandCollapseState() {
        // Байткод инструкций: 118
        // Вызовы методов: com.sun.glass.ui.win.WinAccessible.isDisposed, com.sun.glass.ui.win.WinAccessible.getAttribute, com.sun.glass.ui.win.WinAccessible.getAccessible, com.sun.glass.ui.Accessible.getAttribute, java.lang.Boolean.equals и другие...
        // Доступ к полям: javafx.scene.AccessibleAttribute.ROLE, javafx.scene.AccessibleRole.TOOL_BAR, javafx.scene.AccessibleAttribute.OVERFLOW_BUTTON, java.lang.Boolean.TRUE, javafx.scene.AccessibleAttribute.VISIBLE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private boolean get_CanMove() {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private boolean get_CanResize() {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private boolean get_CanRotate() {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private void Move(double arg0, double arg1) {
        // Байткод инструкций: 1
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void Resize(double arg0, double arg1) {
        // Байткод инструкций: 1
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void Rotate(double arg0) {
        // Байткод инструкций: 1
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void Scroll(int arg0, int arg1) {
        // Байткод инструкций: 104
        // Вызовы методов: com.sun.glass.ui.win.WinAccessible.isDisposed, com.sun.glass.ui.win.WinAccessible.get_VerticallyScrollable, com.sun.glass.ui.win.WinAccessible.getAttribute, com.sun.glass.ui.win.WinAccessible.getAccessible, com.sun.glass.ui.Accessible.executeAction и другие...
        // Доступ к полям: javafx.scene.AccessibleAttribute.VERTICAL_SCROLLBAR, javafx.scene.AccessibleAction.BLOCK_INCREMENT, javafx.scene.AccessibleAction.INCREMENT, javafx.scene.AccessibleAction.BLOCK_DECREMENT, javafx.scene.AccessibleAction.DECREMENT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void SetScrollPercent(double arg0, double arg1) {
        // Байткод инструкций: 130
        // Числовые константы: -1.0, 100.0, -1.0, 100.0
        // Вызовы методов: com.sun.glass.ui.win.WinAccessible.isDisposed, com.sun.glass.ui.win.WinAccessible.get_VerticallyScrollable, com.sun.glass.ui.win.WinAccessible.getAttribute, com.sun.glass.ui.win.WinAccessible.getAccessible, com.sun.glass.ui.Accessible.getAttribute и другие...
        // Доступ к полям: javafx.scene.AccessibleAttribute.VERTICAL_SCROLLBAR, javafx.scene.AccessibleAttribute.MIN_VALUE, javafx.scene.AccessibleAttribute.MAX_VALUE, javafx.scene.AccessibleAction.SET_VALUE, javafx.scene.AccessibleAttribute.HORIZONTAL_SCROLLBAR
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private boolean get_HorizontallyScrollable() {
        // Байткод инструкций: 31
        // Вызовы методов: com.sun.glass.ui.win.WinAccessible.isDisposed, com.sun.glass.ui.win.WinAccessible.getAttribute, com.sun.glass.ui.win.WinAccessible.getAccessible, com.sun.glass.ui.Accessible.getAttribute, java.lang.Boolean.equals
        // Доступ к полям: javafx.scene.AccessibleAttribute.HORIZONTAL_SCROLLBAR, javafx.scene.AccessibleAttribute.VISIBLE, java.lang.Boolean.TRUE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private double get_HorizontalScrollPercent() {
        // Байткод инструкций: 78
        // Числовые константы: -1.0, 100.0
        // Вызовы методов: com.sun.glass.ui.win.WinAccessible.isDisposed, com.sun.glass.ui.win.WinAccessible.get_HorizontallyScrollable, com.sun.glass.ui.win.WinAccessible.getAttribute, com.sun.glass.ui.win.WinAccessible.getAccessible, com.sun.glass.ui.Accessible.getAttribute и другие...
        // Доступ к полям: javafx.scene.AccessibleAttribute.HORIZONTAL_SCROLLBAR, javafx.scene.AccessibleAttribute.VALUE, javafx.scene.AccessibleAttribute.MAX_VALUE, javafx.scene.AccessibleAttribute.MIN_VALUE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    private double get_HorizontalViewSize() {
        // Байткод инструкций: 58
        // Числовые константы: 100.0, 100.0, 100.0
        // Вызовы методов: com.sun.glass.ui.win.WinAccessible.isDisposed, com.sun.glass.ui.win.WinAccessible.get_HorizontallyScrollable, com.sun.glass.ui.win.WinAccessible.getAttribute, com.sun.glass.ui.win.WinAccessible.getAccessible, com.sun.glass.ui.Accessible.getAttribute и другие...
        // Доступ к полям: javafx.scene.AccessibleAttribute.CONTENTS, javafx.scene.AccessibleAttribute.BOUNDS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    private boolean get_VerticallyScrollable() {
        // Байткод инструкций: 31
        // Вызовы методов: com.sun.glass.ui.win.WinAccessible.isDisposed, com.sun.glass.ui.win.WinAccessible.getAttribute, com.sun.glass.ui.win.WinAccessible.getAccessible, com.sun.glass.ui.Accessible.getAttribute, java.lang.Boolean.equals
        // Доступ к полям: javafx.scene.AccessibleAttribute.VERTICAL_SCROLLBAR, javafx.scene.AccessibleAttribute.VISIBLE, java.lang.Boolean.TRUE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private double get_VerticalScrollPercent() {
        // Байткод инструкций: 78
        // Числовые константы: -1.0, 100.0
        // Вызовы методов: com.sun.glass.ui.win.WinAccessible.isDisposed, com.sun.glass.ui.win.WinAccessible.get_VerticallyScrollable, com.sun.glass.ui.win.WinAccessible.getAttribute, com.sun.glass.ui.win.WinAccessible.getAccessible, com.sun.glass.ui.Accessible.getAttribute и другие...
        // Доступ к полям: javafx.scene.AccessibleAttribute.VERTICAL_SCROLLBAR, javafx.scene.AccessibleAttribute.VALUE, javafx.scene.AccessibleAttribute.MAX_VALUE, javafx.scene.AccessibleAttribute.MIN_VALUE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    private double get_VerticalViewSize() {
        // Байткод инструкций: 128
        // Числовые константы: 100.0, 100.0
        // Вызовы методов: com.sun.glass.ui.win.WinAccessible.isDisposed, com.sun.glass.ui.win.WinAccessible.get_VerticallyScrollable, com.sun.glass.ui.win.WinAccessible.getAttribute, javafx.geometry.Bounds.getHeight, com.sun.glass.ui.win.WinAccessible.getAccessible и другие...
        // Доступ к полям: javafx.scene.AccessibleAttribute.BOUNDS, javafx.scene.AccessibleAttribute.ROLE, javafx.scene.AccessibleRole.SCROLL_PANE, javafx.scene.AccessibleAttribute.CONTENTS, com.sun.glass.ui.win.WinAccessible$1.$SwitchMap$javafx$scene$AccessibleRole
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    private void ScrollIntoView() {
        // Байткод инструкций: 123
        // Вызовы методов: com.sun.glass.ui.win.WinAccessible.isDisposed, com.sun.glass.ui.win.WinAccessible.getAttribute, com.sun.glass.ui.win.WinAccessible.getContainer, javafx.scene.AccessibleRole.ordinal, com.sun.glass.ui.Accessible.getAttribute и другие...
        // Доступ к полям: javafx.scene.AccessibleAttribute.ROLE, com.sun.glass.ui.win.WinAccessible$1.$SwitchMap$javafx$scene$AccessibleRole, javafx.scene.AccessibleAttribute.INDEX, javafx.scene.AccessibleAttribute.ITEM_AT_INDEX, javafx.scene.AccessibleAttribute.ROW_AT_INDEX
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private long lambda$GetSelection$2(javafx.scene.Node arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: com.sun.glass.ui.win.WinAccessible.getNativeAccessible
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    private static javafx.scene.Node lambda$Navigate$1(java.util.List arg0, java.lang.Integer arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: java.lang.Integer.intValue, java.util.List.get
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static javafx.scene.Node lambda$Navigate$0(com.sun.glass.ui.win.WinAccessible arg0, java.lang.Integer arg1) {
        // Байткод инструкций: 11
        // Вызовы методов: com.sun.glass.ui.win.WinAccessible.getAttribute
        // Доступ к полям: javafx.scene.AccessibleAttribute.TREE_ITEM_AT_INDEX
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
