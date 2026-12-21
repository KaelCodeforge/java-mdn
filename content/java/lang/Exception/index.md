---
title: Exception
compat: java.lang.Exception
---

# Exception

**`Exception`** 及其子类是一类 `Throwable`，表示合理的应用程序可能想要捕获的条件。

```java
public class Exception extends Throwable
```

## 描述

javadoc 对它的定义分两层：

**第一层：什么条件用 `Exception`。** `Exception` 类和它的子类是 `Throwable` 的一种形式，用来表示合理的应用程序可能想要捕获的条件。与 `Error` 表示“不应捕获的严重问题”相对，`Exception` 面向的是调用方可以预期、也应当处理的失败，例如文件不存在、网络中断、参数不合法、类型转换失败。

**第二层：受检异常。** `Exception` 类以及不同时也是 `RuntimeException` 子类的那些子类，是**受检异常**（checked exceptions）。如果这些异常可能由方法或构造器的执行抛出，并传播到方法或构造器的边界之外，就必须在方法或构造器的 `throws` 子句里声明。

`Throwable` 之下的分类关系如下：

| 分支 | 是否受检 | 典型类型 | 何时使用 |
|---|---|---|---|
| `Error` 及其子类 | 非受检 | `OutOfMemoryError`、`LinkageError` | 严重故障，不应捕获 |
| `Exception` 的普通子类 | 受检 | `IOException`、`InterruptedException`、`SQLException` | 调用方必须处理或声明的可恢复条件 |
| `Exception` 下的 `RuntimeException` 分支 | 非受检 | `NullPointerException`、`IllegalArgumentException`、`ClassCastException` | 编程错误或调用方可以预先避免的条件 |

**受检与非受检的区别在编译期。** 方法里 `throw new IOException()` 而不在签名里写 `throws IOException` 会编译失败；调用一个声明了受检异常的方法，必须 `try/catch` 或继续向上声明 `throws`。相反，`RuntimeException` 子类以及 `Error` 子类都不受这个限制，编译器不会强制声明或捕获。`Exception` 本身是受检异常的根，直接构造 `throw new Exception("...")` 同样需要 `catch (Exception e)` 或 `throws Exception`。这一编译期规则见《Java 语言规范》11.2 节「编译期异常检查」（Compile-Time Checking of Exceptions）。

**`Exception` 也常作为顶层捕获类型。** 在 `main` 方法、线程入口或服务边界统一写 `catch (Exception e)` 可以捕获所有受检与非受检异常，但 `Error` 不在其中；如果连 `Error` 也要记录，需要捕获 `Throwable`。

**构造对象。** `Exception` 有 5 个构造器：无参、只带消息、同时带消息与原因、只带原因，以及供子类使用的受保护完整构造器（可关闭抑制与栈回溯）；详见 [`Exception(...)`](constructors/)。自定义受检异常时通常继承它，并提供对应的构造器把 `message` 和 `cause` 传给 `super`。

## 示例

**构造与类型判断**

<!-- doctest java/lang/Exception/ExceptionBasics.java#construct-and-catch -->
```java
Exception e = new Exception("普通异常");
System.out.println("getMessage() -> " + e.getMessage());
// => getMessage() -> 普通异常
System.out.println("是 Throwable -> " + (e instanceof Throwable));
// => 是 Throwable -> true
System.out.println("是 Exception -> " + (e instanceof Exception));
// => 是 Exception -> true
```
<!-- /doctest -->

**受检异常：必须捕获或声明 `throws`**

<!-- doctest java/lang/Exception/ExceptionBasics.java#checked-requires-declaration -->
```java
try {
    checkedMethod();
} catch (Exception ex) {
    System.out.println("必须 catch 或 throws -> " + ex.getMessage());
// => 必须 catch 或 throws -> 受检异常
    System.out.println("类名 -> " + ex.getClass().getName());
// => 类名 -> java.lang.Exception
}
```
<!-- /doctest -->

**`RuntimeException` 子类无需声明 `throws`**

<!-- doctest java/lang/Exception/ExceptionBasics.java#unchecked-subclass -->
```java
try {
    uncheckedMethod();
} catch (Exception ex) {
    System.out.println("RuntimeException 也是 Exception 子类 -> " + (ex instanceof RuntimeException));
// => RuntimeException 也是 Exception 子类 -> true
    System.out.println("方法无需声明 throws -> " + ex.getMessage());
// => 方法无需声明 throws -> 非受检异常
}
```
<!-- /doctest -->

**包装原因：消息不会自动并入 `cause` 的消息**

<!-- doctest java/lang/Exception/ExceptionBasics.java#wrapping-cause -->
```java
IllegalStateException root = new IllegalStateException("根本原因");
Exception wrapped = new Exception("外层信息", root);
System.out.println("getMessage() -> " + wrapped.getMessage());
// => getMessage() -> 外层信息
System.out.println("cause 是传入对象 -> " + (wrapped.getCause() == root));
// => cause 是传入对象 -> true
System.out.println("消息不自动并入 cause 的消息 -> " + !wrapped.getMessage().contains(root.getMessage()));
// => 消息不自动并入 cause 的消息 -> true
```
<!-- /doctest -->

{{Members java.lang.Exception}}

## 版本兼容性

{{Compat java.lang.Exception}}

{{MemberCompat java.lang.Exception}}

## 参见

- [`Exception(...)`](constructors/) —— 5 个构造器的用法与参数
- [`Throwable`](../Throwable/index.md) —— 直接父类
- [`RuntimeException`](../RuntimeException/index.md) —— 非受检异常的分支
- [`Error`](../Error/index.md) —— 另一条分支，合理应用不应捕获
- [`CloneNotSupportedException`](../CloneNotSupportedException/index.md) —— 受检异常的一个直接子类示例
- [`java.lang`](../index.md) —— 本包全部类型
