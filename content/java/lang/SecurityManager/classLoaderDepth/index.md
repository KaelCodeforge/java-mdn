---
title: classLoaderDepth()
compat: java.lang.SecurityManager#classLoaderDepth
---

# classLoaderDepth()

```java
protected int classLoaderDepth()
```

## 描述

> **已废弃**：`SecurityManager` 已废弃，本成员随之废弃，新代码不应再使用。

`SecurityManager.classLoaderDepth` 返回执行栈上最近一个由**非系统类加载器**加载的类所在方法的栈深度。非系统类加载器指不等于系统类加载器（`ClassLoader.getSystemClassLoader()` 的返回值）也不是它的祖先的类加载器；这类加载器通常用来加载来自远程或不可信位置的代码。

下面三种情况下方法返回 `-1`：

1. 执行栈上的所有方法都来自系统类加载器或其祖先加载的类；
2. 从栈顶到第一个“特权”调用者（见 `AccessController.doPrivileged`）之间的所有方法都来自系统类加载器或其祖先加载的类；
3. 调用 `checkPermission` 检查 `java.security.AllPermission` 时不抛出 `SecurityException`，也就是当前上下文已经拥有全部权限。

实现上，非负结果已经扣除了 `classLoaderDepth` 自身这一帧，所以它指向的是被检查的调用者。

## 返回值

返回 `int`：最近一个来自非系统类加载器所加载类的方法在栈上的深度；满足上述三种情况之一时返回 `-1`。在只使用系统类加载器（例如普通应用程序类路径）的运行场景里，它通常就是 `-1`。

## 示例

**所有类都由系统类加载器加载时返回 `-1`**

<!-- doctest java/lang/SecurityManager/SecurityManagerJob030.java#classLoaderDepth -->
```java
Probe pLoaderDepth = new Probe();
System.out.println("全部由系统类加载器加载时 classLoaderDepth(): " + pLoaderDepth.probeClassLoaderDepth());
// => 全部由系统类加载器加载时 classLoaderDepth(): -1
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.SecurityManager#classLoaderDepth}}

## 参见

- {{Jref java.lang.SecurityManager#currentClassLoader}}：返回同一个类对应的类加载器对象
- {{Jref java.lang.SecurityManager#currentLoadedClass}}：返回同一个类对应的 <code>Class</code> 对象
- {{Jref java.lang.SecurityManager#inClassLoader}}：判断栈上是否存在类加载器加载的类
- [`SecurityManager`](../index.md)：这个类型的全部成员
