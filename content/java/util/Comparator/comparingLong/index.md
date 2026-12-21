---
title: comparingLong()
compat: java.util.Comparator#comparingLong
---

# comparingLong()

```java
public static Comparator<T> comparingLong(java.util.function.ToLongFunction<? super T> keyExtractor)
```

## 描述

`Comparator` 的 **`comparingLong`** 方法接收一个从元素里提取 `long` 排序键的函数，返回一个按键比较的比较器，省掉了把 `long` 装箱成 `Long` 的开销。

## 参数

<dl class="api-list">
<dt><code>keyExtractor</code></dt>
<dd>从元素里提取 <code>long</code> 排序键的函数，例如 <code>Person::getId</code>。</dd>
</dl>

## 返回值

返回 `Comparator<T>`，按提取出的 `long` 键比较。内部用 `Long.compare` 比较两个键，不会因为直接相减溢出而把顺序弄反。如果传入的函数可序列化，返回的比较器也可序列化。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| `keyExtractor` 为 `null` | `NullPointerException` |

## 示例

<!-- doctest java/util/Comparator/ComparatorBasics.java#comparingLong-basic -->
```java
Comparator<Person> byId = Comparator.comparingLong((Person p) -> p.id);
List<Person> p6 = people();
Collections.sort(p6, byId);
System.out.println("按 id 升序 -> " + names(p6));
// => 按 id 升序 -> [bob, dave, carol, alice]
try {
    Comparator.comparingLong((ToLongFunction<Person>) null);
} catch (NullPointerException e) {
    System.out.println("keyExtractor 为 null -> " + e.getClass().getSimpleName());
// => keyExtractor 为 null -> NullPointerException
}
```
<!-- /doctest -->

示例里的 `Person` 是示例文件中的简单值类，字段有 `name`、`city`、`age`、`id`、`score`。

## 版本兼容性

{{Compat java.util.Comparator#comparingLong}}

## 参见

- {{Jref java.util.Comparator#comparing-FunctionsuperT-extendsU}} —— 通用的排序键提取重载
- {{Jref java.util.Comparator#comparingInt}} —— 用 `int` 键比较
- {{Jref java.util.Comparator#thenComparingLong}} —— 主键相等时再按 `long` 键比
- [`Comparator`](../index.md) —— 这个类型的全部成员
