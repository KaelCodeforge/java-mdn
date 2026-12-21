---
title: getOutputStream()
compat: java.lang.Process#getOutputStream
---

# getOutputStream()

```java
public abstract OutputStream getOutputStream()
```

## 描述

返回连接到子进程标准输入（stdin）的输出流，往这个流写入的内容会通过管道送入子进程的标准输入。

如果子进程的标准输入已经用 `ProcessBuilder.redirectInput(Redirect)` 重定向，那么本方法会返回一个空输出流（`null` 输出流，写入的内容被丢弃）。实现说明：返回的输出流最好做缓冲包装。写完输入后记得刷新并关闭，否则子进程可能一直等待输入。

## 返回值

返回 `OutputStream`：连接子进程标准输入的输出流；标准输入被重定向时返回空的输出流。

## 示例

<!-- doctest java/lang/Process/ProcessJob072.java#getOutputStream -->
```java
Process cat = new ProcessBuilder("/bin/sh", "-c", "cat").start();
OutputStream stdin = cat.getOutputStream();
PrintWriter writer = new PrintWriter(new OutputStreamWriter(stdin, "UTF-8"), true);
writer.println("ping-1");
writer.println("ping-2");
writer.close();
System.out.println("写入子进程标准输入后读回: " + readAllLines(cat));
// => 写入子进程标准输入后读回: ping-1 | ping-2
System.out.println("exitValue=" + cat.waitFor());
// => exitValue=0
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.Process#getOutputStream}}

## 参见

- {{Jref java.lang.Process#getInputStream}}：读取子进程的标准输出
- {{Jref java.lang.Process#getErrorStream}}：读取子进程的标准错误
- {{Jref java.lang.Process#waitFor}}：写完输入后等待进程结束
- [`Process`](../index.md)：这个类型的全部成员
