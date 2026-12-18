---
title: list()
compat: java.util.Collections#list
---

# list()

```java
public static ArrayList<T> list(java.util.Enumeration<T> enumeration)
```

## 描述

`Collections.list` 返回一个 `ArrayList`，按指定枚举返回元素的顺序包含这些元素。它在返回 `Enumeration` 的旧式 API 与需要集合的新式 API 之间提供互操作。

## 参数

<dl class="api-list">
<dt><code>enumeration</code></dt>
<dd>为返回的 <code>ArrayList</code> 提供元素的枚举。</dd>
</dl>

## 返回值

返回 `ArrayList<T>`：新建的可变列表，按 `enumeration` 返回元素的顺序包含其全部元素；枚举为空时返回空列表。

## 示例

<!-- doctest java/util/Collections/CollectionsJob012Examples.java#list-basic -->
```java
{
    Vector<String> vector = new Vector<String>(Arrays.asList("a", "b", "c"));
    ArrayList<String> list = Collections.list(vector.elements());
    System.out.println("list -> " + list + ", class -> " + list.getClass().getSimpleName());
// => list -> [a, b, c], class -> ArrayList
    ArrayList<String> empty = Collections.list(Collections.<String>emptyEnumeration());
    System.out.println("empty -> " + empty);
// => empty -> []
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.Collections#list}}

## 参见

- {{Jref java.util.Collections#enumeration}}：反向转换，把集合包装成 `Enumeration`
- {{Jref java.util.Vector#elements}}：旧式 API 返回 `Enumeration` 的典型例子
- [`Collections`](../index.md)
