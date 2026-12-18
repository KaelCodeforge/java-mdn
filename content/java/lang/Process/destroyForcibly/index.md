---
title: destroyForcibly()
compat: java.lang.Process#destroyForcibly
---

# destroyForcibly()

```java
public Process destroyForcibly()
```

## 描述

杀死子进程。这个 `Process` 对象代表的子进程会被强制终止。

默认实现只是调用 `destroy()`，因此不一定能强制终止进程；`Process` 的具体实现被强烈建议以符合要求的方式重写这个方法。对 `ProcessBuilder.start()` 与 `Runtime.exec` 返回的 `Process` 对象调用本方法，会强制终止子进程。

注意：子进程可能不会立即终止，也就是说调用 `destroyForcibly()` 之后的一小段时间里 `isAlive()` 仍可能返回 `true`。如有需要，可以把它和 `waitFor()` 链式调用。

## 返回值

返回 `Process`：代表被强制销毁的子进程的 `Process` 对象，也就是当前对象本身（`this`），方便链式写成 `process.destroyForcibly().waitFor()`。

## 示例

<!-- doctest java/lang/Process/ProcessJob072.java#destroyForcibly -->
```java
Process toKill = new ProcessBuilder("/bin/sleep", "30").start();
Process returned = toKill.destroyForcibly();
System.out.println("destroyForcibly 返回自身: " + (returned == toKill));
// => destroyForcibly 返回自身: true
int killExit = toKill.waitFor();
System.out.println("强杀后 isAlive: " + toKill.isAlive());
// => 强杀后 isAlive: false
System.out.println("强杀退出值非 0: " + (killExit != 0));
// => 强杀退出值非 0: true
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.Process#destroyForcibly}}

## 参见

- {{Jref java.lang.Process#destroy}}：较温和的终止方法
- {{Jref java.lang.Process#waitFor}}：链式调用，等待强杀后的进程退出
- {{Jref java.lang.Process#isAlive}}：判断进程是否已经终止
- [`Process`](../index.md)：这个类型的全部成员
