---
title: getParent()
compat: java.lang.ThreadGroup#getParent
---

# getParent()

```java
public final ThreadGroup getParent()
```

## 描述

`getParent()` 返回本线程组的父线程组。如果父组不是 `null`，调用前会先对父组执行 `checkAccess()`，启用安全管理器且没有权限时可能抛 `SecurityException`。

线程组构成一棵树：除了最顶层的系统线程组之外，每个线程组都有父组。顶层线程组是唯一一个 `getParent()` 返回 `null` 的线程组。

## 返回值

`ThreadGroup`：本线程组的父组；最顶层（系统）线程组返回 `null`。返回的是树中实际挂着的父组对象，可以用 `==` 与创建时传入的父组比较。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| 当前线程没有访问父线程组的权限，被安全管理器拒绝 | `SecurityException` |

## 示例

<!-- doctest java/lang/ThreadGroup/ThreadGroupBasics.java#getParent-basic -->
```java
ThreadGroup mine = new ThreadGroup("mine");
ThreadGroup cur = Thread.currentThread().getThreadGroup();
System.out.println("新组的父组是当前线程组 -> " + (mine.getParent() == cur));
// => 新组的父组是当前线程组 -> true
ThreadGroup top = cur;
while (top.getParent() != null) {
    top = top.getParent();
}
System.out.println("顶层组名字 -> " + top.getName());
// => 顶层组名字 -> system
System.out.println("顶层组的 getParent() -> " + top.getParent());
// => 顶层组的 getParent() -> null
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.ThreadGroup#getParent}}

## 参见

- {{Jref java.lang.ThreadGroup#parentOf}}：判断两个线程组之间的祖先关系
- {{Jref java.lang.ThreadGroup#checkAccess}}：访问父组前执行的权限检查
- [`ThreadGroup`](../index.md)：这个类型的全部成员
