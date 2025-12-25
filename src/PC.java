import java.math.BigInteger;
import java.security.SecureRandom;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.atomic.AtomicReference;
import java.util.logging.Logger;

public abstract class Pc {
    public static final Oc a;
    public static final AtomicReference b;

    static {
        Logger.getLogger("Pc");
        new Nc("globalConfig");
        new Nc("threadLocalConfig");
        new Nc("defaultRandomConfig");
        new Nc("constraints");
        ThreadLocal threadLocal0 = new ThreadLocal();
        Map map0 = Collections.synchronizedMap(new HashMap());
        Pc.a = new Oc();  // initializer: Ljava/lang/Object;-><init>()V
        h1 h10 = new h1(19);
        Pc.b = new AtomicReference();
        AtomicReference atomicReference0 = new AtomicReference();
        yd yd0 = new yd(new BigInteger("fca682ce8e12caba26efccf7110e526db078b05edecbcd1eb4a208f3ae1617ae01f35b91a47e6df63413c5e12ed0899bcd132acd50d99151bdc43ee737592e17", 16), new BigInteger("962eddcc369cba8ebb260ee6b6a126d9346e38c5", 16), new BigInteger("678471b27a9cf44ee91a49c5147db1a9aaf244f05a434d6486931d2d14271b9e35030b71fd73da179069b32e2935630e1c2062354d0da20a6c416e50be794ca4", 16), new zd(new byte[]{-72, 105, -56, 43, 53, -41, 14, 27, 0x1F, -7, 27, 40, -29, 0x7A, 98, -20, -36, 52, 0x40, -101}, 0x7B));
        yd yd1 = new yd(new BigInteger("e9e642599d355f37c97ffd3567120b8e25c9cd43e927b3a9670fbec5d890141922d2c3b3ad2480093799869d1e846aab49fab0ad26d2ce6a22219d470bce7d777d4a21fbe9c270b57f607002f3cef8393694cf45ee3688c11a8c56ab127a3daf", 16), new BigInteger("9cdbd84c9f1ac2f38d0f80f42ab952e7338bf511", 16), new BigInteger("30470ad5a005fb14ce2d9dcd87e38bc7d1b1c5facbaecbe95f190aa7a31d23c4dbbcbe06174544401a5b2c020965d8c2bd2171d3668445771f74ba084d2029d83c1c158547f3a9f1a2715be23d51ae4d3e5a1f6a7064f316933a346d3f529252", 16), new zd(new byte[]{0x77, (byte)0xD0, -8, -60, -38, (byte)0xD1, 94, -72, -60, -14, -8, -42, 0x72, 108, -17, -39, 109, 91, -77, -103}, 0x107));
        yd yd2 = new yd(new BigInteger("fd7f53811d75122952df4a9c2eece4e7f611b7523cef4400c31e3f80b6512669455d402251fb593d8d58fabfc5f5ba30f6cb9b556cd7813b801d346ff26660b76b9950a5a49f9fe8047b1022c24fbba9d7feb7c61bf83b57e7c6a8a6150f04fb83f6d3c51ec3023554135a169132f675f3ae2b61d72aeff22203199dd14801c7", 16), new BigInteger("9760508f15230bccb292b982a2eb840bf0581cf5", 16), new BigInteger("f7e1a085d69b3ddecbbcab5c36b857b97994afbbfa3aea82f9574c0b3d0782675159578ebad4594fe67107108180b449167123e84c281613b7cf09328cc8a6e13c167a8b547c8d28e0a3ae1e2bb3a675916ea37f0bfa213562f1fb627a01243bcca4f1bea8519089a883dfe15ae59f06928b665e807b552564014c3bfecf492a", 16), new zd(new byte[]{(byte)0x8D, 81, 85, (byte)0x89, 66, 41, -43, -26, (byte)0x89, -18, 1, -26, 1, (byte)0x8A, 35, 0x7E, 44, -82, 100, -51}, 92));
        yd yd3 = new yd(new BigInteger("95475cf5d93e596c3fcd1d902add02f427f5f3c7210313bb45fb4d5bb2e5fe1cbd678cd4bbdd84c9836be1f31c0777725aeb6c2fc38b85f48076fa76bcd8146cc89a6fb2f706dd719898c2083dc8d896f84062e2c9c94d137b054a8d8096adb8d51952398eeca852a0af12df83e475aa65d4ec0c38a9560d5661186ff98b9fc9eb60eee8b030376b236bc73be3acdbd74fd61c1d2475fa3077b8f080467881ff7e1ca56fee066d79506ade51edbb5443a563927dbc4ba520086746175c8885925ebc64c6147906773496990cb714ec667304e261faee33b3cbdf008e0c3fa90650d97d3909c9275bf4ac86ffcb3d03e6dfc8ada5934242dd6d3bcca2a406cb0b", 16), new BigInteger("f8183668ba5fc5bb06b5981e6d8b795d30b8978d43ca0ec572e37e09939a9773", 16), new BigInteger("42debb9da5b3d88cc956e08787ec3f3a09bba5f48b889a74aaf53174aa0fbe7e3c5b8fcd7a53bef563b0e98560328960a9517f4014d3325fc7962bf1e049370d76d1314a76137e792f3f0db859d095e4a5b932024f079ecf2ef09c797452b0770e1350782ed57ddf794979dcef23cb96f183061965c4ebc93c9c71c56b925955a75f94cccf1449ac43d586d0beee43251b0b2287349d68de0d144403f13e802f4146d882e057af19b6f6275c6676c8fa0e3ca2713a3257fd1b27d0639f695e347d8d1cf9ac819a26ca9b04cb0eb9b7b035988d15bbac65212a55239cfc7e58fae38d7250ab9991ffbc97134025fe8ce04c4399ad96569be91a546f4978693c7a", 16), new zd(new byte[]{-80, -76, 65, 0x76, 1, -75, -100, -68, -99, (byte)0x8A, -56, -7, 53, -54, -38, -20, 0x4F, 0x5F, -69, 0x2F, 35, 120, 86, 9, -82, 70, 103, 72, -39, -75, -91, 54}, 0x1F1));
        yd[] arr_yd = {yd0, yd1, yd2, yd3};
        Class class0 = arr_yd[0].getClass();
        if(!yd.class.isAssignableFrom(class0)) {
            throw new IllegalArgumentException("Bad property value passed");
        }
        Map map1 = (Map)threadLocal0.get();
        if(map1 == null) {
            map1 = new HashMap();
            threadLocal0.set(map1);
        }
        map1.put("dsaDefaultParams", arr_yd);
        map0.put("dsaDefaultParams", arr_yd);
        od[] arr_od = {Pc.b(yd0), Pc.b(yd1), Pc.b(yd2), Pc.b(yd3)};
        Class class1 = arr_od[0].getClass();
        if(!od.class.isAssignableFrom(class1)) {
            throw new IllegalArgumentException("Bad property value passed");
        }
        Map map2 = (Map)threadLocal0.get();
        if(map2 == null) {
            map2 = new HashMap();
            threadLocal0.set(map2);
        }
        map2.put("dhDefaultParams", arr_od);
        map0.put("dhDefaultParams", arr_od);
        atomicReference0.set(h10);
        atomicReference0.get();
    }

    public static SecureRandom a() {
        AtomicReference atomicReference0 = Pc.b;
        while(!atomicReference0.compareAndSet(null, Pc.a) && atomicReference0.get() == null) {
        }
        ((Oc)atomicReference0.get()).getClass();
        return new SecureRandom();
    }

    public static od b(yd yd0) {
        int v1;
        int v = yd0.c.bitLength();
        if(v <= 0x400) {
            v1 = 0xA0;
        }
        else if(v <= 0x800) {
            v1 = 0xE0;
        }
        else if(v <= 0xC00) {
            v1 = 0x100;
        }
        else if(v <= 0x1E00) {
            v1 = 0x180;
        }
        else {
            v1 = 0x200;
        }
        Wl.t(Wl.t(yd0.d.a));
        od od0 = new od();  // initializer: Ljava/lang/Object;-><init>()V
        BigInteger bigInteger0 = yd0.c;
        if(v1 > bigInteger0.bitLength() && !sy.b("org.bouncycastle.dh.allow_unsafe_p_value")) {
            throw new IllegalArgumentException("unsafe p value so small specific l required");
        }
        od0.a = yd0.a;
        od0.b = bigInteger0;
        od0.c = yd0.b;
        return od0;
    }
}

