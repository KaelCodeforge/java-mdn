---
title: removeFirstOccurrence()
compat: java.util.Deque#removeFirstOccurrence
---

# removeFirstOccurrence()

```java
public abstract boolean removeFirstOccurrence(Object object)
```

## 描述

`Deque` 的 **`removeFirstOccurrence`** 从队头向队尾查找并删除第一个与给定对象相等的元素：删掉了返回 `true`，队列里没有该元素则原样不动并返回 `false`。

判断相等用的是 `(object == null ? e == null : object.equals(e))`：`object` 为 `null` 时匹配的是队列中的 `null` 元素（前提是该实现允许 `null`）。它是 `Deque` 为删除内部元素专门提供的两个方法之一，另一个是从另一端找的 {{Jref java.util.Deque#removeLastOccurrence}}；在 `Deque` 接口里它与 `remove(Object)` 等价。

## 参数

<dl class="api-list">
<dt><code>object</code></dt>
<dd>要从队列中删除的元素（如果存在）。按 <code>equals</code> 比较内容，不要求是同一个对象实例。</dd>
</dl>

## 返回值

返回 `boolean`：本次调用确实删掉了一个元素时返回 `true`（等价于队列内容发生了变化）；队列中找不到该元素时返回 `false`，队列保持不变。它不返回被删除的元素本身。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| 元素的类型与队列不兼容（可选行为，视实现而定） | `ClassCastException` |
| `object` 为 `null` 且队列不允许 `null` 元素（可选行为，视实现而定） | `NullPointerException` |

`ClassCastException` 与 `NullPointerException` 都是 `Collection` 规范里的可选限制，具体实现可以不抛：例如 `ArrayDeque` 的 `removeFirstOccurrence(null)` 直接返回 `false`，而 `LinkedList` 允许 `null` 元素，会把 `null` 当作普通元素匹配。

## 示例

**从头往尾删除第一个匹配项**

<!-- doctest java/util/Deque/DequeJob042.java#removeFirstOccurrence-basic -->
```java
{
Deque<String> deque = new ArrayDeque<>(Arrays.asList("a", "b", "a", "c", "a"));
System.out.println("初始 -> " + deque);
// => 初始 -> [a, b, a, c, a]
System.out.println("removeFirstOccurrence(a) -> " + deque.removeFirstOccurrence("a"));
// => removeFirstOccurrence(a) -> true
System.out.println("结果 -> " + deque);
// => 结果 -> [b, a, c, a]
System.out.println("removeFirstOccurrence(z) -> " + deque.removeFirstOccurrence("z"));
// => removeFirstOccurrence(z) -> false
System.out.println("找不到时不变 -> " + deque);
// => 找不到时不变 -> [b, a, c, a]

}
```
<!-- /doctest -->

**`null` 元素的匹配**

<!-- doctest java/util/Deque/DequeJob042.java#removeFirstOccurrence-null -->
```java
{
Deque<String> arrayDeque = new ArrayDeque<>(Arrays.asList("x", "y"));
System.out.println("ArrayDeque removeFirstOccurrence(null) -> "
        + arrayDeque.removeFirstOccurrence(null) + "，内容不变 " + arrayDeque);
// => ArrayDeque removeFirstOccurrence(null) -> false，内容不变 [x, y]
Deque<String> linked = new LinkedList<>(Arrays.asList("x", null, "y", null));
System.out.println("LinkedList 允许 null 元素 -> " + linked.removeFirstOccurrence(null));
// => LinkedList 允许 null 元素 -> true
System.out.println("删掉的是第一个 null -> " + linked);
// => 删掉的是第一个 null -> [x, y, null]

}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.Deque#removeFirstOccurrence}}

## 参见

- {{Jref java.util.Deque#removeLastOccurrence}}：从队尾往队头找，删除最后一个匹配项
- {{Jref java.util.Deque#removeLast}}：删除并返回队尾元素
- {{Jref java.util.Deque#size}}：查看删除后还剩多少个元素
- [`Deque`](../index.md)：这个类型的全部成员
