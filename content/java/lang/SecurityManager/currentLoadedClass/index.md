---
title: currentLoadedClass()
compat: java.lang.SecurityManager#currentLoadedClass
---

# currentLoadedClass()

```java
protected Class<?> currentLoadedClass()
```

## 描述

> **已废弃**：`SecurityManager` 已废弃，本成员随之废弃，新代码不应再使用。

`SecurityManager.currentLoadedClass` 返回执行栈上最近一个来自**非系统类加载器**所加载类的方法的所属类（`Class<?>` 对象）。非系统类加载器指不等于系统类加载器（`ClassLoader.getSystemClassLoader()` 的返回值）也不是它的祖先的类加载器。

下面三种情况下方法返回 `null`：

1. 执行栈上的所有方法都来自系统类加载器或其祖先加载的类；
2. 从栈顶到第一个“特权”调用者（见 `AccessController.doPrivileged`）之间的所有方法都来自系统类加载器或其祖先加载的类；
3. 调用 `checkPermission` 检查 `java.security.AllPermission` 时不抛出 `SecurityException`，也就是当前上下文已拥有全部权限。

与 `currentClassLoader` 相比，它返回的是类本身，便于接着用反射查看该类的来源或注解信息。

## 返回值

返回 `Class<?>`：栈上最近一个来自非系统类加载器所加载类的方法的所属类；满足上述三种情况之一时返回 `null`。普通应用类路径下的类都由系统类加载器加载，因此通常返回 `null`。

## 示例

**所有类都由系统类加载器加载时返回 `null`**

<!-- doctest java/lang/SecurityManager/SecurityManagerJob030.java#currentLoadedClass -->
```java
Probe pLoaded = new Probe();
System.out.println("全部由系统类加载器加载时 currentLoadedClass(): " + pLoaded.probeCurrentLoadedClass());
// => 全部由系统类加载器加载时 currentLoadedClass(): null
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.SecurityManager#currentLoadedClass}}

## 参见

- {{Jref java.lang.SecurityManager#currentClassLoader}}：返回对应的类加载器
- {{Jref java.lang.SecurityManager#classLoaderDepth}}：返回对应的栈深度
- {{Jref java.lang.SecurityManager#getClassContext}}：返回整个执行栈的类数组
- [`SecurityManager`](../index.md)：这个类型的全部成员
