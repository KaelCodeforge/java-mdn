---
title: toArray()
compat: java.util.PriorityQueue#toArray
---

# toArray()

```java
public Object[] toArray()
public T[] toArray(T[] array)
```

## 描述

`PriorityQueue` 的 **`toArray`** 返回包含队列全部元素的数组，元素顺序不作保证；无参重载返回 `Object[]`，带数组参数的重载可以指定或复用目标数组类型。

无参版本总是分配一个新数组，调用方可以随意修改返回的数组而不会影响队列。带数组参数的版本是数组与集合 API 之间的桥梁：如果传入数组足够大，元素直接复制进去并返回**同一个数组**；如果放不下，就按传入数组的运行时类型新分配一个数组。如果传入数组比队列大，紧跟在最后一个元素之后的位置会被置为 `null`。

## 参数

<dl class="api-list">
<dt><code>array</code></dt>
<dd>存放队列元素的数组；如果它足够大，元素就复制进去，否则会新分配一个与它运行时类型相同的数组。</dd>
</dl>

## 返回值

- 无参重载返回一个新的 `Object[]`，包含队列中的全部元素，不维护对该数组的引用。
- 带数组参数的重载返回包含队列全部元素的数组：如果队列放得进传入的 `array`，返回的就是 `array` 本身（身份相同）；否则返回新分配的、运行时类型与 `array` 相同的数组。
- 两个重载返回的元素都**不保证顺序**。
- 带数组参数的重载中，如果传入数组有富余空间，紧跟最后一个元素之后的下一个位置会被置为 `null`。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| 指定数组的运行时类型不是队列中每个元素运行时类型的父类型 | `ArrayStoreException` |
| 指定的数组为 `null` | `NullPointerException` |

## 示例

**无参重载**

<!-- doctest java/util/PriorityQueue/PriorityQueueJob065.java#toArray-no-arg -->
```java
PriorityQueue<Integer> arrayQueue = new PriorityQueue<>(Arrays.asList(3, 1, 2));
Object[] arr = arrayQueue.toArray();
System.out.println("运行时类型 -> " + arr.getClass().getSimpleName() + "，长度 -> " + arr.length);
// => 运行时类型 -> Object[]，长度 -> 3
List<Object> arrList = new ArrayList<>(Arrays.asList(arr));
Collections.sort(arrList, (a, b) -> ((Integer) a).compareTo((Integer) b));
System.out.println("元素(排序后) -> " + arrList);
// => 元素(排序后) -> [1, 2, 3]
arr[0] = null;
System.out.println("修改返回数组不影响队列 -> " + (arrayQueue.size() == 3 && arrayQueue.peek() != null));
// => 修改返回数组不影响队列 -> true
```
<!-- /doctest -->

返回的数组是独立副本：修改它不会影响队列，元素顺序也不固定。

**指定数组类型**

<!-- doctest java/util/PriorityQueue/PriorityQueueJob065.java#toArray-typed -->
```java
PriorityQueue<Integer> typedQueue = new PriorityQueue<>(Arrays.asList(3, 1, 2));
Integer[] slot = new Integer[5];
Integer[] returned = typedQueue.toArray(slot);
System.out.println("放得下时返回原数组 -> " + (returned == slot));
// => 放得下时返回原数组 -> true
System.out.println("紧跟末尾的位置置 null -> " + (slot[3] == null));
// => 紧跟末尾的位置置 null -> true
List<Integer> slotValues = new ArrayList<>(Arrays.asList(slot).subList(0, 3));
Collections.sort(slotValues);
System.out.println("数组中的元素(排序后) -> " + slotValues);
// => 数组中的元素(排序后) -> [1, 2, 3]
Integer[] small = new Integer[1];
Integer[] grown = typedQueue.toArray(small);
System.out.println("放不下时新分配 -> " + (grown != small) + "，运行时类型 " + grown.getClass().getComponentType().getSimpleName() + "，长度 " + grown.length);
// => 放不下时新分配 -> true，运行时类型 Integer，长度 3
```
<!-- /doctest -->

数组放得下时返回传入的同一个数组，多出来的位置置 `null`；放不下时按目标数组的类型新分配一个刚好够长的数组。

**非法参数**

<!-- doctest java/util/PriorityQueue/PriorityQueueJob065.java#toArray-exceptions -->
```java
try {
    typedQueue.toArray(null);
} catch (NullPointerException e) {
    System.out.println("toArray(null) 抛: " + e.getClass().getSimpleName());
// => toArray(null) 抛: NullPointerException
}
try {
    typedQueue.toArray(new String[0]);
} catch (ArrayStoreException e) {
    System.out.println("元素类型不兼容抛: " + e.getClass().getSimpleName() + "，消息 " + e.getMessage());
// => 元素类型不兼容抛: ArrayStoreException，消息 null
}
```
<!-- /doctest -->

传入 `null` 抛 `NullPointerException`；目标数组元素类型与队列元素不兼容时抛 `ArrayStoreException`。

## 版本兼容性

{{Compat java.util.PriorityQueue#toArray, java.util.PriorityQueue#toArray-T}}

## 参见

- {{Jref java.util.PriorityQueue#iterator}} —— 用迭代器遍历元素
- [`PriorityQueue`](../index.md) —— 这个类型的全部成员
