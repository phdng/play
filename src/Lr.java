import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.NoSuchElementException;

public abstract class Lr extends pl {
    public static Object U(HashMap hashMap0, Object object0) {
        Object object1 = hashMap0.get(object0);
        if(object1 == null && !hashMap0.containsKey(object0)) {
            throw new NoSuchElementException("Key " + object0 + " is missing in the map.");
        }
        return object1;
    }

    public static int V(int v) [...] // Potential decryptor

    public static Map W(Jv[] arr_jv) {
        if(arr_jv.length > 0) {
            Map map0 = new LinkedHashMap(Lr.V(arr_jv.length));
            for(int v = 0; v < arr_jv.length; ++v) {
                Jv jv0 = arr_jv[v];
                map0.put(jv0.z, jv0.A);
            }
            return map0;
        }
        return Kg.z;
    }
}

