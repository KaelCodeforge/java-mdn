---
title: getInputStream()
compat: java.lang.Process#getInputStream
---

# getInputStream()

```java
public abstract InputStream getInputStream()
```

## 描述

返回连接到子进程标准输出（stdout）的输入流，从流中读取子进程写到标准输出的数据。

如果子进程的标准输出已经被 `ProcessBuilder.redirectOutput(Redirect)` 重定向，本方法返回一个空输入流（读取时直接到达末尾）。否则，如果子进程的标准错误已经通过 `ProcessBuilder.redirectErrorStream(true)` 重定向，那么本方法返回的输入流会同时收到合并在一起的标准输出与标准错误。实现说明：返回的输入流最好做缓冲包装。父进程应当及时读取，避免子进程因管道缓冲区写满而阻塞。

## 返回值

返回 `InputStream`：连接子进程标准输出的输入流；标准输出被重定向时返回空的输入流，标准错误被合并时同时包含错误输出。

## 示例

<!-- doctest java/lang/Process/ProcessJob072.java#getInputStream -->
```java
Process echoing = new ProcessBuilder("/bin/sh", "-c", "echo first; echo second").start();
System.out.println("子进程标准输出: " + readAllLines(echoing));
// => 子进程标准输出: first | second
System.out.println("exitValue=" + echoing.waitFor());
// => exitValue=0
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.Process#getInputStream}}

## 参见

- {{Jref java.lang.Process#getErrorStream}}：读取子进程的标准错误
- {{Jref java.lang.Process#getOutputStream}}：向子进程的标准输入写入
- {{Jref java.lang.Process#waitFor}}：读取输出后等待进程结束
- [`Process`](../index.md)：这个类型的全部成员
