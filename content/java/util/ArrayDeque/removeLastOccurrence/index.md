---
title: removeLastOccurrence()
compat: java.util.ArrayDeque#removeLastOccurrence
---

# removeLastOccurrence()

```java
public boolean removeLastOccurrence(Object object)
```

## 描述

`ArrayDeque` 的 **`removeLastOccurrence(Object)`** 移除 deque 中指定元素的最后一次出现（按从队头到队尾的顺序遍历，也就是从队尾方向找到的第一个匹配元素）。若 deque 不包含该元素则保持不变；更正式地说，移除最后一个满足 `object.equals(e)` 的元素 `e`（若存在），并返回 deque 是否包含该元素（等价于是否因本次调用而改变）。

## 参数

<dl class="api-list">
<dt><code>object</code></dt>
<dd>要从 deque 中移除的元素（如果存在）。<code>ArrayDeque</code> 不允许 <code>null</code> 元素，传 <code>null</code> 不会抛异常，直接返回 <code>false</code>。</dd>
</dl>

## 返回值

返回 `boolean`：deque 原包含指定元素（因此确实移除了一个元素）时为 `true`；不包含、或参数为 `null` 时为 `false`，此时 deque 不变。

## 示例

**重复元素只移除最后一次出现**

<!-- doctest java/util/ArrayDeque/ArrayDequeJob035.java#removeLastOccurrence-basic -->
```java
ArrayDeque<String> repeatedLast = new ArrayDeque<>(Arrays.asList("a", "b", "a", "c"));
System.out.println("removeLastOccurrence(\"a\") -> " + repeatedLast.removeLastOccurrence("a"));
// => removeLastOccurrence("a") -> true
System.out.println("结果 -> " + repeatedLast);
// => 结果 -> [a, b, c]
System.out.println("removeLastOccurrence(\"z\") -> " + repeatedLast.removeLastOccurrence("z"));
// => removeLastOccurrence("z") -> false
System.out.println("removeLastOccurrence(null) -> " + repeatedLast.removeLastOccurrence(null));
// => removeLastOccurrence(null) -> false
System.out.println("deque 未被改动 -> " + repeatedLast);
// => deque 未被改动 -> [a, b, c]
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.ArrayDeque#removeLastOccurrence}}

## 参见

- {{Jref java.util.ArrayDeque#removeFirstOccurrence}}：移除第一次出现
- {{Jref java.util.ArrayDeque#remove}}：`remove(Object)` 从队头方向移除首个匹配
- [`ArrayDeque`](../index.md)：这个类型的全部成员
