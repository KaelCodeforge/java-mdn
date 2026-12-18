import java.util.AbstractQueue;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.NoSuchElementException;

/** AbstractQueue 的用法：继承它只需实现 offer/peek/poll/size/iterator，其余操作自动获得 */
public class AbstractQueueBasics {

    static void section(String name) {
        System.out.println("@@@ " + name);
    }

    /** 有界循环队列：不允许 null，满了 offer 返回 false */
    static class BoundedQueue<E> extends AbstractQueue<E> {
        private final Object[] items;
        private int head;
        private int size;

        BoundedQueue(int capacity) {
            this.items = new Object[capacity];
        }

        @Override
        public boolean offer(E element) {
            if (element == null) {
                throw new NullPointerException("element 不能为 null");
            }
            if (size == items.length) {
                return false;
            }
            items[(head + size) % items.length] = element;
            size++;
            return true;
        }

        @Override
        @SuppressWarnings("unchecked")
        public E peek() {
            return size == 0 ? null : (E) items[head];
        }

        @Override
        @SuppressWarnings("unchecked")
        public E poll() {
            if (size == 0) {
                return null;
            }
            E element = (E) items[head];
            items[head] = null;
            head = (head + 1) % items.length;
            size--;
            return element;
        }

        @Override
        public int size() {
            return size;
        }

        @Override
        public Iterator<E> iterator() {
            return new Iterator<E>() {
                private int index;

                @Override
                public boolean hasNext() {
                    return index < size;
                }

                @Override
                @SuppressWarnings("unchecked")
                public E next() {
                    if (!hasNext()) {
                        throw new NoSuchElementException();
                    }
                    E element = (E) items[(head + index) % items.length];
                    index++;
                    return element;
                }

                @Override
                public void remove() {
                    throw new UnsupportedOperationException();
                }
            };
        }
    }

    public static void main(String[] args) {
        section("class-basics");
        BoundedQueue<String> queue = new BoundedQueue<String>(3);
        queue.add("a");
        queue.add("b");
        System.out.println("通过 add 入队两个元素: " + queue);
        System.out.println("element 取队头不移除: " + queue.element());
        System.out.println("remove 取队头并移除: " + queue.remove());
        System.out.println("剩余元素: " + queue);

        section("constructor");
        // BoundedQueue 继承 AbstractQueue，它的构造器会自动调用 AbstractQueue 的 protected 无参构造器
        BoundedQueue<Integer> numbers = new BoundedQueue<Integer>(2);
        System.out.println("子类构造器调用 protected 的 super(), 初始为空: " + numbers.isEmpty());
        numbers.add(1);
        System.out.println("入队后: " + numbers);

        section("add");
        BoundedQueue<String> limited = new BoundedQueue<String>(2);
        System.out.println("第一次 add: " + limited.add("first"));
        System.out.println("第二次 add: " + limited.add("second"));
        try {
            limited.add("third");
        } catch (IllegalStateException e) {
            System.out.println("队列满时 add: " + e.getClass().getSimpleName() + ": " + e.getMessage());
        }
        try {
            limited.add(null);
        } catch (NullPointerException e) {
            System.out.println("不允许 null 时 add(null): " + e.getClass().getSimpleName());
        }
        System.out.println("队列内容未变: " + limited);

        section("addAll");
        BoundedQueue<String> batch = new BoundedQueue<String>(4);
        System.out.println("addAll 两个元素: " + batch.addAll(Arrays.asList("a", "b")) + " -> " + batch);
        System.out.println("addAll 空集合: " + batch.addAll(Collections.<String>emptyList()));
        try {
            batch.addAll(batch);
        } catch (IllegalArgumentException e) {
            System.out.println("把队列 addAll 给自己: " + e.getClass().getSimpleName());
        }
        try {
            batch.addAll(null);
        } catch (NullPointerException e) {
            System.out.println("collection 为 null: " + e.getClass().getSimpleName());
        }
        BoundedQueue<String> small = new BoundedQueue<String>(2);
        try {
            small.addAll(Arrays.asList("x", "y", "z"));
        } catch (IllegalStateException e) {
            System.out.println("空间不够时抛: " + e.getClass().getSimpleName() + "，已加入的部分保留: " + small);
        }

        section("clear");
        BoundedQueue<String> full = new BoundedQueue<String>(3);
        full.addAll(Arrays.asList("a", "b", "c"));
        System.out.println("清空前: " + full + "，size=" + full.size());
        full.clear();
        System.out.println("清空后: " + full + "，isEmpty=" + full.isEmpty() + "，peek=" + full.peek());
        full.clear();
        System.out.println("对空队列再次 clear 不抛异常: isEmpty=" + full.isEmpty());

        section("element");
        BoundedQueue<String> peeked = new BoundedQueue<String>(3);
        peeked.add("a");
        peeked.add("b");
        System.out.println("element 不移除队头: " + peeked.element() + "，队列仍为 " + peeked);
        System.out.println("连续调用返回同一队头: " + peeked.element().equals(peeked.element()));
        peeked.remove();
        System.out.println("remove 后再 element: " + peeked.element());
        peeked.remove();
        try {
            peeked.element();
        } catch (NoSuchElementException e) {
            System.out.println("空队列 element: " + e.getClass().getSimpleName());
        }

        section("remove");
        BoundedQueue<String> drained = new BoundedQueue<String>(3);
        drained.add("a");
        drained.add("b");
        System.out.println("第一次 remove: " + drained.remove() + "，剩余 " + drained);
        System.out.println("第二次 remove: " + drained.remove() + "，isEmpty=" + drained.isEmpty());
        try {
            drained.remove();
        } catch (NoSuchElementException e) {
            System.out.println("空队列 remove: " + e.getClass().getSimpleName());
        }
    }
}
