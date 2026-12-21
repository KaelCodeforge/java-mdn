---
title: frequency()
compat: java.util.Collections#frequency
---

# frequency()

```java
public static int frequency(java.util.Collection<?> collection, Object object)
```

## 描述

`Collections.frequency` 返回指定集合中与指定对象**相等**的元素个数。更正式地说，统计集合中满足 `(o == null ? e == null : o.equals(e))` 的元素 `e` 的个数。

## 参数

<dl class="api-list">
<dt><code>collection</code></dt>
<dd>要在其中统计 <code>object</code> 出现次数的集合。</dd>
<dt><code>object</code></dt>
<dd>要统计出现次数的对象；可以为 <code>null</code>，此时统计集合中 <code>null</code> 元素的个数。</dd>
</dl>

## 返回值

返回 `int`：`collection` 中等于 `object` 的元素个数；一个都没有时返回 `0`。判断相等用的是元素的 `equals` 方法（`object` 为 `null` 时比较引用是否为 `null`）。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| `collection` 为 `null` | `NullPointerException` |

## 示例

**统计出现次数**

<!-- doctest java/util/Collections/CollectionsJob012Examples.java#frequency-basic -->
```java
{
    List<String> list = Arrays.asList("a", "b", "a", null, "a", null);
    System.out.println("frequency(a) -> " + Collections.frequency(list, "a"));
// => frequency(a) -> 3
    System.out.println("frequency(null) -> " + Collections.frequency(list, null));
// => frequency(null) -> 2
    System.out.println("frequency(z) -> " + Collections.frequency(list, "z"));
// => frequency(z) -> 0
}
```
<!-- /doctest -->

**集合为 `null`**

<!-- doctest java/util/Collections/CollectionsJob012Examples.java#frequency-null-collection -->
```java
{
    try {
        Collections.frequency(null, "a");
    } catch (NullPointerException e) {
        System.out.println("frequency -> " + e.getClass().getSimpleName());
// => frequency -> NullPointerException
    }
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.Collections#frequency}}

## 参见

- {{Jref java.util.Collections#disjoint}}：判断两个集合是否有公共元素
- {{Jref java.util.Collections#indexOfSubList}}：在列表中查找一段子序列的位置
- [`Collections`](../index.md)
