---
title: clearAssertionStatus()
compat: java.lang.ClassLoader#clearAssertionStatus
---

# clearAssertionStatus()

```java
public void clearAssertionStatus()
```

## 描述

`ClassLoader` 的 **`clearAssertionStatus`** 把这个类加载器的默认断言状态重置为 `false`，并丢弃所有已设置的包级和类级断言状态，让加载器回到「干净状态」，忽略命令行或持久化保存的断言设置。

典型用途是在启动或初始化类加载器时只采用自己的断言配置，不受外部 `-ea`、`-da` 参数或之前调用 `setDefaultAssertionStatus`、`setPackageAssertionStatus`、`setClassAssertionStatus` 留下的设置影响。

## 返回值

没有返回值。

## 示例

**清除断言设置前后的效果**

<!-- doctest java/lang/ClassLoader/ClassLoaderJob037.java#clearAssertionStatus-basic -->
```java
DemoLoader assertions = new DemoLoader(null);
assertions.setDefaultAssertionStatus(true);
assertions.setClassAssertionStatus("ClassLoaderJob037", true);
Class<?> asserted = assertions.defineClassPublic("ClassLoaderJob037", classBytes, 0, classBytes.length);
System.out.println("清除前断言状态：" + asserted.desiredAssertionStatus());
// => 清除前断言状态：true
assertions.clearAssertionStatus();
System.out.println("清除后断言状态：" + asserted.desiredAssertionStatus());
// => 清除后断言状态：false
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.ClassLoader#clearAssertionStatus}}

## 参见

- {{Jref java.lang.ClassLoader#setDefaultAssertionStatus}} —— 设置默认断言状态
- {{Jref java.lang.ClassLoader#setPackageAssertionStatus}} —— 按包设置断言状态
- {{Jref java.lang.ClassLoader#setClassAssertionStatus}} —— 按类设置断言状态
- [`ClassLoader`](../index.md) —— 这个类型的全部成员
