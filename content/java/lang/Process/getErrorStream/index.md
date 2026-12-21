---
title: getErrorStream()
compat: java.lang.Process#getErrorStream
---

# getErrorStream()

```java
public abstract InputStream getErrorStream()
```

## 描述

返回连接到子进程标准错误输出（stderr）的输入流，从流中能读到子进程写入错误输出的数据。

如果子进程的标准错误已经被 `ProcessBuilder.redirectError(Redirect)` 重定向，或者用 `ProcessBuilder.redirectErrorStream(true)` 合并进了标准输出，那么本方法返回一个空输入流（读取时直接到达末尾）。实现说明：返回的输入流最好做缓冲包装。父进程应当及时读取这个流，否则管道缓冲区写满后子进程可能阻塞。

## 返回值

返回 `InputStream`：连接子进程标准错误输出的输入流；错误输出被重定向或合并到标准输出时，返回空的输入流（`null` 输入流，读到的内容为空）。

## 示例

<!-- doctest java/lang/Process/ProcessJob072.java#getErrorStream -->
```java
Process withError = new ProcessBuilder("/bin/sh", "-c", "echo oops-from-stderr >&2; exit 1").start();
BufferedReader errReader = new BufferedReader(new InputStreamReader(withError.getErrorStream(), "UTF-8"));
System.out.println("错误流读到: " + errReader.readLine());
// => 错误流读到: oops-from-stderr
errReader.close();
System.out.println("标准输出为空: [" + readAllLines(withError) + "]");
// => 标准输出为空: []
System.out.println("exitValue=" + withError.waitFor());
// => exitValue=1
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.Process#getErrorStream}}

## 参见

- {{Jref java.lang.Process#getInputStream}}：读取子进程的标准输出
- {{Jref java.lang.Process#getOutputStream}}：向子进程的标准输入写入
- {{Jref java.lang.Process#waitFor}}：读取输出后等待进程结束
- [`Process`](../index.md)：这个类型的全部成员
