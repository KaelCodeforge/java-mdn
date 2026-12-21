---
title: registerAsParallelCapable()
compat: java.lang.ClassLoader#registerAsParallelCapable
---

# registerAsParallelCapable()

```java
protected static boolean registerAsParallelCapable()
```

## 描述

`ClassLoader` 的 **`registerAsParallelCapable()`** 是供 `ClassLoader` 子类在类初始化阶段调用的受保护静态方法：把调用它的那个加载器类注册为**可并行加载（parallel capable）**。注册成功后，加载器可以并发地加载不同的类，而不必在整个加载期间持有加载器级别的锁；对于不严格遵循父委派层次结构的加载器，这一点很重要，否则加载类期间持有加载器锁可能导致死锁。

注册针对的是**调用方类**（由虚拟机识别调用者），不是某个实例。注册成功当且仅当同时满足以下条件：

1. 调用方类还没有创建过任何实例；
2. 调用方的所有父类（`Object` 除外）都已经注册为可并行加载。

一旦某个类加载器注册为可并行加载，就无法取消注册。`ClassLoader` 本身默认已经注册，但它的子类不会自动继承这一注册，需要在自己的类初始化代码中显式调用此方法。注册后，加载器对每个类名使用独立的锁对象（见 {{Jref java.lang.ClassLoader#getClassLoadingLock}}）。

## 返回值

返回 `boolean`：成功注册为可并行加载时返回 `true`；条件不满足、注册失败时返回 `false`。已经注册过的加载器类再次调用仍然返回 `true`，但不会改变其已注册状态。

## 示例

<!-- doctest java/lang/ClassLoader/ClassLoaderJob038Examples.java#registerAsParallelCapable-basic -->
```java
System.out.println("直接子类在静态初始化中注册 -> " + ParallelLoaderJob038.REGISTERED);
// => 直接子类在静态初始化中注册 -> true
System.out.println("已注册的加载器再次调用 -> " + ParallelLoaderJob038.registerAgain());
// => 已注册的加载器再次调用 -> true
System.out.println("父类未注册的子类尝试注册 -> " + ChildLoaderJob038.REGISTERED);
// => 父类未注册的子类尝试注册 -> false
System.out.println("示例加载器都是 ClassLoader 的子类 -> "
        + (ClassLoader.class.isAssignableFrom(ParallelLoaderJob038.class)
        && ClassLoader.class.isAssignableFrom(ChildLoaderJob038.class)));
// => 示例加载器都是 ClassLoader 的子类 -> true
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.ClassLoader#registerAsParallelCapable}}

## 参见

- {{Jref java.lang.ClassLoader#getClassLoadingLock}}：并行加载时按类名取锁
- {{Jref java.lang.ClassLoader#loadClass-String-boolean}}：并发加载类的入口
- [`ClassLoader`](../index.md)：这个类型的全部成员
