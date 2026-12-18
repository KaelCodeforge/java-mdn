---
title: thenComparing()
compat: java.util.Comparator#thenComparing
---

# thenComparing()

```java
public Comparator<T> thenComparing(java.util.Comparator<? super T> other)
public Comparator<T> thenComparing(java.util.function.Function<? super T, ? extends U> keyExtractor)
public Comparator<T> thenComparing(java.util.function.Function<? super T, ? extends U> keyExtractor, java.util.Comparator<? super U> keyComparator)
```

## 描述

`Comparator` 的 **`thenComparing`** 方法返回一个字典序比较器：先按当前比较器比较，如果结果为 `0`（当前比较器认为两者相等），再用传入的比较器（或按键提取函数生成的比较器）决定顺序。多级排序就是靠它一档一档串起来的。三种重载都**不会修改**当前比较器，而是返回一个新的组合比较器；如果传入的比较器（以及函数）可序列化，返回的比较器也可序列化。

## 参数

<dl class="api-list">
<dt><code>other</code></dt>
<dd>当前比较器认为两个元素相等（<code>compare(a, b) == 0</code>）时，用来决定顺序的另一个比较器。</dd>
<dt><code>keyExtractor</code></dt>
<dd>从元素里提取排序键的函数；后两档相等时按这个键继续比较。</dd>
<dt><code>keyComparator</code></dt>
<dd>用来比较提取出的排序键的比较器。不传时按键的自然顺序（<code>Comparable</code>）比较。</dd>
</dl>

## 返回值

返回一个新的 `Comparator<T>`，由当前比较器和后续比较器拼成：

- `thenComparing(Comparator)`：先比当前比较器，相等时用 `other` 比。
- `thenComparing(Function)`：先比当前比较器，相等时用提取出的 `Comparable` 键按自然顺序比。
- `thenComparing(Function, Comparator)`：先比当前比较器，相等时用 `keyComparator` 比较提取出的键。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| 传入的比较器或函数为 `null` | `NullPointerException` |

## 示例

**追加一个比较器**

<!-- doctest java/util/Comparator/ComparatorBasics.java#thenComparing-basic -->
```java
Comparator<String> natural = Comparator.naturalOrder();
Comparator<String> byLengthThenNatural = Comparator.comparingInt(String::length).thenComparing(natural);
List<String> mixed = words("bb", "a", "aa", "b");
Collections.sort(mixed, byLengthThenNatural);
System.out.println("先长度后自然顺序 -> " + mixed);
// => 先长度后自然顺序 -> [a, b, aa, bb]
Comparator<String> length = Comparator.comparingInt(String::length);
try {
    length.thenComparing((Comparator<String>) null);
} catch (NullPointerException e) {
    System.out.println("other 为 null -> " + e.getClass().getSimpleName());
// => other 为 null -> NullPointerException
}
```
<!-- /doctest -->

**追加一个按键提取函数**

<!-- doctest java/util/Comparator/ComparatorBasics.java#thenComparing-key-extractor -->
```java
Comparator<String> byLengthThenLower = Comparator.comparingInt(String::length)
        .thenComparing(s -> s.toLowerCase());
List<String> words2 = words("bb", "a", "aa", "b", "Ab");
Collections.sort(words2, byLengthThenLower);
System.out.println("先长度后小写形式 -> " + words2);
// => 先长度后小写形式 -> [a, b, aa, Ab, bb]
Comparator<String> lengthOnly = Comparator.comparingInt(String::length);
try {
    lengthOnly.thenComparing((Function<String, String>) null);
} catch (NullPointerException e) {
    System.out.println("keyExtractor 为 null -> " + e.getClass().getSimpleName());
// => keyExtractor 为 null -> NullPointerException
}
```
<!-- /doctest -->

**追加一个键提取函数，并为键指定比较器**

<!-- doctest java/util/Comparator/ComparatorBasics.java#thenComparing-key-extractor-comparator -->
```java
Comparator<String> byFirstThenLengthDesc = Comparator.comparing((String s) -> s.substring(0, 1))
        .thenComparing(String::length, Comparator.reverseOrder());
List<String> words3 = words("banana", "apple", "fig", "kiwi", "avocado");
Collections.sort(words3, byFirstThenLengthDesc);
System.out.println("先首字母、同首字母按长度降序 -> " + words3);
// => 先首字母、同首字母按长度降序 -> [avocado, apple, banana, fig, kiwi]
Comparator<String> byFirst = Comparator.comparing((String s) -> s.substring(0, 1));
try {
    byFirst.thenComparing(s -> s, (Comparator<String>) null);
} catch (NullPointerException e) {
    System.out.println("keyComparator 为 null -> " + e.getClass().getSimpleName());
// => keyComparator 为 null -> NullPointerException
}
```
<!-- /doctest -->

也可以继续链式调用 `thenComparing` 追加第三档、第四档；针对原始类型键还有 {{Jref java.util.Comparator#thenComparingInt}}、{{Jref java.util.Comparator#thenComparingLong}}、{{Jref java.util.Comparator#thenComparingDouble}}。

## 版本兼容性

{{Compat java.util.Comparator#thenComparing-Comparator, java.util.Comparator#thenComparing-FunctionsuperT-extendsU, java.util.Comparator#thenComparing-FunctionsuperT-extendsU-Comparator}}

## 参见

- {{Jref java.util.Comparator#comparing-FunctionsuperT-extendsU}} —— 构造第一档比较器
- {{Jref java.util.Comparator#thenComparingInt}} —— 追加 `int` 键
- {{Jref java.util.Comparator#reversed}} —— 把整条组合比较器的顺序取反
- [`Comparator`](../index.md) —— 这个类型的全部成员
