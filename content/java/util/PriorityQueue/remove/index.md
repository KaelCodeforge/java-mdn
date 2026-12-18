---
title: remove()
compat: java.util.PriorityQueue#remove
---

# remove()

```java
public boolean remove(Object object)
```

## 描述

`PriorityQueue` 的 **`remove(Object)`** 从队列中移除指定元素的一个实例（如果存在）：更正式地说，如果队列中有一个或多个元素 `e` 满足 `o.equals(e)`，就移除其中一个。

方法先用 `equals` 线性查找元素，找到后再修补堆结构。也就是说，它按值移除，而不是总能取出最小元素；要按顺序取队首请用 `poll`。

## 参数

<dl class="api-list">
<dt><code>object</code></dt>
<dd>要从队列中移除的元素（如果存在）。</dd>
</dl>

## 返回值

当且仅当队列原本包含指定元素（等价地说，调用改变了队列）时返回 `true`；不存在时返回 `false`。传入 `null` 时返回 `false`，不抛异常。

## 示例

**按值移除并保持堆序**

<!-- doctest java/util/PriorityQueue/PriorityQueueJob065.java#remove-basic -->
```java
PriorityQueue<Integer> removed = new PriorityQueue<>(Arrays.asList(5, 1, 3, 2, 4));
System.out.println("remove(3) -> " + removed.remove(3));
// => remove(3) -> true
System.out.println("再次 remove(3) -> " + removed.remove(3));
// => 再次 remove(3) -> false
System.out.println("remove(null) -> " + removed.remove(null));
// => remove(null) -> false
System.out.println("remove 后 size -> " + removed.size());
// => remove 后 size -> 4
List<Integer> pollOrder = new ArrayList<>();
while (!removed.isEmpty()) {
    pollOrder.add(removed.poll());
}
System.out.println("移除后依次 poll -> " + pollOrder);
// => 移除后依次 poll -> [1, 2, 4, 5]
```
<!-- /doctest -->

第一次 `remove(3)` 返回 `true`，再次移除同一个值返回 `false`；移除中间的某个元素后，剩余元素依次 `poll` 仍然有序。

## 版本兼容性

{{Compat java.util.PriorityQueue#remove}}

## 参见

- {{Jref java.util.PriorityQueue#contains}} —— 判断队列是否包含指定元素
- {{Jref java.util.PriorityQueue#poll}} —— 移除并返回队首元素
- [`PriorityQueue`](../index.md) —— 这个类型的全部成员
