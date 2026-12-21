---
title: destroy()
compat: java.lang.Process#destroy
---

# destroy()

```java
public abstract void destroy()
```

## 描述

杀死子进程。由这个 `Process` 对象代表的子进程是否被强制终止，取决于具体实现。

这是一个抽象方法，由平台相关的子类实现。通常它向子进程发送终止请求（Unix 上是终止信号），子进程是否响应、是否立即结束都没有保证；如果需要确保进程被迫退出，用 `destroyForcibly()`；需要确认进程已经结束，用 `waitFor()` 或 `isAlive()`。

## 返回值

没有返回值。

## 示例

<!-- doctest java/lang/Process/ProcessJob072.java#destroy -->
```java
Process toDestroy = new ProcessBuilder("/bin/sleep", "30").start();
System.out.println("destroy 前 isAlive: " + toDestroy.isAlive());
// => destroy 前 isAlive: true
toDestroy.destroy();
int destroyExit = toDestroy.waitFor();
System.out.println("destroy 后已结束: " + (!toDestroy.isAlive()));
// => destroy 后已结束: true
System.out.println("被终止的进程退出值非 0: " + (destroyExit != 0));
// => 被终止的进程退出值非 0: true
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.Process#destroy}}

## 参见

- {{Jref java.lang.Process#destroyForcibly}}：强制终止子进程，返回 `Process` 自身
- {{Jref java.lang.Process#isAlive}}：确认进程是否仍在运行
- {{Jref java.lang.Process#waitFor}}：等待进程结束并取得退出值
- [`Process`](../index.md)：这个类型的全部成员
