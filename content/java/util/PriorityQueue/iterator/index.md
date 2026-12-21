---
title: iterator()
compat: java.util.PriorityQueue#iterator
---

# iterator()

```java
public Iterator<E> iterator()
```

## 描述

`PriorityQueue` 的 **`iterator`** 返回遍历队列元素的迭代器；它不保证按任何特定顺序返回元素。

虽然队列本身始终按堆序排列，迭代器只是顺序扫描底层数组，因此遍历顺序既不是升序也不是降序。需要有序遍历时，可以先取出数组再排序，例如 `Arrays.sort(pq.toArray())`。迭代器支持 `remove`，会从队列中移除上一次返回的元素；迭代结束后继续调用 `next` 抛 `NoSuchElementException`。

## 返回值

返回一个遍历该队列中所有元素的 `Iterator<E>`，元素顺序不确定。返回的迭代器是新的对象，每次调用都会得到独立的迭代器。

## 示例

**遍历全部元素**

<!-- doctest java/util/PriorityQueue/PriorityQueueJob065.java#iterator-basic -->
```java
PriorityQueue<Integer> iterated = new PriorityQueue<>(Arrays.asList(5, 1, 4, 2, 3));
Iterator<Integer> it = iterated.iterator();
List<Integer> visited = new ArrayList<>();
while (it.hasNext()) {
    visited.add(it.next());
}
System.out.println("迭代到全部元素 -> " + (visited.size() == iterated.size()));
// => 迭代到全部元素 -> true
Collections.sort(visited);
System.out.println("排序后的元素集合 -> " + visited);
// => 排序后的元素集合 -> [1, 2, 3, 4, 5]
boolean exhausted = false;
try {
    it.next();
} catch (java.util.NoSuchElementException e) {
    exhausted = true;
}
System.out.println("迭代结束后再 next 抛 NoSuchElementException -> " + exhausted);
// => 迭代结束后再 next 抛 NoSuchElementException -> true
```
<!-- /doctest -->

迭代器能访问到全部元素，但顺序不固定，所以示例把收集到的元素另行排序后打印。

**用迭代器移除元素**

<!-- doctest java/util/PriorityQueue/PriorityQueueJob065.java#iterator-remove -->
```java
PriorityQueue<Integer> removable = new PriorityQueue<>(Arrays.asList(4, 1, 3, 2));
Iterator<Integer> removeIt = removable.iterator();
while (removeIt.hasNext()) {
    if (removeIt.next().equals(2)) {
        removeIt.remove();
    }
}
List<Integer> remain = new ArrayList<>(removable);
Collections.sort(remain);
System.out.println("迭代器 remove(2) 后剩余 -> " + remain);
// => 迭代器 remove(2) 后剩余 -> [1, 3, 4]
System.out.println("堆序仍然有效，依次 poll -> " + removable.poll() + ", " + removable.poll() + ", " + removable.poll());
// => 堆序仍然有效，依次 poll -> 1, 3, 4
```
<!-- /doctest -->

`Iterator.remove` 移除指定元素后，队列内部的堆结构仍然有效，继续 `poll` 仍能按升序取出剩余元素。

## 版本兼容性

{{Compat java.util.PriorityQueue#iterator}}

## 参见

- {{Jref java.util.PriorityQueue#toArray}} —— 把元素转成数组后再排序遍历
- {{Jref java.util.PriorityQueue#spliterator}} —— 可并行遍历的拆分迭代器
- [`PriorityQueue`](../index.md) —— 这个类型的全部成员
