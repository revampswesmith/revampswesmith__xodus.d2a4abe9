import java.util.Iterator;
import java.util.Objects;

public class Map<K, V> implements Iterable<K> {
    private K k1;

    private V v1;

    private K k2;

    private V v2;

    public Map() {
        k1 = null;
        v1 = null;
        k2 = null;
        v2 = null;
    }

    private boolean object_equals(Object o1, Object o2) {
        if (o1 == null) return o2 == null;
        if (o2 == null) return o1 == null;
        return o1.equals(o2);
    }

    @Override
    public boolean equals(Object other) {
        if (other == null) return false;
        if (other == this) return true;
        if (!(other instanceof Map)) return false;
        Map<K, V> other_map = (Map<K, V>) other;
        if (object_equals(k1, other_map.k1)) {
            if (!object_equals(v1, other_map.v1)) return false;
            if (object_equals(k2, other_map.k2)) {
                return object_equals(v2, other_map.v2);
            }
        } else {
            if (object_equals(k1, other_map.k2)) {
                if (!object_equals(v1, other_map.v2)) return false;
                if (object_equals(k2, other_map.k1)) {
                    return object_equals(v2, other_map.v1);
                }
            }
        }
        return false;
    }

    public void clear() {
        k1 = null;
        v1 = null;
        k2 = null;
        v2 = null;
    }


    public V put(K key, V value) {
        if (key == null || value == null)
            return null;
        if (k1 == null) {
            k1 = key;
            v1 = value;
            return null;
        }
        if (k1.equals(key)) {
            k1 = key;
            V ret = v1;
            v1 = value;
            return ret;
        }
        if (k2 == null) {
            k2 = key;
            v2 = value;
            return null;
        }
        if (k2.equals(key)) {
            k2 = key;
            V ret = v2;
            v2 = value;
            return ret;
        } else {
            return value;
        }
    }

    public boolean containsKey(Object o) {
        if (o == null)
            return false;
        if (k1 != null && k1.equals(o)) {
            return true;
        }
        if (k2 == null) {
            return false;
        }
        return k2.equals(o);
    }

    @Override
    public Iterator<K> iterator() {
        Iterator<K> it = new Iterator<K>() {

            private K cur = (k1 == null ? k2 : k1);

            @Override
            public boolean hasNext() {
                return cur != null;
            }

            @Override
            public K next() {
                K nxt = cur;
                if (cur == k1) {
                    cur = k2;
                } else if (cur == k2) {
                    cur = null;
                }
                return nxt;
            }

            @Override
            public void remove() {
                throw new UnsupportedOperationException();
            }
        };
        return it;
    }

    public V get(K key) {
        if (key == null)
            return null;
        if (key.equals(k1)) {
            return v1;
        }
        if (k2 == null)
            return null;
        if (key.equals(k2)) {
            return v2;
        }
        return null;
    }

    public int size() {
        int size = 0;
        if (k1 != null)
            size++;
        if (k2 != null)
            size++;
        return size;
    }

//    public boolean isFull() {
//        return k1 != null;
//    }


    public V remove(K key) {
        if (key == null)
            return null;
        if (k1 != null) {
            if (k1.equals(key)) {
                V oldV = v1;
                k1 = null;
                v1 = null;
                return oldV;
            }
        }
        if (k2 != null) {
            if (k2.equals(key)) {
                V oldV = v2;
                k2 = null;
                v2 = null;
                return oldV;
            }
        }
        return null;
    }
}