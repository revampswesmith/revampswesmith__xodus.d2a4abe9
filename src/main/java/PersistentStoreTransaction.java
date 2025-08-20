public class PersistentStoreTransaction implements Transaction {
    public int id1;
    public String name1;
    public int id2;
    public String name2;

    public PersistentStoreTransaction() {}
    public PersistentStoreTransaction(int id1, String name1, int id2, String name2) {
        this.id1 = id1;
        this.name1 = name1;
        this.id2 = id2;
        this.name2 = name2;
    }

    public boolean isIdempotent() {
        return false;
    }

    /**
     * Drops all changes and finishes the transaction.
     *
     * @see #commit()
     * @see #flush()
     * @see #revert()
     * @see #isFinished()
     */
    public void abort() {}

    /**
     * Tries to flush all changes accumulated to the moment in the transaction and finish the transaction. If it
     * returns {@code true} all changes are flushed and transaction is finished, otherwise nothing is flushed and
     * transaction is not finished.
     *
     * @return {@code true} if transaction is committed
     * @see #flush()
     * @see #abort()
     * @see #revert()
     * @see #isFinished()
     */
    public boolean commit() {
        return false;
    }

    /**
     * Tries to flush all changes accumulated to the moment in the transaction. Returns {@code true} if flush succeeded.
     * In that case, transaction remains unfinished and holds the newest database snapshot.
     *
     * @return {@code true} if transaction is flushed
     * @see #commit()
     * @see #abort()
     * @see #revert()
     * @see #isFinished()
     */
    public boolean flush() {
        return false;
    }

    /**
     * Drops all changes without finishing the transaction and holds the newest database snapshot.
     *
     * @see #commit()
     * @see #abort()
     * @see #flush()
     * @see #isFinished()
     */
    public void revert() {}

    /**
     * Creates new transaction holding the same database snapshot as this one holds.
     *
     * @return new transaction holding the same database snapshot
     * @see Environment#beginTransaction()
     */
    public Transaction getSnapshot() {
        return this;
    }

    /**
     * Creates new transaction with specified begin hook holding the same database snapshot as this one holds.
     *
     * @param beginHook begin hook
     * @return new transaction holding the same database snapshot
     * @see Environment#beginTransaction(Runnable)
     */
    public Transaction getSnapshot(Runnable beginHook) {
        return this;
    }

    /**
     * Creates new read-only transaction holding the same database snapshot as this one holds.
     *
     * @return new read-only transaction holding the same database snapshot
     * @see Environment#beginReadonlyTransaction()
     */
    public Transaction getReadonlySnapshot() {
        return null;
    }

    public Transaction getEnvironmentTransaction() {
        return this;
    }


    /**
     * Provides transaction with commit hook. Commit hook is called if and only if the transaction is going to be
     * successfully flushed or committed. That is, {@code hook.run()} is called when you call {@linkplain #flush()} or
     * {@linkplain #commit()}, and any of these methods will definitely succeed and return {@code true}.
     *
     * @param hook commit hook
     * @see #flush()
     * @see #commit()
     */
    public void setCommitHook(Runnable hook) {}

    /**
     * Time when the transaction acquired its database snapshot, i.e. time when it was started,
     * reverted or successfully flushed (committed).
     *
     * @return the difference (in milliseconds) between current time and midnight, January 1, 1970 UTC.
     */
    public long getStartTime() {
        return 0L;
    }

    /**
     * @return the value of Log.getHighAddress() that was actual when the transaction was started.
     */
    public long getHighAddress() {
        return 0L;
    }

    /**
     * @return true if the transaction is read-only.
     */
    public boolean isReadonly() {
        return false;
    }

    /**
     * @return true if the transaction was started as exclusive one
     * @see Environment#beginExclusiveTransaction()
     */
    public boolean isExclusive() {
        return false;
    }

    /**
     * @return true if the transaction is finished, committed or aborted
     * @see #commit()
     * @see #abort()
     */
    public boolean isFinished() {
        return false;
    }

    /**
     * Returns an user object identified by the specified key and bound to the transaction, or {@code null} if no
     * object is bound to the transaction by the specified key.
     *
     * @param key a key identifying the user object
     * @return an user object identified by the specified key and bound to the transaction
     */

    public Object getUserObject(final Object key) {
        return key;
    }

    /**
     * Bind an user object ({@code value}) identified by a key to the transaction.
     *
     * @param key   a key identifying the user object
     * @param value user object bound to the transaction
     */
    public void setUserObject(final Object key, final Object value) {}

    @Override
    public boolean equals(Object o) {
        if (!(o instanceof PersistentStoreTransaction)) return false;
        PersistentStoreTransaction other = (PersistentStoreTransaction) o;
        return Utils.obj_equals(name1, other.name1) && Utils.obj_equals(name2, other.name2) &&
                id1 == other.id1 && id2 == other.id2;
    }
}