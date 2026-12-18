---
title: comparingInt()
compat: java.util.Comparator#comparingInt
---

# comparingInt()

```java
public static Comparator<T> comparingInt(java.util.function.ToIntFunction<? super T> keyExtractor)
```

## 描述

`Comparator` 的 **`comparingInt`** 方法接收一个从元素里提取 `int` 排序键的函数，返回一个按键比较的比较器，省掉了把 `int` 装箱成 `Integer` 的开销。

## 参数

<dl class="api-list">
<dt><code>keyExtractor</code></dt>
<dd>从元素里提取 <code>int</code> 排序键的函数，例如 <code>Person::getAge</code> 或 <code>String::length</code>。</dd>
</dl>

## 返回值

返回 `Comparator<T>`，按提取出的 `int` 键比较。内部用 `Integer.compare` 比较两个键，不会因为直接相减溢出而把顺序弄反。如果传入的函数可序列化，返回的比较器也可序列化。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| `keyExtractor` 为 `null` | `NullPointerException` |

## 示例

<!-- doctest java/util/Comparator/ComparatorBasics.java#comparingInt-basic -->
```java
Comparator<Person> byAge = Comparator.comparingInt((Person p) -> p.age);
List<Person> p5 = people();
Collections.sort(p5, byAge);
System.out.println("按年龄升序 -> " + names(p5));
// => 按年龄升序 -> [bob, alice, carol, dave]
System.out.println("compare(age 30, age 22) -> " + byAge.compare(
        new Person("dave", "Beijing", 30, 2L, 92.5), new Person("bob", "Shanghai", 22, 1L, 75.25)));
// => compare(age 30, age 22) -> 1
try {
    Comparator.comparingInt((ToIntFunction<Person>) null);
} catch (NullPointerException e) {
    System.out.println("keyExtractor 为 null -> " + e.getClass().getSimpleName());
// => keyExtractor 为 null -> NullPointerException
}
```
<!-- /doctest -->

示例里的 `Person` 是示例文件中的简单值类，字段有 `name`、`city`、`age`、`id`、`score`。

如果排序键不是 `int` 而是对象，且需要自定义比较规则，用两参数重载 {{Jref java.util.Comparator#comparing-FunctionsuperT-extendsU-Comparator}}。

## 版本兼容性

{{Compat java.util.Comparator#comparingInt}}

## 参见

- {{Jref java.util.Comparator#comparing-FunctionsuperT-extendsU}} —— 通用的排序键提取重载
- {{Jref java.util.Comparator#comparingLong}} —— 用 `long` 键比较
- {{Jref java.util.Comparator#thenComparingInt}} —— 主键相等时再按 `int` 键比
- [`Comparator`](../index.md) —— 这个类型的全部成员
