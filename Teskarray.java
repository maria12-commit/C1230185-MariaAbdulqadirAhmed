import java.util.Arrays;
import java.util.EmptyStackException;

public class Teskarray<T> {
    private static final int INITIAL_CAPACITY = 2;
    private int count;
    private T[] items;

    
    Teskarray() {
        this(INITIAL_CAPACITY);
    }

    Teskarray(int initialSize) {
        count = 0;
        items = (T[]) (new Object[initialSize]);
    }

    public int getCount() {
        return count;
    }

    public void add(T element) {
        if (getCount() == items.length)
            enlarge();
        items[count] = element;
        count++;
    }

    public T removeLast() {
        if (isEmpty())
            throw new EmptyStackException();
        else {
            T result = items[--count];
            items[count] = null;
            return result;
        }
    }

    public T getLast() {
        if (isEmpty())
            throw new EmptyStackException();
        else
            return items[count - 1];
    }

    public boolean isEmpty() {
        return count == 0;
    }

    private void enlarge() {
        items = Arrays.copyOf(items, items.length * 2);
    }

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
            Teskarray<String> myList = new Teskarray<>();

            myList.add("Apple");
            myList.add("Banana");
            myList.add("Cherry");

            myList.showElements();

            System.out.println("Last item: " + myList.getLast());

            System.out.println("Removed item: " + myList.removeLast());

            myList.showElements();

            System.out.println("Total items: " + myList.getCount());

            System.out.println("Is the list empty? " + myList.isEmpty());
        }
    }



