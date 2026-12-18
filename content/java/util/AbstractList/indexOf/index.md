---
title: indexOf()
compat: java.util.AbstractList#indexOf
---

# indexOf()

```java
public int indexOf(Object object)
```

## 描述

`indexOf(Object)` 返回列表中第一次出现指定元素的索引；如果不存在则返回 `-1`。`AbstractList` 的默认实现先通过 `listIterator()` 取得列表迭代器，再从前往后遍历，直到遇到与参数相等（`o.equals(next())`）的元素或走到列表末尾。参数为 `null` 时会专门用 `== null` 查找，因此支持在含 `null` 的列表中搜索 `null`。

## 参数

<dl class="api-list">
<dt><code>object</code></dt>
<dd>要查找的元素，可以为 <code>null</code>。</dd>
</dl>

## 返回值

返回 `int`：第一个匹配元素的下标（从 0 开始）；找不到时返回 `-1`；空列表返回 `-1`。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| 参数类型与列表元素类型不兼容（可选异常，取决于实现） | `ClassCastException` |
| 参数为 `null` 而列表不允许 `null` 元素（可选异常，取决于实现） | `NullPointerException` |

默认实现只调用参数的 `equals` 方法，对本例这类普通类型不会抛出上述异常；这两项是 `List.indexOf` 规范给出的可选异常。

## 示例

<!-- doctest java/util/AbstractList/AbstractListJob060.java#indexOf-basic -->
```java
ArrayBacked<String> list = new ArrayBacked<String>(Arrays.asList("甲", "乙", "甲", "丙"));
System.out.println("indexOf(\"甲\"): " + list.indexOf("甲"));
// => indexOf("甲"): 0
System.out.println("indexOf(\"丙\"): " + list.indexOf("丙"));
// => indexOf("丙"): 3
System.out.println("indexOf(\"丁\"): " + list.indexOf("丁"));
// => indexOf("丁"): -1
System.out.println("空列表 indexOf: " + new ArrayBacked<String>().indexOf("甲"));
// => 空列表 indexOf: -1
ArrayBacked<String> withNull = new ArrayBacked<String>(Arrays.asList("甲", null));
System.out.println("含 null 时 indexOf(null): " + withNull.indexOf(null));
// => 含 null 时 indexOf(null): 1
System.out.println("不含 null 时 indexOf(null): " + list.indexOf(null));
// => 不含 null 时 indexOf(null): -1
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.AbstractList#indexOf}}

## 参见

- {{Jref java.util.AbstractList#lastIndexOf}}: 从后往前找最后一次出现的位置
- {{Jref java.util.AbstractList#listIterator}}: 默认实现所依赖的迭代器
- [`AbstractList`](../index.md): 这个类型的全部成员
