---
title: parent()
compat: java.lang.ProcessHandle#parent
---

# parent()

```java
public abstract Optional<ProcessHandle> parent()
```

## 描述

`ProcessHandle` 的 **`parent`** 返回包含该进程父进程的 `Optional<ProcessHandle>`。

处于僵尸（zombie）状态的进程通常没有父进程。进程关系会异步变化，结果只是调用时的快照。

## 返回值

返回 `Optional<ProcessHandle>`：父进程存在且可用时包含其句柄；子进程没有父进程，或父进程因操作系统限制不可用时返回空 `Optional`。

## 示例

<!-- doctest java/lang/ProcessHandle/ProcessHandleJob059.java#parent -->
```java
ProcessHandle selfParent = ProcessHandle.current();
Optional<ProcessHandle> parentOfSelf = selfParent.parent();
System.out.println("parent() 返回 Optional -> " + (parentOfSelf instanceof Optional));
// => parent() 返回 Optional -> true
System.out.println("父进程存在时 pid 与当前进程不同 -> " + (!parentOfSelf.isPresent() || parentOfSelf.get().pid() != selfParent.pid()));
// => 父进程存在时 pid 与当前进程不同 -> true
```
<!-- /doctest -->

父进程可能不可得（例如已经是孤儿进程），所以返回 `Optional` 而不是直接返回句柄；要列出某进程的子进程用 {{Jref java.lang.ProcessHandle#children}}。

## 版本兼容性

{{Compat java.lang.ProcessHandle#parent}}

## 参见

- {{Jref java.lang.ProcessHandle#children}}：列出直接子进程
- {{Jref java.lang.ProcessHandle#descendants}}：递归列出全部后代进程
- {{Jref java.lang.ProcessHandle#current}}：当前进程的句柄
- [`ProcessHandle`](../index.md) —— 这个接口的全部成员
