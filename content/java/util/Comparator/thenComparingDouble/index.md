---
title: thenComparingDouble()
compat: java.util.Comparator#thenComparingDouble
---

# thenComparingDouble()

```java
public Comparator<T> thenComparingDouble(java.util.function.ToDoubleFunction<? super T> keyExtractor)
```

## 描述

`Comparator` 的 **`thenComparingDouble`** 方法在当前比较器认为两个元素相等时，再按提取出的 `double` 键继续比较，省掉了装箱。它是 `thenComparing(comparingDouble(keyExtractor))` 的便捷写法。

## 参数

<dl class="api-list">
<dt><code>keyExtractor</code></dt>
<dd>从元素里提取 <code>double</code> 排序键的函数，仅在当前比较器结果为 0 时才会被调用来比较。</dd>
</dl>

## 返回值

返回一个新的字典序比较器 `Comparator<T>`：先按当前比较器比较，相等时再按 `double` 键比较。它不修改当前比较器；如果传入的函数可序列化，返回的比较器也可序列化。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| `keyExtractor` 为 `null` | `NullPointerException` |

## 示例

<!-- doctest java/util/Comparator/ComparatorBasics.java#thenComparingDouble-basic -->
```java
Comparator<Person> cityThenScore = Comparator.comparing((Person p) -> p.city)
        .thenComparingDouble((Person p) -> p.score);
List<Person> p3 = people();
Collections.sort(p3, cityThenScore);
System.out.println("先城市后分数 -> " + names(p3));
// => 先城市后分数 -> [carol, alice, dave, bob]
try {
    cityThenScore.thenComparingDouble((ToDoubleFunction<Person>) null);
} catch (NullPointerException e) {
    System.out.println("keyExtractor 为 null -> " + e.getClass().getSimpleName());
// => keyExtractor 为 null -> NullPointerException
}
```
<!-- /doctest -->

示例里的 `Person` 是示例文件中的简单值类，字段有 `name`、`city`、`age`、`id`、`score`。

## 版本兼容性

{{Compat java.util.Comparator#thenComparingDouble}}

## 参见

- {{Jref java.util.Comparator#thenComparing-Comparator}} —— 追加任意比较器的通用重载
- {{Jref java.util.Comparator#comparingDouble}} —— 构造第一档 `double` 键比较器
- {{Jref java.util.Comparator#thenComparingInt}} —— 追加 `int` 键
- [`Comparator`](../index.md) —— 这个类型的全部成员
