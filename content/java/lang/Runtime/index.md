---
title: Runtime
compat: java.lang.Runtime
---

# Runtime

**`Runtime`** 是当前 Java 应用运行环境的唯一句柄：通过它可以与管理内存、执行外部命令、注册关闭钩子、加载本地库和终止虚拟机。

## 描述

每个 Java 应用都有唯一一个 `Runtime` 实例，用来与运行环境交互。`Runtime` 的构造器是私有的，应用不能自己创建它的实例，只能通过静态方法 {{Jref java.lang.Runtime#getRuntime}} 获取当前运行时对象；绝大多数方法都是实例方法，必须通过这个对象调用。

```java
public class Runtime
```

### 内存与垃圾回收

{{Jref java.lang.Runtime#freeMemory}}、{{Jref java.lang.Runtime#totalMemory}} 和 {{Jref java.lang.Runtime#maxMemory}} 分别返回当前空闲内存、已申请的总内存和虚拟机将尝试使用的最大内存，单位都是字节；需要时可偶尔轮询并据此调整资源使用。{{Jref java.lang.Runtime#gc}} 建议虚拟机执行垃圾回收，{{Jref java.lang.Runtime#runFinalization}} 建议运行等待中的终结方法；二者都只是「建议」，后台线程平时也会自动完成这些工作。{{Jref java.lang.Runtime#availableProcessors}} 返回可用的处理器数量，至少为 1，可用来决定并行度。

### 执行外部命令

{{Jref java.lang.Runtime#exec}} 有 6 个重载，在单独的进程中执行系统命令，返回一个 `Process` 对象来管理子进程。命令既可以写成整条字符串，也可以写成数组；还可以指定环境变量数组和工作目录。需要修改环境后启动进程时，官方更推荐使用 `ProcessBuilder.start()`。子进程输出通过 `Process` 的流读取，启动失败（程序不存在、工作目录不存在等）会抛出 `IOException` 的子类。

### 关闭钩子与终止虚拟机

{{Jref java.lang.Runtime#addShutdownHook}} 注册一个已初始化但未启动的线程作为关闭钩子，{{Jref java.lang.Runtime#removeShutdownHook}} 注销它。JVM 在关闭序列的第一阶段并发启动所有已注册的钩子，第二阶段运行未执行的终结方法（若启用），最后停机。{{Jref java.lang.Runtime#exit}} 通过启动这个关闭序列来终止虚拟机，永不正常返回；{{Jref java.lang.Runtime#halt}} 则强行终止虚拟机，**不启动钩子、不运行 finalizer**，必须慎用。{{Jref java.lang.Runtime#runFinalizersOnExit}} 是为兼容保留的废弃方法，调用总是抛出 UnsupportedOperationException。`exit`、`halt`、`load` 等操作都会受安全管理器检查，被拒绝时抛出 `SecurityException`。

### 加载本地库

{{Jref java.lang.Runtime#load}} 按绝对路径加载本地库，{{Jref java.lang.Runtime#loadLibrary}} 按库名从系统库位置加载；路径不合法或库无法映射时抛出 `UnsatisfiedLinkError`。它们分别等价于 `System.load` 和 `System.loadLibrary`。

### 调试与已废弃的本地化方法

{{Jref java.lang.Runtime#traceInstructions}} 与 {{Jref java.lang.Runtime#traceMethodCalls}} 是虚拟机调试用的追踪开关，具体实现可能忽略它们。{{Jref java.lang.Runtime#getLocalizedInputStream}} 与 {{Jref java.lang.Runtime#getLocalizedOutputStream}} 已废弃，当前实现直接返回传入的流，转换字符编码应改用 `InputStreamReader` / `OutputStreamWriter` 等字符流类。

### 一个简短示例

<!-- doctest java/lang/Runtime/RuntimeJob056.java#class-overview -->
```java
Runtime runtime = Runtime.getRuntime();
System.out.println("getRuntime() 每次返回同一个实例 -> " + (runtime == Runtime.getRuntime()));
// => getRuntime() 每次返回同一个实例 -> true
System.out.println("运行时类型 -> " + runtime.getClass().getName());
// => 运行时类型 -> java.lang.Runtime
System.out.println("availableProcessors() >= 1 -> " + (runtime.availableProcessors() >= 1));
// => availableProcessors() >= 1 -> true
System.out.println("freeMemory() 非负 -> " + (runtime.freeMemory() >= 0));
// => freeMemory() 非负 -> true
System.out.println("totalMemory() 为正 -> " + (runtime.totalMemory() > 0));
// => totalMemory() 为正 -> true
System.out.println("maxMemory() >= totalMemory() -> " + (runtime.maxMemory() >= runtime.totalMemory()));
// => maxMemory() >= totalMemory() -> true
```
<!-- /doctest -->

{{Members java.lang.Runtime}}

## 版本兼容性

{{Compat java.lang.Runtime}}

{{MemberCompat java.lang.Runtime}}

## 参见

- [`java.lang`](../index.md)：本包全部类型
- [`System`](../System/index.md)：`exit`、`gc`、`load` 等方法的便捷入口
- [`ProcessBuilder`](../ProcessBuilder/index.md)：启动子进程的推荐方式
- [`SecurityManager`](../SecurityManager/index.md)：`exit`、`exec`、`load` 背后的权限检查
