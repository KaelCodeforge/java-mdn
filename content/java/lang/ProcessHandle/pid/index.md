---
title: pid()
compat: java.lang.ProcessHandle#pid
---

# pid()

```java
public abstract long pid()
```

## 描述

`ProcessHandle` 的 **`pid`** 返回该进程的本机进程 ID，也就是操作系统分配给这个进程的标识号。

操作系统可能在进程终止后复用同一个进程 ID，因此不要仅凭 `pid` 判断两个 `ProcessHandle` 是否代表同一个进程；比较句柄请使用 {{Jref java.lang.ProcessHandle#equals}} 或 {{Jref java.lang.ProcessHandle#compareTo}}。

## 返回值

返回类型为 `long` 的本机进程 ID。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| 实现不支持此操作 | `UnsupportedOperationException` |

## 示例

<!-- doctest java/lang/ProcessHandle/ProcessHandleJob059.java#pid -->
```java
ProcessHandle selfPid = ProcessHandle.current();
System.out.println("pid() 为正数 -> " + (selfPid.pid() > 0));
// => pid() 为正数 -> true
System.out.println("两次取到的当前 pid 相同 -> " + (ProcessHandle.current().pid() == selfPid.pid()));
// => 两次取到的当前 pid 相同 -> true
```
<!-- /doctest -->

`pid()` 只是编号，不保证在进程结束后不被复用；同一个进程通过不同途径取到的句柄，`equals` 为 `true` 但对象引用未必是同一个。

## 版本兼容性

{{Compat java.lang.ProcessHandle#pid}}

## 参见

- {{Jref java.lang.ProcessHandle#of}}：按 pid 反查 `ProcessHandle`
- {{Jref java.lang.ProcessHandle#current}}：当前进程的句柄
- {{Jref java.lang.ProcessHandle#equals}} / {{Jref java.lang.ProcessHandle#hashCode}}：按进程身份比较与哈希
- [`ProcessHandle`](../index.md) —— 这个接口的全部成员
