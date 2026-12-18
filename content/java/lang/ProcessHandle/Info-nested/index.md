---
title: Info
compat: java.lang.ProcessHandle#Info-nested
---

# Info

**`ProcessHandle.Info`** 是 `ProcessHandle` 里声明的嵌套接口，代表进程信息快照；它的各个访问器在信息可用时返回对应的值。

## 语法

```java
public static interface Info
```

## 描述

`ProcessHandle.Info` 描述进程的属性快照。进程属性随操作系统而异，并非所有实现都提供全部属性；对进程信息的访问还受发起请求进程的操作系统权限限制。访问器的返回类型都是 `Optional<T>`，让调用者能在值可用时显式判断并采取行动。

通过 {{Jref java.lang.ProcessHandle#info}} 获取实例：对任意 `ProcessHandle` 调用 `info()` 都会返回一个非 `null` 的 `Info` 快照，但其中各个属性是否可得由访问器返回的 `Optional` 表示。它提供六个访问器：

| 访问器 | 返回内容 |
|---|---|
| `command()` | 进程可执行文件的路径名 |
| `commandLine()` | 进程命令行 |
| `arguments()` | 进程参数数组 |
| `startInstant()` | 进程启动时间 |
| `totalCpuDuration()` | 进程累计消耗的 CPU 总时间 |
| `user()` | 进程所属用户 |

其中 `commandLine()` 在 `command()` 与 `arguments()` 都返回非空值时，是两者以空格拼接的便捷结果；否则返回依赖平台的最佳努力表示。某些平台上可执行路径和参数可能因系统限制而被截断，可执行路径也可能只包含可执行文件名而不含完整路径；而参数之间是以空白分隔还是空白属于同一参数，是无法判定的。

## 示例

<!-- doctest java/lang/ProcessHandle/ProcessHandleJob059.java#Info -->
```java
ProcessHandle.Info infoOfCurrent = ProcessHandle.current().info();
System.out.println("句柄是 ProcessHandle.Info -> " + (infoOfCurrent instanceof ProcessHandle.Info));
// => 句柄是 ProcessHandle.Info -> true
System.out.println("command 在当前平台可读取 -> " + infoOfCurrent.command().isPresent());
// => command 在当前平台可读取 -> true
System.out.println("startInstant 在当前平台可读取 -> " + infoOfCurrent.startInstant().isPresent());
// => startInstant 在当前平台可读取 -> true
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.ProcessHandle#Info-nested}}

## 参见

- {{Jref java.lang.ProcessHandle#info}} —— 获取某个进程的 `Info` 快照
- {{Jref java.lang.ProcessHandle#pid}} —— 进程 ID
- {{Jref java.lang.ProcessHandle#current}} —— 当前进程的句柄
- [`ProcessHandle`](../index.md) —— 声明该嵌套接口的外部接口
