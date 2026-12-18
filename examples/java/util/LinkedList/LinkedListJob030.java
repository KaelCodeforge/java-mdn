import java.util.ArrayList;
import java.util.Arrays;
import java.util.ConcurrentModificationException;
import java.util.Deque;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.ListIterator;
import java.util.NoSuchElementException;

/**
 * LinkedList 的基础用法：构造、增删查、双端操作、迭代器与浅拷贝。
 */
public class LinkedListJob030 {

    static void section(String name) {
        System.out.println("@@@ " + name);
    }

    public static void main(String[] args) {
        section("constructors-empty");
        LinkedList<String> empty = new LinkedList<String>();
        System.out.println("空构造: " + empty + "，size=" + empty.size() + "，isEmpty=" + empty.isEmpty());

        section("constructors-collection");
        List<String> source = new ArrayList<String>(Arrays.asList("甲", "乙", "丙"));
        LinkedList<String> copied = new LinkedList<String>(source);
        source.set(0, "改");
        System.out.println("从集合构造: " + copied + "，之后修改原集合不影响它");

        section("constructors-null");
        try {
            new LinkedList<String>(null);
        } catch (NullPointerException e) {
            System.out.println("构造传入 null 集合: " + e.getClass().getSimpleName());
        }

        section("add-append");
        LinkedList<String> list = new LinkedList<String>();
        System.out.println("add(甲) 返回: " + list.add("甲"));
        list.add("乙");
        list.add(null);
        System.out.println("连续 add 后: " + list);

        section("add-at");
        LinkedList<String> at = new LinkedList<String>(Arrays.asList("甲", "乙", "丙"));
        at.add(1, "插队");
        System.out.println("插到下标 1: " + at);
        at.add(at.size(), "末尾");
        System.out.println("插到 size 位置: " + at);

        section("add-out-of-bounds");
        LinkedList<String> small = new LinkedList<String>(Arrays.asList("甲", "乙"));
        try {
            small.add(5, "越界");
        } catch (IndexOutOfBoundsException e) {
            System.out.println("index > size: " + e.getClass().getSimpleName() + "，消息: " + e.getMessage());
        }
        try {
            small.add(-1, "负数");
        } catch (IndexOutOfBoundsException e) {
            System.out.println("index < 0: " + e.getClass().getSimpleName() + "，消息: " + e.getMessage());
        }

        section("addAll-append");
        LinkedList<String> target = new LinkedList<String>(Arrays.asList("甲"));
        System.out.println("addAll([乙, 丙]) 返回: " + target.addAll(Arrays.asList("乙", "丙")) + "，内容: " + target);
        System.out.println("addAll(空集合) 返回: " + target.addAll(new ArrayList<String>()) + "，内容: " + target);

        section("addAll-at");
        LinkedList<String> inserted = new LinkedList<String>(Arrays.asList("甲", "丁"));
        System.out.println("从下标 1 插入 [乙, 丙] 返回: " + inserted.addAll(1, Arrays.asList("乙", "丙")));
        System.out.println("插入后: " + inserted);

        section("addAll-null");
        LinkedList<String> nullTarget = new LinkedList<String>();
        try {
            nullTarget.addAll(null);
        } catch (NullPointerException e) {
            System.out.println("addAll(null): " + e.getClass().getSimpleName());
        }
        try {
            nullTarget.addAll(0, null);
        } catch (NullPointerException e) {
            System.out.println("addAll(0, null): " + e.getClass().getSimpleName());
        }

        section("addFirst");
        LinkedList<String> front = new LinkedList<String>(Arrays.asList("乙", "丙"));
        front.addFirst("甲");
        System.out.println("addFirst(甲) 后: " + front);

        section("addLast");
        LinkedList<String> back = new LinkedList<String>(Arrays.asList("甲", "乙"));
        back.addLast("丙");
        System.out.println("addLast(丙) 后: " + back);

        section("clear");
        LinkedList<String> toClear = new LinkedList<String>(Arrays.asList("甲", "乙"));
        toClear.clear();
        System.out.println("clear 后: " + toClear + "，size=" + toClear.size() + "，isEmpty=" + toClear.isEmpty());

        section("clone-shallow");
        LinkedList<StringBuilder> original = new LinkedList<StringBuilder>();
        StringBuilder word = new StringBuilder("可变");
        original.add(word);
        @SuppressWarnings("unchecked")
        LinkedList<StringBuilder> copy = (LinkedList<StringBuilder>) original.clone();
        System.out.println("clone 内容相等: " + copy.equals(original) + "，是同一个 LinkedList: " + (copy == original));
        word.append("!");
        System.out.println("改元素内容 -> 原列表: " + original.getFirst() + "，副本: " + copy.getFirst());
        System.out.println("元素是同一个对象: " + (copy.getFirst() == original.getFirst()));
        copy.add(new StringBuilder("新"));
        System.out.println("往副本加元素后 -> 原列表 size=" + original.size() + "，副本 size=" + copy.size());

        section("contains");
        LinkedList<String> has = new LinkedList<String>(Arrays.asList("甲", "乙", null));
        System.out.println("contains(乙): " + has.contains("乙") + "，contains(丙): " + has.contains("丙") + "，contains(null): " + has.contains(null));

        section("descendingIterator");
        LinkedList<String> descList = new LinkedList<String>(Arrays.asList("甲", "乙", "丙"));
        Iterator<String> it = descList.descendingIterator();
        StringBuilder desc = new StringBuilder();
        while (it.hasNext()) {
            if (desc.length() > 0) {
                desc.append(" -> ");
            }
            desc.append(it.next());
        }
        System.out.println("倒序迭代: " + desc);
        Iterator<String> remover = descList.descendingIterator();
        remover.next();
        remover.remove();
        System.out.println("用倒序迭代器移除第一个返回的尾部元素后: " + descList);

        section("element-head");
        LinkedList<String> head = new LinkedList<String>(Arrays.asList("甲", "乙"));
        System.out.println("element(): " + head.element() + "，调用后列表: " + head);

        section("element-empty");
        try {
            new LinkedList<String>().element();
        } catch (NoSuchElementException e) {
            System.out.println("空列表 element(): " + e.getClass().getSimpleName());
        }

        section("get");
        LinkedList<String> indexed = new LinkedList<String>(Arrays.asList("甲", "乙", "丙"));
        System.out.println("get(0): " + indexed.get(0) + "，get(2): " + indexed.get(2));

        section("get-out-of-bounds");
        LinkedList<String> one = new LinkedList<String>(Arrays.asList("甲"));
        try {
            one.get(1);
        } catch (IndexOutOfBoundsException e) {
            System.out.println("get(1) 越界: " + e.getClass().getSimpleName() + "，消息: " + e.getMessage());
        }
        try {
            one.get(-1);
        } catch (IndexOutOfBoundsException e) {
            System.out.println("get(-1) 越界: " + e.getClass().getSimpleName() + "，消息: " + e.getMessage());
        }

        section("getFirst");
        LinkedList<String> ends = new LinkedList<String>(Arrays.asList("甲", "乙", "丙"));
        System.out.println("getFirst(): " + ends.getFirst());

        section("getFirst-empty");
        try {
            new LinkedList<String>().getFirst();
        } catch (NoSuchElementException e) {
            System.out.println("空列表 getFirst(): " + e.getClass().getSimpleName());
        }

        section("getLast");
        System.out.println("getLast(): " + ends.getLast());

        section("getLast-empty");
        try {
            new LinkedList<String>().getLast();
        } catch (NoSuchElementException e) {
            System.out.println("空列表 getLast(): " + e.getClass().getSimpleName());
        }

        section("indexOf");
        LinkedList<String> dup = new LinkedList<String>(Arrays.asList("甲", "乙", "甲", null));
        System.out.println("indexOf(甲): " + dup.indexOf("甲") + "，indexOf(null): " + dup.indexOf(null) + "，indexOf(丙): " + dup.indexOf("丙"));

        section("lastIndexOf");
        System.out.println("lastIndexOf(甲): " + dup.lastIndexOf("甲") + "，lastIndexOf(null): " + dup.lastIndexOf(null) + "，lastIndexOf(丙): " + dup.lastIndexOf("丙"));

        section("listIterator-start");
        LinkedList<String> iterList = new LinkedList<String>(Arrays.asList("甲", "乙", "丙"));
        ListIterator<String> li = iterList.listIterator(1);
        System.out.println("从下标 1 开始 next(): " + li.next() + "，再 next(): " + li.next());
        System.out.println("previous(): " + li.previous());
        li.set("丙改");
        System.out.println("set(丙改) 后: " + iterList);
        li.add("新");
        System.out.println("add(新) 后: " + iterList + "，nextIndex=" + li.nextIndex());

        section("listIterator-failfast");
        LinkedList<String> fast = new LinkedList<String>(Arrays.asList("甲", "乙", "丙"));
        ListIterator<String> failIt = fast.listIterator();
        failIt.next();
        fast.add("丁");
        try {
            failIt.next();
        } catch (ConcurrentModificationException e) {
            System.out.println("迭代期间结构修改: " + e.getClass().getSimpleName());
        }

        section("listIterator-bounds");
        LinkedList<String> two = new LinkedList<String>(Arrays.asList("甲", "乙"));
        try {
            two.listIterator(3);
        } catch (IndexOutOfBoundsException e) {
            System.out.println("listIterator(3) 越界: " + e.getClass().getSimpleName() + "，消息: " + e.getMessage());
        }
        try {
            two.listIterator(-1);
        } catch (IndexOutOfBoundsException e) {
            System.out.println("listIterator(-1) 越界: " + e.getClass().getSimpleName() + "，消息: " + e.getMessage());
        }

        section("offer");
        LinkedList<String> queue = new LinkedList<String>();
        System.out.println("offer(甲) 返回: " + queue.offer("甲") + "，内容: " + queue);
        System.out.println("offer(乙) 返回: " + queue.offer("乙") + "，内容: " + queue);

        section("offerFirst");
        LinkedList<String> deque = new LinkedList<String>(Arrays.asList("乙", "丙"));
        System.out.println("offerFirst(甲) 返回: " + deque.offerFirst("甲") + "，内容: " + deque);

        section("offerLast");
        LinkedList<String> deque2 = new LinkedList<String>(Arrays.asList("甲", "乙"));
        System.out.println("offerLast(丙) 返回: " + deque2.offerLast("丙") + "，内容: " + deque2);

        section("peek");
        LinkedList<String> peekable = new LinkedList<String>(Arrays.asList("甲", "乙"));
        System.out.println("peek(): " + peekable.peek() + "，调用后内容: " + peekable);
        System.out.println("空列表 peek(): " + new LinkedList<String>().peek());

        section("peekFirst");
        LinkedList<String> peekable2 = new LinkedList<String>(Arrays.asList("甲", "乙"));
        System.out.println("peekFirst(): " + peekable2.peekFirst() + "，空列表: " + new LinkedList<String>().peekFirst());

        section("peekLast");
        System.out.println("peekLast(): " + peekable2.peekLast() + "，空列表: " + new LinkedList<String>().peekLast());

        section("class-overview");
        LinkedList<String> both = new LinkedList<String>(Arrays.asList("甲", "乙"));
        List<String> asList = both;
        asList.add(1, "插队");
        System.out.println("通过 List 接口按索引插入: " + both);
        Deque<String> asDeque = both;
        asDeque.addFirst("头");
        asDeque.offerLast("尾");
        System.out.println("通过 Deque 接口操作两端: " + both);
        System.out.println("按索引 get(2): " + both.get(2) + "，peekFirst(): " + both.peekFirst());
    }
}
