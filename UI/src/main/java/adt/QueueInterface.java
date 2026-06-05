/**
 *
 * @author Terrance Tai Cheng Ju
 */
package adt;

import java.util.Iterator;
import java.util.function.Predicate;

public interface QueueInterface<T> {
    public void enqueue(T data);

    public T dequeue();
    public T peek();
    public boolean isEmpty();

    public int size();

    public boolean remove(T data);

    public boolean removeByPredicate(Predicate<T> predicate);
    public Iterator<T> getIterator();
}
