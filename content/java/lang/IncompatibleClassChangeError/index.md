---
title: IncompatibleClassChangeError
compat: java.lang.IncompatibleClassChangeError
---

# IncompatibleClassChangeError

**`IncompatibleClassChangeError`** 表示某个类的定义发生了不兼容的变更，导致当前正在执行的方法所依赖的类定义与编译时看到的对不上。

```java
public class IncompatibleClassChangeError extends LinkageError
```

## 描述

当某个类的定义发生了不兼容变更（incompatible class change）时抛出 `IncompatibleClassChangeError`。javadoc 的说明是：当前正在执行的方法所依赖的某个类，其定义在运行时已经发生了变化。

**什么是「不兼容的类变更」。** 典型情形是编译一个类时与运行时的版本不一致，例如：

- 某个类型原本是类，后来改成了接口（或反过来），而调用方仍按旧形态使用它；
- 字段或方法从静态改成了实例成员（或反过来），旧的字节码仍按原来的方式访问；
- 父类、实现的接口被改变，或者被依赖的方法、字段被删掉；
- 同一个类在不同 classpath 位置存在多个版本，运行时加载到了与编译时不匹配的那一个。

**它是一组具体链接错误的父类。** 继承链是 `IncompatibleClassChangeError` → `LinkageError` → `Error`，属于错误（`Error`）而不是受检异常，通常不应捕获后继续运行。虚拟机在具体场景下抛出的是它的子类，例如找不到字段时的 `NoSuchFieldError`、找不到方法时的 `NoSuchMethodError`、访问权限不符时的 `IllegalAccessError`、抽象方法未实现时的 `AbstractMethodError`，以及用 `new` 实例化抽象类或接口时的 [`InstantiationError`](../InstantiationError/index.md)。需要集中记录链接问题时可以捕获 `LinkageError` 或 `IncompatibleClassChangeError`。

**怎么处理。** 这类错误几乎总是部署或构建问题，而不是代码里某个分支的运行时错误：清理构建产物重新编译、确认运行时的 classpath 中只有预期版本的类，并保证依赖的版本彼此匹配。

**构造对象。** 它有两个构造器：无参构造器和 `IncompatibleClassChangeError(String)`，详见 [`IncompatibleClassChangeError(...)`](constructors/)。

## 示例

**手工构造并抛出**

<!-- doctest java/lang/IncompatibleClassChangeError/IncompatibleClassChangeErrorBasics.java#manual-throw -->
```java
try {
    throw new IncompatibleClassChangeError("类定义发生了不兼容变更");
} catch (LinkageError e) {
    System.out.println("按 LinkageError 捕获 -> " + e.getClass().getName());
// => 按 LinkageError 捕获 -> java.lang.IncompatibleClassChangeError
    System.out.println("消息 -> " + e.getMessage());
// => 消息 -> 类定义发生了不兼容变更
    System.out.println("是 Error -> " + (e instanceof Error));
// => 是 Error -> true
}
```
<!-- /doctest -->

**继承关系**

<!-- doctest java/lang/IncompatibleClassChangeError/IncompatibleClassChangeErrorBasics.java#hierarchy -->
```java
IncompatibleClassChangeError error = new IncompatibleClassChangeError();
System.out.println("直接父类 -> " + error.getClass().getSuperclass().getName());
// => 直接父类 -> java.lang.LinkageError
System.out.println("祖父类 -> " + error.getClass().getSuperclass().getSuperclass().getName());
// => 祖父类 -> java.lang.Error
```
<!-- /doctest -->

**按 `Error` 捕获**

<!-- doctest java/lang/IncompatibleClassChangeError/IncompatibleClassChangeErrorBasics.java#caught-as-error -->
```java
try {
    throw new IncompatibleClassChangeError();
} catch (Error e) {
    System.out.println("按 Error 捕获 -> " + e.getClass().getSimpleName());
// => 按 Error 捕获 -> IncompatibleClassChangeError
    System.out.println("getMessage() -> " + e.getMessage());
// => getMessage() -> null
}
```
<!-- /doctest -->

{{Members java.lang.IncompatibleClassChangeError}}

## 版本兼容性

{{Compat java.lang.IncompatibleClassChangeError}}

{{MemberCompat java.lang.IncompatibleClassChangeError}}

## 参见

- [`java.lang`](../index.md) —— 本包全部类型
- [`LinkageError`](../LinkageError/index.md) —— 直接父类，所有链接相关错误的父类
- [`InstantiationError`](../InstantiationError/index.md) —— `new` 实例化抽象类或接口时的子类
- [`NoSuchFieldError`](../NoSuchFieldError/index.md) —— 字段缺失时的子类
- [`NoSuchMethodError`](../NoSuchMethodError/index.md) —— 方法缺失时的子类
