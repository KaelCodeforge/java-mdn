---
title: CloneNotSupportedException
compat: java.lang.CloneNotSupportedException
---

# CloneNotSupportedException

**`CloneNotSupportedException`** 在调用 `Object.clone()` 克隆对象、而该对象的类没有实现 `Cloneable` 接口时抛出，是受检异常。

```java
public class CloneNotSupportedException extends Exception
```

## 描述

javadoc 说明了两层含义：

1. 表示类 `Object` 中的 `clone` 方法被调用以克隆一个对象，但该对象所属的类没有实现 `Cloneable` 接口。
2. 重写了 `clone` 方法的应用也可以主动抛出这个异常，表示某个对象无法被克隆，或者不应该被克隆。

**`Object.clone()` 的约定。** `Object` 提供的 `clone()` 是 `protected` 的，方法体里先检查当前对象的运行期类是否实现了 `Cloneable`：实现了，就按字段逐个做浅拷贝并返回新对象；没实现，就抛出 `CloneNotSupportedException`。注意判断依据是**运行期类型**，而不是调用处的静态类型；子类实现了 `Cloneable`，通过父类引用调用 `clone` 依然可以成功。

`Object.clone()` 抛出的实例把当前对象的类名作为详细消息（例如 `getMessage()` 返回 `com.example.Plain`），方便定位是哪个类没有声明 `Cloneable`。

**为什么要显式声明 `Cloneable`。** `Cloneable` 是一个没有方法的标记接口，实现它就相当于向 `Object.clone()` 声明“这个类允许被克隆”。这是一个有意设计的约定：如果一个类没有声明 `Cloneable`，通常意味着它的字段或语义不支持简单复制，调用 `super.clone()` 就应该失败而不是悄悄复制出一份。要实现克隆，类应该实现 `Cloneable` 并重写 `clone()`，把返回类型收窄为自身类型，把 `protected` 放宽为 `public`。

**受检异常。** 它继承自 `Exception`，属于受检异常：任何调用可能抛出 `CloneNotSupportedException` 的方法（例如 `Object.clone()` 或声明了 `throws CloneNotSupportedException` 的 `clone()`）都必须在方法签名里声明 `throws`，或者在调用处用 `try/catch` 捕获。

**数组。** 按照惯例，数组类虽然没有显式写 `implements Cloneable`，但它们的 `clone()` 方法直接返回一个浅拷贝的新数组，不会抛出本异常。

**构造对象。** 它有两个构造器：无参构造器和 `CloneNotSupportedException(String)`，详见 [`CloneNotSupportedException(...)`](constructors/)。

## 示例

**没实现 `Cloneable` 时调用 `super.clone()`**

<!-- doctest java/lang/CloneNotSupportedException/CloneNotSupportedExceptionBasics.java#clone-without-cloneable -->
```java
try {
    new Plain().copy();
} catch (CloneNotSupportedException e) {
    System.out.println("未实现 Cloneable -> " + e.getClass().getName());
// => 未实现 Cloneable -> java.lang.CloneNotSupportedException
    System.out.println("getMessage() -> " + e.getMessage());
// => getMessage() -> CloneNotSupportedExceptionBasics$Plain
    System.out.println("是 Exception -> " + (e instanceof Exception));
// => 是 Exception -> true
}
```
<!-- /doctest -->

**实现 `Cloneable` 后正常克隆**

<!-- doctest java/lang/CloneNotSupportedException/CloneNotSupportedExceptionBasics.java#clone-with-cloneable -->
```java
Copyable original = new Copyable(42);
try {
    Copyable copy = original.clone();
    System.out.println("克隆出的值 -> " + copy.value);
// => 克隆出的值 -> 42
    System.out.println("是同一个对象吗 -> " + (copy == original));
// => 是同一个对象吗 -> false
} catch (CloneNotSupportedException e) {
    System.out.println("不会走到这里");
}
```
<!-- /doctest -->

**重写 `clone()` 主动拒绝克隆**

<!-- doctest java/lang/CloneNotSupportedException/CloneNotSupportedExceptionBasics.java#custom-throw -->
```java
try {
    new Refusing().clone();
} catch (Exception e) {
    System.out.println("按 Exception 捕获 -> " + e.getClass().getSimpleName());
// => 按 Exception 捕获 -> CloneNotSupportedException
    System.out.println("消息 -> " + e.getMessage());
// => 消息 -> 这个对象不允许被克隆
}
```
<!-- /doctest -->

{{Members java.lang.CloneNotSupportedException}}

## 版本兼容性

{{Compat java.lang.CloneNotSupportedException}}

{{MemberCompat java.lang.CloneNotSupportedException}}

## 参见

- [`CloneNotSupportedException(...)`](constructors/) —— 两个构造器的用法与参数
- [`Exception`](../Exception/index.md) —— 直接父类
- [`Cloneable`](../Cloneable/index.md) —— 标记接口，实现后才允许被 `Object.clone()` 克隆
- {{Jref java.lang.Object#clone}} —— 可能抛出本异常的克隆方法
- [`java.lang`](../index.md) —— 本包全部类型
