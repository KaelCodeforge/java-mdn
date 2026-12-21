---
title: InternalError
compat: java.lang.InternalError
---

# InternalError

**`InternalError`** 表示 Java 虚拟机内部发生了一些意料之外的错误，通常意味着虚拟机实现自身出了问题。

```java
public class InternalError extends VirtualMachineError
```

## 描述

官方 javadoc 的定义是：抛出 `InternalError` 表示 Java 虚拟机中发生了一些意料之外的内部错误。当 Java 虚拟机内部发生了意料之外的错误时抛出 `InternalError`。javadoc 把它归为「虚拟机内部错误」：它不是在正常的程序逻辑中由业务代码触发的，而是虚拟机实现遇到了不应出现的内部状态，例如内部断言失败、虚拟机内部数据结构损坏或实现缺陷。因此它一般只会在虚拟机实现有 bug 或运行环境异常时出现。

**它继承自 `VirtualMachineError`。** 继承链是 `InternalError` → `VirtualMachineError` → `Error` → `Throwable`，属于非受检的 `Error`。虚拟机错误族还包括 `OutOfMemoryError`、`StackOverflowError` 和 `UnknownError` 等。应用程序通常不应捕获 `InternalError` 后继续执行；如果需要记录日志、释放资源或清理现场，可以捕获 `VirtualMachineError` 或 `Error`，记录完整堆栈与虚拟机输出后重新抛出。

**排查建议。** 遇到 `InternalError` 时应保留完整的异常堆栈、虚拟机崩溃日志（如致命错误日志）以及启动参数，确认虚拟机版本与运行环境，并向虚拟机供应商反馈；而不是在业务代码里针对消息字符串做兜底。

**构造对象。** 它有四个构造器：无参、仅详细消息、同时指定消息与 cause、仅指定 cause，详见 [`InternalError(...)`](constructors/)。

## 示例

**手工构造并按父类捕获**

<!-- doctest java/lang/InternalError/InternalErrorBasics.java#manual-throw -->
```java
try {
    throw new InternalError("虚拟机内部断言失败");
} catch (VirtualMachineError e) {
    System.out.println("按 VirtualMachineError 捕获 -> " + e.getClass().getName());
// => 按 VirtualMachineError 捕获 -> java.lang.InternalError
    System.out.println("是 Error -> " + (e instanceof Error));
// => 是 Error -> true
    System.out.println("消息 -> " + e.getMessage());
// => 消息 -> 虚拟机内部断言失败
}
```
<!-- /doctest -->

**继承关系**

<!-- doctest java/lang/InternalError/InternalErrorBasics.java#hierarchy -->
```java
InternalError error = new InternalError();
System.out.println("直接父类 -> " + error.getClass().getSuperclass().getName());
// => 直接父类 -> java.lang.VirtualMachineError
System.out.println("祖父类 -> " + error.getClass().getSuperclass().getSuperclass().getName());
// => 祖父类 -> java.lang.Error
```
<!-- /doctest -->

**包装底层 cause**

<!-- doctest java/lang/InternalError/InternalErrorBasics.java#wrap-cause -->
```java
IllegalStateException cause = new IllegalStateException("底层状态异常");
InternalError wrapped = new InternalError("内部错误", cause);
System.out.println("getCause() == cause -> " + (wrapped.getCause() == cause));
// => getCause() == cause -> true
System.out.println("getMessage() -> " + wrapped.getMessage());
// => getMessage() -> 内部错误
```
<!-- /doctest -->

**按 `Error` 捕获**

<!-- doctest java/lang/InternalError/InternalErrorBasics.java#caught-as-error -->
```java
try {
    throw new InternalError();
} catch (Error e) {
    System.out.println("按 Error 捕获 -> " + e.getClass().getSimpleName());
// => 按 Error 捕获 -> InternalError
    System.out.println("getMessage() -> " + e.getMessage());
// => getMessage() -> null
}
```
<!-- /doctest -->

{{Members java.lang.InternalError}}

## 版本兼容性

{{Compat java.lang.InternalError}}

{{MemberCompat java.lang.InternalError}}

## 参见

- [`java.lang`](../index.md) —— 本包全部类型
- [`VirtualMachineError`](../VirtualMachineError/index.md) —— 直接父类
- [`OutOfMemoryError`](../OutOfMemoryError/index.md) —— 内存不足时的虚拟机错误
- [`StackOverflowError`](../StackOverflowError/index.md) —— 栈溢出时的虚拟机错误
- {{Jref java.lang.Throwable#getCause}} —— 读取根因
