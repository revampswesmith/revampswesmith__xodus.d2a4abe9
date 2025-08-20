public class ByteIterable {
    int data;

    public ByteIterable(int val) {
        if (val < 0)
            data = 0;
        else
            data = val;
    }

    public int getData() {
        return data;
    }
}