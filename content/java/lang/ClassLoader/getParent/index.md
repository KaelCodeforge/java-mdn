---
title: getParent()
compat: java.lang.ClassLoader#getParent
---

# getParent()

```java
public final ClassLoader getParent()
```

## 描述

`ClassLoader` 的 **`getParent`** 返回用于委派的父类加载器。如果存在安全管理器，并且调用方的类加载器非 `null` 且不是当前加载器的祖先，会先用 `RuntimePermission("getClassLoader")` 权限做检查。

方法是 `final` 的，不能重写。某些实现会用 `null` 表示引导类加载器，因此当父加载器是引导类加载器时，本方法返回 `null`。

## 返回值

返回父 `ClassLoader`；父加载器是引导类加载器（或构造时显式传入 `null`）时返回 `null`。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| 存在安全管理器且其 `checkPermission` 不允许访问父类加载器 | `SecurityException` |

## 示例

**系统类加载器、默认构造与显式传 `null` 的父级**

<!-- doctest java/lang/ClassLoader/ClassLoaderJob037.java#getParent-basic -->
```java
ClassLoader system = ClassLoader.getSystemClassLoader();
System.out.println("系统加载器非 null：" + (system != null));
// => 系统加载器非 null：true
System.out.println("无参构造的父加载器就是系统加载器：" + (new DemoLoader().getParent() == system));
// => 无参构造的父加载器就是系统加载器：true
System.out.println("parent 传 null 时返回：" + new DemoLoader(null).getParent());
// => parent 传 null 时返回：null
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.ClassLoader#getParent}}

## 参见

- [`ClassLoader(...)`](../constructors/index.md) —— 创建时确定父加载器
- {{Jref java.lang.ClassLoader#getSystemClassLoader}} —— 默认构造器使用的父加载器
- [`ClassLoader`](../index.md) —— 这个类型的全部成员
