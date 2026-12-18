---
title: LinkageError
compat: java.lang.LinkageError
---

# LinkageError

**`LinkageError`** 是所有链接阶段错误的共同父类：某个类依赖另一个类，而后者在该类编译之后发生了不兼容的改动时，它的子类就会报告错误。

```java
public class LinkageError extends Error
```

## 描述

`LinkageError` 的子类表示：一个类对另一个类存在某种依赖，但是被依赖的类在前者编译之后发生了不兼容的变化。类的加载、链接和初始化由 Java 虚拟机在运行时完成，编译期检查过的依赖在运行期可能已经变样：少了方法、字段类型改了、继承了不兼容的父类、实现接口的签名变了，等等。

**它属于 `Error` 而不是 `Exception`。** `LinkageError` 直接继承自 `Error`，是非受检的错误，不需要也不应该在方法签名里声明 `throws`。链接错误意味着运行时看到的类定义与编译时不一致，通常属于部署、类路径或字节码版本的问题，捕获后一般也无法让程序继续正常运行；在隔离加载类的场景（插件、容器、脚本引擎）里，可以在边界处捕获并记录详细信息。

**常见的子类。** `LinkageError` 本身通常不直接抛出，实际看到的是它的子类：

| 子类 | 含义 |
|---|---|
| `NoClassDefFoundError` | 运行时找不到某个类的定义 |
| `ExceptionInInitializerError` | 类的静态初始化过程中抛出了异常 |
| `BootstrapMethodError` | `invokedynamic` 的 bootstrap 方法解析或执行失败 |
| `UnsupportedClassVersionError` | 类文件的版本高于当前运行时支持的版本 |
| `VerifyError` | 类文件在验证阶段未通过 |
| `IncompatibleClassChangeError` | 类定义发生了不兼容的改动 |
| `AbstractMethodError` | 调用了抽象方法，实现类没有覆盖它 |
| `NoSuchMethodError` / `NoSuchFieldError` | 运行时找不到编译时存在的某个方法或字段 |

**排查思路。** 出现链接错误时，先核对运行时的类路径：是不是加载了不同版本的 jar、同一个类有多个副本，或者依赖包编译时与运行时的版本不一致。错误信息里的类名与方法/字段签名通常能直接指出哪一处依赖对不上。

**构造对象。** 它有三个构造器：无参、只带详细消息、同时带详细消息与 cause；详见 [`LinkageError(...)`](constructors/index.md)。

## 示例

**自定义子类并按 `LinkageError` 捕获**

<!-- doctest java/lang/LinkageError/LinkageErrorBasics.java#subclass-and-catch -->
```java
try {
    throw new IncompatibleVersionError("依赖的类在编译后发生了不兼容的改动");
} catch (LinkageError e) {
    System.out.println("按 LinkageError 捕获 -> " + e.getClass().getName());
// => 按 LinkageError 捕获 -> LinkageErrorBasics$IncompatibleVersionError
    System.out.println("getMessage() -> " + e.getMessage());
// => getMessage() -> 依赖的类在编译后发生了不兼容的改动
    System.out.println("是 Error -> " + (e instanceof Error));
// => 是 Error -> true
    System.out.println("是 Exception -> " + Exception.class.isInstance(e));
// => 是 Exception -> false
}
```
<!-- /doctest -->

**它是 `Error` 而不是 `Exception`**

<!-- doctest java/lang/LinkageError/LinkageErrorBasics.java#known-subclasses -->
```java
LinkageError bootstrap = new BootstrapMethodError("bootstrap 方法失败");
LinkageError noClass = new NoClassDefFoundError("找不到类定义");
System.out.println("BootstrapMethodError 是 LinkageError -> " + (bootstrap instanceof LinkageError));
// => BootstrapMethodError 是 LinkageError -> true
System.out.println("NoClassDefFoundError 是 LinkageError -> " + (noClass instanceof LinkageError));
// => NoClassDefFoundError 是 LinkageError -> true
```
<!-- /doctest -->

**直接抛出 `LinkageError`**

<!-- doctest java/lang/LinkageError/LinkageErrorBasics.java#throw-and-catch -->
```java
try {
    throw new LinkageError("链接阶段失败");
} catch (Throwable e) {
    System.out.println("按 Throwable 捕获 -> " + e.getClass().getName());
// => 按 Throwable 捕获 -> java.lang.LinkageError
    System.out.println("消息 -> " + e.getMessage());
// => 消息 -> 链接阶段失败
}
```
<!-- /doctest -->

{{Members java.lang.LinkageError}}

## 版本兼容性

{{Compat java.lang.LinkageError}}

{{MemberCompat java.lang.LinkageError}}

## 参见

- [`java.lang`](../index.md) —— 本包全部类型
- [`Error`](../Error/index.md) —— 直接父类
- [`NoClassDefFoundError`](../NoClassDefFoundError/index.md) —— 运行时找不到类定义
- [`ExceptionInInitializerError`](../ExceptionInInitializerError/index.md) —— 静态初始化失败
- [`BootstrapMethodError`](../BootstrapMethodError/index.md) —— `invokedynamic` 的 bootstrap 方法失败
- [`LinkageError(...)`](constructors/index.md) —— 三个构造器
