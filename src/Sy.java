import android.os.Build.VERSION;
import android.os.Bundle;
import android.os.Handler;
import android.text.TextUtils;
import android.util.Log;
import android.view.KeyEvent;
import android.view.inputmethod.BaseInputConnection;
import android.view.inputmethod.CompletionInfo;
import android.view.inputmethod.CorrectionInfo;
import android.view.inputmethod.ExtractedText;
import android.view.inputmethod.ExtractedTextRequest;
import android.view.inputmethod.InputConnection;
import android.view.inputmethod.InputContentInfo;
import java.lang.ref.WeakReference;
import java.util.ArrayList;

public final class Sy implements InputConnection {
    public final DE a;
    public final boolean b;
    public int c;
    public ZH d;
    public int e;
    public boolean f;
    public final ArrayList g;
    public boolean h;

    public Sy(ZH zH0, DE dE0, boolean z) {
        this.a = dE0;
        this.b = z;
        this.d = zH0;
        this.g = new ArrayList();
        this.h = true;
    }

    public final void a(gg gg0) {
        try {
            ++this.c;
            this.g.add(gg0);
        }
        finally {
            this.b();
        }
    }

    public final boolean b() {
        int v = this.c - 1;
        this.c = v;
        if(v == 0) {
            ArrayList arrayList0 = this.g;
            if(!arrayList0.isEmpty()) {
                ArrayList arrayList1 = new ArrayList(arrayList0);
                ((bj)((gI)this.a.b).e).n(arrayList1);
                arrayList0.clear();
            }
        }
        return this.c > 0;
    }

    @Override  // android.view.inputmethod.InputConnection
    public final boolean beginBatchEdit() {
        if(this.h) {
            ++this.c;
            return true;
        }
        return false;
    }

    public final void c(int v) {
        this.sendKeyEvent(new KeyEvent(0, v));
        this.sendKeyEvent(new KeyEvent(1, v));
    }

    @Override  // android.view.inputmethod.InputConnection
    public final boolean clearMetaKeyStates(int v) {
        return false;
    }

    @Override  // android.view.inputmethod.InputConnection
    public final void closeConnection() {
        this.g.clear();
        this.c = 0;
        this.h = false;
        gI gI0 = (gI)this.a.b;
        int v1 = gI0.i.size();
        for(int v = 0; v < v1; ++v) {
            ArrayList arrayList0 = gI0.i;
            if(Jk.j(((WeakReference)arrayList0.get(v)).get(), this)) {
                arrayList0.remove(v);
                return;
            }
        }
    }

    @Override  // android.view.inputmethod.InputConnection
    public final boolean commitCompletion(CompletionInfo completionInfo0) {
        return false;
    }

    @Override  // android.view.inputmethod.InputConnection
    public final boolean commitContent(InputContentInfo inputContentInfo0, int v, Bundle bundle0) {
        return false;
    }

    // Deobfuscation rating: LOW(20)
    @Override  // android.view.inputmethod.InputConnection
    public final boolean commitCorrection(CorrectionInfo correctionInfo0) {
        return this.h ? this.b : false;
    }

    @Override  // android.view.inputmethod.InputConnection
    public final boolean commitText(CharSequence charSequence0, int v) {
        boolean z = this.h;
        if(z) {
            this.a(new ga(String.valueOf(charSequence0), v));
        }
        return z;
    }

    @Override  // android.view.inputmethod.InputConnection
    public final boolean deleteSurroundingText(int v, int v1) {
        if(this.h) {
            this.a(new ne(v, v1));
            return true;
        }
        return false;
    }

    @Override  // android.view.inputmethod.InputConnection
    public final boolean deleteSurroundingTextInCodePoints(int v, int v1) {
        if(this.h) {
            this.a(new oe(v, v1));
            return true;
        }
        return false;
    }

    @Override  // android.view.inputmethod.InputConnection
    public final boolean endBatchEdit() {
        return this.b();
    }

    @Override  // android.view.inputmethod.InputConnection
    public final boolean finishComposingText() {
        if(this.h) {
            this.a(new Ch());  // initializer: Ljava/lang/Object;-><init>()V
            return true;
        }
        return false;
    }

    @Override  // android.view.inputmethod.InputConnection
    public final int getCursorCapsMode(int v) {
        return TextUtils.getCapsMode(this.d.a.a, sI.e(this.d.b), v);
    }

    @Override  // android.view.inputmethod.InputConnection
    public final ExtractedText getExtractedText(ExtractedTextRequest extractedTextRequest0, int v) {
        boolean z = true;
        int v1 = 0;
        if((v & 1) == 0) {
            z = false;
        }
        this.f = z;
        if(z) {
            if(extractedTextRequest0 != null) {
                v1 = extractedTextRequest0.token;
            }
            this.e = v1;
        }
        return Jk.P(this.d);
    }

