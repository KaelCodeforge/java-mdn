---
title: removeFirstOccurrence()
compat: java.util.ArrayDeque#removeFirstOccurrence
---

# removeFirstOccurrence()

```java
public boolean removeFirstOccurrence(Object object)
```

## 描述

`ArrayDeque` 的 **`removeFirstOccurrence(Object)`** 移除 deque 中指定元素的第一次出现（从队头到队尾遍历）。若 deque 不包含该元素则保持不变；更正式地说，移除第一个满足 `object.equals(e)` 的元素 `e`（若存在），并返回 deque 是否包含该元素（等价于是否因本次调用而改变）。

## 参数

<dl class="api-list">
<dt><code>object</code></dt>
<dd>要从 deque 中移除的元素（如果存在）。<code>ArrayDeque</code> 不允许 <code>null</code> 元素，传 <code>null</code> 不会抛异常，直接返回 <code>false</code>。</dd>
</dl>

## 返回值

返回 `boolean`：deque 原包含指定元素（因此确实移除了一个元素）时为 `true`；不包含、或参数为 `null` 时为 `false`，此时 deque 不变。

## 示例

**重复元素只移除第一次出现**

<!-- doctest java/util/ArrayDeque/ArrayDequeJob035.java#removeFirstOccurrence-basic -->
```java
ArrayDeque<String> repeated = new ArrayDeque<>(Arrays.asList("a", "b", "a", "c"));
System.out.println("removeFirstOccurrence(\"a\") -> " + repeated.removeFirstOccurrence("a"));
// => removeFirstOccurrence("a") -> true
System.out.println("结果 -> " + repeated);
// => 结果 -> [b, a, c]
System.out.println("removeFirstOccurrence(\"z\") -> " + repeated.removeFirstOccurrence("z"));
// => removeFirstOccurrence("z") -> false
System.out.println("removeFirstOccurrence(null) -> " + repeated.removeFirstOccurrence(null));
// => removeFirstOccurrence(null) -> false
System.out.println("deque 未被改动 -> " + repeated);
// => deque 未被改动 -> [b, a, c]
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.ArrayDeque#removeFirstOccurrence}}

## 参见

- {{Jref java.util.ArrayDeque#removeLastOccurrence}}：移除最后一次出现
- {{Jref java.util.ArrayDeque#remove}}：`remove(Object)` 等价于它
- {{Jref java.util.ArrayDeque#contains}}：只判断是否存在
- [`ArrayDeque`](../index.md)：这个类型的全部成员
