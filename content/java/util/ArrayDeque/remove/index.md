---
title: remove()
compat: java.util.ArrayDeque#remove
---

# remove()

```java
public E remove()
public boolean remove(Object object)
```

## 描述

`ArrayDeque` 的 **`remove`** 有两个重载：

- `remove()` 取出并移除 deque 所表示队列的队头元素，等价于 `removeFirst()`。它与 `poll()` 的唯一区别是：deque 为空时它抛异常，而 `poll()` 返回 `null`。
- `remove(Object)` 从 deque 中移除指定元素的一个实例。若 deque 不包含它则不变；更正式地说，移除第一个满足 `object.equals(e)` 的元素 `e`（若存在），返回 deque 是否包含该元素（等价于是否因本次调用而改变）。它等价于 `removeFirstOccurrence(Object)`。

## 参数

<dl class="api-list">
<dt><code>object</code></dt>
<dd>要从 deque 中移除的元素（如果存在）。<code>remove()</code> 无参重载没有参数；<code>remove(Object)</code> 重载中传 <code>null</code> 会直接返回 <code>false</code>。</dd>
</dl>

## 返回值

- `remove()` 返回被移除的队头元素，类型为 `E`；deque 为空时抛 `NoSuchElementException`。
- `remove(Object)` 返回 `boolean`：deque 在调用前包含指定元素（也就是本次调用确实移除了一个元素）时为 `true`，否则为 `false`。元素不存在时 deque 不变。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| `remove()` 在 deque 为空时调用 | `NoSuchElementException` |

## 示例

**两个重载的行为**

<!-- doctest java/util/ArrayDeque/ArrayDequeJob035.java#remove-basic -->
```java
ArrayDeque<String> queue = new ArrayDeque<>(Arrays.asList("a", "b", "a", "c"));
System.out.println("remove() 移出并返回队头 -> " + queue.remove());
// => remove() 移出并返回队头 -> a
System.out.println("队列变为 -> " + queue);
// => 队列变为 -> [b, a, c]
System.out.println("remove(\"a\") 移除首个 \"a\" -> " + queue.remove("a"));
// => remove("a") 移除首个 "a" -> true
System.out.println("队列变为 -> " + queue);
// => 队列变为 -> [b, c]
System.out.println("remove(\"z\")（不存在） -> " + queue.remove("z"));
// => remove("z")（不存在） -> false
try {
    new ArrayDeque<String>().remove();
} catch (NoSuchElementException ex) {
    System.out.println("空 deque 上 remove() -> " + ex.getClass().getName());
// => 空 deque 上 remove() -> java.util.NoSuchElementException
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.ArrayDeque#remove, java.util.ArrayDeque#remove-Object}}

## 参见

- {{Jref java.util.ArrayDeque#removeFirst}}：`remove()` 等价的方法
- {{Jref java.util.ArrayDeque#removeFirstOccurrence}}：`remove(Object)` 等价的方法
- {{Jref java.util.ArrayDeque#poll}}：空 deque 时返回 `null` 而不是抛异常
- [`ArrayDeque`](../index.md)：这个类型的全部成员
