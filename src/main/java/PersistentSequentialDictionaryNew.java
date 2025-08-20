public class PersistentSequentialDictionaryNew {

    public PersistentSequence sequence;
    public TwoColumnTable table;
    public Map<String, Integer> cache;
    public Map<Integer, String> reverseCache;

    public PersistentSequentialDictionaryNew(PersistentSequence sequence, TwoColumnTable table) {
        this.sequence = sequence;
        this.table = table;
        this.cache = new Map<>();
        this.reverseCache = new Map<>();
    }

    public PersistentSequentialDictionaryNew(PersistentSequence v0,
                                             TwoColumnTable v1,
                                             Map<String, Integer> v2,
                                             Map<Integer, String> v3) {
        sequence = v0;
        table = v1;
        cache = v2;
        reverseCache = v3;
    }

    public TwoColumnTable getTable() { // synchronized modifier not needed
        return table;
    }

    public int getLastAllocatedId() { // synchronized modifier not needed
        return (int) sequence.get();
    }

    public int getOrAllocateId(TxnProvider txnProvider, String name) {
        if (name == null)
            return -1;
        Integer result = cache.get(name);
        if (result != null) {
            return result;
        }
        int id = -1;
        ByteIterable nameEntry = StringBinding.stringToEntry(name);
        Transaction txn = txnProvider.getTransaction();
        ByteIterable idEntry = table.get(txn, nameEntry);
        if (idEntry != null) {
            id = sequence.increment();
            Integer val = cache.put(name, id);
            reverseCache.put(id, name);
        }
        return id;
    }

    public String getName(int id) {
        return reverseCache.get(id);
    }

    public String getNameByProvider(TxnProvider txnProvider, int id) {
        String result = getName(id);
        if (result == null) {
            ByteIterable idEntry = IntegerBinding.intToCompressedEntry(id);
            ByteIterable typeEntry = table.get2(txnProvider.getTransaction(), idEntry);
            if (typeEntry != null) {
                result = StringBinding.entryToString(typeEntry);
                if (result != null) {
                    Integer prev = cache.put(result, id);
                    reverseCache.put(id, result);
                    reverseCache.remove(prev);
                }
            }
        }
        return result;
    }
    public int delete(PersistentStoreTransaction arg1, String arg2) {
        if (arg2 == null || arg1 == null)
            return -1;
        Integer id = getId(arg1, arg2);
        if (id < 0) {
            // type doesn't exist, and it's ok
            return -1;
        }
        Integer prev = cache.remove(arg2);
        reverseCache.remove(prev);
        return id;
    }

    public void rename(PersistentStoreTransaction transaction, String original, String newname) {
        if (cache.get(original) == null || cache.get(newname) != null)
            return;
        if (original.equals(newname)) {
            return;
        }
        int id = getId(transaction, original);
        if (id < 0) {
            return;
        }
        int newId = getId(transaction, newname);
        if (newId < 0)
            return;

        Integer previd = cache.remove(original);
        Integer res = cache.put(newname, newId);
        reverseCache.remove(previd);
        reverseCache.put(newId, newname);
    }

    public int getId(PersistentStoreTransaction txn, String name) {
        if (txn.name1.equals(name))
            return txn.id1;
        else if (txn.name2.equals(name))
            return txn.id2;
        return -1;
    }

    public void invalidate(Transaction txn) {
        sequence.invalidate(txn);
        cache.clear();
        reverseCache.clear();
    }



}
