/**
 * Copyright 2010 - 2021 JetBrains s.r.o.
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 * http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */
import java.util.Iterator;

public class PersistentSequentialDictionary {

    public PersistentSequence sequence;
    public TwoColumnTable table;
    public Map<String, Integer> cache;


    public PersistentSequentialDictionary(PersistentSequence sequence, TwoColumnTable table) {
        this.sequence = sequence;
        this.table = table;
        this.cache = new Map<>();
//        this.reverseCache = new Map<>();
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
        }
        return id;
    }

    public String getName(int id) {
        for (String name : cache) {
            Integer i = cache.get(name);
            if (i == id) return name;
        }
        return null;
    }

    public String getNameByProvider(TxnProvider txnProvider, int id) {
        String result = getName(id);
        if (result == null) {
            ByteIterable idEntry = IntegerBinding.intToCompressedEntry(id);
            ByteIterable typeEntry = table.get2(txnProvider.getTransaction(), idEntry);
            if (typeEntry != null) {
                result = StringBinding.entryToString(typeEntry);
                if (result != null) {
                    Integer val = cache.put(result, id);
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
        Integer val = cache.remove(arg2);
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
        Integer val = cache.put(newname, newId);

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
    }
}