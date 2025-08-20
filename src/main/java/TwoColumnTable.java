public class TwoColumnTable {
    private Transaction t1;
    private Transaction t2;
    private Map<Integer, Integer> idMap1;
    private Map<Integer, Integer> idMap2;

    public TwoColumnTable() {
        t1 = null;
        t2 = null;
        idMap1 = new Map<>();
        idMap2 = new Map<>();
    }

    public void set(Transaction t1, Transaction t2, Map<Integer, Integer> m1, Map<Integer, Integer> m2) {
        this.t1 = t1;
        this.t2 = t2;
        this.idMap1 = m1;
        this.idMap2 = m2;
    }

    public ByteIterable get2(Transaction t, ByteIterable idEntry) {
        if (Utils.obj_equals(t2, t)) {
            Integer val = idMap2.get(idEntry.getData());
            if (val != null) {
                return new ByteIterable(val);
            }
        }
        return null;
    }

    public ByteIterable get(Transaction t, ByteIterable idEntry) {
        if (Utils.obj_equals(t2, t)) {
            Integer val = idMap1.get(idEntry.getData());
            if (val != null) {
                return new ByteIterable(val);
            }
        }
        return null;
    }
}