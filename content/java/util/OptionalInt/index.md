---
title: OptionalInt
compat: java.util.OptionalInt
---

# OptionalInt

**`OptionalInt`** 是一个可能含有、也可能不含 `int` 值的容器对象：有值时 `isPresent()` 返回 `true`、`getAsInt()` 返回该值。它把「没有结果」也当作一种正常的返回值来表达，省去用 `-1` 这类魔法值表示缺失。

## 描述

一个可能包含、也可能不包含 `int` 值的容器对象。如果值存在，`isPresent()` 返回 `true`，`getAsInt()` 返回该值。

```java
public final class OptionalInt
```

它是 `final` 类、构造器私有，只能通过两个静态工厂创建实例：

| 创建方式 | 结果 | 一句话 |
|---|---|---|
| {{Jref java.util.OptionalInt#of}} | 有值 | 包装一个已经存在的 `int`，`0` 也算「有值」 |
| {{Jref java.util.OptionalInt#empty}} | 空 | 表示「没有值」 |

围绕「有没有值」提供了一组读取与兜底方法：

| 想做的事 | 成员 | 行为 |
|---|---|---|
| 先问有没有值 | {{Jref java.util.OptionalInt#isPresent}} | 有值返回 `true`，空实例返回 `false` |
| 有值才执行一段代码 | {{Jref java.util.OptionalInt#ifPresent}} | 空实例上什么也不做 |
| 直接取值 | {{Jref java.util.OptionalInt#getAsInt}} | 空实例抛 `NoSuchElementException` |
| 没有值时给默认值 | {{Jref java.util.OptionalInt#orElse}} | 默认值在调用时立即求值 |
| 没有值时再计算默认值 | {{Jref java.util.OptionalInt#orElseGet}} | 只在空实例上调用 supplier |
| 没有值时抛异常 | {{Jref java.util.OptionalInt#orElseThrow}} | 异常由调用方提供，类型可自定义 |

作为值对象，它还重写了 {{Jref java.util.OptionalInt#equals}}、{{Jref java.util.OptionalInt#hashCode}} 与 {{Jref java.util.OptionalInt#toString}}：两个实例相等当且仅当都是 `OptionalInt` 且都没有值，或者都有值且两个 `int` 用 `==` 判为相等（所以持有 `0` 的实例与空实例不相等）；哈希码是所持有值的哈希，没有值时为 `0`。

`OptionalInt` 是**基于值的类**（value-based class）：不应在它的实例上做身份敏感的操作，包括引用相等比较（`==`）、计算身份哈希码，以及把它当作锁做同步，这些操作的结果可能不可预测。判空请用 `isPresent()`，比较内容请用 `equals`。

它和 `Optional<Integer>` 表达的含义相同，但内部直接保存 `int` 原始值，省掉了 `Integer` 装箱，适合数值计算或统计这类对开销敏感的场景。相应地，它只提供上面这组与「有没有值、怎么取值」相关的方法，没有 `Optional` 上那些映射、过滤操作。

## 示例

**创建、判断与提取**

<!-- doctest java/util/OptionalInt/OptionalIntOps.java#overview -->
```java
OptionalInt port = OptionalInt.of(8080);
System.out.println("有值: isPresent=" + port.isPresent() + "，getAsInt=" + port.getAsInt());
// => 有值: isPresent=true，getAsInt=8080
OptionalInt missing = OptionalInt.empty();
System.out.println("空值: isPresent=" + missing.isPresent() + "，orElse=" + missing.orElse(-1));
// => 空值: isPresent=false，orElse=-1
final StringBuilder overviewSeen = new StringBuilder();
port.ifPresent(v -> overviewSeen.append(v));
missing.ifPresent(v -> overviewSeen.append("不该执行"));
System.out.println("ifPresent 收到: " + overviewSeen);
// => ifPresent 收到: 8080
```
<!-- /doctest -->

## 成员一览

{{Members java.util.OptionalInt}}

## 版本兼容性

{{Compat java.util.OptionalInt}}

{{MemberCompat java.util.OptionalInt}}

## 参见

- [`java.util`](../index.md) —— 本包全部类型
- [`OptionalDouble`](../OptionalDouble/index.md) —— `double` 版本，省掉 `Double` 装箱
- [`Optional`](../Optional/index.md) —— 泛型对象版本，提供映射、过滤等更多操作
