---
title: MatchException
compat: java.lang.MatchException
---

# MatchException

**`MatchException`** 表示模式匹配过程中出现了意料之外的失败，是非受检异常。

```java
public final class MatchException extends RuntimeException
```

## 描述

`MatchException` 用来表示模式匹配中的意外失败。它可能在两类情况下抛出。

**穷尽性模式匹配却一个分支都没匹配上。** 一个被编译器判定为穷尽的模式匹配语言结构（例如 `switch` 表达式）在运行时遇到一个与所有指定模式都不匹配的值时，会抛出 `MatchException`。这是有意设计的，可能来源于以下几种情况：

- **分别编译造成的不一致。** 模式引用的类型层次在编译之后发生了变化，但模式匹配结构没有重新编译。例如：一个 `sealed` 接口在运行时的允许子类集合与编译时不同；枚举类在运行时的枚举常量集合与编译时不同；或者类型层次在编译期与运行期之间发生了不兼容的变化。
- **`null` 值与涉及密封类的嵌套模式。** 例如接口 `I` 是密封的，允许的子类只有 `A` 和 `B`，记录类 `R` 只有一个类型为 `I` 的组件。记录模式 `R(A a)` 与 `R(B b)` 合起来被视为对类型 `R` 穷尽，但 `new R(null)` 的结果与这两个模式都不匹配。
- **`null` 值与嵌套记录模式。** 记录类 `S` 只有一个类型为 `T` 的组件，而 `T` 是另一个只有一个 `String` 组件的记录类。嵌套记录模式 `R(S(var s))` 被视为对类型 `R` 穷尽，但它不匹配 `new R(null)`；作为对比，`new R(new S(null))` 是能匹配的。

**模式匹配执行过程中抛出了异常。** 模式匹配一个值的过程本身也可能抛出 `MatchException`。例如记录模式可能需要隐式调用访问器方法提取组件值，如果这些访问器方法抛出异常，模式匹配会突然中止并抛出 `MatchException`，原始异常会被设置为它的 cause。不会记录任何被抑制的异常（suppressed exceptions）。

**它是非受检异常。** `MatchException` 是 `final` 类并继承自 `RuntimeException`，不需要在方法签名里声明。绝大多数情况下它反映的是编译期与运行期不一致或数据里出现了未覆盖的 `null`，应在匹配前用 `case null` 显式处理，或者检查类型层次是否需要重新编译。

**构造对象。** 它只有一个构造器 `MatchException(String, Throwable)`，同时接收详细消息与 cause，详见 [`MatchException(...)`](MatchException/index.md)。

## 示例

**记录模式的访问器抛出异常**

<!-- doctest java/lang/MatchException/MatchExceptionBasics.java#accessor-throws -->
```java
BrokenAccessor broken = new BrokenAccessor("x");
try {
    if (broken instanceof BrokenAccessor(String s)) {
        throw new AssertionError("不应匹配到: " + s);
    }
} catch (MatchException e) {
    System.out.println("抛出 -> " + e.getClass().getName());
// => 抛出 -> java.lang.MatchException
    System.out.println("是 RuntimeException -> " + (e instanceof RuntimeException));
// => 是 RuntimeException -> true
    System.out.println("getCause() -> " + e.getCause());
// => getCause() -> java.lang.IllegalStateException: 访问器读取失败
    System.out.println("getCause().getMessage() -> " + e.getCause().getMessage());
// => getCause().getMessage() -> 访问器读取失败
}
```
<!-- /doctest -->

**抛出并捕获**

<!-- doctest java/lang/MatchException/MatchExceptionBasics.java#throw-and-catch -->
```java
try {
    throw new MatchException("模式匹配失败", new IllegalStateException("根因"));
} catch (RuntimeException e) {
    System.out.println("按 RuntimeException 捕获 -> " + e.getClass().getName());
// => 按 RuntimeException 捕获 -> java.lang.MatchException
    System.out.println("getMessage() -> " + e.getMessage());
// => getMessage() -> 模式匹配失败
}
```
<!-- /doctest -->

{{Members java.lang.MatchException}}

## 版本兼容性

{{Compat java.lang.MatchException}}

{{MemberCompat java.lang.MatchException}}

## 参见

- [`java.lang`](../index.md) —— 本包全部类型
- [`RuntimeException`](../RuntimeException/index.md) —— 直接父类
- {{Jref java.lang.Throwable#getCause}} —— 读取匹配失败背后的原始异常
- {{Jref java.lang.Throwable#getMessage}} —— 读取详细消息
- [`MatchException(...)`](MatchException/index.md) —— 唯一的构造器
