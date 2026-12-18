---
title: orElse()
compat: java.util.Optional#orElse
---

# orElse()

```java
public T orElse(T other)
```

## 描述

`Optional` 的 **`orElse`** 在有值时返回其中的值，没有值时返回给定的默认值 `other`。

`other` 可以就是 `null`，所以空 `Optional` 调用 `orElse(null)` 会得到 `null`。注意 `other` 是方法的普通参数，在调用前**一定会先求值**：即使 `Optional` 有值用不到它，传入的表达式也已经执行过了。如果兜底值的计算代价较高，或者依赖某些副作用，应改用惰性求值的 {{Jref java.util.Optional#orElseGet}}。

## 参数

<dl class="api-list">
<dt><code>other</code></dt>
<dd>没有值时返回的默认值，可以为 <code>null</code>；无论是否有值，该参数都会在调用时被求值。</dd>
</dl>

## 返回值

有值时返回包含的值；没有值时返回 `other`（可能是 `null`）。

## 示例

<!-- doctest java/util/Optional/OptionalBasics.java#orElse-basic -->
```java
System.out.println("有值时 = " + Optional.of("有值").orElse("兜底"));
// => 有值时 = 有值
System.out.println("空值时 = " + Optional.<String>empty().orElse("兜底"));
// => 空值时 = 兜底
System.out.println("空值时 other 可以为 null = " + Optional.<String>empty().orElse(null));
// => 空值时 other 可以为 null = null
int[] orElseCalls = {0};
String result = Optional.of("有值").orElse(fallback(orElseCalls, "兜底"));
System.out.println("有值时仍返回 = " + result + ", 但 other 参数被求值次数 = " + orElseCalls[0]);
// => 有值时仍返回 = 有值, 但 other 参数被求值次数 = 1
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.Optional#orElse}}

## 参见

- {{Jref java.util.Optional#orElseGet}} —— 空时才计算默认值
- {{Jref java.util.Optional#orElseThrow}} —— 空时抛异常
- {{Jref java.util.Optional#get}} —— 空时抛 `NoSuchElementException`
- [`Optional`](../index.md) —— 这个类型的全部成员
