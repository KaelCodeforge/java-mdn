---
title: replaceAll()
compat: java.util.Collections#replaceAll
---

# replaceAll()

```java
public static boolean replaceAll(java.util.List<T> list, T oldValue, T newValue)
```

## 描述

`Collections.replaceAll` 把列表中所有等于指定旧值的元素替换为新值。更正式地说，对 `list` 中每个满足 `(oldVal == null ? e == null : oldVal.equals(e))` 的元素 `e`，用 `newVal` 替换它。这个方法不改变列表的大小。

## 参数

<dl class="api-list">
<dt><code>list</code></dt>
<dd>要执行替换的列表。</dd>
<dt><code>oldValue</code></dt>
<dd>要被替换的旧值；可以为 <code>null</code>，此时替换列表中的 <code>null</code> 元素。</dd>
<dt><code>newValue</code></dt>
<dd>用来替换 <code>oldValue</code> 的新值。</dd>
</dl>

## 返回值

返回 `boolean`：只要 `list` 中至少有一个元素等于 `oldValue`（按 `equals` 判断，`oldValue` 为 `null` 时按引用判断）并发生了替换，就返回 `true`；没有匹配元素时返回 `false`。比较方式与 `frequency` 的参数匹配规则一致。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| 指定列表或其列表迭代器不支持 `set` 操作（例如不可变列表） | `UnsupportedOperationException` |

## 示例

**替换所有匹配元素**

<!-- doctest java/util/Collections/CollectionsJob012Examples.java#replaceAll-basic -->
```java
{
    List<String> list = new ArrayList<String>(Arrays.asList("a", "b", "a", "c"));
    boolean changed = Collections.replaceAll(list, "a", "x");
    System.out.println("changed -> " + changed + ", list -> " + list);
// => changed -> true, list -> [x, b, x, c]
    System.out.println("no match -> " + Collections.replaceAll(list, "z", "y"));
// => no match -> false
    List<String> withNull = new ArrayList<String>(Arrays.asList("a", null, "a"));
    System.out.println("null replaced -> " + Collections.replaceAll(withNull, null, "n") + ", list -> " + withNull);
// => null replaced -> true, list -> [a, n, a]
}
```
<!-- /doctest -->

**列表不支持 `set`**

<!-- doctest java/util/Collections/CollectionsJob012Examples.java#replaceAll-unmodifiable -->
```java
{
    List<String> fixed = Collections.unmodifiableList(new ArrayList<String>(Arrays.asList("a", "b")));
    try {
        Collections.replaceAll(fixed, "a", "x");
    } catch (UnsupportedOperationException e) {
        System.out.println("replaceAll -> " + e.getClass().getSimpleName());
// => replaceAll -> UnsupportedOperationException
    }
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.Collections#replaceAll}}

## 参见

- {{Jref java.util.Collections#fill}}：把所有元素替换为同一个值
- {{Jref java.util.Collections#frequency}}：统计某个值出现的次数
- [`Collections`](../index.md)
