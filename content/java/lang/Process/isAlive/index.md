---
title: isAlive()
compat: java.lang.Process#isAlive
---

# isAlive()

```java
public boolean isAlive()
```

## 描述

测试这个 `Process` 所代表的子进程是否还活着。

默认实现调用 `exitValue()`：如果它成功返回，说明进程已经终止，返回 `false`；如果抛出 `IllegalThreadStateException`，说明进程尚未终止，返回 `true`。调用 `destroy()` 或 `destroyForcibly()` 之后，子进程可能不会立即终止，短时间内 `isAlive()` 仍可能返回 `true`。

## 返回值

返回 `boolean`：这个 `Process` 对象代表的子进程尚未终止时返回 `true`，已经结束时返回 `false`。

## 示例

<!-- doctest java/lang/Process/ProcessJob072.java#isAlive -->
```java
Process alive = new ProcessBuilder("/bin/sleep", "30").start();
System.out.println("运行中 isAlive: " + alive.isAlive());
// => 运行中 isAlive: true
alive.destroyForcibly();
alive.waitFor();
System.out.println("结束后 isAlive: " + alive.isAlive());
// => 结束后 isAlive: false
Process quick = new ProcessBuilder("/bin/echo", "done").start();
quick.waitFor();
System.out.println("已结束的 echo 进程 isAlive: " + quick.isAlive());
// => 已结束的 echo 进程 isAlive: false
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.Process#isAlive}}

## 参见

- {{Jref java.lang.Process#waitFor}}：等待进程终止
- {{Jref java.lang.Process#exitValue}}：进程终止后取得退出值
- {{Jref java.lang.Process#destroyForcibly}}：强制终止子进程
- [`Process`](../index.md)：这个类型的全部成员
