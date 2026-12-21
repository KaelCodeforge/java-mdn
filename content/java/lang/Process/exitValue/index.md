---
title: exitValue()
compat: java.lang.Process#exitValue
---

# exitValue()

```java
public abstract int exitValue()
```

## 描述

返回子进程的退出值。

按约定，退出值 `0` 表示正常终止，非 `0` 通常表示异常退出。只能对已经结束的进程调用：如果进程尚未终止，会抛出 `IllegalThreadStateException`。在不确定进程是否结束时，先调用 `waitFor()` 等待其结束，或者先用 `isAlive()` 判断。

## 返回值

返回 `int`：这个 `Process` 对象代表的子进程的退出值；按约定 `0` 表示正常终止。进程尚未终止时不会返回，而是抛出异常。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| 这个 `Process` 对象代表的子进程尚未终止 | `IllegalThreadStateException` |

## 示例

<!-- doctest java/lang/Process/ProcessJob072.java#exitValue -->
```java
Process finished = new ProcessBuilder("/bin/sh", "-c", "exit 7").start();
int code = finished.waitFor();
System.out.println("exit 7 的进程 exitValue=" + code);
// => exit 7 的进程 exitValue=7
Process running = new ProcessBuilder("/bin/sleep", "30").start();
try {
    running.exitValue();
} catch (IllegalThreadStateException ex) {
    System.out.println("进程还在运行就调 exitValue -> " + ex.getClass().getSimpleName());
// => 进程还在运行就调 exitValue -> IllegalThreadStateException
} finally {
    running.destroyForcibly();
    running.waitFor();
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.Process#exitValue}}

## 参见

- {{Jref java.lang.Process#waitFor}}：等待进程结束并直接返回退出值
- {{Jref java.lang.Process#isAlive}}：先判断是否已终止
- {{Jref java.lang.Process#destroy}}：终止正在运行的进程
- [`Process`](../index.md)：这个类型的全部成员
