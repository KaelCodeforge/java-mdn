---
title: removeLastOccurrence()
compat: java.util.Deque#removeLastOccurrence
---

# removeLastOccurrence()

```java
public abstract boolean removeLastOccurrence(Object object)
```

## 描述

`Deque` 的 **`removeLastOccurrence`** 从队尾向队头查找并删除最后一个与给定对象相等的元素：删掉了返回 `true`，队列里没有该元素则原样不动并返回 `false`。

判断相等用的是 `(object == null ? e == null : object.equals(e))`：`object` 为 `null` 时匹配的是队列中的 `null` 元素（前提是该实现允许 `null`）。它和从头找的 {{Jref java.util.Deque#removeFirstOccurrence}} 成对，用来删除「最近一次加入」的那个匹配项。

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

和 `removeFirstOccurrence` 一样，这两个异常属于可选限制：`ArrayDeque` 的 `removeLastOccurrence(null)` 直接返回 `false`，`LinkedList` 则允许 `null` 元素参与匹配。

## 示例

**从尾往头删除最后一个匹配项**

<!-- doctest java/util/Deque/DequeJob042.java#removeLastOccurrence-basic -->
```java
{
Deque<String> deque = new ArrayDeque<>(Arrays.asList("a", "b", "a", "c", "a"));
System.out.println("初始 -> " + deque);
// => 初始 -> [a, b, a, c, a]
System.out.println("removeLastOccurrence(a) -> " + deque.removeLastOccurrence("a"));
// => removeLastOccurrence(a) -> true
System.out.println("结果是最后一个被删掉 -> " + deque);
// => 结果是最后一个被删掉 -> [a, b, a, c]
System.out.println("removeLastOccurrence(z) -> " + deque.removeLastOccurrence("z"));
// => removeLastOccurrence(z) -> false
System.out.println("找不到时不变 -> " + deque);
// => 找不到时不变 -> [a, b, a, c]

}
```
<!-- /doctest -->

**`null` 元素的匹配**

<!-- doctest java/util/Deque/DequeJob042.java#removeLastOccurrence-null -->
```java
{
Deque<String> arrayDeque = new ArrayDeque<>(Arrays.asList("x", "y"));
System.out.println("ArrayDeque removeLastOccurrence(null) -> "
        + arrayDeque.removeLastOccurrence(null) + "，内容不变 " + arrayDeque);
// => ArrayDeque removeLastOccurrence(null) -> false，内容不变 [x, y]
Deque<String> linked = new LinkedList<>(Arrays.asList("x", null, "y", null));
System.out.println("LinkedList 允许 null 元素 -> " + linked.removeLastOccurrence(null));
// => LinkedList 允许 null 元素 -> true
System.out.println("删掉的是最后一个 null -> " + linked);
// => 删掉的是最后一个 null -> [x, null, y]

}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.Deque#removeLastOccurrence}}

## 参见

- {{Jref java.util.Deque#removeFirstOccurrence}}：从队头往队尾找，删除第一个匹配项
- {{Jref java.util.Deque#removeLast}}：删除并返回队尾元素
- {{Jref java.util.Deque#size}}：查看删除后还剩多少个元素
- [`Deque`](../index.md)：这个类型的全部成员
