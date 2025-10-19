import java.util.Arrays;
import java.util.EmptyStackException;

public class Teskarray<T> {
    private static final int INITIAL_CAPACITY = 2;
    private int count;
    private T[] items;

    // No-argument constructor
    Teskarray() {
        this(INITIAL_CAPACITY);
    }

    // Constructor with initial size
    Teskarray(int initialSize) {
        count = 0;
        items = (T[]) (new Object[initialSize]);
    }

    // getCount (instead of size)
    public int getCount() {
        return count;
    }

    // add method (instead of push)
    public void add(T element) {
        if (getCount() == items.length)
            enlarge();
        items[count] = element;
        count++;
    }

    // removeLast method (instead of pop)
    public T removeLast() {
        if (isEmpty())
            throw new EmptyStackException();
        else {
            T result = items[--count];
            items[count] = null;
            return result;
        }
    }

    // getLast method (instead of peek)
    public T getLast() {
        if (isEmpty())
            throw new EmptyStackException();
        else
            return items[count - 1];
    }

    // isEmpty method (same meaning)
    public boolean isEmpty() {
        return count == 0;
    }

    // enlarge method (instead of expand)
    private void enlarge() {
        items = Arrays.copyOf(items, items.length * 2);
    }

    // showElements method (instead of display)
    public void showElements() {
        if (isEmpty())
            throw new EmptyStackException();
        else
            System.out.println("Items in the list:");
        for (int i = 0; i < count; i++)
            System.out.println(items[i] + " ");
        System.out.println();
    }


        public static void main(String[] args) {
            // Create object of ArrayListCustom
            Teskarray<String> myList = new Teskarray<>();

            // Add elements
            myList.add("Apple");
            myList.add("Banana");
            myList.add("Cherry");

            // Display all elements
            myList.showElements();

            // Show last element
            System.out.println("Last item: " + myList.getLast());

            // Remove last element
            System.out.println("Removed item: " + myList.removeLast());

            // Display after removing
            myList.showElements();

            // Check size
            System.out.println("Total items: " + myList.getCount());

            // Check if empty
            System.out.println("Is the list empty? " + myList.isEmpty());
        }
    }


