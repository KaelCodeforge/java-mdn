---
title: fill()
compat: java.util.Collections#fill
---

# fill()

```java
public static void fill(java.util.List<? super T> list, T object)
```

## 描述

`Collections.fill` 把指定列表中的**所有元素**替换为同一个指定元素。运行时间为线性时间。

官方定义：用指定的元素替换指定列表中的所有元素。类型参数 `<T>` 表示列表中被操作对象的类型。

## 参数

<dl class="api-list">
<dt><code>list</code></dt>
<dd>要用指定元素填充的列表。</dd>
<dt><code>object</code></dt>
<dd>用来填充列表的元素。</dd>
</dl>

## 返回值

没有返回值。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| 指定列表或其列表迭代器不支持 `set` 操作（例如不可变列表） | `UnsupportedOperationException` |

## 示例

**正常填充**

<!-- doctest java/util/Collections/CollectionsJob012Examples.java#fill-basic -->
```java
{
    List<String> list = new ArrayList<String>(Arrays.asList("a", "b", "c"));
    Collections.fill(list, "x");
    System.out.println("filled -> " + list);
// => filled -> [x, x, x]
    List<String> sub = new ArrayList<String>(Arrays.asList("a", "b", "c", "d"));
    Collections.fill(sub.subList(1, 3), "y");
    System.out.println("sublist filled -> " + sub);
// => sublist filled -> [a, y, y, d]
}
```
<!-- /doctest -->

**列表不支持 `set`**

<!-- doctest java/util/Collections/CollectionsJob012Examples.java#fill-unmodifiable -->
```java
{
    List<String> fixed = Collections.unmodifiableList(new ArrayList<String>(Arrays.asList("a", "b")));
    try {
        Collections.fill(fixed, "x");
    } catch (UnsupportedOperationException e) {
        System.out.println("fill -> " + e.getClass().getSimpleName());
// => fill -> UnsupportedOperationException
    }
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.Collections#fill}}

## 参见

- {{Jref java.util.Collections#replaceAll}}：只替换等于某个旧值的元素
- {{Jref java.util.Collections#copy}}：把另一个列表的内容按位置覆盖过来
- {{Jref java.util.Collections#nCopies}}：生成由同一元素重复组成的不可变列表
- [`Collections`](../index.md)
