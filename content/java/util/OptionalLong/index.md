---
title: OptionalLong
compat: java.util.OptionalLong
---

# OptionalLong

**`OptionalLong`** 是一个可能含有、也可能不含 `long` 值的容器对象：有值时 `isPresent()` 返回 `true`、`getAsLong()` 返回该值。它把「没有结果」也当作一种正常的返回值来表达，省去用 `-1` 这类魔法值表示缺失。

## 描述

```java
public final class OptionalLong
```

它是 `final` 类、构造器私有，只能通过两个静态工厂创建实例：

| 创建方式 | 结果 | 一句话 |
|---|---|---|
| {{Jref java.util.OptionalLong#of}} | 有值 | 包装一个已经存在的 `long`，`0` 与 `Long.MIN_VALUE` 也算「有值」 |
| {{Jref java.util.OptionalLong#empty}} | 空 | 表示「没有值」 |

围绕「有没有值」提供了一组读取与兜底方法：

| 想做的事 | 成员 | 行为 |
|---|---|---|
| 先问有没有值 | {{Jref java.util.OptionalLong#isPresent}} | 有值返回 `true`，空实例返回 `false` |
| 有值才执行一段代码 | {{Jref java.util.OptionalLong#ifPresent}} | 空实例上什么也不做 |
| 直接取值 | {{Jref java.util.OptionalLong#getAsLong}} | 空实例抛 `NoSuchElementException` |
| 没有值时给默认值 | {{Jref java.util.OptionalLong#orElse}} | 默认值在调用时立即求值 |
| 没有值时再计算默认值 | {{Jref java.util.OptionalLong#orElseGet}} | 只在空实例上调用 supplier |
| 没有值时抛异常 | {{Jref java.util.OptionalLong#orElseThrow}} | 异常由调用方提供，类型可自定义 |

作为值对象，它还重写了 {{Jref java.util.OptionalLong#equals}}、{{Jref java.util.OptionalLong#hashCode}} 与 {{Jref java.util.OptionalLong#toString}}：两个实例相等当且仅当都是 `OptionalLong` 且都没有值，或者都有值且两个 `long` 用 `==` 判为相等（所以持有 `0` 的实例与空实例不相等）；哈希码是所持有值的哈希（`Long.hashCode(value)`），没有值时为 `0`。

`OptionalLong` 是**基于值的类**（value-based class）：不应在它的实例上做身份敏感的操作，包括引用相等比较（`==`）、计算身份哈希码，以及把它当作锁做同步，这些操作的结果可能不可预测。判空请用 `isPresent()`，比较内容请用 `equals`。

它和 `Optional<Long>` 表达的含义相同，但内部直接保存 `long` 原始值，省掉了 `Long` 装箱，适合数值计算或统计这类对开销敏感的场景。相应地，它只提供上面这组与「有没有值、怎么取值」相关的方法，没有 `Optional` 上那些映射、过滤操作。

## 示例

**创建、判断与提取**

<!-- doctest java/util/OptionalLong/OptionalLongOps.java#overview -->
```java
OptionalLong count = OptionalLong.of(42L);
System.out.println("有值: isPresent=" + count.isPresent() + "，getAsLong=" + count.getAsLong());
// => 有值: isPresent=true，getAsLong=42
OptionalLong missing = OptionalLong.empty();
System.out.println("空值: isPresent=" + missing.isPresent() + "，orElse=" + missing.orElse(-1L));
// => 空值: isPresent=false，orElse=-1
final StringBuilder overviewSeen = new StringBuilder();
count.ifPresent(v -> overviewSeen.append(v));
missing.ifPresent(v -> overviewSeen.append("不该执行"));
System.out.println("ifPresent 收到: " + overviewSeen);
// => ifPresent 收到: 42
```
<!-- /doctest -->

## 成员一览

{{Members java.util.OptionalLong}}

## 版本兼容性

{{Compat java.util.OptionalLong}}

{{MemberCompat java.util.OptionalLong}}

## 参见

- [`java.util`](../index.md) —— 本包全部类型
- [`OptionalInt`](../OptionalInt/index.md) —— `int` 版本，省掉 `Integer` 装箱
- [`OptionalDouble`](../OptionalDouble/index.md) —— `double` 版本，省掉 `Double` 装箱
- [`Optional`](../Optional/index.md) —— 泛型对象版本，提供映射、过滤等更多操作
