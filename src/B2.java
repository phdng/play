import android.view.accessibility.AccessibilityEvent;

public final class B2 extends bn implements bj {
    public final int A;
    public final E2 B;

    public B2(E2 e20, int v) {
        this.A = v;
        this.B = e20;
        super(1);
    }

    @Override  // bj
    public final Object n(Object object0) {
        if(this.A != 0) {
            E2 e20 = this.B;
            e20.getClass();
            if(((wB)object0).A.contains(((wB)object0))) {
                j2 j20 = new j2(((wB)object0), 1, e20);
                e20.C.W.e(((wB)object0), e20.n0, j20);
            }
            return PJ.a;
        }
        return Boolean.valueOf(this.B.C.getParent().requestSendAccessibilityEvent(this.B.C, ((AccessibilityEvent)object0)));
    }
}

