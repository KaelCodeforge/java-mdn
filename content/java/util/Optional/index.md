---
title: Optional
compat: java.util.Optional
---

# Optional

**`Optional`** 是一个可能包含非 `null` 值的容器对象：有值时 `isPresent()` 返回 `true` 且 `get()` 返回该值，没有值时表示「结果缺失」。

## 描述

`Optional` 用来在类型系统中明确表达「这里可能没有值」。如果值存在，{{Jref java.util.Optional#isPresent}} 返回 `true`，{{Jref java.util.Optional#get}} 返回其中的值；如果不存在，则 `isPresent()` 返回 `false`。它围绕「有没有值」提供了一组方法，例如 {{Jref java.util.Optional#orElse}}（没有值时返回默认值）和 {{Jref java.util.Optional#ifPresent}}（有值时执行一段代码）。

```java
public final class Optional<T>
```

`Optional` 是 `final` 类，构造器全部私有，实例只能通过静态工厂方法创建：确定非空用 {{Jref java.util.Optional#of}}，可能为 `null` 用 {{Jref java.util.Optional#ofNullable}}，明确为空用 {{Jref java.util.Optional#empty}}。容器内只保存非 `null` 的值，「没有值」用内部的 `null` 标记表示，而不是存一个 `null` 值。类型参数 `T` 是所存值的类型。

**这是一个基于值（value-based）的类。** 对 `Optional` 实例使用依赖对象身份的操作（包括引用相等 `==`、`identityHashCode` 或同步）可能产生不可预测的结果，应当避免。判断是否为空请用 `isPresent()` 或 `equals`，不要用 `==` 和 `Optional.empty()` 比较。

常用成员可以按用途分组来看：

| 想做的事 | 成员 | 要点 |
|---|---|---|
| 创建 | {{Jref java.util.Optional#of}}、{{Jref java.util.Optional#ofNullable}}、{{Jref java.util.Optional#empty}} | 确定非空用 `of`，可能为空用 `ofNullable` |
| 判断与取值 | {{Jref java.util.Optional#isPresent}}、{{Jref java.util.Optional#get}} | 空时 `get` 抛 `NoSuchElementException` |
| 有值才执行 | {{Jref java.util.Optional#ifPresent}} | 空时什么也不做 |
| 转换与过滤 | {{Jref java.util.Optional#map}}、{{Jref java.util.Optional#flatMap}}、{{Jref java.util.Optional#filter}} | 链式处理后处理缺失状态 |
| 空时兜底 | {{Jref java.util.Optional#orElse}}、{{Jref java.util.Optional#orElseGet}}、{{Jref java.util.Optional#orElseThrow}} | `orElse` 参数总会求值，`orElseGet` 惰性求值，`orElseThrow` 抛自定义异常 |
| 比较与调试 | {{Jref java.util.Optional#equals}}、{{Jref java.util.Optional#hashCode}}、{{Jref java.util.Optional#toString}} | 两个都为空或值相等即相等；空实例哈希为 `0` |

`Optional` 最常见的用法是作为方法的返回值，提示调用方结果可能缺失并强制其显式处理；在需要返回「要么有值、要么没有」的地方，它比返回 `null` 更不容易被遗忘。

## 示例

**创建、映射、过滤与兜底**

<!-- doctest java/util/Optional/OptionalBasics.java#overview -->
```java
Optional<String> name = Optional.of("小林");
Optional<String> missing = Optional.ofNullable(null);
System.out.println("有值: " + name.isPresent() + ", 空: " + missing.isPresent());
// => 有值: true, 空: false
System.out.println("映射并过滤后: " + name.map(String::length).filter(n -> n > 1).orElse(0));
// => 映射并过滤后: 2
System.out.println("空值兜底: " + missing.map(String::length).orElse(0));
// => 空值兜底: 0
name.ifPresent(v -> System.out.println("收到值: " + v));
// => 收到值: 小林
```
<!-- /doctest -->

{{Members java.util.Optional}}

## 版本兼容性

{{Compat java.util.Optional}}

{{MemberCompat java.util.Optional}}

## 参见

- [`java.util`](../index.md) —— 本包全部类型
- [`OptionalInt`](../OptionalInt/index.md) —— 专用于 `int` 的原始类型版本
- [`OptionalLong`](../OptionalLong/index.md) —— 专用于 `long` 的原始类型版本
- [`OptionalDouble`](../OptionalDouble/index.md) —— 专用于 `double` 的原始类型版本
