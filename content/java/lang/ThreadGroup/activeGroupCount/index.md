---
title: activeGroupCount()
compat: java.lang.ThreadGroup#activeGroupCount
---

# activeGroupCount()

```java
public int activeGroupCount()
```

## 描述

`activeGroupCount()` 返回本线程组及其所有子组中**活动线程组数量的估计值**：它会递归遍历本组的所有子组，统计后代线程组的数量。

和 `activeCount()` 一样，返回的只是估计值：遍历内部数据结构期间可能有线程组被创建或销毁。这个方法主要用于调试和监控；要拿到线程组对象本身，见 {{Jref java.lang.ThreadGroup#enumerate}}。

## 返回值

`int`：所有以本线程组为祖先的活动线程组数量（包含所有层级的后代，不含本组自身）。没有子组时返回 `0`；本组销毁后也返回 `0`。返回的是计数，不返回线程组引用。

## 示例

<!-- doctest java/lang/ThreadGroup/ThreadGroupThreads.java#activeGroupCount-basic -->
```java
ThreadGroup gRoot = new ThreadGroup("group-root");
System.out.println("没有子组时 -> " + gRoot.activeGroupCount());
// => 没有子组时 -> 0
ThreadGroup childA = new ThreadGroup(gRoot, "childA");
ThreadGroup childB = new ThreadGroup(gRoot, "childB");
new ThreadGroup(childA, "grandchild");
System.out.println("root.activeGroupCount() -> " + gRoot.activeGroupCount());
// => root.activeGroupCount() -> 3
System.out.println("childA.activeGroupCount() -> " + childA.activeGroupCount());
// => childA.activeGroupCount() -> 1
childB.destroy();
System.out.println("销毁 childB 后 root.activeGroupCount() -> " + gRoot.activeGroupCount());
// => 销毁 childB 后 root.activeGroupCount() -> 2
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.ThreadGroup#activeGroupCount}}

## 参见

- {{Jref java.lang.ThreadGroup#activeCount}}：活动线程数量的估计
- {{Jref java.lang.ThreadGroup#enumerate}}：把活动子组的引用复制到数组
- {{Jref java.lang.ThreadGroup#destroy}}：销毁子组后计数随之变化
- [`ThreadGroup`](../index.md)：这个类型的全部成员
