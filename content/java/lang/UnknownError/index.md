---
title: UnknownError
compat: java.lang.UnknownError
---

# UnknownError

**`UnknownError`** 表示 Java 虚拟机中发生了未知的严重异常，属于 `VirtualMachineError` 分支。

```java
public class UnknownError extends VirtualMachineError
```

## 描述

javadoc 对它的定义很短：当 Java 虚拟机中发生了未知但严重的异常时抛出。所谓“未知”，是指虚拟机遇到了它无法归类为更具体虚拟机错误（例如内存不足、栈溢出、内部错误）的严重状况，只能用这个兜底类型向外报告。

**它属于 `Error` 分支。** 继承链是 `UnknownError` → `VirtualMachineError` → `Error` → `Throwable`，是非受检的错误类型。与 `OutOfMemoryError`、`StackOverflowError`、`InternalError` 同属 `VirtualMachineError` 家族的兄弟类型。应用程序通常不应捕获它后继续执行；如果需要在最外层记录日志、释放资源或清理现场，可以捕获 `VirtualMachineError` 或 `Error`，记录完整堆栈与虚拟机输出后重新抛出。

**排查建议。** 这类错误并不表示业务参数有问题，而是运行环境或虚拟机实现层面出现了未被归类的故障。遇到时保留完整的异常堆栈、虚拟机日志与启动参数，并确认虚拟机版本与本地库等运行环境，而不是针对消息字符串写兜底逻辑。

**构造对象。** 它有两个构造器：无参构造器与指定详细消息的构造器，详见 [`UnknownError(...)`](constructors/)。

## 示例

**手工构造并按 `VirtualMachineError` 捕获**

<!-- doctest java/lang/UnknownError/UnknownErrorBasics.java#manual-throw -->
```java
try {
    throw new UnknownError("虚拟机内部出现未知严重异常");
} catch (VirtualMachineError e) {
    System.out.println("捕获类型 -> " + e.getClass().getName());
// => 捕获类型 -> java.lang.UnknownError
    System.out.println("是 Error -> " + (e instanceof Error));
// => 是 Error -> true
    System.out.println("getMessage() -> " + e.getMessage());
// => getMessage() -> 虚拟机内部出现未知严重异常
}
```
<!-- /doctest -->

**用 `initCause` 补充底层原因**

<!-- doctest java/lang/UnknownError/UnknownErrorBasics.java#wrap-cause -->
```java
IllegalStateException root = new IllegalStateException("底层状态异常");
UnknownError wrapped = new UnknownError("未知错误");
wrapped.initCause(root);
System.out.println("getMessage() -> " + wrapped.getMessage());
// => getMessage() -> 未知错误
System.out.println("getCause() == root -> " + (wrapped.getCause() == root));
// => getCause() == root -> true
```
<!-- /doctest -->

**继承关系**

<!-- doctest java/lang/UnknownError/UnknownErrorBasics.java#hierarchy -->
```java
System.out.println("直接父类 -> " + UnknownError.class.getSuperclass().getName());
// => 直接父类 -> java.lang.VirtualMachineError
System.out.println("祖父类 -> " + UnknownError.class.getSuperclass().getSuperclass().getName());
// => 祖父类 -> java.lang.Error
```
<!-- /doctest -->

{{Members java.lang.UnknownError}}

## 版本兼容性

{{Compat java.lang.UnknownError}}

{{MemberCompat java.lang.UnknownError}}

## 参见

- [`UnknownError(...)`](constructors/) —— 2 个构造器的用法与参数
- [`VirtualMachineError`](../VirtualMachineError/index.md) —— 直接父类
- [`InternalError`](../InternalError/index.md) —— 虚拟机内部错误
- [`OutOfMemoryError`](../OutOfMemoryError/index.md) —— 内存耗尽错误
- [`StackOverflowError`](../StackOverflowError/index.md) —— 栈溢出错误
- [`java.lang`](../index.md) —— 本包全部类型
