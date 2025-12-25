import android.os.Build.VERSION;
import android.view.accessibility.AccessibilityNodeInfo.AccessibilityAction;

public final class O0 {
    public final Object a;
    public final int b;
    public static final O0 c;
    public static final O0 d;
    public static final O0 e;
    public static final O0 f;
    public static final O0 g;
    public static final O0 h;
    public static final O0 i;
    public static final O0 j;

    static {
        new O0(null, 1, null, null);
        new O0(null, 2, null, null);
        new O0(null, 4, null, null);
        new O0(null, 8, null, null);
        new O0(null, 16, null, null);
        new O0(null, 0x20, null, null);
        O0.c = new O0(null, 0x40, null, null);
        O0.d = new O0(null, 0x80, null, null);
        new O0(null, 0x100, null, W0.class);
        new O0(null, 0x200, null, W0.class);
        new O0(null, 0x400, null, X0.class);
        new O0(null, 0x800, null, X0.class);
        O0.e = new O0(null, 0x1000, null, null);
        O0.f = new O0(null, 0x2000, null, null);
        new O0(null, 0x4000, null, null);
        new O0(null, 0x8000, null, null);
        new O0(null, 0x10000, null, null);
        new O0(null, 0x20000, null, b1.class);
        new O0(null, 0x40000, null, null);
        new O0(null, 0x80000, null, null);
        new O0(null, 0x100000, null, null);
        new O0(null, 0x200000, null, c1.class);
        int v = Build.VERSION.SDK_INT;
        new O0(AccessibilityNodeInfo.AccessibilityAction.ACTION_SHOW_ON_SCREEN, 0x1020036, null, null);
        new O0(AccessibilityNodeInfo.AccessibilityAction.ACTION_SCROLL_TO_POSITION, 0x1020037, null, Z0.class);
        O0.g = new O0(AccessibilityNodeInfo.AccessibilityAction.ACTION_SCROLL_UP, 0x1020038, null, null);
        O0.h = new O0(AccessibilityNodeInfo.AccessibilityAction.ACTION_SCROLL_LEFT, 0x1020039, null, null);
        O0.i = new O0(AccessibilityNodeInfo.AccessibilityAction.ACTION_SCROLL_DOWN, 0x102003A, null, null);
        O0.j = new O0(AccessibilityNodeInfo.AccessibilityAction.ACTION_SCROLL_RIGHT, 0x102003B, null, null);
        new O0((v < 29 ? null : AccessibilityNodeInfo.AccessibilityAction.ACTION_PAGE_UP), 0x1020046, null, null);
        new O0((v < 29 ? null : AccessibilityNodeInfo.AccessibilityAction.ACTION_PAGE_DOWN), 0x1020047, null, null);
        new O0((v < 29 ? null : AccessibilityNodeInfo.AccessibilityAction.ACTION_PAGE_LEFT), 0x1020048, null, null);
        new O0((v < 29 ? null : AccessibilityNodeInfo.AccessibilityAction.ACTION_PAGE_RIGHT), 0x1020049, null, null);
        new O0(AccessibilityNodeInfo.AccessibilityAction.ACTION_CONTEXT_CLICK, 0x102003C, null, null);
        new O0(AccessibilityNodeInfo.AccessibilityAction.ACTION_SET_PROGRESS, 0x102003D, null, a1.class);
        new O0((v < 26 ? null : AccessibilityNodeInfo.AccessibilityAction.ACTION_MOVE_WINDOW), 0x1020042, null, Y0.class);
        new O0((v < 28 ? null : AccessibilityNodeInfo.AccessibilityAction.ACTION_SHOW_TOOLTIP), 0x1020044, null, null);
        new O0((v < 28 ? null : AccessibilityNodeInfo.AccessibilityAction.ACTION_HIDE_TOOLTIP), 0x1020045, null, null);
        new O0((v < 30 ? null : AccessibilityNodeInfo.AccessibilityAction.ACTION_PRESS_AND_HOLD), 0x102004A, null, null);
        new O0((v < 30 ? null : AccessibilityNodeInfo.AccessibilityAction.ACTION_IME_ENTER), 0x1020054, null, null);
        new O0((v < 0x20 ? null : AccessibilityNodeInfo.AccessibilityAction.ACTION_DRAG_START), 0x1020055, null, null);
        new O0((v < 0x20 ? null : AccessibilityNodeInfo.AccessibilityAction.ACTION_DRAG_DROP), 0x1020056, null, null);
        new O0((v < 0x20 ? null : AccessibilityNodeInfo.AccessibilityAction.ACTION_DRAG_CANCEL), 0x1020057, null, null);
        new O0((v < 33 ? null : AccessibilityNodeInfo.AccessibilityAction.ACTION_SHOW_TEXT_SUGGESTIONS), 0x1020058, null, null);
        new O0((v < 34 ? null : AccessibilityNodeInfo.AccessibilityAction.ACTION_SCROLL_IN_DIRECTION), 0x102005E, null, null);
    }

    public O0(Object object0, int v, String s, Class class0) {
        this.b = v;
        if(object0 == null) {
            this.a = new AccessibilityNodeInfo.AccessibilityAction(v, s);
            return;
        }
        this.a = object0;
    }

    @Override
    public final boolean equals(Object object0) {
        if(!(object0 instanceof O0)) {
            return false;
        }
        Object object1 = ((O0)object0).a;
        return this.a == null ? object1 == null : this.a.equals(object1);
    }

    @Override
    public final int hashCode() {
        return this.a == null ? 0 : this.a.hashCode();
    }

    @Override
    public final String toString() {
        StringBuilder stringBuilder0 = new StringBuilder("AccessibilityActionCompat: ");
        String s = U0.c(this.b);
        if(s.equals("ACTION_UNKNOWN")) {
            Object object0 = this.a;
            if(((AccessibilityNodeInfo.AccessibilityAction)object0).getLabel() != null) {
                s = ((AccessibilityNodeInfo.AccessibilityAction)object0).getLabel().toString();
            }
        }
        stringBuilder0.append(s);
        return stringBuilder0.toString();
    }
}

