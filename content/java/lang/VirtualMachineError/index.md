---
title: VirtualMachineError
compat: java.lang.VirtualMachineError
---

# VirtualMachineError

**`VirtualMachineError`** 是 Java 虚拟机本身损坏或耗尽继续运行所需资源时抛出的错误的抽象父类。

```java
public abstract class VirtualMachineError extends Error
```

## 描述

javadoc 的说明是：用来表示 Java 虚拟机已经损坏，或者已经耗尽继续运行所必需的资源。

它是一个抽象类，不能被直接实例化；虚拟机会在自身出现严重问题时抛出它的具体子类。直接子类包括：

| 子类 | 含义 |
|---|---|
| `OutOfMemoryError` | 虚拟机无法分配对象，因为内存已经耗尽，且垃圾回收也无法腾出空间 |
| `StackOverflowError` | 线程的调用栈深度超过限制，通常由没有终止条件的递归引起 |
| `InternalError` | 虚拟机内部出现意外错误，例如内部数据结构不一致 |
| `UnknownError` | 虚拟机出现了未知的严重错误 |

**为什么单独抽象出来。** 把这几类错误归到同一个父类下，调用方需要区分「虚拟机级故障」和普通业务异常时，可以按 `VirtualMachineError` 统一识别；也方便自定义的虚拟机级错误继承它，与 `OutOfMemoryError` 等保持同一分支。

**非受检，且通常无法在进程内恢复。** 它继承自 `Error`，属于 `Throwable` 的 `Error` 分支，不需要在方法签名里声明 `throws`，`catch (Exception e)` 接不住它。虚拟机损坏或资源耗尽时，应用程序通常无法可靠地继续执行；`catch (VirtualMachineError e)` 一般只用于记录日志、释放关键资源或让进程有序退出，而不是吞掉异常继续跑。若是可预期的业务失败，应使用受检异常或 `RuntimeException` 体系。

**构造对象。** 它虽然有公开构造器，但因为类是抽象的，只能由子类（包括匿名子类）调用。四个构造器详见 [`VirtualMachineError(...)`](constructors/)。

## 示例

**抽象父类：只能通过子类创建实例**

<!-- doctest java/lang/VirtualMachineError/VirtualMachineErrorJob106.java#abstract-parent -->
```java
VirtualMachineError vmError = new SimulatedVmFailure("模拟虚拟机故障");
System.out.println("父类 -> " + vmError.getClass().getSuperclass().getName());
// => 父类 -> java.lang.VirtualMachineError
System.out.println("更上层 -> " + vmError.getClass().getSuperclass().getSuperclass().getName());
// => 更上层 -> java.lang.Error
System.out.println("是 Error -> " + (vmError instanceof Error));
// => 是 Error -> true
Object asObject = vmError;
System.out.println("是 Exception -> " + (asObject instanceof Exception));
// => 是 Exception -> false
```
<!-- /doctest -->

**常见子类都继承自它**

<!-- doctest java/lang/VirtualMachineError/VirtualMachineErrorJob106.java#known-subclasses -->
```java
System.out.println("OutOfMemoryError -> "
        + (new OutOfMemoryError("heap") instanceof VirtualMachineError));
// => OutOfMemoryError -> true
System.out.println("StackOverflowError -> "
        + (new StackOverflowError("stack") instanceof VirtualMachineError));
// => StackOverflowError -> true
System.out.println("InternalError -> "
        + (new InternalError("internal") instanceof VirtualMachineError));
// => InternalError -> true
System.out.println("UnknownError -> "
        + (new UnknownError("unknown") instanceof VirtualMachineError));
// => UnknownError -> true
```
<!-- /doctest -->

**自定义子类并按父类捕获**

<!-- doctest java/lang/VirtualMachineError/VirtualMachineErrorJob106.java#throw-and-catch -->
```java
try {
    throw new SimulatedVmFailure("虚拟机资源耗尽", new OutOfMemoryError("no memory"));
} catch (VirtualMachineError e) {
    System.out.println("按 VirtualMachineError 捕获 -> " + e.getClass().getName());
// => 按 VirtualMachineError 捕获 -> VirtualMachineErrorJob106$SimulatedVmFailure
    System.out.println("消息 -> " + e.getMessage());
// => 消息 -> 虚拟机资源耗尽
    System.out.println("cause -> " + e.getCause().getClass().getName());
// => cause -> java.lang.OutOfMemoryError
}
```
<!-- /doctest -->

{{Members java.lang.VirtualMachineError}}

## 版本兼容性

{{Compat java.lang.VirtualMachineError}}

{{MemberCompat java.lang.VirtualMachineError}}

## 参见

- [`VirtualMachineError(...)`](constructors/) —— 四个构造器的用法与参数
- [`Error`](../Error/index.md) —— 直接父类
- [`OutOfMemoryError`](../OutOfMemoryError/index.md) —— 内存耗尽时抛出
- [`StackOverflowError`](../StackOverflowError/index.md) —— 调用栈溢出时抛出
- [`InternalError`](../InternalError/index.md) —— 虚拟机内部错误
- [`java.lang`](../index.md) —— 本包全部类型
