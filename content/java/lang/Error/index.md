---
title: Error
compat: java.lang.Error
---

# Error

**`Error`** 是 `Throwable` 的一个子类，用来表示严重的问题，合理的应用程序不应尝试捕获；绝大多数这类错误都是异常状况。

```java
public class Error extends Throwable
```

## 描述

javadoc 分两段定义了这个类：

**第一段：什么是 `Error`。** `Error` 是 `Throwable` 的子类，表示严重的问题，合理的应用程序不应尝试去捕获它。多数错误都是反常的状况（abnormal conditions）。`ThreadDeath` 虽然算一种“正常”情况，但同样继承自 `Error`，因为大多数应用也不该去捕获它。

**第二段：编译期视为非受检。** 一个方法在执行期间可能抛出 `Error` 的子类但未捕获时，并不需要在 `throws` 子句里声明它们，因为这些错误是从不应发生的反常状况。也就是说，在编译期的受检异常检查中，`Error` 及其子类被视为非受检异常（unchecked exceptions）。

**和 `Exception` 的分工。** `Error` 与 `Exception` 是 `Throwable` 下的两条平行分支，面向的是完全不同的两类问题：

| 对比 | `Error` | `Exception` |
|---|---|---|
| 表示 | 严重问题、环境或虚拟机层面的故障 | 合理应用可能想捕获的条件 |
| 编译期检查 | 非受检，无需 `throws` 声明 | 非 `RuntimeException` 子类属于受检，需要捕获或声明 |
| 典型例子 | `OutOfMemoryError`、`StackOverflowError`、`AssertionError`、`LinkageError` | `IOException`、`SQLException`、`InterruptedException` |
| 处理方式 | 通常不捕获，让程序终止并检查根因 | 可以捕获、降级或恢复 |

既然 `Error` 是非受检的，Java 语言层面并没有禁止 `catch (Error e)`，也没有禁止在 `throws` 里声明 `Error` 子类；但这样做几乎总是错的：内存耗尽、栈溢出、类链接失败这类状态不是靠一段 `catch` 就能恢复的，吞掉错误反而会掩盖真正的问题。只有在顶层框架、线程池或测试框架里，为了记录日志或防止线程无声死亡，才可能统一兜底捕获 `Throwable` 或 `Error`。

**怎么用。** 自定义异常几乎都应当继承 `Exception`（受检）或 `RuntimeException`（非受检），而不是 `Error`。只有在模拟虚拟机层面的错误、编写测试或实现类加载器等基础设施时，才直接构造 `Error`。

**构造对象。** `Error` 有 5 个构造器：无参、只带消息、同时带消息与原因、只带原因，以及供子类使用的受保护完整构造器（可关闭抑制与栈回溯）；详见 [`Error(...)`](constructors/)。

## 示例

**构造 `Error`，它不是 `Exception`**

<!-- doctest java/lang/Error/ErrorBasics.java#construct -->
```java
Error error = new Error("严重问题");
System.out.println("getMessage() -> " + error.getMessage());
// => getMessage() -> 严重问题
System.out.println("是 Throwable -> " + (error instanceof Throwable));
// => 是 Throwable -> true
Object asObject = error;
System.out.println("是 Exception -> " + (asObject instanceof Exception));
// => 是 Exception -> false
```
<!-- /doctest -->

**非受检：方法无需声明 `throws`**

<!-- doctest java/lang/Error/ErrorBasics.java#unchecked-no-throws -->
```java
try {
    failWithoutThrowsClause();
} catch (Error e) {
    System.out.println("无需 throws 声明 -> " + e.getMessage());
// => 无需 throws 声明 -> 方法没有声明 throws 也能抛出 Error
}
```
<!-- /doctest -->

**`catch (Exception)` 接不住 `Error`**

<!-- doctest java/lang/Error/ErrorBasics.java#catch-exception-misses-error -->
```java
boolean caughtByException = false;
try {
    try {
        throw new Error("严重错误");
    } catch (Exception e) {
        caughtByException = true;
    }
} catch (Error e) {
    System.out.println("catch (Exception) 接得住吗 -> " + caughtByException);
// => catch (Exception) 接得住吗 -> false
    System.out.println("catch (Error) 接住了 -> " + e.getClass().getName());
// => catch (Error) 接住了 -> java.lang.Error
}
```
<!-- /doctest -->

**包装另一个 `Throwable` 作为原因**

<!-- doctest java/lang/Error/ErrorBasics.java#wrapping -->
```java
Error wrapped = new Error(new IllegalStateException("根因"));
System.out.println("消息取自 cause.toString() -> " + wrapped.getMessage());
// => 消息取自 cause.toString() -> java.lang.IllegalStateException: 根因
System.out.println("原因是传入的对象 -> " + (wrapped.getCause() instanceof IllegalStateException));
// => 原因是传入的对象 -> true
```
<!-- /doctest -->

{{Members java.lang.Error}}

## 版本兼容性

{{Compat java.lang.Error}}

{{MemberCompat java.lang.Error}}

## 参见

- [`Error(...)`](constructors/) —— 5 个构造器的用法与参数
- [`Throwable`](../Throwable/index.md) —— 直接父类
- [`Exception`](../Exception/index.md) —— 另一条分支，合理应用可以捕获的条件
- [`RuntimeException`](../RuntimeException/index.md) —— 非受检异常的常见分支
- [`ThreadDeath`](../ThreadDeath/index.md) —— javadoc 特别提到的 `Error` 子类
- [`OutOfMemoryError`](../OutOfMemoryError/index.md) —— 内存耗尽时的错误
- [`StackOverflowError`](../StackOverflowError/index.md) —— 调用栈溢出时的错误
- [`java.lang`](../index.md) —— 本包全部类型
