---
title: currentClassLoader()
compat: java.lang.SecurityManager#currentClassLoader
---

# currentClassLoader()

```java
protected ClassLoader currentClassLoader()
```

## 描述

> **已废弃**：`SecurityManager` 已废弃，本成员随之废弃，新代码不应再使用。

`SecurityManager.currentClassLoader` 返回执行栈上最近一个来自**非系统类加载器**所加载类的方法的类加载器。非系统类加载器指不等于系统类加载器（`ClassLoader.getSystemClassLoader()` 的返回值）也不是它的祖先的类加载器。

下面三种情况下方法返回 `null`：

1. 执行栈上的所有方法都来自系统类加载器或其祖先加载的类；
2. 从栈顶到第一个“特权”调用者（见 `AccessController.doPrivileged`）之间的所有方法都来自系统类加载器或其祖先加载的类；
3. 调用 `checkPermission` 检查 `java.security.AllPermission` 时不抛出 `SecurityException`，也就是当前上下文已拥有全部权限。

它用来判断当前调用链里是否混入了由自定义类加载器加载的代码，从而决定要不要额外限制该代码的权限。

## 返回值

返回 `ClassLoader`：栈上最近一个由非系统类加载器加载的类所属的类加载器；满足上述三种情况之一时返回 `null`。普通应用类路径下的类都由系统类加载器加载，因此通常返回 `null`。

## 示例

**所有类都由系统类加载器加载时返回 `null`**

<!-- doctest java/lang/SecurityManager/SecurityManagerJob030.java#currentClassLoader -->
```java
Probe pLoader = new Probe();
System.out.println("全部由系统类加载器加载时 currentClassLoader(): " + pLoader.probeCurrentClassLoader());
// => 全部由系统类加载器加载时 currentClassLoader(): null
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.SecurityManager#currentClassLoader}}

## 参见

- {{Jref java.lang.SecurityManager#currentLoadedClass}}：返回对应的 <code>Class</code> 对象
- {{Jref java.lang.SecurityManager#classLoaderDepth}}：返回对应的栈深度
- {{Jref java.lang.SecurityManager#inClassLoader}}：判断 <code>currentClassLoader</code> 是否返回非 <code>null</code>
- [`SecurityManager`](../index.md)：这个类型的全部成员
