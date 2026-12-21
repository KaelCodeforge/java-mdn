---
title: add()
compat: java.util.PriorityQueue#add
---

# add()

```java
public boolean add(E element)
```

## 描述

`PriorityQueue` 的 **`add`** 把指定元素插入优先队列，插入后队列仍保持堆序；它等价于 `offer`，成功时返回 `true`。

优先队列不限制容量，所以只要插入合法元素就一定能成功；`add` 的实现就是直接调用 `offer`。元素会按队列当前的顺序（自然顺序或构造时传入的 `Comparator`）放到合适的位置，使队首始终是最小元素。

## 参数

<dl class="api-list">
<dt><code>element</code></dt>
<dd>要插入优先队列的元素。不能为 <code>null</code>，且必须能与队列中现有元素按队列的排序规则比较。</dd>
</dl>

## 返回值

始终返回 `true`（与 `Collection.add` 的规定一致）：优先队列无界，合法元素的插入总会成功。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| 元素无法与队列中现有元素按该优先队列的排序规则比较 | `ClassCastException` |
| 元素为 `null` | `NullPointerException` |

## 示例

**插入元素并观察队首变化**

<!-- doctest java/util/PriorityQueue/PriorityQueueJob065.java#add-basic -->
```java
PriorityQueue<Integer> added = new PriorityQueue<>();
System.out.println("add(5) -> " + added.add(5));
// => add(5) -> true
System.out.println("add(2) -> " + added.add(2));
// => add(2) -> true
System.out.println("add 后队首 -> " + added.peek());
// => add 后队首 -> 2
System.out.println("add(8) 再 add(1) -> " + added.add(8) + ", " + added.add(1));
// => add(8) 再 add(1) -> true, true
System.out.println("队首变为 -> " + added.peek());
// => 队首变为 -> 1
```
<!-- /doctest -->

**非法元素**

<!-- doctest java/util/PriorityQueue/PriorityQueueJob065.java#add-exceptions -->
```java
try {
    added.add(null);
} catch (NullPointerException e) {
    System.out.println("add(null) 抛: " + e.getClass().getSimpleName() + "，消息 " + e.getMessage());
// => add(null) 抛: NullPointerException，消息 null
}
PriorityQueue<Object> mixed = new PriorityQueue<>();
mixed.add(1);
try {
    mixed.add("x");
} catch (ClassCastException e) {
    System.out.println("不可比较的元素抛: " + e.getClass().getSimpleName());
// => 不可比较的元素抛: ClassCastException
}
```
<!-- /doctest -->

插入 `null` 立即抛 `NullPointerException`；往按自然顺序排序的队列里插入不可比较的类型则抛 `ClassCastException`。

## 版本兼容性

{{Compat java.util.PriorityQueue#add}}

## 参见

- {{Jref java.util.PriorityQueue#offer}} —— 与 `add` 行为相同的另一个入队方法
- {{Jref java.util.PriorityQueue#poll}} —— 取出并移除队首
- [`PriorityQueue`](../index.md) —— 这个类型的全部成员
