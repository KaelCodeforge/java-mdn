---
title: Process
compat: java.lang.Process
---

# Process

**`Process`** 是外部本机进程的句柄：`ProcessBuilder.start()` 和 `Runtime.exec` 创建本机进程后返回它的一个子类实例，程序通过它向子进程写输入、读输出、等待结束、检查退出状态以及销毁进程。

## 描述

`ProcessBuilder.start()` 与 `Runtime.exec` 方法会创建一个本机进程，并返回 `Process` 的一个子类实例，用来控制这个进程并获取它的信息。`Process` 类提供以下能力：向进程写入输入、从进程读取输出、等待进程完成、检查进程的退出状态，以及销毁（杀死）进程。

创建进程的方法在某些本机平台上的特殊进程上可能表现不佳，例如本机窗口进程、守护进程、Windows 上的 Win16/DOS 进程或 shell 脚本。

默认情况下，创建出来的子进程没有自己的终端或控制台。它的所有标准 I/O（即 stdin、stdout、stderr）操作都会被重定向到父进程，父进程可以通过 `getOutputStream()`、`getInputStream()`、`getErrorStream()` 返回的流访问它们。父进程用这些流向子进程提供输入，并从子进程获取输出。由于某些本机平台为标准输入流和输出流提供的缓冲区大小有限，如果没有及时写入子进程的输入流或读取子进程的输出流，子进程可能会阻塞，甚至死锁。

需要时，也可以用 `ProcessBuilder` 类的方法重定向子进程的 I/O（例如把输出写到文件，或者丢弃某一端）。

当不再有指向某个 `Process` 对象的引用时，子进程不会被杀死，而是继续异步执行。

`Process` 对象所代表的进程并不要求相对拥有这个 `Process` 对象的 Java 进程异步或并发执行。

创建进程更推荐使用 `ProcessBuilder.start()`。

## 语法

```java
public abstract class Process
```

## 成员一览

| 用途 | 成员 | 说明 |
|---|---|---|
| 构造 | [`Process(...)`](Process/index.md) | 抽象类的无参默认构造器，只能由子类调用 |
| 标准输入 | {{Jref java.lang.Process#getOutputStream}} | 写入子进程标准输入的输出流 |
| 标准输出 | {{Jref java.lang.Process#getInputStream}} | 读取子进程标准输出的输入流 |
| 标准错误 | {{Jref java.lang.Process#getErrorStream}} | 读取子进程标准错误的输入流 |
| 等待结束 | {{Jref java.lang.Process#waitFor}} | 无参阻塞等待并返回退出值，或带超时返回是否已退出 |
| 退出值与存活 | {{Jref java.lang.Process#exitValue}}、{{Jref java.lang.Process#isAlive}} | 已终止进程的退出值；判断进程是否还在运行 |
| 销毁进程 | {{Jref java.lang.Process#destroy}}、{{Jref java.lang.Process#destroyForcibly}} | 请求终止；强制终止并返回自身 |

## 示例

**启动进程并读取输出**

<!-- doctest java/lang/Process/ProcessJob072.java#class-overview -->
```java
Process overview = new ProcessBuilder("/bin/sh", "-c", "echo hello-from-child").start();
System.out.println("start() 返回的是 Process 的子类实例: " + (overview instanceof Process));
// => start() 返回的是 Process 的子类实例: true
System.out.println("echo 子进程的输出: " + readAllLines(overview));
// => echo 子进程的输出: hello-from-child
int overviewExit = overview.waitFor();
System.out.println("退出值 0 表示正常结束: " + (overviewExit == 0));
// => 退出值 0 表示正常结束: true
```
<!-- /doctest -->

`ProcessBuilder.start()` 返回 `Process` 实例，子进程的标准输出通过 `getInputStream()` 读出，`waitFor()` 等待它结束并给出退出值。

**三个流的方向**

子进程的视角与父进程相反，需要特别记住哪一端读、哪一端写：

| 父进程调用的方法 | 对应子进程的 | 父进程的操作 |
|---|---|---|
| `getOutputStream()` | 标准输入 stdin | 写 |
| `getInputStream()` | 标准输出 stdout | 读 |
| `getErrorStream()` | 标准错误 stderr | 读 |

{{Members java.lang.Process}}

## 版本兼容性

{{Compat java.lang.Process}}

{{MemberCompat java.lang.Process}}

## 参见

- [`java.lang`](../index.md)：本包全部类型
- [`ProcessBuilder`](../ProcessBuilder/index.md)：配置并启动子进程的推荐方式，可重定向输入输出、合并标准错误
- [`ProcessHandle`](../ProcessHandle/index.md)：进程的标识与生命周期信息，可查看本机其它进程
- [`Runtime`](../Runtime/index.md)：`Runtime.exec` 的另一种启动进程入口
