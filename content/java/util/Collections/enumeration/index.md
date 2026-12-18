---
title: enumeration()
compat: java.util.Collections#enumeration
---

# enumeration()

```java
public static Enumeration<T> enumeration(java.util.Collection<T> collection)
```

## 描述

`Collections.enumeration` 返回一个遍历指定集合的 `Enumeration`，用来和那些仍然以 `Enumeration` 作为输入参数的旧式 API 互操作。

## 参数

<dl class="api-list">
<dt><code>collection</code></dt>
<dd>要为其返回枚举的集合。</dd>
</dl>

## 返回值

返回 `Enumeration<T>`：按 `collection` 的迭代顺序依次返回其中元素的枚举。集合为空时 `hasMoreElements()` 立即返回 `false`。

## 示例

<!-- doctest java/util/Collections/CollectionsJob012Examples.java#enumeration-basic -->
```java
{
    List<String> list = Arrays.asList("a", "b", "c");
    Enumeration<String> e = Collections.enumeration(list);
    while (e.hasMoreElements()) {
        System.out.println("next -> " + e.nextElement());
// => next -> a
    }
    Enumeration<String> empty = Collections.enumeration(new ArrayList<String>());
    System.out.println("empty.hasMoreElements -> " + empty.hasMoreElements());
// => next -> b
// => next -> c
// => empty.hasMoreElements -> false
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.Collections#enumeration}}

## 参见

- {{Jref java.util.Collections#list}}：反向转换，把 `Enumeration` 变成 `ArrayList`
- {{Jref java.util.Collections#emptyEnumeration}}：返回一个空枚举
- [`Collections`](../index.md)
