---
title: comparator()
compat: java.util.PriorityQueue#comparator
---

# comparator()

```java
public Comparator<? super E> comparator()
```

## 描述

`PriorityQueue` 的 **`comparator`** 返回用来给队列元素排序的比较器；如果队列按元素的自然顺序排序，则返回 `null`。

构造队列时传入的比较器会被保存下来，这里原样返回同一个对象（可以用 `==` 判断）。

## 返回值

返回用于排序该队列的 `Comparator`；如果队列按元素的自然顺序（`Comparable`）排序，返回 `null`。返回的比较器就是构造时传入的那个引用。

## 示例

**自然顺序与自定义比较器**

<!-- doctest java/util/PriorityQueue/PriorityQueueJob065.java#comparator-basic -->
```java
PriorityQueue<Integer> naturalOrder = new PriorityQueue<>();
System.out.println("自然顺序 comparator() -> " + naturalOrder.comparator());
// => 自然顺序 comparator() -> null
Comparator<Integer> descending = Comparator.reverseOrder();
PriorityQueue<Integer> custom = new PriorityQueue<>(descending);
System.out.println("自定义 comparator 原样返回 -> " + (custom.comparator() == descending));
// => 自定义 comparator 原样返回 -> true
custom.offer(1);
custom.offer(3);
custom.offer(2);
System.out.println("按 comparator 取队首 -> " + custom.peek() + "，poll -> " + custom.poll());
// => 按 comparator 取队首 -> 3，poll -> 3
```
<!-- /doctest -->

`new PriorityQueue<>()` 没给比较器，`comparator()` 返回 `null`；传入自定义比较器后，方法返回的就是传入的那个实例。

## 版本兼容性

{{Compat java.util.PriorityQueue#comparator}}

## 参见

- [PriorityQueue(...)](../constructors/index.md) —— 构造时指定比较器
- {{Jref java.util.PriorityQueue#peek}} —— 按这个顺序取队首元素
- [`PriorityQueue`](../index.md) —— 这个类型的全部成员
