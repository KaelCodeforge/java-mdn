---
title: ExceptionInInitializerError
compat: java.lang.ExceptionInInitializerError
---

# ExceptionInInitializerError

**`ExceptionInInitializerError`** 表示静态初始化器里发生了意料之外的异常：在求值静态初始化块或静态变量初始化表达式时抛出了异常，JVM 用这个错误把它包装起来。

```java
public class ExceptionInInitializerError extends LinkageError
```

## 描述

`ExceptionInInitializerError` 发出的信号是：某个类的静态初始化过程中出现了意料之外的异常。当一个类初始化时，求值它的静态初始化块（`static { ... }`）或静态变量的初始化表达式（`static final int VALUE = load();`）过程中抛出了异常，就会抛出这个错误来指明失败发生在哪里。

**类初始化失败时的行为。** 按 Java 语言的初始化规则：

- 如果静态初始化过程中抛出的是 `Error` 或其子类的实例，就直接传播那个 `Error`，不再包装。
- 否则（抛出的是普通异常），JVM 创建一个 `ExceptionInInitializerError`，把原异常作为它的 cause（即下面说的“保存的 throwable 对象”）抛出。
- 同一个类的初始化只会尝试一次。第一次访问失败之后，该类被标记为初始化失败，之后再用到它的地方会在初始化时直接抛出 `NoClassDefFoundError`，而不是再次执行静态初始化；再次抛出时不会重复执行抛出异常的初始化代码。

**异常链。** 这个错误后来经过改造以符合通用的异常链机制：构造时可以保存一个 “saved throwable object”，通过 `getException()` 读取；现在它被称为 *cause*，也可以通过 `Throwable.getCause()` 读取。两个方法读取的是同一个字段，返回同一个对象。

**它属于错误而不是异常。** 它继承自 `LinkageError`（`LinkageError` 又继承 `Error`），所以是非受检的 `Error`，不需要在 `throws` 里声明；通常也不应该捕获后继续运行，因为出错的那个类处于初始化失败状态，后续使用它只会得到 `NoClassDefFoundError`。如果确实需要在一个隔离场景里容错（例如类加载插件、可选的配置类），可以在边界处捕获它并记录 `getCause()` 里的原始异常。

**与 `NoClassDefFoundError` 的关系。** 两者都是 `LinkageError` 的子类：`ExceptionInInitializerError` 是“类找到了，但静态初始化抛了异常”；初始化失败后继续访问同一个类时看到的是 `NoClassDefFoundError`。

**构造器。** 它有三个构造器：无参、只带详细消息、带一个 `Throwable` 把它保存为原因；详见 [`ExceptionInInitializerError(...)`](constructors/index.md)。三个构造器都禁止之后再调用 `initCause`（会抛 `IllegalStateException`）。

## 示例

**静态初始化抛异常**

<!-- doctest java/lang/ExceptionInInitializerError/ExceptionInInitializerErrorBasics.java#static-initializer-failure -->
```java
ExceptionInInitializerError failure = null;
try {
    int value = BrokenConfig.VALUE;
} catch (ExceptionInInitializerError e) {
    failure = e;
}
System.out.println("抛出: " + failure.getClass().getName());
// => 抛出: java.lang.ExceptionInInitializerError
System.out.println("getMessage(): " + failure.getMessage());
// => getMessage(): null
System.out.println("getCause().getMessage(): " + failure.getCause().getMessage());
// => getCause().getMessage(): 配置文件缺失
System.out.println("getException() == getCause(): " + (failure.getException() == failure.getCause()));
// => getException() == getCause(): true
System.out.println("getCause() 类型: " + failure.getCause().getClass().getSimpleName());
// => getCause() 类型: IllegalStateException
```
<!-- /doctest -->

第一次访问触发类初始化，静态字段的初始化方法抛出 `IllegalStateException`，JVM 把它包装成 `ExceptionInInitializerError` 抛出；原异常可以通过 `getCause()` 或 `getException()` 取回，此时 `getMessage()` 是 `null`。

**再次访问同一个类得到 `NoClassDefFoundError`**

<!-- doctest java/lang/ExceptionInInitializerError/ExceptionInInitializerErrorBasics.java#second-access-error -->
```java
String secondAccess = "没有抛出";
try {
    int value = BrokenConfig.VALUE;
} catch (ExceptionInInitializerError e) {
    secondAccess = "再次得到 ExceptionInInitializerError";
} catch (NoClassDefFoundError e) {
    secondAccess = "再次访问同一个类: " + e.getClass().getSimpleName();
}
System.out.println(secondAccess);
// => 再次访问同一个类: NoClassDefFoundError
```
<!-- /doctest -->

{{Members java.lang.ExceptionInInitializerError}}

## 版本兼容性

{{Compat java.lang.ExceptionInInitializerError}}

{{MemberCompat java.lang.ExceptionInInitializerError}}

## 参见

- [`java.lang`](../index.md) —— 本包全部类型
- [`LinkageError`](../LinkageError/index.md) —— 直接父类，链接期错误的共同父类
- [`NoClassDefFoundError`](../NoClassDefFoundError/index.md) —— 初始化失败后再次访问同一个类时抛出的错误
- [`Error`](../Error/index.md) —— 错误分支的根类
- {{Jref java.lang.ExceptionInInitializerError#getCause}} —— 取出导致初始化失败的异常
- {{Jref java.lang.ExceptionInInitializerError#getException}} —— 旧式方法，返回同一个异常
- [`ExceptionInInitializerError(...)`](constructors/index.md) —— 三个构造器
