---
title: of()
compat: java.lang.ProcessHandle#of
---

# of()

```java
public static Optional<ProcessHandle> of(long pid)
```

## 描述

`ProcessHandle` 的 **`of`** 按本机进程 ID 查找已存在的进程，返回包含其 `ProcessHandle` 的 `Optional`；进程不存在时返回空 `Optional`。

进程可能随时退出或被复用，查到的句柄不代表进程会一直存活；可再用 {{Jref java.lang.ProcessHandle#isAlive}} 检查。

## 参数

<dl class="api-list">
<dt><code>pid</code></dt>
<dd>要查找的本机进程 ID（操作系统赋予进程的编号）。</dd>
</dl>

## 返回值

返回 `Optional<ProcessHandle>`：给定 pid 对应的进程存在时包含代表它的句柄，不存在时为空 `Optional`（不抛异常）。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| 实现不支持此操作 | `UnsupportedOperationException` |

## 示例

<!-- doctest java/lang/ProcessHandle/ProcessHandleJob059.java#of -->
```java
long currentPid = ProcessHandle.current().pid();
Optional<ProcessHandle> foundByPid = ProcessHandle.of(currentPid);
System.out.println("of(当前 pid) 非空 -> " + foundByPid.isPresent());
// => of(当前 pid) 非空 -> true
System.out.println("of 返回的句柄 pid 一致 -> " + (foundByPid.get().pid() == currentPid));
// => of 返回的句柄 pid 一致 -> true
System.out.println("of(Long.MAX_VALUE) 为空 -> " + !ProcessHandle.of(Long.MAX_VALUE).isPresent());
// => of(Long.MAX_VALUE) 为空 -> true
```
<!-- /doctest -->

`of` 只按 pid 查找，不会创建进程；当前进程自己的 pid 也能查到。不存在的进程返回 `Optional.empty()`，而不是 `null`。

## 版本兼容性

{{Compat java.lang.ProcessHandle#of}}

## 参见

- {{Jref java.lang.ProcessHandle#pid}}：从句柄取回 pid
- {{Jref java.lang.ProcessHandle#current}}：直接取得当前进程的句柄
- {{Jref java.lang.ProcessHandle#allProcesses}}：枚举当前可见的全部进程
- [`ProcessHandle`](../index.md) —— 这个接口的全部成员
