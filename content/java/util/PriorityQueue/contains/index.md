---
title: contains()
compat: java.util.PriorityQueue#contains
---

# contains()

```java
public boolean contains(Object object)
```

## 描述

`PriorityQueue` 的 **`contains`** 判断队列是否包含指定元素：当且仅当队列中存在至少一个元素 `e` 使得 `o.equals(e)` 时返回 `true`。

判断基于 `equals` 而不是排序规则，因此它会线性扫描底层数组中的元素，时间复杂度为 `O(n)`。

## 参数

<dl class="api-list">
<dt><code>object</code></dt>
<dd>要检查是否存在于该队列中的对象。</dd>
</dl>

## 返回值

队列包含指定元素时返回 `true`，否则返回 `false`。传入 `null` 时返回 `false`，不会抛异常。

## 示例

**按 equals 判断是否包含**

<!-- doctest java/util/PriorityQueue/PriorityQueueJob065.java#contains-basic -->
```java
PriorityQueue<String> containsQueue = new PriorityQueue<>(Arrays.asList("apple", "banana", "pear"));
System.out.println("contains(\"banana\") -> " + containsQueue.contains("banana"));
// => contains("banana") -> true
System.out.println("contains(\"grape\") -> " + containsQueue.contains("grape"));
// => contains("grape") -> false
System.out.println("contains(null) -> " + containsQueue.contains(null));
// => contains(null) -> false
System.out.println("contains(new String(\"pear\")) 按 equals 比较 -> " + containsQueue.contains(new String("pear")));
// => contains(new String("pear")) 按 equals 比较 -> true
```
<!-- /doctest -->

内容相同的新 `String` 也能命中原元素，说明比较走的是 `equals`；`null` 从不出现在优先队列里，所以 `contains(null)` 恒为 `false`。

## 版本兼容性

{{Compat java.util.PriorityQueue#contains}}

## 参见

- {{Jref java.util.PriorityQueue#remove}} —— 按值移除指定元素
- {{Jref java.util.PriorityQueue#add}} —— 向队列插入元素
- [`PriorityQueue`](../index.md) —— 这个类型的全部成员
