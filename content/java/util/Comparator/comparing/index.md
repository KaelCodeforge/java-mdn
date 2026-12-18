---
title: comparing()
compat: java.util.Comparator#comparing
---

# comparing()

```java
public static Comparator<T> comparing(java.util.function.Function<? super T, ? extends U> keyExtractor)
public static Comparator<T> comparing(java.util.function.Function<? super T, ? extends U> keyExtractor, java.util.Comparator<? super U> keyComparator)
```

## 描述

`Comparator` 的 **`comparing`** 方法接收一个从元素里提取排序键的函数，返回一个按键排序的比较器：单参数重载要求键自身实现 `Comparable`，两参数重载额外传入一个比较器来决定键之间的顺序。它是写「按某个字段排序」最常用的一层。如果传入的函数（以及两参数重载里的比较器）都是可序列化的，返回的比较器也可序列化。

## 参数

<dl class="api-list">
<dt><code>keyExtractor</code></dt>
<dd>从元素里提取排序键的函数，键的类型是 <code>U</code>。例如按姓排序时传 <code>Person::getLastName</code>。</dd>
<dt><code>keyComparator</code></dt>
<dd>用来比较提取出的排序键的比较器。只出现在两参数重载里；例如对字符串键传 <code>String.CASE_INSENSITIVE_ORDER</code> 做忽略大小写的排序。</dd>
</dl>

## 返回值

返回 `Comparator<T>`，按提取出的键比较两个元素：

- 单参数重载：键要求实现 `Comparable`，返回的比较器用 `compareTo` 比较两个键。
- 两参数重载：用传入的 `keyComparator` 比较两个键。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| `keyExtractor` 为 `null`（两参数重载里 `keyComparator` 为 `null` 也一样） | `NullPointerException` |

## 示例

**单参数：按 `Comparable` 键排序**

<!-- doctest java/util/Comparator/ComparatorBasics.java#comparing-basic -->
```java
Comparator<String> byWordLength = Comparator.comparing(String::length);
List<String> w1 = words("pear", "fig", "banana", "apple");
Collections.sort(w1, byWordLength);
System.out.println("按长度升序 -> " + w1);
// => 按长度升序 -> [fig, pear, apple, banana]
System.out.println("按长度比较 (fig, apple) -> " + byWordLength.compare("fig", "apple"));
// => 按长度比较 (fig, apple) -> -1
try {
    Comparator.comparing((Function<String, String>) null);
} catch (NullPointerException e) {
    System.out.println("keyExtractor 为 null -> " + e.getClass().getSimpleName());
// => keyExtractor 为 null -> NullPointerException
}
```
<!-- /doctest -->

**两参数：自己指定键的比较规则**

<!-- doctest java/util/Comparator/ComparatorBasics.java#comparing-with-comparator -->
```java
Comparator<Person> byNameIgnoreCase = Comparator.comparing((Person p) -> p.name,
        String.CASE_INSENSITIVE_ORDER);
List<Person> p4 = people();
Collections.sort(p4, byNameIgnoreCase);
System.out.println("姓名忽略大小写排序 -> " + names(p4));
// => 姓名忽略大小写排序 -> [alice, bob, carol, dave]
try {
    Comparator.comparing((Function<Person, String>) null, String.CASE_INSENSITIVE_ORDER);
} catch (NullPointerException e) {
    System.out.println("keyExtractor 为 null -> " + e.getClass().getSimpleName());
// => keyExtractor 为 null -> NullPointerException
}
try {
    Comparator.comparing((Person p) -> p.name, (Comparator<String>) null);
} catch (NullPointerException e) {
    System.out.println("keyComparator 为 null -> " + e.getClass().getSimpleName());
// => keyComparator 为 null -> NullPointerException
}
```
<!-- /doctest -->

提取 `int`、`long`、`double` 原始类型键时，用 {{Jref java.util.Comparator#comparingInt}}、{{Jref java.util.Comparator#comparingLong}}、{{Jref java.util.Comparator#comparingDouble}} 可以省掉装箱。

## 版本兼容性

{{Compat java.util.Comparator#comparing-FunctionsuperT-extendsU, java.util.Comparator#comparing-FunctionsuperT-extendsU-Comparator}}

## 参见

- {{Jref java.util.Comparator#comparingInt}} —— 用 `int` 键比较
- {{Jref java.util.Comparator#comparingDouble}} —— 用 `double` 键比较
- {{Jref java.util.Comparator#thenComparing-Comparator}} —— 主键相等时追加下一档排序
- [`Comparator`](../index.md) —— 这个类型的全部成员
