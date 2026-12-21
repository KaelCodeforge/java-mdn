---
title: AssertionError
compat: java.lang.AssertionError
---

# AssertionError

**`AssertionError`** 表示断言失败，是 `Error` 的子类，通常由 `assert` 语句在断言不成立时抛出。

```java
public class AssertionError extends Error
```

## 描述

当断言失败时抛出 `AssertionError`。它继承自 `Error` 而不是 `Exception`，表示程序内部的不变量或前提条件被破坏，通常不应在业务逻辑里捕获并继续执行。

**`assert` 语句。** Java 的 `assert` 语句在断言条件为 `false` 时抛出 `AssertionError`。如果写了冒号形式的消息，消息会作为 `AssertionError` 的详细消息；如果只写 `assert condition;` 而不带消息，抛出的 `AssertionError` 没有详细消息。注意断言默认是关闭的，只有以 `-ea`（或 `-enableassertions`）启动时才生效；未开启时 `assert` 语句完全不执行。

**单参数构造器与表达式类型。** javadoc 说明，这个类提供的七个单参数 public 构造器（分别接收 `Object`、`boolean`、`char`、`int`、`long`、`float`、`double`）保证下面这种调用：

```java
new AssertionError(expression)
```

无论 `expression` 是什么类型，得到的 `AssertionError` 的详细消息都是该表达式的**字符串转换**（string conversion）结果（字符串转换的定义见《Java 语言规范》15.18.1.1 节）。编译器会根据 `expression` 的静态类型选择最匹配的重载，再把值转换成字符串保存为详细消息。

**传入 `Throwable` 时成为 cause。** `AssertionError(Object detailMessage)` 有一个特殊行为：如果传入的对象是 `Throwable` 的实例，它除了把该对象的 `toString()` 作为详细消息，还会把这个 `Throwable` 设为新错误的 cause，之后可以通过 `getCause()` 取回。

**带 cause 的构造方式。** 如果需要一个同时带详细消息和 cause 的 `AssertionError`，使用 `AssertionError(String, Throwable)`；如果只想包装一个已有的异常或错误，直接传 `Throwable` 给 `AssertionError(Object)` 即可。

**构造对象。** 它有九个构造器：无参、一个 `Object`、一个 `String` 与 `Throwable`，以及 `boolean`、`char`、`int`、`long`、`float`、`double` 六个基本类型单参数构造器，详见 [`AssertionError(...)`](constructors/)。

## 示例

**抛出自定义断言错误**

<!-- doctest java/lang/AssertionError/AssertionErrorBasics.java#throw-and-catch -->
```java
try {
    throw new AssertionError("余额不能为负");
} catch (AssertionError e) {
    System.out.println("捕获 -> " + e.getClass().getName());
// => 捕获 -> java.lang.AssertionError
    System.out.println("getMessage() -> " + e.getMessage());
// => getMessage() -> 余额不能为负
    System.out.println("是 Error -> " + (e instanceof Error));
// => 是 Error -> true
    System.out.println("是 Exception -> " + Exception.class.isInstance(e));
// => 是 Exception -> false
}
```
<!-- /doctest -->

**基本类型表达式转换为消息**

<!-- doctest java/lang/AssertionError/AssertionErrorBasics.java#primitive-message -->
```java
try {
    throw new AssertionError(42);
} catch (AssertionError e) {
    System.out.println("new AssertionError(42).getMessage() -> " + e.getMessage());
// => new AssertionError(42).getMessage() -> 42
}
```
<!-- /doctest -->

**传入 `Throwable` 作为对象参数**

<!-- doctest java/lang/AssertionError/AssertionErrorBasics.java#throwable-becomes-cause -->
```java
IllegalStateException root = new IllegalStateException("底层状态错误");
AssertionError wrapped = new AssertionError((Object) root);
System.out.println("getMessage() -> " + wrapped.getMessage());
// => getMessage() -> java.lang.IllegalStateException: 底层状态错误
System.out.println("getCause() == root -> " + (wrapped.getCause() == root));
// => getCause() == root -> true
```
<!-- /doctest -->

{{Members java.lang.AssertionError}}

## 版本兼容性

{{Compat java.lang.AssertionError}}

{{MemberCompat java.lang.AssertionError}}

## 参见

- [`java.lang`](../index.md) —— 本包全部类型
- [`Error`](../Error/index.md) —— 直接父类
- [`Throwable`](../Throwable/index.md) —— 异常的公共基类
- {{Jref java.lang.Throwable#getMessage}} —— 读取详细消息
- {{Jref java.lang.Throwable#getCause}} —— 读取根因
