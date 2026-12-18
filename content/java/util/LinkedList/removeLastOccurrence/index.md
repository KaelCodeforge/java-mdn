---
title: removeLastOccurrence()
compat: java.util.LinkedList#removeLastOccurrence
---

# removeLastOccurrence()

```java
public boolean removeLastOccurrence(Object object)
```

## 描述

删除指定元素在列表中的**最后一次**出现。如果列表不包含该元素，列表保持不变。

它从列表尾部向前查找，删除最靠近末尾的那个匹配元素（也就是按从头到尾的顺序遍历时遇到的最后一个匹配）。这是 `Deque` 接口定义的按值删除方法；按 `equals` 比较，参数为 `null` 时匹配列表里的 `null` 元素。要删第一次出现，用 `removeFirstOccurrence`。

## 参数

<dl class="api-list">
<dt><code>object</code></dt>
<dd>要从列表中删除的元素（若存在）。</dd>
</dl>

## 返回值

列表原本包含指定元素（即成功删除了一个元素）时返回 `true`，否则返回 `false`。

## 示例

<!-- doctest java/util/LinkedList/LinkedListJob31.java#removeLastOccurrence-basic -->
```java
LinkedList<String> list9 = new LinkedList<>(Arrays.asList("a", "b", "a", "b"));
System.out.println("removeLastOccurrence(\"b\") = " + list9.removeLastOccurrence("b"));
// => removeLastOccurrence("b") = true
System.out.println("移除最后面的 b 后 = " + list9);
// => 移除最后面的 b 后 = [a, b, a]
System.out.println("removeLastOccurrence(\"x\") = " + list9.removeLastOccurrence("x"));
// => removeLastOccurrence("x") = false
System.out.println("不存在时列表不变 = " + list9);
// => 不存在时列表不变 = [a, b, a]
```
<!-- /doctest -->

参数为 `null` 时删除的是最后一个 `null` 元素：

<!-- doctest java/util/LinkedList/LinkedListJob31.java#removeLastOccurrence-null -->
```java
LinkedList<String> withNull3 = new LinkedList<>(Arrays.asList("a", null, "b", null));
System.out.println("removeLastOccurrence(null) = " + withNull3.removeLastOccurrence(null));
// => removeLastOccurrence(null) = true
System.out.println("移除后 = " + withNull3);
// => 移除后 = [a, null, b]
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.LinkedList#removeLastOccurrence}}

## 参见

- {{Jref java.util.LinkedList#removeFirstOccurrence}}：删除第一次出现的元素
- {{Jref java.util.LinkedList#remove-Object}}：按值删除第一次出现的同义重载
- {{Jref java.util.LinkedList#lastIndexOf}}：只查最后一次出现的位置，不删除
- [`LinkedList`](../index.md) —— 这个类型的全部成员
