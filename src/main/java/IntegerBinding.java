public class IntegerBinding {
    public static ByteIterable intToCompressedEntry(int id) {
        return new ByteIterable(id);
    }

    public static int compressedEntryToInt(ByteIterable it) {
        return it.getData();
    }
}