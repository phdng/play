import android.os.Build.VERSION;
import android.os.Bundle;
import java.lang.reflect.Constructor;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashMap;

public final class Uy implements bp {
    public final Object A;
    public final int z;

    public Uy(int v, Object object0) {
        this.z = v;
        this.A = object0;
        super();
    }

    @Override  // bp
    public final void c(dp dp0, Xo xo0) {
        Constructor constructor0;
        Class class0;
        switch(this.z) {
            case 0: {
                if(xo0 != Xo.ON_CREATE) {
                    throw new AssertionError("Next event must be ON_CREATE");
                }
                dp0.b().f(this);
                Object object0 = this.A;
                Bundle bundle0 = ((VA)object0).a().a("androidx.savedstate.Restarter");
                if(bundle0 != null) {
                    ArrayList arrayList0 = bundle0.getStringArrayList("classes_to_restore");
                    if(arrayList0 == null) {
                        throw new IllegalStateException("Bundle with restored state for the component \"androidx.savedstate.Restarter\" must contain list of strings by the key \"classes_to_restore\"");
                    }
                    for(Object object1: arrayList0) {
                        String s = (String)object1;
                        try {
                            class0 = Class.forName(s, false, Uy.class.getClassLoader()).asSubclass(SA.class);
                        }
                        catch(ClassNotFoundException classNotFoundException0) {
                            throw new RuntimeException("Class " + s + " wasn\'t found", classNotFoundException0);
                        }
                        try {
                            constructor0 = class0.getDeclaredConstructor(null);
                        }
                        catch(NoSuchMethodException noSuchMethodException0) {
                            throw new IllegalStateException("Class " + class0.getSimpleName() + " must have default constructor in order to be automatically recreated", noSuchMethodException0);
                        }
                        constructor0.setAccessible(true);
                        try {
                            SA sA0 = (SA)constructor0.newInstance(null);
                        }
                        catch(Exception exception0) {
                            throw new RuntimeException("Failed to instantiate " + s, exception0);
                        }
                        if(!(object0 instanceof eL)) {
                            throw new IllegalStateException("Internal error: OnRecreation should be registered only on components that implement ViewModelStoreOwner");
                        }
                        F5 f50 = ((za)(((eL)object0))).f();
                        UA uA0 = ((VA)object0).a();
                        f50.getClass();
                        LinkedHashMap linkedHashMap0 = f50.a;
                        for(Object object2: new HashSet(linkedHashMap0.keySet())) {
                            Lk.T(((aL)linkedHashMap0.get(((String)object2))), uA0, ((dp)object0).b());
                        }
                        if(!new HashSet(linkedHashMap0.keySet()).isEmpty()) {
                            uA0.d();
                        }
                    }
                }
                return;
            }
            case 1: {
                if(xo0 == Xo.ON_CREATE && Build.VERSION.SDK_INT >= 33) {
                    mu mu0 = ((za)this.A).G;
                    mu0.e = va.a(((za)dp0));
                    mu0.b(mu0.g);
                }
                return;
            }
            case 2: {
                new HashMap();
                rj[] arr_rj = (rj[])this.A;
                if(arr_rj.length <= 0) {
                    return;
                }
                rj rj0 = arr_rj[0];
                throw null;
            }
            default: {
                if(xo0 != Xo.ON_CREATE) {
                    throw new IllegalStateException(("Next event must be ON_CREATE, it was " + xo0).toString());
                }
                dp0.b().f(this);
                ((PA)this.A).b();
            }
        }
    }
}