    @Override  // android.view.inputmethod.InputConnection
    public final Handler getHandler() {
        return null;
    }

    @Override  // android.view.inputmethod.InputConnection
    public final CharSequence getSelectedText(int v) {
        return sI.b(this.d.b) ? null : Ik.z(this.d).a;
    }

    @Override  // android.view.inputmethod.InputConnection
    public final CharSequence getTextAfterCursor(int v, int v1) {
        return Ik.B(this.d, v).a;
    }

    @Override  // android.view.inputmethod.InputConnection
    public final CharSequence getTextBeforeCursor(int v, int v1) {
        return Ik.C(this.d, v).a;
    }

    @Override  // android.view.inputmethod.InputConnection
    public final boolean performContextMenuAction(int v) {
        if(this.h) {
            switch(v) {
                case 0x102001F: {
                    this.a(new XC(0, this.d.a.a.length()));
                    break;
                }
                case 0x1020020: {
                    this.c(277);
                    return false;
                }
                case 0x1020021: {
                    this.c(278);
                    return false;
                }
                case 0x1020022: {
                    this.c(279);
                    return false;
                }
                default: {
                    return false;
                }
            }
        }
        return false;
    }

    @Override  // android.view.inputmethod.InputConnection
    public final boolean performEditorAction(int v) {
        int v1;
        boolean z = this.h;
        if(z) {
            if(v == 0) {
                v1 = 1;
            }
            else {
                switch(v) {
                    case 2: {
                        v1 = 2;
                        break;
                    }
                    case 3: {
                        v1 = 3;
                        break;
                    }
                    case 4: {
                        v1 = 4;
                        break;
                    }
                    case 5: {
                        v1 = 6;
                        break;
                    }
                    case 6: {
                        v1 = 7;
                        break;
                    }
                    case 7: {
                        v1 = 5;
                        break;
                    }
                    default: {
                        Log.w("RecordingIC", "IME sends unsupported Editor Action: " + v);
                        v1 = 1;
                    }
                }
            }
            ((bj)((gI)this.a.b).f).n(new Qk(v1));
        }
        return z;
    }

    @Override  // android.view.inputmethod.InputConnection
    public final boolean performPrivateCommand(String s, Bundle bundle0) {
        return this.h;
    }

    @Override  // android.view.inputmethod.InputConnection
    public final boolean reportFullscreenMode(boolean z) {
        return false;
    }

    @Override  // android.view.inputmethod.InputConnection
    public final boolean requestCursorUpdates(int v) {
        boolean z4;
        boolean z2;
        boolean z1;
        boolean z = false;
        if(this.h) {
            int v1 = Build.VERSION.SDK_INT;
            if(v1 >= 33) {
                z1 = (v & 16) != 0;
                z2 = (v & 8) != 0;
                boolean z3 = (v & 4) != 0;
                if(v1 >= 34 && (v & 0x20) != 0) {
                    z = true;
                }
                if(z1 || z2 || z3 || z) {
                    z4 = z;
                    z = z3;
                }
                else if(v1 >= 34) {
                    z4 = true;
                    z = true;
                    z1 = true;
                    z2 = true;
                }
                else {
                    z1 = true;
                    z2 = true;
                    z4 = false;
                    z = true;
                }
            }
            else {
                z1 = true;
                z2 = true;
                z4 = false;
            }
            Tc tc0 = ((gI)this.a.b).l;
            tc0.e = z1;
            tc0.f = z2;
            tc0.g = z;
            tc0.h = z4;
            if((v & 1) != 0) {
                tc0.d = true;
                if(tc0.i != null) {
                    tc0.a();
                }
            }
            tc0.c = (v & 2) != 0;
            return true;
        }
        return false;
    }

    @Override  // android.view.inputmethod.InputConnection
    public final boolean sendKeyEvent(KeyEvent keyEvent0) {
        if(this.h) {
            ((BaseInputConnection)((Mn)((gI)this.a.b).j).getValue()).sendKeyEvent(keyEvent0);
            return true;
        }
        return false;
    }

    @Override  // android.view.inputmethod.InputConnection
    public final boolean setComposingRegion(int v, int v1) {
        boolean z = this.h;
        if(z) {
            this.a(new VC(v, v1));
        }
        return z;
    }

    @Override  // android.view.inputmethod.InputConnection
    public final boolean setComposingText(CharSequence charSequence0, int v) {
        boolean z = this.h;
        if(z) {
            this.a(new WC(String.valueOf(charSequence0), v));
        }
        return z;
    }

    @Override  // android.view.inputmethod.InputConnection
    public final boolean setSelection(int v, int v1) {
        if(this.h) {
            this.a(new XC(v, v1));
            return true;
        }
        return false;
    }
}

