public class StringBinding {
    public static String entryToString(ByteIterable typeEntry) {
        int data = typeEntry.getData();
        if (data == 1)
            return "a";
        else if (data == 2)
            return "b";
        return "c";
    }

    public static ByteIterable stringToEntry(String str) {
        if (str.equals("a"))
            return new ByteIterable(1);
        else if (str.equals("b"))
            return new ByteIterable(2);
        return new ByteIterable(-1);
    }
}