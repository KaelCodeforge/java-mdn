---
title: list()
compat: java.lang.ThreadGroup#list
---

# list()

```java
public void list()
```

## 描述

`list()` 把本线程组的信息打印到标准输出，只适合调试使用。

输出从本线程组的 `toString()` 开始，每行一个条目：先列出本组中的线程，再递归列出子组；每深入一层缩进增加 4 个空格。它不返回字符串，也不会修改线程组状态。

## 返回值

没有返回值。

## 示例

<!-- doctest java/lang/ThreadGroup/ThreadGroupThreads.java#list-basic -->
```java
ThreadGroup listRoot = new ThreadGroup("list-root");
ThreadGroup listChild = new ThreadGroup(listRoot, "list-child");
listRoot.setMaxPriority(Thread.MIN_PRIORITY);
listRoot.list();
System.out.println("上面就是 list() 打印到标准输出的组信息");
// => java.lang.ThreadGroup[name=list-root,maxpri=1]
// =>     java.lang.ThreadGroup[name=list-child,maxpri=1]
// => 上面就是 list() 打印到标准输出的组信息
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.ThreadGroup#list}}

## 参见

- {{Jref java.lang.ThreadGroup#toString}}：`list()` 每行用到的组字符串表示
- {{Jref java.lang.ThreadGroup#enumerate}}：以数组形式获取子组和线程
- [`ThreadGroup`](../index.md)：这个类型的全部成员
