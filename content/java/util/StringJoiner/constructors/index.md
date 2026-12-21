---
title: StringJoiner(...)
compat: java.util.StringJoiner#constructors
---

# StringJoiner(...)

```java
public StringJoiner(CharSequence delimiter)
public StringJoiner(CharSequence delimiter, CharSequence prefix, CharSequence suffix)
```

## 描述

`StringJoiner` 的构造器用于创建一个空的拼接器：两参数重载只用分隔符，三参数重载同时指定前缀、分隔符和后缀。

只给 `delimiter` 的构造器没有前缀和后缀；如果之后没有添加任何元素就读取它的值，结果里不会带前缀或后缀（除非先调用过 {{Jref java.util.StringJoiner#setEmptyValue}}）。

三参数重载使用传入的 `prefix`、`delimiter`、`suffix` 的副本；没有添加元素时，读取到的值是 `prefix + suffix`（除非先调用过 `setEmptyValue`）。

## 参数

<dl class="api-list">
<dt><code>delimiter</code></dt>
<dd>每个被添加元素之间使用的分隔符序列。</dd>
<dt><code>prefix</code></dt>
<dd>结果开头使用的前缀序列（仅三参数重载）。</dd>
<dt><code>suffix</code></dt>
<dd>结果结尾使用的后缀序列（仅三参数重载）。</dd>
</dl>

## 返回值

没有返回值。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| `delimiter` 为 `null` | `NullPointerException` |
| 三参数重载中 `prefix`、`delimiter` 或 `suffix` 为 `null` | `NullPointerException` |

## 示例

**带前缀和后缀创建**

<!-- doctest java/util/StringJoiner/StringJoinerJob084.java#constructors-basic -->
```java
StringJoiner sj = new StringJoiner(":", "[", "]");
sj.add("George").add("Sally").add("Fred");
System.out.println("带前后缀: " + sj);
// => 带前后缀: [George:Sally:Fred]
StringJoiner plain = new StringJoiner(", ");
System.out.println("空 joiner 默认 toString: [" + plain + "]");
// => 空 joiner 默认 toString: []
plain.add("a").add("b");
System.out.println("追加元素后: " + plain);
// => 追加元素后: a, b
```
<!-- /doctest -->

**分隔符或前后缀为 null 时抛异常**

<!-- doctest java/util/StringJoiner/StringJoinerJob084.java#constructors-null -->
```java
try {
    new StringJoiner(null);
} catch (NullPointerException e) {
    System.out.println("delimiter 为 null -> " + e.getClass().getSimpleName());
// => delimiter 为 null -> NullPointerException
}
try {
    new StringJoiner(":", "[", null);
} catch (NullPointerException e) {
    System.out.println("suffix 为 null -> " + e.getClass().getSimpleName());
// => suffix 为 null -> NullPointerException
}
try {
    new StringJoiner(":", null, "]");
} catch (NullPointerException e) {
    System.out.println("prefix 为 null -> " + e.getClass().getSimpleName());
// => prefix 为 null -> NullPointerException
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.StringJoiner#StringJoiner-CharSequence, java.util.StringJoiner#StringJoiner-CharSequence-CharSequence-CharSequence}}

## 参见

- {{Jref java.util.StringJoiner#add}} —— 创建之后向其中添加元素
- {{Jref java.util.StringJoiner#setEmptyValue}} —— 修改没有元素时的默认显示值
- [`StringJoiner`](../index.md) —— 这个类型的全部成员
