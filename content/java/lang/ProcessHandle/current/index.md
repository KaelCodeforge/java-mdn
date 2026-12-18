---
title: current()
compat: java.lang.ProcessHandle#current
---

# current()

```java
public static ProcessHandle current()
```

## 描述

`ProcessHandle` 的 **`current`** 返回代表当前运行进程的 `ProcessHandle`。

这个句柄不能被用来销毁当前进程本身（调用 `destroy` 会抛 `IllegalStateException`），要退出当前进程请使用 `System.exit`。

工厂方法返回的句柄是值对象且不可变，比较身份请用 {{Jref java.lang.ProcessHandle#equals}} 或 {{Jref java.lang.ProcessHandle#compareTo}}，不要依赖 `==`。

## 返回值

返回代表当前 Java 进程的 `ProcessHandle`，非 `null`。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| 实现不支持此操作 | `UnsupportedOperationException` |

## 示例

<!-- doctest java/lang/ProcessHandle/ProcessHandleJob059.java#current -->
```java
ProcessHandle currentHandle = ProcessHandle.current();
System.out.println("current() 返回非 null -> " + (currentHandle != null));
// => current() 返回非 null -> true
System.out.println("current().pid() 等于当前 pid -> " + (currentHandle.pid() == ProcessHandle.current().pid()));
// => current().pid() 等于当前 pid -> true
try {
    currentHandle.destroy();
} catch (IllegalStateException ex) {
    System.out.println("current() 句柄不能 destroy 自己 -> " + ex.getClass().getSimpleName());
// => current() 句柄不能 destroy 自己 -> IllegalStateException
}
```
<!-- /doctest -->

当前进程的句柄适合用来演示 `pid`、`info`、`parent`，也适合作为 `children`、`descendants` 的起点；但终止自己要走 `System.exit`。

## 版本兼容性

{{Compat java.lang.ProcessHandle#current}}

## 参见

- {{Jref java.lang.ProcessHandle#pid}}：当前进程的进程 ID
- {{Jref java.lang.ProcessHandle#info}}：当前进程的信息快照
- {{Jref java.lang.ProcessHandle#parent}}：当前进程的父进程
- {{Jref java.lang.ProcessHandle#of}}：按 pid 查找进程
- [`ProcessHandle`](../index.md) —— 这个接口的全部成员
