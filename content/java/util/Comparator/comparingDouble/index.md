---
title: comparingDouble()
compat: java.util.Comparator#comparingDouble
---

# comparingDouble()

```java
public static Comparator<T> comparingDouble(java.util.function.ToDoubleFunction<? super T> keyExtractor)
```

## 描述

`Comparator` 的 **`comparingDouble`** 方法接收一个从元素里提取 `double` 排序键的函数，返回一个按键比较的比较器，省掉了把 `double` 装箱成 `Double` 的开销。

## 参数

<dl class="api-list">
<dt><code>keyExtractor</code></dt>
<dd>从元素里提取 <code>double</code> 排序键的函数，例如 <code>Person::getScore</code>。</dd>
</dl>

## 返回值

返回 `Comparator<T>`，按提取出的 `double` 键比较。内部用 `Double.compare` 比较两个键，因此遵循它的全序：`-0.0` 小于 `0.0`，`NaN` 排在所有数（包括正无穷）之后。如果传入的函数可序列化，返回的比较器也可序列化。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| `keyExtractor` 为 `null` | `NullPointerException` |

## 示例

<!-- doctest java/util/Comparator/ComparatorBasics.java#comparingDouble-basic -->
```java
Comparator<Person> byScore = Comparator.comparingDouble((Person p) -> p.score);
List<Person> p7 = people();
Collections.sort(p7, byScore);
System.out.println("按分数升序 -> " + names(p7));
// => 按分数升序 -> [carol, bob, alice, dave]
try {
    Comparator.comparingDouble((ToDoubleFunction<Person>) null);
} catch (NullPointerException e) {
    System.out.println("keyExtractor 为 null -> " + e.getClass().getSimpleName());
// => keyExtractor 为 null -> NullPointerException
}
```
<!-- /doctest -->

示例里的 `Person` 是示例文件中的简单值类，字段有 `name`、`city`、`age`、`id`、`score`。

## 版本兼容性

{{Compat java.util.Comparator#comparingDouble}}

## 参见

- {{Jref java.util.Comparator#comparing-FunctionsuperT-extendsU}} —— 通用的排序键提取重载
- {{Jref java.util.Comparator#comparingInt}} —— 用 `int` 键比较
- {{Jref java.util.Comparator#thenComparingDouble}} —— 主键相等时再按 `double` 键比
- [`Comparator`](../index.md) —— 这个类型的全部成员
