---
title: ClassNotFoundException
compat: java.lang.ClassNotFoundException
---

# ClassNotFoundException

**`ClassNotFoundException`** 表示按字符串名字去加载一个类时，在类路径上找不到指定名字的类定义。

```java
public class ClassNotFoundException extends ReflectiveOperationException
```

## 描述

当应用程序通过字符串名字尝试加载类，而找不到该名字对应的类定义时，抛出此异常。javadoc 列出的三类入口：

- `Class.forName(String)`：最常用的反射入口，按全限定名加载并初始化类。
- `ClassLoader.findSystemClass(String)`：在系统类路径上查找类。
- `ClassLoader.loadClass(String)` 及其 `loadClass(String, boolean)` 重载：通过类加载器按名字加载类。

**异常链。** 这个异常后来经过改造以符合通用的异常链机制：构造时可以附带一个“加载类时抛出的可选异常”（例如底层类加载器报出的 `NoClassDefFoundError` 或 `IOException`），过去通过 `getException()` 访问，现在它被称为 *cause*，既可以继续用旧的 `getException()` 取，也可以用 `Throwable.getCause()` 取；两个方法返回同一个对象。

**受检异常。** 它继承 `ReflectiveOperationException`（后者又继承 `Exception`），属于受检异常，调用 `Class.forName`、`ClassLoader.loadClass` 时必须捕获它，或在方法签名上用 `throws` 声明。捕获时既可以精确捕获 `ClassNotFoundException`，也可以捕获父类 `ReflectiveOperationException` 统一处理各类反射异常。

**与 `NoClassDefFoundError` 的区别。** 两者都表示“类不见了”，但触发方式和处理方式不同：

| 对比项 | `ClassNotFoundException` | `NoClassDefFoundError` |
|---|---|---|
| 类型 | 受检异常（`Exception`） | 错误（`LinkageError` 的子类） |
| 触发时机 | 显式按字符串名字加载类，如 `Class.forName`、`loadClass` | JVM 在链接或初始化时自动解析编译期引用到的类，定义已不存在 |
| 能否捕获恢复 | 可以捕获并降级处理，例如插件缺失时跳过 | 通常不应捕获，属于链接期错误 |

**常见场景。**

- 通过反射加载 JDBC 驱动、插件、序列化类等可选组件：类名写错或依赖没打进 classpath 时就会抛这个异常。
- 类路径配置遗漏：编译时引用的第三方 jar 没在运行时 classpath 上，但代码里是直接用类型引用的，通常表现为 `NoClassDefFoundError`；如果是用字符串名加载的，则是 `ClassNotFoundException`。
- 类加载器隔离：不同类加载器之间互相看不到对方的类时，也会出现“明明在别的模块里存在，这里却找不到”。

**构造对象。** 它有 3 个构造器：无参、只带详细消息、以及同时带上详细消息和加载时抛出的异常；详见 [`ClassNotFoundException(...)`](constructors/)。所有构造器都把内部原因设为传入的异常（没有传入则为 `null`），并通过 `getException()` 和 `getCause()` 读取。

## 示例

**`Class.forName` 找不到类**

<!-- doctest java/lang/ClassNotFoundException/ClassNotFoundExceptionBasics.java#forName-missing-class -->
```java
try {
    Class.forName("com.example.DoesNotExist");
} catch (ClassNotFoundException e) {
    System.out.println("类名: " + e.getClass().getName());
// => 类名: java.lang.ClassNotFoundException
    System.out.println("消息: " + e.getMessage());
// => 消息: com.example.DoesNotExist
    System.out.println("getCause(): " + e.getCause());
// => getCause(): null
    System.out.println("getException(): " + e.getException());
// => getException(): null
}

ClassLoader loader = ClassLoader.getSystemClassLoader();
try {
    loader.loadClass("com.example.AlsoMissing");
} catch (ClassNotFoundException e) {
    System.out.println("loadClass 消息: " + e.getMessage());
// => loadClass 消息: com.example.AlsoMissing
}
```
<!-- /doctest -->

异常消息就是加载失败的全限定名，`getCause()` 与 `getException()` 在没有附带底层异常时都返回 `null`。`ClassLoader.loadClass` 失败时消息同样是那个类名。

**按父类 `ReflectiveOperationException` 捕获**

<!-- doctest java/lang/ClassNotFoundException/ClassNotFoundExceptionBasics.java#catch-as-ReflectiveOperationException -->
```java
try {
    Class.forName("com.example.NoSuchType");
} catch (ReflectiveOperationException e) {
    System.out.println("按 ReflectiveOperationException 捕获 -> " + e.getClass().getSimpleName());
// => 按 ReflectiveOperationException 捕获 -> ClassNotFoundException
    System.out.println("是受检异常，编译期由 throws 声明约束: " + (e instanceof Exception));
// => 是受检异常，编译期由 throws 声明约束: true
}
```
<!-- /doctest -->

{{Members java.lang.ClassNotFoundException}}

## 版本兼容性

{{Compat java.lang.ClassNotFoundException}}

{{MemberCompat java.lang.ClassNotFoundException}}

## 参见

- [`java.lang`](../index.md) —— 本包全部类型
- [`ReflectiveOperationException`](../ReflectiveOperationException/index.md) —— 直接父类，其他反射异常的共同父类
- [`NoClassDefFoundError`](../NoClassDefFoundError/index.md) —— 类定义缺失时抛出的错误，注意与受检异常区分
- [`ClassLoader`](../ClassLoader/index.md) —— `loadClass` / `findSystemClass` 的所在
- {{Jref java.lang.Class#forName}} —— 按名字加载类最常用的入口
- [`ClassNotFoundException(...)`](constructors/) —— 三个构造器
- {{Jref java.lang.ClassNotFoundException#getCause}} / {{Jref java.lang.ClassNotFoundException#getException}} —— 取出加载类时抛出的底层异常
