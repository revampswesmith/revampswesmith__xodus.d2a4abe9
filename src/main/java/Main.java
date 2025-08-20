import org.sosy_lab.sv_benchmarks.Verifier;
import java.util.Iterator;
public class Main {
    public static void main(String[] args) {
        testConstructor();
        testGetNameByProvider();
        testDelete();
        testGetName();
        testInvalidate();
        testGetOrAllocateId();
        testRename();
    }


    public static PersistentSequence g0 = new PersistentSequence("a", 1);
    public static TwoColumnTable g1 = new TwoColumnTable();

    public static Transaction g2 = new PersistentStoreTransaction();
    public static Transaction g3 = new PersistentStoreTransaction();
    public static Transaction g4 = new PersistentStoreTransaction();


    public static void testConstructor() {
        initg1();
        PersistentSequentialDictionary o = new PersistentSequentialDictionary(g0, g1);
        Verifier.assume(cex_harness(o));
        PersistentSequentialDictionaryNew n = new PersistentSequentialDictionaryNew(g0, g1);
        assert(updated_check(o, n));
    }

    public static void testGetOrAllocateId() {
        initg1();
        PersistentSequentialDictionary o = nondetPersistentSequentialDictionary(1);
        PersistentSequentialDictionaryNew n = nondetPersistentSequentialDictionaryNew(1);
        Verifier.assume(updated_check(o, n));
        TxnProvider v0 = nondetTxnProvider(0);
        String v1 = nondetString(Verifier.nondetInt());
        int prev = g0.get();
        int r0 = o.getOrAllocateId(v0, v1);
        Verifier.assume(cex_harness(o));
        g0.set(prev);
        int r1 = n.getOrAllocateId(v0, v1);
        assert(updated_check(o, n));
        assert(r0 == r1);
    }

    public static void testGetName() {
        initg1();
        PersistentSequentialDictionary o = nondetPersistentSequentialDictionary(1);
        PersistentSequentialDictionaryNew n = nondetPersistentSequentialDictionaryNew(1);
        Verifier.assume(updated_check(o, n));
        int v0 = Verifier.nondetInt();
        int prev = g0.get();
        String r0 = o.getName(v0);
        Verifier.assume(cex_harness(o));
        g0.set(prev);
        String r1 = n.getName(v0);
        assert(updated_check(o, n));
        assert(Utils.obj_equals(r0, r1));
    }

    public static void testGetNameByProvider() {
        initg1();
        PersistentSequentialDictionary o = nondetPersistentSequentialDictionary(1);
        PersistentSequentialDictionaryNew n = nondetPersistentSequentialDictionaryNew(1);
        Verifier.assume(updated_check(o, n));
        TxnProvider v0 = nondetTxnProvider(0);
        int v1 = Verifier.nondetInt();
        int prev = g0.get();
        String r0 = o.getNameByProvider(v0, v1);
        Verifier.assume(cex_harness(o));
        g0.set(prev);
        String r1 = n.getNameByProvider(v0, v1);
        assert(updated_check(o, n));
        assert(Utils.obj_equals(r0, r1));
    }

    public static void testDelete() {
        initg1();
        PersistentSequentialDictionary o = nondetPersistentSequentialDictionary(2);
        PersistentSequentialDictionaryNew n = nondetPersistentSequentialDictionaryNew(2);
        Verifier.assume(updated_check(o, n));
        PersistentStoreTransaction v0 = nondetPersistentStoreTransaction(0);
        String v1 = nondetString(Verifier.nondetInt());
        int prev = g0.get();
        int r0 = o.delete(v0, v1);
        Verifier.assume(cex_harness(o));
        g0.set(prev);
        int r1 = n.delete(v0, v1);
        assert(updated_check(o, n));
        assert(r0 == r1);
    }

    public static void testRename() {
        initg1();
        PersistentSequentialDictionary o = nondetPersistentSequentialDictionary(2);
        PersistentSequentialDictionaryNew n = nondetPersistentSequentialDictionaryNew(2);
        Verifier.assume(updated_check(o, n));
        PersistentStoreTransaction v0 = nondetPersistentStoreTransaction(0);
        String v1 = nondetString(Verifier.nondetInt());
        String v2 = nondetString(Verifier.nondetInt());
        int prev = g0.get();
        o.rename(v0, v1, v2);
        Verifier.assume(cex_harness(o));
        g0.set(prev);
        n.rename(v0, v1, v2);
        assert(updated_check(o, n));
    }

    public static void testInvalidate() {
        initg1();
        PersistentSequentialDictionary o = nondetPersistentSequentialDictionary(1);
        PersistentSequentialDictionaryNew n = nondetPersistentSequentialDictionaryNew(1);
        Verifier.assume(updated_check(o, n));
        Transaction v0 = nondetTransaction(Verifier.nondetInt());
        int prev = g0.get();
        o.invalidate(v0);
        Verifier.assume(cex_harness(o));
        g0.set(prev);
        n.invalidate(v0);
        assert(updated_check(o, n));
    }

    public static Transaction nondetTransaction(int i) {
        if (i == 0) return g2;
        if (i == 1) return g3;
        else return g4;
    }

    public static TxnProvider nondetTxnProvider(int depth) {
        Transaction v0 = nondetTransaction(Verifier.nondetInt());
        return new TxnProvider(v0);
    }

