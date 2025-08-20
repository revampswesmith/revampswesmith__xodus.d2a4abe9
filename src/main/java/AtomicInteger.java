public class AtomicInteger {
    private int atomicvalue;

    public AtomicInteger() {
        atomicvalue = 0;
    }
    public AtomicInteger(int atomicvalue) {
        this.atomicvalue = atomicvalue;
    }

    public int get() {
        return atomicvalue;
    }

    public void set(int val) {
        atomicvalue = val;
    }


    public int incrementAndGet() {
        return atomicvalue++;
    }

    public int addAndGet(int val) {
        atomicvalue = atomicvalue + val;
        return atomicvalue;
    }

    public int decrementAndGet() {
        return atomicvalue--;
    }

    public int subAndGet(int val) {
        atomicvalue = atomicvalue - val;
        return atomicvalue;
    }
}