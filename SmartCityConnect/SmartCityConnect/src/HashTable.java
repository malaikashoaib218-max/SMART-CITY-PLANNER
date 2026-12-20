// Custom hash table using separate chaining.
// Each bucket is a simple linked list made with Entry objects.
public class HashTable {
    class Entry {
        String key;
        int value;
        Entry next;

        Entry(String key, int value) {
            this.key = key;
            this.value = value;
        }
    }

    Entry[] table;
    int size;

    HashTable(int size) {
        this.size = size;
        table = new Entry[size];
    }

    int hash(String key) {
        int total = 0;
        for (int i = 0; i < key.length(); i++) {
            total = total + key.charAt(i);
        }
        return total % size;
    }

    void insert(String key, int value) {
        int index = hash(key);
        Entry current = table[index];

        while (current != null) {
            if (current.key.equalsIgnoreCase(key)) {
                current.value = value;
                return;
            }
            current = current.next;
        }

        Entry newEntry = new Entry(key, value);
        newEntry.next = table[index];
        table[index] = newEntry;
    }

    int search(String key) {
        int index = hash(key);
        Entry current = table[index];

        while (current != null) {
            if (current.key.equalsIgnoreCase(key)) {
                return current.value;
            }
            current = current.next;
        }
        return -1;
    }

    void delete(String key) {
        int index = hash(key);
        Entry current = table[index];
        Entry previous = null;

        while (current != null) {
            if (current.key.equalsIgnoreCase(key)) {
                if (previous == null) {
                    table[index] = current.next;
                } else {
                    previous.next = current.next;
                }
                System.out.println("Location removed from directory.");
                return;
            }
            previous = current;
            current = current.next;
        }
        System.out.println("Location not found.");
    }

    void display() {
        System.out.println("\\n--- HASH TABLE ---");
        for (int i = 0; i < size; i++) {
            System.out.print(i + " : ");
            Entry current = table[i];
            while (current != null) {
                System.out.print("[" + current.key + " = " + current.value + "] -> ");
                current = current.next;
            }
            System.out.println("null");
        }
    }
}
