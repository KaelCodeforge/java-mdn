---
title: getThreadGroup()
compat: java.lang.SecurityManager#getThreadGroup
---

# getThreadGroup()

```java
public ThreadGroup getThreadGroup()
```

## 描述

> **已废弃**：`SecurityManager` 已废弃，本成员随之废弃，新代码不应再使用。

`SecurityManager.getThreadGroup` 返回“此刻创建的新线程应当实例化到哪个线程组”。默认实现返回当前线程所在的线程组；具体的 `SecurityManager` 子类可以重写它，按安全策略为新线程指定合适的线程组。

## 返回值

返回 `ThreadGroup`：新线程将被放入的线程组。默认实现返回 `Thread.currentThread().getThreadGroup()`，也就是调用这个方法时当前线程所属的线程组。

## 示例

**默认返回当前线程的线程组**

<!-- doctest java/lang/SecurityManager/SecurityManagerJob030.java#getThreadGroup -->
```java
Probe pGroup = new Probe();
System.out.println("默认与当前线程同组: " + (pGroup.getThreadGroup() == Thread.currentThread().getThreadGroup())
        + "，组名: " + pGroup.getThreadGroup().getName());
// => 默认与当前线程同组: true，组名: main
```
<!-- /doctest -->

**子类重写后返回自定义线程组**

<!-- doctest java/lang/SecurityManager/SecurityManagerJob030.java#getThreadGroup-override -->
```java
final ThreadGroup custom = new ThreadGroup("自定义组");
Probe customProbe = new Probe() {
    @Override
    public ThreadGroup getThreadGroup() {
        return custom;
    }
};
System.out.println("重写后返回的组名: " + customProbe.getThreadGroup().getName());
// => 重写后返回的组名: 自定义组
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.SecurityManager#getThreadGroup}}

## 参见

- {{Jref java.lang.SecurityManager#SecurityManager}}：创建安全管理器时也可以受权限检查约束
- {{Jref java.lang.SecurityManager#getSecurityContext}}：保存当前执行环境的上下文快照
- [`SecurityManager`](../index.md)：这个类型的全部成员
