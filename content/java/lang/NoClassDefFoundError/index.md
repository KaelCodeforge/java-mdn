---
title: NoClassDefFoundError
compat: java.lang.NoClassDefFoundError
---

# NoClassDefFoundError

**`NoClassDefFoundError`** 表示 Java 虚拟机或类加载器在尝试加载某个类的定义时，找不到该类的定义。

```java
public class NoClassDefFoundError extends LinkageError
```

## 描述

官方 javadoc 的定义是：如果 Java 虚拟机或 `ClassLoader` 实例尝试加载某个类的定义——作为普通方法调用的一部分，或作为使用 `new` 表达式创建新实例的一部分——却找不到该类的定义，就抛出 `NoClassDefFoundError`。官方还强调了时间上的对比：被查找的类定义在当前正在执行的类被编译时是存在的，但现在已经无法找到。

**两种常见触发方式。** 一是运行时类路径上确实缺少这个类：编译时依赖的 jar 没有打进运行环境，或者打包时漏掉了某个类。二是**类初始化失败留下的结果**：某个类的静态初始化器或静态变量初始化表达式抛出了异常，第一次访问时 JVM 抛出 `ExceptionInInitializerError` 并把这个类标记为初始化失败；之后再次访问同一个类时，不会重试初始化，而是直接抛出 `NoClassDefFoundError`。

**它是 `Error` 而不是 `Exception`。** `NoClassDefFoundError` 继承自 `LinkageError`，再往上继承 `Error`，属于非受检错误，不需要在方法签名里声明 `throws`。它说明的是类定义在运行时不可用，通常属于部署或类路径问题，程序一般无法在捕获后继续正常执行；在隔离加载类或加载可选组件的场景里，可以在边界处捕获并记录类名，便于定位缺失的依赖或初始化失败的原因。

**与 `ClassNotFoundException` 的区别。**

| 异常 | 何时抛出 | 受检性 |
|---|---|---|
| `NoClassDefFoundError` | 运行时隐式加载类失败，或类之前初始化失败 | 非受检的 `Error` |
| `ClassNotFoundException` | 显式调用 `Class.forName`、`ClassLoader.loadClass` 等方法找不到类 | 受检的 `Exception` |
| `ExceptionInInitializerError` | 类第一次初始化时静态初始化抛出异常 | 非受检的 `Error` |

**排查思路。** 看错误信息里给出的类名，确认它是否在运行时类路径中、版本是否一致；如果类其实存在，检查这个类的静态初始化代码是否曾经失败过（此时异常信息往往只有类名，需要另外找到初始化失败的原始异常）。

**构造对象。** 它有两个构造器：无参构造器和 `NoClassDefFoundError(String)`，详见 [`NoClassDefFoundError(...)`](constructors/index.md)。

## 示例

**静态初始化失败后再次访问**

<!-- doctest java/lang/NoClassDefFoundError/NoClassDefFoundErrorBasics.java#initialization-failure -->
```java
try {
    int value = BrokenConfig.VALUE;
    if (value < 0) {
        throw new AssertionError();
    }
} catch (ExceptionInInitializerError e) {
    System.out.println("首次访问 -> " + e.getClass().getSimpleName());
// => 首次访问 -> ExceptionInInitializerError
}
try {
    int value = BrokenConfig.VALUE;
    if (value < 0) {
        throw new AssertionError();
    }
} catch (NoClassDefFoundError e) {
    System.out.println("再次访问 -> " + e.getClass().getName());
// => 再次访问 -> java.lang.NoClassDefFoundError
    System.out.println("是 LinkageError -> " + (e instanceof LinkageError));
// => 是 LinkageError -> true
    System.out.println("是 Error -> " + (e instanceof Error));
// => 是 Error -> true
}
```
<!-- /doctest -->

**手工抛出并按 `LinkageError` 捕获**

<!-- doctest java/lang/NoClassDefFoundError/NoClassDefFoundErrorBasics.java#throw-and-catch -->
```java
try {
    throw new NoClassDefFoundError("找不到类的定义");
} catch (LinkageError e) {
    System.out.println("按 LinkageError 捕获 -> " + e.getClass().getName());
// => 按 LinkageError 捕获 -> java.lang.NoClassDefFoundError
    System.out.println("getMessage() -> " + e.getMessage());
// => getMessage() -> 找不到类的定义
}
```
<!-- /doctest -->

{{Members java.lang.NoClassDefFoundError}}

## 版本兼容性

{{Compat java.lang.NoClassDefFoundError}}

{{MemberCompat java.lang.NoClassDefFoundError}}

## 参见

- [`java.lang`](../index.md) —— 本包全部类型
- [`LinkageError`](../LinkageError/index.md) —— 直接父类
- [`ExceptionInInitializerError`](../ExceptionInInitializerError/index.md) —— 类第一次初始化失败时抛出
- [`ClassNotFoundException`](../ClassNotFoundException/index.md) —— 显式加载类时找不到类
- {{Jref java.lang.Throwable#getMessage}} —— 读取详细消息
- [`NoClassDefFoundError(...)`](constructors/index.md) —— 两个构造器
