---
title: OutOfMemoryError
compat: java.lang.OutOfMemoryError
---

# OutOfMemoryError

**`OutOfMemoryError`** 表示 Java 虚拟机因为没有足够内存、且垃圾回收器也无法再腾出内存而无法分配对象时抛出的错误，属于 `Error` 而不是 `Exception`。

```java
public class OutOfMemoryError extends VirtualMachineError
```

## 描述

当 Java 虚拟机无法分配一个对象，原因是内存已经耗尽，并且垃圾回收器也无法提供更多可用内存时，抛出 `OutOfMemoryError`。

javadoc 还特别说明：虚拟机可以像「抑制被禁用」并且／或者「栈轨迹不可写」那样构造 `OutOfMemoryError` 对象。也就是说，由虚拟机在运行时实际抛出的实例，可能没有可用的栈轨迹，或者不支持 suppressed 异常；诊断时不要假设栈轨迹一定存在，记录日志时应做好兜底。

**继承关系。** `OutOfMemoryError` 继承自 `VirtualMachineError`，后者继承自 `Error`。因此：

| 判断 | 结果 |
|---|---|
| `oom instanceof OutOfMemoryError` | `true` |
| `oom instanceof VirtualMachineError` | `true` |
| `oom instanceof Error` | `true` |
| `oom instanceof Exception` | `false` |

它和 `Exception` 是 `Throwable` 下的两条分支：`OutOfMemoryError` 属于虚拟机层面的严重故障，按惯例**不应捕获后继续运行**，因为此时内存已经耗尽，继续分配对象很可能再次失败。

**常见触发场景。** 运行时抛出的消息通常能提示是哪一块内存不足：

| 典型消息 | 大致原因 |
|---|---|
| `Java heap space` | 堆内存不足：对象太多或单个对象太大、存在内存泄漏 |
| `GC overhead limit exceeded` | 垃圾回收花了大量时间却回收得很少 |
| `Metaspace` | 元空间不足：加载的类过多 |
| `Direct buffer memory` | 直接缓冲区（堆外内存）耗尽 |
| `unable to create native thread` | 操作系统无法再创建线程 |

**怎么处理。** 一般只在最外层（如 `main`、线程的未捕获异常处理器或进程入口）捕获 `Throwable` 或 `OutOfMemoryError` 做日志记录与优雅收尾，然后让进程退出；也可以在已经预先分配了应急缓冲区的场景下释放缓冲区、打印诊断信息后再重新抛出。根本解决要靠减少对象分配、修复内存泄漏，或由运维调整堆大小等内存参数。

**构造对象。** 它有两个构造器：无参构造器和 `OutOfMemoryError(String)`，详见 [`OutOfMemoryError(...)`](constructors/)。手动构造对象主要用于测试或模拟错误。

## 示例

**构造与分层类型判断**

<!-- doctest java/lang/OutOfMemoryError/OutOfMemoryErrorBasics.java#construct-and-throw -->
```java
OutOfMemoryError oom = new OutOfMemoryError("模拟堆内存耗尽");
System.out.println("getMessage() -> " + oom.getMessage());
// => getMessage() -> 模拟堆内存耗尽
System.out.println("getCause()   -> " + oom.getCause());
// => getCause()   -> null
System.out.println("toString()   -> " + oom);
// => toString()   -> java.lang.OutOfMemoryError: 模拟堆内存耗尽
```
<!-- /doctest -->

<!-- doctest java/lang/OutOfMemoryError/OutOfMemoryErrorBasics.java#type-hierarchy -->
```java
OutOfMemoryError direct = new OutOfMemoryError();
System.out.println("是 VirtualMachineError -> " + (direct instanceof VirtualMachineError));
// => 是 VirtualMachineError -> true
System.out.println("是 Error             -> " + (direct instanceof Error));
// => 是 Error             -> true
System.out.println("是 Throwable         -> " + (direct instanceof Throwable));
// => 是 Throwable         -> true
System.out.println("是 Exception         -> " + ((Object) direct instanceof Exception));
// => 是 Exception         -> false
```
<!-- /doctest -->

**按具体错误或父类捕获**

<!-- doctest java/lang/OutOfMemoryError/OutOfMemoryErrorBasics.java#catch-error -->
```java
try {
    throw new OutOfMemoryError("堆空间不足");
} catch (OutOfMemoryError e) {
    System.out.println("按 OutOfMemoryError 捕获 -> " + e.getMessage());
// => 按 OutOfMemoryError 捕获 -> 堆空间不足
}
```
<!-- /doctest -->

<!-- doctest java/lang/OutOfMemoryError/OutOfMemoryErrorBasics.java#catch-virtual-machine-error -->
```java
try {
    throw new OutOfMemoryError("虚拟机内部错误");
} catch (VirtualMachineError e) {
    System.out.println("按 VirtualMachineError 捕获 -> " + e.getClass().getName());
// => 按 VirtualMachineError 捕获 -> java.lang.OutOfMemoryError
    System.out.println("消息 -> " + e.getMessage());
// => 消息 -> 虚拟机内部错误
}
```
<!-- /doctest -->

**手工构造的实例可以有栈轨迹**

<!-- doctest java/lang/OutOfMemoryError/OutOfMemoryErrorBasics.java#manual-stack-trace -->
```java
OutOfMemoryError manual = new OutOfMemoryError("手工构造");
System.out.println("手工构造的栈轨迹非空 -> " + (manual.getStackTrace().length > 0));
// => 手工构造的栈轨迹非空 -> true
manual.setStackTrace(new StackTraceElement[0]);
System.out.println("清空后栈轨迹长度 -> " + manual.getStackTrace().length);
// => 清空后栈轨迹长度 -> 0
```
<!-- /doctest -->

{{Members java.lang.OutOfMemoryError}}

## 版本兼容性

{{Compat java.lang.OutOfMemoryError}}

{{MemberCompat java.lang.OutOfMemoryError}}

## 参见

- [`OutOfMemoryError(...)`](constructors/) —— 2 个构造器的用法与参数
- [`VirtualMachineError`](../VirtualMachineError/index.md) —— 直接父类
- [`StackOverflowError`](../StackOverflowError/index.md) —— 另一个常见的虚拟机错误
- [`Error`](../Error/index.md) —— `Error` 分支的根类型
- [`RuntimeException`](../RuntimeException/index.md) —— 非受检异常的另一个分支
- [`java.lang`](../index.md) —— 本包全部类型
