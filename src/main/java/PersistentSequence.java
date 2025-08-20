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

public class PersistentSequence {


    private final String name;
    private final AtomicInteger val;
    private final AtomicInteger lastSavedValue;
    private boolean forcedUpdate = false;


    public PersistentSequence(String name,
                              int initialValue) {
        this.name = name;
        int savedValue = this.increment();
        if (savedValue == -1) {
            savedValue = initialValue - 1;
        }
        val = new AtomicInteger(savedValue);
        lastSavedValue = new AtomicInteger(savedValue);
    }

    public String getName() {
        return name;
    }


    public int get() {
        return val.get();
    }

    public void set( int l) {
        val.set(l);
    }

    public void forceSet( int l) {
        forcedUpdate = true;
        val.set(l); // don't check old value, some database refactorings may use this
    }


    void invalidate(Transaction txn) {
        set(this.increment());
    }

    public int increment() {
        if (val == null)
            return -1;
        return val.incrementAndGet();
    }

}