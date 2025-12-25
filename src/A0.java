import android.os.Build.VERSION;
import android.os.Bundle;
import android.text.Spanned;
import android.text.style.ClickableSpan;
import android.util.SparseArray;
import android.view.View.AccessibilityDelegate;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo.AccessibilityAction;
import android.view.accessibility.AccessibilityNodeInfo;
import android.view.accessibility.AccessibilityNodeProvider;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public final class A0 extends View.AccessibilityDelegate {
    public final C0 a;

    public A0(C0 c00) {
        this.a = c00;
    }

    @Override  // android.view.View$AccessibilityDelegate
    public final boolean dispatchPopulateAccessibilityEvent(View view0, AccessibilityEvent accessibilityEvent0) {
        return this.a.z.dispatchPopulateAccessibilityEvent(view0, accessibilityEvent0);
    }

    @Override  // android.view.View$AccessibilityDelegate
    public final AccessibilityNodeProvider getAccessibilityNodeProvider(View view0) {
        r1 r10 = this.a.e(view0);
        return r10 == null ? null : ((AccessibilityNodeProvider)r10.A);
    }

    @Override  // android.view.View$AccessibilityDelegate
    public final void onInitializeAccessibilityEvent(View view0, AccessibilityEvent accessibilityEvent0) {
        this.a.z.onInitializeAccessibilityEvent(view0, accessibilityEvent0);
    }

    @Override  // android.view.View$AccessibilityDelegate
    public final void onInitializeAccessibilityNodeInfo(View view0, AccessibilityNodeInfo accessibilityNodeInfo0) {
        int v5;
        CharSequence charSequence1;
        CharSequence charSequence0;
        Boolean boolean1;
        Boolean boolean0;
        U0 u00 = new U0(accessibilityNodeInfo0);
        int v = Build.VERSION.SDK_INT;
        Class class0 = Boolean.class;
        if(v >= 28) {
            boolean0 = Boolean.valueOf(IK.d(view0));
        }
        else {
            boolean0 = view0.getTag(0x7F07004D);  // id:tag_screen_reader_focusable
            if(!class0.isInstance(boolean0)) {
                boolean0 = null;
            }
        }
        boolean z = boolean0 != null && boolean0.booleanValue();
        if(v >= 28) {
            accessibilityNodeInfo0.setScreenReaderFocusable(z);
        }
        else {
            Bundle bundle0 = P0.c(accessibilityNodeInfo0);
            if(bundle0 != null) {
                bundle0.putInt("androidx.view.accessibility.AccessibilityNodeInfoCompat.BOOLEAN_PROPERTY_KEY", z | bundle0.getInt("androidx.view.accessibility.AccessibilityNodeInfoCompat.BOOLEAN_PROPERTY_KEY", 0) & -2);
            }
        }
        if(v >= 28) {
            boolean1 = Boolean.valueOf(IK.c(view0));
        }
        else {
            Object object0 = view0.getTag(0x7F070048);  // id:tag_accessibility_heading
            boolean1 = class0.isInstance(object0) ? object0 : null;
        }
        boolean z1 = boolean1 != null && boolean1.booleanValue();
        if(v >= 28) {
            accessibilityNodeInfo0.setHeading(z1);
        }
        else {
            Bundle bundle1 = P0.c(accessibilityNodeInfo0);
            if(bundle1 != null) {
                bundle1.putInt("androidx.view.accessibility.AccessibilityNodeInfoCompat.BOOLEAN_PROPERTY_KEY", (z1 ? 2 : 0) | bundle1.getInt("androidx.view.accessibility.AccessibilityNodeInfoCompat.BOOLEAN_PROPERTY_KEY", 0) & -3);
            }
        }
        Class class1 = CharSequence.class;
        if(v >= 28) {
            charSequence0 = IK.b(view0);
        }
        else {
            charSequence0 = view0.getTag(0x7F070049);  // id:tag_accessibility_pane_title
            if(!class1.isInstance(charSequence0)) {
                charSequence0 = null;
            }
        }
        if(v >= 28) {
            accessibilityNodeInfo0.setPaneTitle(charSequence0);
        }
        else {
            P0.c(accessibilityNodeInfo0).putCharSequence("androidx.view.accessibility.AccessibilityNodeInfoCompat.PANE_TITLE_KEY", charSequence0);
        }
        if(v >= 30) {
            charSequence1 = JK.b(view0);
        }
        else {
            Object object1 = view0.getTag(0x7F07004E);  // id:tag_state_description
            charSequence1 = class1.isInstance(object1) ? object1 : null;
        }
        if(v >= 30) {
            Q0.c(accessibilityNodeInfo0, charSequence1);
        }
        else {
            P0.c(accessibilityNodeInfo0).putCharSequence("androidx.view.accessibility.AccessibilityNodeInfoCompat.STATE_DESCRIPTION_KEY", charSequence1);
        }
        this.a.f(view0, u00);
        CharSequence charSequence2 = accessibilityNodeInfo0.getText();
        if(v < 26) {
            P0.c(accessibilityNodeInfo0).remove("androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_START_KEY");
            P0.c(accessibilityNodeInfo0).remove("androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_END_KEY");
            P0.c(accessibilityNodeInfo0).remove("androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_FLAGS_KEY");
            P0.c(accessibilityNodeInfo0).remove("androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_ID_KEY");
            SparseArray sparseArray0 = (SparseArray)view0.getTag(0x7F070047);  // id:tag_accessibility_clickable_spans
            if(sparseArray0 != null) {
                ArrayList arrayList0 = new ArrayList();
                for(int v1 = 0; v1 < sparseArray0.size(); ++v1) {
                    if(((WeakReference)sparseArray0.valueAt(v1)).get() == null) {
                        arrayList0.add(v1);
                    }
                }
                for(int v2 = 0; v2 < arrayList0.size(); ++v2) {
                    sparseArray0.remove(((int)(((Integer)arrayList0.get(v2)))));
                }
            }
            ClickableSpan[] arr_clickableSpan = charSequence2 instanceof Spanned ? ((ClickableSpan[])((Spanned)charSequence2).getSpans(0, charSequence2.length(), ClickableSpan.class)) : null;
            if(arr_clickableSpan != null && arr_clickableSpan.length > 0) {
                P0.c(accessibilityNodeInfo0).putInt("androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_ACTION_ID_KEY", 0x7F070000);  // id:accessibility_action_clickable_span
                SparseArray sparseArray1 = (SparseArray)view0.getTag(0x7F070047);  // id:tag_accessibility_clickable_spans
                if(sparseArray1 == null) {
                    sparseArray1 = new SparseArray();
                    view0.setTag(0x7F070047, sparseArray1);  // id:tag_accessibility_clickable_spans
                }
                int v3 = 0;
                while(v3 < arr_clickableSpan.length) {
                    ClickableSpan clickableSpan0 = arr_clickableSpan[v3];
                    int v4 = 0;
                    while(true) {
                        if(v4 < sparseArray1.size()) {
                            if(clickableSpan0.equals(((ClickableSpan)((WeakReference)sparseArray1.valueAt(v4)).get()))) {
                                v5 = sparseArray1.keyAt(v4);
                                break;
                            }
                            else {
                                ++v4;
                                continue;
                            }
                        }
                        v5 = U0.d;
                        U0.d = v5 + 1;
                        break;
                    }
                    sparseArray1.put(v5, new WeakReference(arr_clickableSpan[v3]));
                    ClickableSpan clickableSpan1 = arr_clickableSpan[v3];
                    u00.b("androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_START_KEY").add(((Spanned)charSequence2).getSpanStart(clickableSpan1));
                    u00.b("androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_END_KEY").add(((Spanned)charSequence2).getSpanEnd(clickableSpan1));
                    u00.b("androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_FLAGS_KEY").add(((Spanned)charSequence2).getSpanFlags(clickableSpan1));
                    u00.b("androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_ID_KEY").add(v5);
                    ++v3;
                }
            }
        }
        List list0 = (List)view0.getTag(0x7F070046);  // id:tag_accessibility_actions
        if(list0 == null) {
            list0 = Collections.emptyList();
        }
        for(int v6 = 0; v6 < list0.size(); ++v6) {
            u00.a(((O0)list0.get(v6)));
        }
    }

    @Override  // android.view.View$AccessibilityDelegate
    public final void onPopulateAccessibilityEvent(View view0, AccessibilityEvent accessibilityEvent0) {
        this.a.z.onPopulateAccessibilityEvent(view0, accessibilityEvent0);
    }

    @Override  // android.view.View$AccessibilityDelegate
    public final boolean onRequestSendAccessibilityEvent(ViewGroup viewGroup0, View view0, AccessibilityEvent accessibilityEvent0) {
        return this.a.z.onRequestSendAccessibilityEvent(viewGroup0, view0, accessibilityEvent0);
    }

    @Override  // android.view.View$AccessibilityDelegate
    public final boolean performAccessibilityAction(View view0, int v, Bundle bundle0) {
        C0 c00 = this.a;
        c00.getClass();
        List list0 = (List)view0.getTag(0x7F070046);  // id:tag_accessibility_actions
        if(list0 == null) {
            list0 = Collections.emptyList();
        }
        for(int v1 = 0; v1 < list0.size() && ((AccessibilityNodeInfo.AccessibilityAction)((O0)list0.get(v1)).a).getId() != v; ++v1) {
        }
        boolean z = B0.b(c00.z, view0, v, bundle0);
        if(!z && v == 0x7F070000 && bundle0 != null) {  // id:accessibility_action_clickable_span
            int v2 = bundle0.getInt("ACCESSIBILITY_CLICKABLE_SPAN_ID", -1);
            SparseArray sparseArray0 = (SparseArray)view0.getTag(0x7F070047);  // id:tag_accessibility_clickable_spans
            if(sparseArray0 != null) {
                WeakReference weakReference0 = (WeakReference)sparseArray0.get(v2);
                if(weakReference0 != null) {
                    ClickableSpan clickableSpan0 = (ClickableSpan)weakReference0.get();
                    if(clickableSpan0 != null) {
                        CharSequence charSequence0 = view0.createAccessibilityNodeInfo().getText();
                        ClickableSpan[] arr_clickableSpan = charSequence0 instanceof Spanned ? ((ClickableSpan[])((Spanned)charSequence0).getSpans(0, charSequence0.length(), ClickableSpan.class)) : null;
                        for(int v3 = 0; arr_clickableSpan != null && v3 < arr_clickableSpan.length; ++v3) {
                            if(clickableSpan0.equals(arr_clickableSpan[v3])) {
                                clickableSpan0.onClick(view0);
                                return true;
                            }
                        }
                    }
                }
            }
            return false;
        }
        return z;
    }

    @Override  // android.view.View$AccessibilityDelegate
    public final void sendAccessibilityEvent(View view0, int v) {
        this.a.z.sendAccessibilityEvent(view0, v);
    }

    @Override  // android.view.View$AccessibilityDelegate
    public final void sendAccessibilityEventUnchecked(View view0, AccessibilityEvent accessibilityEvent0) {
        this.a.z.sendAccessibilityEventUnchecked(view0, accessibilityEvent0);
    }
}

