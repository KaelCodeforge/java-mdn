---
title: removeFirstOccurrence()
compat: java.util.LinkedList#removeFirstOccurrence
---

# removeFirstOccurrence()

```java
public boolean removeFirstOccurrence(Object object)
```

## 描述

删除指定元素在列表中的**第一次**出现（按从头到尾的顺序查找）。如果列表不包含该元素，列表保持不变。

它是 `Deque` 接口定义的按值删除方法，在 `LinkedList` 中等价于 `remove(object)`：按 `equals` 比较，参数为 `null` 时匹配列表里的 `null` 元素。它与 `removeLastOccurrence` 相对，后者删的是最后一次出现。

## 参数

<dl class="api-list">
<dt><code>object</code></dt>
<dd>要从列表中删除的元素（若存在）。</dd>
</dl>

## 返回值

列表原本包含指定元素（即成功删除了一个元素）时返回 `true`，否则返回 `false`。

## 示例

<!-- doctest java/util/LinkedList/LinkedListJob31.java#removeFirstOccurrence-basic -->
```java
LinkedList<String> list7 = new LinkedList<>(Arrays.asList("a", "b", "a", "b"));
System.out.println("removeFirstOccurrence(\"a\") = " + list7.removeFirstOccurrence("a"));
// => removeFirstOccurrence("a") = true
System.out.println("移除最前面的 a 后 = " + list7);
// => 移除最前面的 a 后 = [b, a, b]
System.out.println("removeFirstOccurrence(\"x\") = " + list7.removeFirstOccurrence("x"));
// => removeFirstOccurrence("x") = false
System.out.println("不存在时列表不变 = " + list7);
// => 不存在时列表不变 = [b, a, b]
```
<!-- /doctest -->

参数为 `null` 时删除的是最前面的 `null` 元素：

<!-- doctest java/util/LinkedList/LinkedListJob31.java#removeFirstOccurrence-null -->
```java
LinkedList<String> withNull2 = new LinkedList<>(Arrays.asList("a", null, "b", null));
System.out.println("removeFirstOccurrence(null) = " + withNull2.removeFirstOccurrence(null));
// => removeFirstOccurrence(null) = true
System.out.println("移除后 = " + withNull2);
// => 移除后 = [a, b, null]
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.LinkedList#removeFirstOccurrence}}

## 参见

- {{Jref java.util.LinkedList#removeLastOccurrence}}：删除最后一次出现的元素
- {{Jref java.util.LinkedList#remove-Object}}：按值删除的同义重载
- {{Jref java.util.LinkedList#removeFirst}}：按下标语义删除并返回第一个元素
- [`LinkedList`](../index.md) —— 这个类型的全部成员
