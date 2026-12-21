---
title: forName()
compat: java.lang.Class#forName
---

# forName()

```java
public static Class<?> forName(String className)
public static Class<?> forName(String name, boolean initialize, ClassLoader loader)
```

## 描述

`Class` 的静态方法 **`forName`** 返回与给定字符串名称对应的类或接口的 `Class` 对象。它有两个重载：单参数版本按调用方类的定义类加载器加载，并会初始化目标类；三参数版本可以指定是否初始化以及使用哪个类加载器。

单参数重载等价于 `Class.forName(className, true, currentLoader)`，其中 `currentLoader` 是当前类的定义类加载器。调用 `Class.forName("X")` 会导致名为 `X` 的类被初始化。

三参数重载按 `getName()` 返回的格式接收全限定名，用给定的类加载器定位、加载并链接类：`loader` 为 `null` 时通过启动类加载器加载；只有当 `initialize` 为 `true` 且此前尚未初始化时才会初始化。如果 `name` 表示基本类型或 `void`，方法会尝试在无名包中找同名的用户类，因此它不能用来获取基本类型或 `void` 的 `Class` 对象。如果 `name` 表示数组类，只加载其组件类型，不初始化数组类。该方法不检查请求的类对调用方是否可访问。加载、链接、初始化失败时会按语言规范抛出相应错误。

若 `loader` 为 `null`、存在安全管理器且调用方类加载器非 `null`，方法会以 `RuntimePermission("getClassLoader")` 调用安全管理器的 `checkPermission`。

## 参数

<dl class="api-list">
<dt><code>className</code></dt>
<dd>目标类的全限定名。</dd>
<dt><code>name</code></dt>
<dd>目标类的全限定名（格式与 <code>getName()</code> 返回的一致）。</dd>
<dt><code>initialize</code></dt>
<dd>为 <code>true</code> 时初始化该类；为 <code>false</code> 时不触发初始化。</dd>
<dt><code>loader</code></dt>
<dd>用来加载类的类加载器；<code>null</code> 表示启动类加载器。</dd>
</dl>

## 返回值

返回指定名称对应的 `Class` 对象；单参数重载与三参数重载都返回表示目标类的 `Class`。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| 类的链接失败 | `LinkageError` |
| 该方法触发的类初始化失败 | `ExceptionInInitializerError` |
| 类无法被找到（三参数版本中是无法被指定类加载器找到） | `ClassNotFoundException` |

## 示例

**按名称获取 Class 对象**

<!-- doctest java/lang/Class/ClassJob009Types.java#forName-basic -->
```java
Class<?> threadClass = Class.forName("java.lang.Thread");
System.out.println("forName(\"java.lang.Thread\") == Thread.class -> " + (threadClass == Thread.class));
// => forName("java.lang.Thread") == Thread.class -> true
System.out.println("getName() -> " + threadClass.getName());
// => getName() -> java.lang.Thread
Class<?> arrayClass = Class.forName("[Ljava.lang.String;");
System.out.println("数组类 getCanonicalName() -> " + arrayClass.getCanonicalName());
// => 数组类 getCanonicalName() -> java.lang.String[]
```
<!-- /doctest -->

**类找不到**

<!-- doctest java/lang/Class/ClassJob009Types.java#forName-missing -->
```java
try {
    Class.forName("no.such.ClassName");
} catch (ClassNotFoundException ex) {
    System.out.println("forName(\"no.such.ClassName\") -> " + ex.getClass().getName());
// => forName("no.such.ClassName") -> java.lang.ClassNotFoundException
}
```
<!-- /doctest -->

**指定是否初始化与类加载器**

<!-- doctest java/lang/Class/ClassJob009Types.java#forName-init -->
```java
Class<?> noInit = Class.forName("java.lang.String", false, null);
System.out.println("initialize=false, loader=null -> " + noInit.getName());
// => initialize=false, loader=null -> java.lang.String
System.out.println("与 String.class 相同 -> " + (noInit == String.class));
// => 与 String.class 相同 -> true
Class<?> viaAppLoader = Class.forName("java.lang.String", false,
        ClassJob009Types.class.getClassLoader());
System.out.println("指定应用类加载器也能找到 -> " + (viaAppLoader == String.class));
// => 指定应用类加载器也能找到 -> true
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.Class#forName-String, java.lang.Class#forName-String-boolean-ClassLoader}}

## 参见

- {{Jref java.lang.Class#getClassLoader}} —— 读取加载某个类的类加载器
- {{Jref java.lang.Class#getCanonicalName}} —— 获取类的规范名
- {{Jref java.lang.Class#getName}} —— 获取类的二进制名称
- [`Class`](../index.md) —— 这个类型的全部成员
