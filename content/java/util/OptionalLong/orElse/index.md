---
title: orElse()
compat: java.util.OptionalLong#orElse
---

# orElse()

```java
public long orElse(long other)
```

## 描述

`OptionalLong` 的 **`orElse`** 在有值时返回保存的值，否则返回调用方给出的默认值 `other`。

它是最直接的兜底写法：无论实例有没有值，`other` 这个参数都会在调用时被求值并传入；如果默认值的计算代价较高、或者只在缺失时才想执行，用 {{Jref java.util.OptionalLong#orElseGet}}。

## 参数

<dl class="api-list">
<dt><code>other</code></dt>
<dd>实例为空时返回的默认值。有值时它被忽略。</dd>
</dl>

## 返回值

有值时返回实例保存的 `long` 值，空实例返回 `other`。不会抛异常。

## 示例

**有值取保存值，空值取默认值**

<!-- doctest java/util/OptionalLong/OptionalLongOps.java#or-else -->
```java
OptionalLong orPresent = OptionalLong.of(7L);
OptionalLong orAbsent = OptionalLong.empty();
System.out.println("有值: " + orPresent.orElse(0L));
// => 有值: 7
System.out.println("空值: " + orAbsent.orElse(0L));
// => 空值: 0
System.out.println("空值时换一个默认值: " + orAbsent.orElse(-1L));
// => 空值时换一个默认值: -1
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.OptionalLong#orElse}}

## 参见

- {{Jref java.util.OptionalLong#orElseGet}} —— 默认值延迟计算
- {{Jref java.util.OptionalLong#orElseThrow}} —— 没有值时抛异常
- {{Jref java.util.OptionalLong#getAsLong}} —— 空实例上直接取值会抛异常
- [`OptionalLong`](../index.md) —— 这个类型的全部成员
