---
title: lastIndexOf()
compat: java.util.AbstractList#lastIndexOf
---

# lastIndexOf()

```java
public int lastIndexOf(Object object)
```

## 描述

`lastIndexOf(Object)` 返回列表中最后一次出现指定元素的索引；如果不存在则返回 `-1`。`AbstractList` 的默认实现先通过 `listIterator(size())` 取得一个指向列表末尾的列表迭代器，再从后往前遍历，直到找到与参数相等（`o.equals(previous())`）的元素或到达列表开头。与 `indexOf` 一样，它支持查找 `null`。

## 参数

<dl class="api-list">
<dt><code>object</code></dt>
<dd>要查找的元素，可以为 <code>null</code>。</dd>
</dl>

## 返回值

返回 `int`：最后一个匹配元素的下标（从 0 开始）；找不到时返回 `-1`；空列表返回 `-1`。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| 参数类型与列表元素类型不兼容（可选异常，取决于实现） | `ClassCastException` |
| 参数为 `null` 而列表不允许 `null` 元素（可选异常，取决于实现） | `NullPointerException` |

默认实现只调用参数的 `equals` 方法，通常不会抛出这两类异常；它们是 `List.lastIndexOf` 规范允许的可选行为。

## 示例

<!-- doctest java/util/AbstractList/AbstractListJob060.java#lastIndexOf-basic -->
```java
ArrayBacked<String> list = new ArrayBacked<String>(Arrays.asList("甲", "乙", "甲", "丙"));
System.out.println("lastIndexOf(\"甲\"): " + list.lastIndexOf("甲"));
// => lastIndexOf("甲"): 2
System.out.println("lastIndexOf(\"乙\"): " + list.lastIndexOf("乙"));
// => lastIndexOf("乙"): 1
System.out.println("lastIndexOf(\"丁\"): " + list.lastIndexOf("丁"));
// => lastIndexOf("丁"): -1
ArrayBacked<String> withNull = new ArrayBacked<String>(Arrays.asList(null, "甲", null));
System.out.println("含 null 时 lastIndexOf(null): " + withNull.lastIndexOf(null));
// => 含 null 时 lastIndexOf(null): 2
System.out.println("空列表 lastIndexOf: " + new ArrayBacked<String>().lastIndexOf("甲"));
// => 空列表 lastIndexOf: -1
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.AbstractList#lastIndexOf}}

## 参见

- {{Jref java.util.AbstractList#indexOf}}: 从前往后找第一次出现的位置
- {{Jref java.util.AbstractList#listIterator}}: 默认实现用来反向遍历的迭代器
- [`AbstractList`](../index.md): 这个类型的全部成员
