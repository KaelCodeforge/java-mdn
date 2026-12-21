---
title: max()
compat: java.util.Collections#max
---

# max()

```java
public static T max(java.util.Collection<? extends T> collection)
public static T max(java.util.Collection<? extends T> collection, java.util.Comparator<? super T> comparator)
```

## 描述

`Collections.max` 返回给定集合中的最大元素：

- `max(Collection)`：按元素的**自然顺序**找最大。集合中所有元素都必须实现 `Comparable` 接口并且两两可比较：对任意元素 `e1` 和 `e2`，`e1.compareTo(e2)` 不能抛 `ClassCastException`。
- `max(Collection, Comparator)`：按指定比较器确定的顺序找最大，要求 `comparator.compare(e1, e2)` 不抛 `ClassCastException`；`comparator` 为 `null` 时使用元素的自然顺序，等同于不带比较器的重载。

方法会遍历整个集合，运行时间为线性时间。

## 参数

<dl class="api-list">
<dt><code>collection</code></dt>
<dd>要确定最大元素的集合。</dd>
<dt><code>comparator</code></dt>
<dd>用来确定最大元素的比较器。<code>null</code> 表示使用元素的自然顺序，等同于不传比较器的重载。</dd>
</dl>

## 返回值

返回 `T`：按自然顺序（或指定比较器）最大的元素。有多个元素并列最大时返回其中哪一个不做保证。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| 集合中的元素不能相互比较（自然顺序重载里 `compareTo` 抛出 `ClassCastException`，或比较器重载里 `compare` 抛出） | `ClassCastException` |
| 集合为空 | `NoSuchElementException` |

## 示例

**自然顺序**

<!-- doctest java/util/Collections/CollectionsJob012Examples.java#max-natural -->
```java
{
    List<Integer> numbers = Arrays.asList(3, 1, 4, 1, 5);
    System.out.println("max -> " + Collections.max(numbers));
// => max -> 5
    try {
        Collections.max(Collections.<Integer>emptyList());
    } catch (NoSuchElementException e) {
        System.out.println("max(empty) -> " + e.getClass().getSimpleName());
// => max(empty) -> NoSuchElementException
    }
}
```
<!-- /doctest -->

**自定义比较器与 `null` 比较器**

<!-- doctest java/util/Collections/CollectionsJob012Examples.java#max-comparator -->
```java
{
    List<String> words = Arrays.asList("pear", "fig", "banana");
    Comparator<String> byLength = new Comparator<String>() {
        public int compare(String a, String b) {
            return a.length() - b.length();
        }
    };
    System.out.println("max by length -> " + Collections.max(words, byLength));
// => max by length -> banana
    System.out.println("null comparator -> " + Collections.max(Arrays.asList("b", "c", "a"), null));
// => null comparator -> c
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.Collections#max-Collection, java.util.Collections#max-Collection-Comparator}}

## 参见

- {{Jref java.util.Collections#min}}：找最小元素
- {{Jref java.util.Collections#reverseOrder}}：反转自然顺序，可与 `min` 配合找最大
- {{Jref java.util.Collections#sort}}：对整个列表排序
- [`Collections`](../index.md)
