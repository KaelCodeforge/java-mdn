---
title: ThreadGroup(...)
compat: java.lang.ThreadGroup#constructors
---

# ThreadGroup(...)

```java
public ThreadGroup(String name)
public ThreadGroup(ThreadGroup parent, String name)
```

## 描述

`ThreadGroup` 有两个公开构造器，用来创建一个新的线程组：单参数版本把新组挂到**当前运行线程所在的线程组**下，双参数版本把新组挂到指定的父组下。

新组会继承父组的最大优先级和守护（daemon）状态。创建之前会调用父组的 `checkAccess()`：启用安全管理器且当前线程没有 `modifyThreadGroup` 权限时，构造会抛 `SecurityException`；双参数版本传入的 `parent` 为 `null` 时抛 `NullPointerException`。

## 参数

<dl class="api-list">
<dt><code>name</code></dt>
<dd>新线程组的名称。两个重载都有这个参数，原样保存，可用 <code>getName()</code> 读回。</dd>
<dt><code>parent</code></dt>
<dd>父线程组。新组会成为它的子组，不能为 <code>null</code>。</dd>
</dl>

## 返回值

没有返回值。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| 单参数版本：当前线程所在的父组拒绝访问；或双参数版本：指定的父组拒绝访问 | `SecurityException` |
| 双参数版本：`parent` 为 `null` | `NullPointerException` |

## 示例

**单参数构造：父组是当前线程所在的组**

<!-- doctest java/lang/ThreadGroup/ThreadGroupBasics.java#constructors-basic -->
```java
ThreadGroup current = Thread.currentThread().getThreadGroup();
ThreadGroup group = new ThreadGroup("my-group");
System.out.println("name -> " + group.getName());
// => name -> my-group
System.out.println("父组是当前线程所在组 -> " + (group.getParent() == current));
// => 父组是当前线程所在组 -> true
```
<!-- /doctest -->

**双参数构造：指定父组；parent 为 null 时抛异常**

<!-- doctest java/lang/ThreadGroup/ThreadGroupBasics.java#constructors-parent -->
```java
ThreadGroup parent = new ThreadGroup("parent");
ThreadGroup childGroup = new ThreadGroup(parent, "child");
System.out.println("child.getName() -> " + childGroup.getName());
// => child.getName() -> child
System.out.println("child.getParent() == parent -> " + (childGroup.getParent() == parent));
// => child.getParent() == parent -> true
try {
    new ThreadGroup(null, "orphan");
} catch (NullPointerException e) {
    System.out.println("parent 为 null 抛 -> " + e.getClass().getName());
// => parent 为 null 抛 -> java.lang.NullPointerException
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.ThreadGroup#ThreadGroup-String, java.lang.ThreadGroup#ThreadGroup-ThreadGroup-String}}

## 参见

- {{Jref java.lang.ThreadGroup#getName}}：读回构造时传入的名称
- {{Jref java.lang.ThreadGroup#getParent}}：查看新组的父组
- {{Jref java.lang.ThreadGroup#checkAccess}}：构造前对父组做的权限检查
- [`ThreadGroup`](../index.md)：这个类型的全部成员
