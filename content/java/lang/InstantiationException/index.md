---
title: InstantiationException
compat: java.lang.InstantiationException
---

# InstantiationException

**`InstantiationException`** 表示应用程序通过反射（`Class` 的 `newInstance` 方法）创建实例时，指定的类对象无法被实例化。

```java
public class InstantiationException extends ReflectiveOperationException
```

## 描述

当应用程序试图用 `Class` 的 `newInstance` 方法创建某个类的实例，而指定的类对象无法实例化时，抛出 `InstantiationException`。javadoc 列出的失败原因包括但不限于：

- 该 `Class` 对象表示的是抽象类、接口、数组类、基本类型或 `void`；
- 该类没有无参（nullary）构造器。

这些情况有一个共同点：`Class.newInstance()` 只能调用目标类的无参构造器，而上述目标要么根本不能用 `new` 创建实例，要么没有可用的无参构造器。异常消息可能包含类名，也可能为 `null`，不应依赖消息内容判断原因。

**它是受检异常。** 继承链是 `InstantiationException` → `ReflectiveOperationException` → `Exception` → `Throwable`，调用 `Class.newInstance()` 时必须捕获它或将其列入方法签名的 `throws` 子句。`ReflectiveOperationException` 是反射相关受检异常的共同父类（`IllegalAccessException`、`NoSuchMethodException`、`ClassNotFoundException` 等都在同一体系下），需要统一处理反射失败时可以捕获它。

**与相邻异常的区别：**

| 异常 | 含义 |
|---|---|
| `InstantiationException` | 目标类无法被实例化：抽象类、接口、数组、基本类型、没有无参构造器等 |
| `IllegalAccessException` | 类本身或它的无参构造器不可访问 |
| [`InstantiationError`](../InstantiationError/index.md) | 运行时类定义不兼容变更导致 `new` 字节码失败，属于 `Error` |

如果目标类有带参数的构造器，或者需要挑选特定的构造器，应改用 `Class.getConstructor(...)` 取得 `Constructor` 对象再调用 `newInstance(...)`，而不是依赖无参的 `Class.newInstance()`。

**构造对象。** 它有两个构造器：无参构造器和 `InstantiationException(String)`，详见 [`InstantiationException(...)`](constructors/)。

## 示例

**抽象类无法实例化**

<!-- doctest java/lang/InstantiationException/InstantiationExceptionBasics.java#abstract-class -->
```java
try {
    Shape.class.newInstance();
} catch (InstantiationException e) {
    System.out.println("抽象类 newInstance -> " + e.getClass().getName());
// => 抽象类 newInstance -> java.lang.InstantiationException
    System.out.println("是 ReflectiveOperationException -> " + (e instanceof ReflectiveOperationException));
// => 是 ReflectiveOperationException -> true
} catch (IllegalAccessException e) {
    System.out.println("IllegalAccessException -> " + e.getMessage());
}
```
<!-- /doctest -->

**接口无法实例化**

<!-- doctest java/lang/InstantiationException/InstantiationExceptionBasics.java#interface -->
```java
try {
    Runnable.class.newInstance();
} catch (InstantiationException e) {
    System.out.println("接口 newInstance -> " + e.getClass().getSimpleName());
// => 接口 newInstance -> InstantiationException
} catch (IllegalAccessException e) {
    System.out.println("IllegalAccessException -> " + e.getMessage());
}
```
<!-- /doctest -->

**没有无参构造器**

<!-- doctest java/lang/InstantiationException/InstantiationExceptionBasics.java#no-nullary-constructor -->
```java
try {
    NoNullary.class.newInstance();
} catch (InstantiationException e) {
    System.out.println("没有无参构造器 -> " + e.getClass().getSimpleName());
// => 没有无参构造器 -> InstantiationException
} catch (IllegalAccessException e) {
    System.out.println("IllegalAccessException -> " + e.getMessage());
}
```
<!-- /doctest -->

**数组类型无法实例化**

<!-- doctest java/lang/InstantiationException/InstantiationExceptionBasics.java#array-class -->
```java
try {
    int[].class.newInstance();
} catch (InstantiationException e) {
    System.out.println("数组类型 newInstance -> " + e.getClass().getSimpleName());
// => 数组类型 newInstance -> InstantiationException
} catch (IllegalAccessException e) {
    System.out.println("IllegalAccessException -> " + e.getMessage());
}
```
<!-- /doctest -->

{{Members java.lang.InstantiationException}}

## 版本兼容性

{{Compat java.lang.InstantiationException}}

{{MemberCompat java.lang.InstantiationException}}

## 参见

- [`java.lang`](../index.md) —— 本包全部类型
- [`ReflectiveOperationException`](../ReflectiveOperationException/index.md) —— 直接父类
- [`IllegalAccessException`](../IllegalAccessException/index.md) —— 类或构造器不可访问时的同类受检异常
- [`InstantiationError`](../InstantiationError/index.md) —— 非受检的 `Error`，由不兼容类变更引起
- {{Jref java.lang.Class#newInstance}} —— 触发本异常的反射方法
