import android.graphics.Rect;
import android.os.Build.VERSION;
import android.os.Bundle;
import android.text.SpannableString;
import android.text.TextUtils;
import android.view.accessibility.AccessibilityNodeInfo.AccessibilityAction;
import android.view.accessibility.AccessibilityNodeInfo;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public final class U0 {
    public final AccessibilityNodeInfo a;
    public int b;
    public int c;
    public static int d;

    public U0(AccessibilityNodeInfo accessibilityNodeInfo0) {
        this.b = -1;
        this.c = -1;
        this.a = accessibilityNodeInfo0;
    }

    public U0(AccessibilityNodeInfo accessibilityNodeInfo0, int v) {
        this.b = -1;
        this.c = -1;
        this.a = accessibilityNodeInfo0;
    }

    public final void a(O0 o00) {
        this.a.addAction(((AccessibilityNodeInfo.AccessibilityAction)o00.a));
    }

    public final ArrayList b(String s) {
        AccessibilityNodeInfo accessibilityNodeInfo0 = this.a;
        ArrayList arrayList0 = P0.c(accessibilityNodeInfo0).getIntegerArrayList(s);
        if(arrayList0 == null) {
            arrayList0 = new ArrayList();
            P0.c(accessibilityNodeInfo0).putIntegerArrayList(s, arrayList0);
        }
        return arrayList0;
    }

    public static String c(int v) {
        switch(v) {
            case 1: {
                return "ACTION_FOCUS";
            }
            case 2: {
                return "ACTION_CLEAR_FOCUS";
            }
            case 4: {
                return "ACTION_SELECT";
            }
            case 8: {
                return "ACTION_CLEAR_SELECTION";
            }
            case 16: {
                return "ACTION_CLICK";
            }
            case 0x20: {
                return "ACTION_LONG_CLICK";
            }
            case 0x40: {
                return "ACTION_ACCESSIBILITY_FOCUS";
            }
            case 0x80: {
                return "ACTION_CLEAR_ACCESSIBILITY_FOCUS";
            }
            case 0x100: {
                return "ACTION_NEXT_AT_MOVEMENT_GRANULARITY";
            }
            case 0x200: {
                return "ACTION_PREVIOUS_AT_MOVEMENT_GRANULARITY";
            }
            case 0x400: {
                return "ACTION_NEXT_HTML_ELEMENT";
            }
            case 0x800: {
                return "ACTION_PREVIOUS_HTML_ELEMENT";
            }
            case 0x1000: {
                return "ACTION_SCROLL_FORWARD";
            }
            case 0x2000: {
                return "ACTION_SCROLL_BACKWARD";
            }
            case 0x4000: {
                return "ACTION_COPY";
            }
            case 0x8000: {
                return "ACTION_PASTE";
            }
            case 0x10000: {
                return "ACTION_CUT";
            }
            case 0x20000: {
                return "ACTION_SET_SELECTION";
            }
            case 0x40000: {
                return "ACTION_EXPAND";
            }
            case 0x80000: {
                return "ACTION_COLLAPSE";
            }
            case 0x200000: {
                return "ACTION_SET_TEXT";
            }
            case 0x1020036: {
                return "ACTION_SHOW_ON_SCREEN";
            }
            case 0x1020037: {
                return "ACTION_SCROLL_TO_POSITION";
            }
            case 0x1020038: {
                return "ACTION_SCROLL_UP";
            }
            case 0x1020039: {
                return "ACTION_SCROLL_LEFT";
            }
            case 0x102003A: {
                return "ACTION_SCROLL_DOWN";
            }
            case 0x102003B: {
                return "ACTION_SCROLL_RIGHT";
            }
            case 0x102003C: {
                return "ACTION_CONTEXT_CLICK";
            }
            case 0x102003D: {
                return "ACTION_SET_PROGRESS";
            }
            case 0x1020042: {
                return "ACTION_MOVE_WINDOW";
            }
            case 0x1020044: {
                return "ACTION_SHOW_TOOLTIP";
            }
            case 0x1020045: {
                return "ACTION_HIDE_TOOLTIP";
            }
            case 0x1020046: {
                return "ACTION_PAGE_UP";
            }
            case 0x1020047: {
                return "ACTION_PAGE_DOWN";
            }
            case 0x1020048: {
                return "ACTION_PAGE_LEFT";
            }
            case 0x1020049: {
                return "ACTION_PAGE_RIGHT";
            }
            case 0x102004A: {
                return "ACTION_PRESS_AND_HOLD";
            }
            case 0x1020054: {
                return "ACTION_IME_ENTER";
            }
            case 0x1020055: {
                return "ACTION_DRAG_START";
            }
            case 0x1020056: {
                return "ACTION_DRAG_DROP";
            }
            case 0x1020057: {
                return "ACTION_DRAG_CANCEL";
            }
            case 0x102005E: {
                return "ACTION_SCROLL_IN_DIRECTION";
            }
            default: {
                return "ACTION_UNKNOWN";
            }
        }
    }

    public final boolean d(int v) {
        Bundle bundle0 = P0.c(this.a);
        return bundle0 == null ? false : (bundle0.getInt("androidx.view.accessibility.AccessibilityNodeInfoCompat.BOOLEAN_PROPERTY_KEY", 0) & v) == v;
    }

    public final CharSequence e() {
        boolean z = this.b("androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_START_KEY").isEmpty();
        AccessibilityNodeInfo accessibilityNodeInfo0 = this.a;
        if(!z) {
            ArrayList arrayList0 = this.b("androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_START_KEY");
            ArrayList arrayList1 = this.b("androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_END_KEY");
            ArrayList arrayList2 = this.b("androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_FLAGS_KEY");
            ArrayList arrayList3 = this.b("androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_ID_KEY");
            CharSequence charSequence0 = new SpannableString(TextUtils.substring(accessibilityNodeInfo0.getText(), 0, accessibilityNodeInfo0.getText().length()));
            for(int v = 0; v < arrayList0.size(); ++v) {
                ((SpannableString)charSequence0).setSpan(new z0(((int)(((Integer)arrayList3.get(v)))), this, P0.c(accessibilityNodeInfo0).getInt("androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_ACTION_ID_KEY")), ((int)(((Integer)arrayList0.get(v)))), ((int)(((Integer)arrayList1.get(v)))), ((int)(((Integer)arrayList2.get(v)))));
            }
            return charSequence0;
        }
        return accessibilityNodeInfo0.getText();
    }

    @Override
    public final boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof U0)) {
            return false;
        }
        AccessibilityNodeInfo accessibilityNodeInfo0 = ((U0)object0).a;
        AccessibilityNodeInfo accessibilityNodeInfo1 = this.a;
        if(accessibilityNodeInfo1 == null) {
            if(accessibilityNodeInfo0 != null) {
                return false;
            }
        }
        else if(!accessibilityNodeInfo1.equals(accessibilityNodeInfo0)) {
            return false;
        }
        return this.c == ((U0)object0).c ? this.b == ((U0)object0).b : false;
    }

    public final void f(String s) {
        this.a.setClassName(s);
    }

    @Override
    public final int hashCode() {
        return this.a == null ? 0 : this.a.hashCode();
    }

    @Override
    public final String toString() {
        List list1;
        StringBuilder stringBuilder0 = new StringBuilder();
        stringBuilder0.append(super.toString());
        Rect rect0 = new Rect();
        AccessibilityNodeInfo accessibilityNodeInfo0 = this.a;
        accessibilityNodeInfo0.getBoundsInParent(rect0);
        stringBuilder0.append("; boundsInParent: " + rect0);
        accessibilityNodeInfo0.getBoundsInScreen(rect0);
        stringBuilder0.append("; boundsInScreen: " + rect0);
        int v = Build.VERSION.SDK_INT;
        if(v >= 34) {
            S0.a(accessibilityNodeInfo0, rect0);
        }
        else {
            Rect rect1 = (Rect)P0.c(accessibilityNodeInfo0).getParcelable("androidx.view.accessibility.AccessibilityNodeInfoCompat.BOUNDS_IN_WINDOW_KEY");
            if(rect1 != null) {
                rect0.set(rect1.left, rect1.top, rect1.right, rect1.bottom);
            }
        }
        stringBuilder0.append("; boundsInWindow: " + rect0);
        stringBuilder0.append("; packageName: ");
        stringBuilder0.append(accessibilityNodeInfo0.getPackageName());
        stringBuilder0.append("; className: ");
        stringBuilder0.append(accessibilityNodeInfo0.getClassName());
        stringBuilder0.append("; text: ");
        stringBuilder0.append(this.e());
        stringBuilder0.append("; error: ");
        stringBuilder0.append(accessibilityNodeInfo0.getError());
        stringBuilder0.append("; maxTextLength: ");
        stringBuilder0.append(accessibilityNodeInfo0.getMaxTextLength());
        stringBuilder0.append("; stateDescription: ");
        stringBuilder0.append((v < 30 ? P0.c(accessibilityNodeInfo0).getCharSequence("androidx.view.accessibility.AccessibilityNodeInfoCompat.STATE_DESCRIPTION_KEY") : Q0.b(accessibilityNodeInfo0)));
        stringBuilder0.append("; contentDescription: ");
        stringBuilder0.append(accessibilityNodeInfo0.getContentDescription());
        stringBuilder0.append("; tooltipText: ");
        stringBuilder0.append((v < 28 ? P0.c(accessibilityNodeInfo0).getCharSequence("androidx.view.accessibility.AccessibilityNodeInfoCompat.TOOLTIP_TEXT_KEY") : accessibilityNodeInfo0.getTooltipText()));
        stringBuilder0.append("; viewIdResName: ");
        stringBuilder0.append(accessibilityNodeInfo0.getViewIdResourceName());
        stringBuilder0.append("; uniqueId: ");
        stringBuilder0.append((v < 33 ? P0.c(accessibilityNodeInfo0).getString("androidx.view.accessibility.AccessibilityNodeInfoCompat.UNIQUE_ID_KEY") : R0.g(accessibilityNodeInfo0)));
        stringBuilder0.append("; checkable: ");
        stringBuilder0.append(accessibilityNodeInfo0.isCheckable());
        stringBuilder0.append("; checked: ");
        stringBuilder0.append(accessibilityNodeInfo0.isChecked());
        stringBuilder0.append("; focusable: ");
        stringBuilder0.append(accessibilityNodeInfo0.isFocusable());
        stringBuilder0.append("; focused: ");
        stringBuilder0.append(accessibilityNodeInfo0.isFocused());
        stringBuilder0.append("; selected: ");
        stringBuilder0.append(accessibilityNodeInfo0.isSelected());
        stringBuilder0.append("; clickable: ");
        stringBuilder0.append(accessibilityNodeInfo0.isClickable());
        stringBuilder0.append("; longClickable: ");
        stringBuilder0.append(accessibilityNodeInfo0.isLongClickable());
        stringBuilder0.append("; contextClickable: ");
        stringBuilder0.append(accessibilityNodeInfo0.isContextClickable());
        stringBuilder0.append("; enabled: ");
        stringBuilder0.append(accessibilityNodeInfo0.isEnabled());
        stringBuilder0.append("; password: ");
        stringBuilder0.append(accessibilityNodeInfo0.isPassword());
        stringBuilder0.append("; scrollable: " + accessibilityNodeInfo0.isScrollable());
        stringBuilder0.append("; containerTitle: ");
        stringBuilder0.append((v < 34 ? P0.c(accessibilityNodeInfo0).getCharSequence("androidx.view.accessibility.AccessibilityNodeInfoCompat.CONTAINER_TITLE_KEY") : S0.b(accessibilityNodeInfo0)));
        stringBuilder0.append("; granularScrollingSupported: ");
        stringBuilder0.append(this.d(0x4000000));
        stringBuilder0.append("; importantForAccessibility: ");
        stringBuilder0.append(accessibilityNodeInfo0.isImportantForAccessibility());
        stringBuilder0.append("; visible: ");
        stringBuilder0.append(accessibilityNodeInfo0.isVisibleToUser());
        stringBuilder0.append("; isTextSelectable: ");
        stringBuilder0.append((v < 33 ? this.d(0x800000) : R0.h(accessibilityNodeInfo0)));
        stringBuilder0.append("; accessibilityDataSensitive: ");
        stringBuilder0.append((v < 34 ? this.d(0x40) : S0.e(accessibilityNodeInfo0)));
        stringBuilder0.append("; [");
        List list0 = accessibilityNodeInfo0.getActionList();
        if(list0 == null) {
            list1 = Collections.emptyList();
        }
        else {
            list1 = new ArrayList();
            int v2 = list0.size();
            for(int v3 = 0; v3 < v2; ++v3) {
                ((ArrayList)list1).add(new O0(list0.get(v3), 0, null, null));
            }
        }
        for(int v1 = 0; v1 < list1.size(); ++v1) {
            O0 o00 = (O0)list1.get(v1);
            String s = U0.c(((AccessibilityNodeInfo.AccessibilityAction)o00.a).getId());
            if(s.equals("ACTION_UNKNOWN")) {
                Object object0 = o00.a;
                if(((AccessibilityNodeInfo.AccessibilityAction)object0).getLabel() != null) {
                    s = ((AccessibilityNodeInfo.AccessibilityAction)object0).getLabel().toString();
                }
            }
            stringBuilder0.append(s);
            if(v1 != list1.size() - 1) {
                stringBuilder0.append(", ");
            }
        }
        stringBuilder0.append("]");
        return stringBuilder0.toString();
    }
}

