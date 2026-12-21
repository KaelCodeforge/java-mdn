---
title: newInstance()
compat: java.lang.Class#newInstance
---

# newInstance()

```java
public T newInstance()
```

## 描述

> **已废弃**：`Class.newInstance()` 已废弃，新代码应改用 `getDeclaredConstructor().newInstance()`，构造器抛出的异常会被包装为 `InvocationTargetException`。

`Class` 的 `newInstance` 创建并返回当前 `Class` 代表类的新实例，效果相当于对该类调用无参 `new`：类若尚未初始化会先初始化，然后调用无参构造器。它会把构造器抛出的任何异常（包括受检异常）原样向外传播，绕过了编译期异常检查；需要保留受检异常信息时用 `Constructor.newInstance`，它会把构造器抛出的异常包进 `InvocationTargetException`。

## 返回值

返回 `T`：新分配的实例，类型为当前 `Class` 所代表的类。调用方需要确保该类型有可访问的无参构造器。

## 异常

| 情况 | 抛出 |
|---|---|
| 类本身或它的无参构造器不可访问（例如构造器是 `private`） | `java.lang.IllegalAccessException` |
| 当前 `Class` 代表抽象类、接口、数组类、基本类型或 `void`；或类没有无参构造器；或实例化因其他原因失败 | `java.lang.InstantiationException` |
| 这次实例化触发的类初始化失败 | `java.lang.ExceptionInInitializerError` |
| 存在安全管理器且调用方无权访问该类所在包 | `java.lang.SecurityException` |

## 示例

**正常实例化**

<!-- doctest java/lang/Class/ClassMembers011.java#newInstance-basic -->
```java
try {
    Plain p = Plain.class.newInstance();
    System.out.println("创建成功: " + p.getClass().getSimpleName());
// => 创建成功: Plain
} catch (Exception e) {
    System.out.println("意外异常: " + e);
}
```
<!-- /doctest -->

**常见的失败情况**

<!-- doctest java/lang/Class/ClassMembers011.java#newInstance-failures -->
```java
try {
    AbstractThing.class.newInstance();
} catch (Exception e) {
    System.out.println("抽象类: " + e.getClass().getSimpleName());
// => 抽象类: InstantiationException
}
try {
    NoDefault.class.newInstance();
} catch (Exception e) {
    System.out.println("无无参构造器: " + e.getClass().getSimpleName());
// => 无无参构造器: InstantiationException
}
try {
    PrivateCtor.class.newInstance();
} catch (Exception e) {
    System.out.println("私有构造器: " + e.getClass().getSimpleName());
// => 私有构造器: IllegalAccessException
}
try {
    Greeter.class.newInstance();
} catch (Exception e) {
    System.out.println("接口: " + e.getClass().getSimpleName());
// => 接口: InstantiationException
}
try {
    int.class.newInstance();
} catch (Exception e) {
    System.out.println("基本类型: " + e.getClass().getSimpleName());
// => 基本类型: InstantiationException
}
```
<!-- /doctest -->

抽象类、接口、基本类型、没有无参构造器的类都抛 `InstantiationException`；私有构造器因不可访问而抛 `IllegalAccessException`。

## 版本兼容性

{{Compat java.lang.Class#newInstance}}

## 参见

- `java.lang.reflect.Constructor#newInstance`：指定构造器并包装异常
- {{Jref java.lang.Class#getConstructor}}：按参数类型查找公开构造器
- [`Class`](../index.md)
