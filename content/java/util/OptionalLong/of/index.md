---
title: of()
compat: java.util.OptionalLong#of
---

# of()

```java
public static OptionalLong of(long value)
```

## 描述

`OptionalLong` 的 **`of`** 静态工厂把一个已经存在的 `long` 值包装成「有值」的 `OptionalLong` 实例。

与接收引用类型的 `Optional.of` 不同，`long` 是基本类型，不存在 `null` 参数，所以这里没有 `NullPointerException` 的担心；`0`、`Long.MIN_VALUE`、`Long.MAX_VALUE` 都是合法的「有值」，与空实例明确区分。

## 参数

<dl class="api-list">
<dt><code>value</code></dt>
<dd>要表示为「存在」的 <code>long</code> 值。任何 <code>long</code> 值都可以，包括 <code>0</code>。</dd>
</dl>

## 返回值

返回一个新的 `OptionalLong` 实例，`isPresent()` 为 `true`，`getAsLong()` 返回传入的 `value`。

## 示例

**包装普通值、0 与边界值**

<!-- doctest java/util/OptionalLong/OptionalLongOps.java#of -->
```java
OptionalLong ofValue = OptionalLong.of(1234567890123L);
System.out.println("isPresent: " + ofValue.isPresent() + "，值: " + ofValue.getAsLong());
// => isPresent: true，值: 1234567890123
OptionalLong zero = OptionalLong.of(0L);
System.out.println("0 也是「有值」: " + zero.isPresent() + "，getAsLong: " + zero.getAsLong());
// => 0 也是「有值」: true，getAsLong: 0
OptionalLong min = OptionalLong.of(Long.MIN_VALUE);
System.out.println("Long.MIN_VALUE 也能包装: " + min.getAsLong());
// => Long.MIN_VALUE 也能包装: -9223372036854775808
```
<!-- /doctest -->

`of(0)` 同样算「有值」，这正是 `OptionalLong` 能替代「用 `-1` 或 `0` 表示没有」这类约定的原因。

## 版本兼容性

{{Compat java.util.OptionalLong#of}}

## 参见

- {{Jref java.util.OptionalLong#empty}} —— 创建空实例
- {{Jref java.util.OptionalLong#isPresent}} —— 判断是否含有值
- {{Jref java.util.OptionalLong#getAsLong}} —— 取出包装的值
- [`OptionalLong`](../index.md) —— 这个类型的全部成员
