---
title: AbstractMethodError
compat: java.lang.AbstractMethodError
---

# AbstractMethodError

**`AbstractMethodError`** 在应用程序试图调用一个抽象方法时抛出，通常是因为某个类的定义在该调用方编译之后发生了不兼容的变化。

## 描述

官方定义：当应用程序试图调用一个抽象方法时抛出该错误。通常这个错误会在编译期被发现；只有当某个类的定义自当前执行的方法上次编译以来发生了不兼容的变化时，这个错误才可能在运行期发生。

正常编译时，编译器会发现“调用了抽象方法”这类错误，所以这个错误在运行期才会冒出来，而且几乎总是**二进制不兼容**造成的：编译时还存在的方法体，到了运行期已经变成了抽象方法；或者接口后来新增了一个抽象方法，而老实现类是在那之前编译的，没有覆盖它。此时执行调用的一方拿着旧的字节码，找不到具体实现，虚拟机就抛出 `AbstractMethodError`。

```java
public class AbstractMethodError extends IncompatibleClassChangeError
```

它是 `IncompatibleClassChangeError` 的子类，再往上属于 `LinkageError`、`Error`，因此是**非受检的**：`catch (Exception e)` 接不住它，必须捕获 `Error` 或它本身。它也不该被普通业务代码捕获，常见的处理方式是在部署或依赖版本上排查，确保接口和实现类来自兼容的版本，而不是在运行期兜底吞掉。

它有两个构造器：无参构造器给出没有明细消息的实例，带 `String` 参数的构造器把该字符串作为 `getMessage()` 的消息。由于这个错误一般由虚拟机在链接/调用时生成，业务代码里用构造器创建它主要是测试或模拟场景。

## 示例

<!-- doctest java/lang/AbstractMethodError/AbstractMethodErrorBasics.java#intro -->
```java
AbstractMethodError e1 = new AbstractMethodError();
System.out.println("无参构造的消息: " + e1.getMessage());
// => 无参构造的消息: null
System.out.println("是 Error 吗: " + (e1 instanceof Error));
// => 是 Error 吗: true
System.out.println("是 Throwable 吗: " + (e1 instanceof Throwable));
// => 是 Throwable 吗: true
```
<!-- /doctest -->

{{Members java.lang.AbstractMethodError}}

## 版本兼容性

{{Compat java.lang.AbstractMethodError}}

{{MemberCompat java.lang.AbstractMethodError}}

## 参见

- [`AbstractMethodError` 构造器](./constructors/index.md) —— 两个构造器的用法与参数
- [`IncompatibleClassChangeError`](../IncompatibleClassChangeError/index.md) —— 直接父类，编译后类定义不兼容时的通用错误
- [`LinkageError`](../LinkageError/index.md) —— 更上层的链接错误
- [`Error`](../Error/index.md) —— 非受检 Throwable 的根
- [`java.lang`](../index.md) —— 本包全部类型
