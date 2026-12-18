---
title: getRuntime()
compat: java.lang.Runtime#getRuntime
---

# getRuntime()

```java
public static Runtime getRuntime()
```

## 描述

`Runtime` 的静态方法 **`getRuntime()`** 返回与当前 Java 应用关联的 `Runtime` 实例，也就是当前运行环境的句柄。

每个 Java 应用都有唯一一个 `Runtime` 实例，用来与运行环境交互。`Runtime` 的构造器是私有的，应用**不能自己创建**该类的实例，只能通过 `getRuntime()` 获取。类中绝大多数方法都是实例方法，必须通过当前运行时对象来调用。

## 返回值

返回与当前 Java 应用关联的 `Runtime` 对象。因为全局只有这一个实例，多次调用返回的是**同一个对象**（`==` 成立）。

## 示例

<!-- doctest java/lang/Runtime/RuntimeJob056.java#getRuntime-basic -->
```java
Runtime first = Runtime.getRuntime();
Runtime second = Runtime.getRuntime();
System.out.println("两次调用是同一个对象 -> " + (first == second));
// => 两次调用是同一个对象 -> true
System.out.println("返回对象是 Runtime 实例 -> " + (first instanceof Runtime));
// => 返回对象是 Runtime 实例 -> true
System.out.println("运行时类型 -> " + first.getClass().getName());
// => 运行时类型 -> java.lang.Runtime
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.Runtime#getRuntime}}

## 参见

- [`Runtime`](../index.md)：这个类型的全部成员
- {{Jref java.lang.Runtime#availableProcessors}}：查询可用处理器数
- {{Jref java.lang.Runtime#exec-String}}：通过运行时执行外部命令
