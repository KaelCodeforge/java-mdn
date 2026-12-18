---
title: compare()
compat: java.lang.Boolean#compare
---

# compare()

```java
public static int compare(boolean value, boolean other)
```

## 描述

`compare(boolean, boolean)` 比较两个基本类型 `boolean` 值的大小，定义 `false` 小于 `true`。返回结果与 `Boolean.valueOf(value).compareTo(Boolean.valueOf(other))` 完全一致，适合在排序或比较器里直接使用，免去装箱。

## 参数

<dl class="api-list">
<dt><code>value</code></dt>
<dd>第一个要比较的 <code>boolean</code> 值。</dd>
<dt><code>other</code></dt>
<dd>第二个要比较的 <code>boolean</code> 值。</dd>
</dl>

## 返回值

返回 `int`（基本类型，不是对象）：

- 两个值相等时返回 `0`；
- 第一个为 `false`、第二个为 `true` 时返回小于 0 的数（实现为 `-1`）；
- 第一个为 `true`、第二个为 `false` 时返回大于 0 的数（实现为 `1`）。

## 示例

<!-- doctest java/lang/Boolean/BooleanJob060.java#compare-cases -->
```java
System.out.println("compare(true, true)   -> " + Boolean.compare(true, true));
// => compare(true, true)   -> 0
System.out.println("compare(false, false) -> " + Boolean.compare(false, false));
// => compare(false, false) -> 0
System.out.println("compare(false, true)  -> " + Boolean.compare(false, true));
// => compare(false, true)  -> -1
System.out.println("compare(true, false)  -> " + Boolean.compare(true, false));
// => compare(true, false)  -> 1
System.out.println("与 compareTo 一致: " + (Boolean.compare(false, true) == Boolean.valueOf(false).compareTo(Boolean.valueOf(true))));
// => 与 compareTo 一致: true
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.Boolean#compare}}

## 参见

- {{Jref java.lang.Boolean#compareTo}}: 实例方法版本，实现 `Comparable<Boolean>`
- {{Jref java.lang.Boolean#equals}}: 只判断是否相等
- [`Boolean`](../index.md): 这个类型的全部成员