    public static void initg1() {
        Transaction v0 = nondetTransaction(Verifier.nondetInt());
        Transaction v1 = nondetTransaction(Verifier.nondetInt());
        Map<Integer, Integer> v2 = nondetMap_Integer_Integer(2);
        Map<Integer, Integer> v3 = nondetMap_Integer_Integer(2);
        g1.set(v0, v1, v2, v3);
    }
    public static boolean object_equals(Object o1, Object o2) {
        if (o1 == null) return o2 == null;
        if (o2 == null) return o1 == null;
        return o1.equals(o2);
    }

    public static PersistentSequentialDictionary nondetPersistentSequentialDictionary(int depth) {
        PersistentSequentialDictionary r = new PersistentSequentialDictionary(g0, g1);
        int i = 0;
        while(i < depth) {
            if (Verifier.nondetBoolean()) {
                TxnProvider v0 = nondetTxnProvider(depth);
                String v1 = nondetString(Verifier.nondetInt());
                r.getOrAllocateId(v0, v1);
            }
            i++;
        }
        return r;
    }

    public static PersistentStoreTransaction nondetPersistentStoreTransaction(int depth) {
        int v0 = Verifier.nondetInt();
        String v1 = nondetString(Verifier.nondetInt());
        int v2 = Verifier.nondetInt();
        String v3 = nondetString(Verifier.nondetInt());
        return new PersistentStoreTransaction(v0, v1, v2, v3);
    }

    public static PersistentSequentialDictionaryNew nondetPersistentSequentialDictionaryNew(int depth) {
        Map<String, Integer> v0 = nondetMap_String_Integer(depth);
        Map<Integer, String> v1 = nondetMap_Integer_String(depth);
        return new PersistentSequentialDictionaryNew(g0, g1, v0, v1);
    }

    public static boolean cex_harness(PersistentSequentialDictionary o) {
        PersistentSequentialDictionaryNew n = nondetPersistentSequentialDictionaryNew(2);
        return updated_check(o, n);
    }

    public static Map<Integer, Integer> nondetMap_Integer_Integer(int depth) {
        Map<Integer, Integer> r = new Map<>();
        int i = 0;
        while(i < depth) {
            if (Verifier.nondetBoolean()) {
                r.put(Verifier.nondetInt(), Verifier.nondetInt());
            }
            i++;
        }
        return r;
    }

    public static Map<String, Integer> nondetMap_String_Integer(int depth) {
        Map<String, Integer> r = new Map<>();
        int i = 0;
        while(i < depth) {
            if (Verifier.nondetBoolean()) {
                String v0 = nondetCombinedStrings(Verifier.nondetInt());
                r.put(v0, Verifier.nondetInt());
            }
            i++;
        }
        return r;
    }

    public static Map<Integer, String> nondetMap_Integer_String(int depth) {
        Map<Integer, String> r = new Map<>();
        int i = 0;
        while(i < depth) {
            if (Verifier.nondetBoolean()) {
                String v0 = nondetCombinedStrings(Verifier.nondetInt());
                r.put(Verifier.nondetInt(), v0);
            }
            i++;
        }
        return r;
    }

    public static boolean updated_check(PersistentSequentialDictionary o, PersistentSequentialDictionaryNew n) {
        return object_equals(o.cache, n.cache) && object_equals(o.sequence, n.sequence)
                && object_equals(o.table, n.table)
                 && check(o, n);
    }

    public static boolean int_equal(int v0, int v1) {
        return v0 == v1;
    }


    public static boolean check(PersistentSequentialDictionary o, PersistentSequentialDictionaryNew n) {
        for (String s : o.cache) {
            String other = n.reverseCache.get(o.cache.get(s));
            if (!object_equals(s, other)) return false;
        }
        for (Integer i : n.reverseCache) {
            Integer other = o.cache.get(n.reverseCache.get(i));
            if (!object_equals(i, other)) return false;
        }
        return true;
    }

    public static String nondetString(int i) {
        if (i == 0) {
            return "a";
        } else if (i == 1) {
            return "b";
        } else if (i == 2) {
            return "c";
        } else if (i == 3){
            return "d";
        } else if (i == 4) {
            return "e";
        } else if (i == 5) {
            return "f";
        } else {
            return "g";
        }
    }

    public static String freshNondetString(int i) {
        if (i == 0) {
            return "h";
        } else if (i == 1) {
            return "i";
        } else if (i == 2) {
            return "j";
        } else if (i == 3){
            return "k";
        } else if (i == 4) {
            return "l";
        } else if (i == 5) {
            return "m";
        } else {
            return "n";
        }
    }

    public static String nondetCombinedStrings(int i) {
        if (i == 0) {
            return "a";
        } else if (i == 1) {
            return "b";
        } else if (i == 2) {
            return "c";
        } else if (i == 3){
            return "d";
        } else if (i == 4) {
            return "e";
        } else if (i == 5) {
            return "f";
        } else if (i == 6) {
            return "g";
        } else if (i == 7) {
            return "i";
        } else if (i == 8) {
            return "j";
        } else if (i == 9){
            return "k";
        } else if (i == 10) {
            return "l";
        } else if (i == 11) {
            return "m";
        } else {
            return "n";
        }
    }



}