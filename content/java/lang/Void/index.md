---
title: Void
compat: java.lang.Void
---

# Void

**`Void`** 是一个不可实例化的占位类，用来持有表示 Java 关键字 `void` 的 `Class` 对象引用。

```java
public final class Void
```

## 描述

javadoc 的说明是：`Void` 类是一个不可实例化的占位类，用来持有表示 Java 关键字 `void` 的 `Class` 对象引用。

`void` 是关键字而不是类型名，不能在泛型、反射之外当作普通类型书写。`Void` 就是它在类体系里的对应物：它没有任何实例，只有一个静态字段 [`TYPE`](TYPE/)，指向 `void.class`。类本身被声明为 `final`，构造器是私有的，所以 `Void` 既不能被继承，也不能通过 `new` 创建实例：`Void.class.getConstructors().length` 为 `0`。

**两个容易混淆的 `Class` 对象。**

| 写法 | 代表的类型 | `getName()` | `isPrimitive()` |
|---|---|---|---|
| `Void.TYPE`（即 `void.class`） | 基本类型 `void` | `"void"` | `true` |
| `Void.class` | 类 `java.lang.Void` | `"java.lang.Void"` | `false` |

反射里判断一个方法有没有返回值要用 `Void.TYPE` 与 `Method.getReturnType()` 比较；`Void.class` 只对应源码里显式声明返回类型为 `Void` 的方法。

**泛型里的「无返回值」。** 泛型类型参数不能写 `void`，需要表达能力时就用包装类型 `Void`：例如 `Callable<Void>` 的 `call()` 只能返回 `null`，`Future<Void>`、`CompletableFuture<Void>` 用来表示「只关心完成、不关心结果」的异步任务，`Map` 的某些值类型也用它占位。此时字段的值始终只能是 `null`，不要试图创建 `Void` 的实例，也不要在比较时解引用它。

**与包装类的关系。** `Void` 不像 `Integer`、`Boolean` 那样包装了基本值：`void` 没有值，所以 `Void` 也没有对应的 `valueOf`、`xxxValue` 之类的方法，只有一个 `TYPE` 字段。需要把「没有返回值」放进对象模型时，直接返回 `null`，类型声明用 `Void` 即可。

## 示例

**`Void.TYPE` 就是 `void.class`**

<!-- doctest java/lang/Void/VoidJob106.java#void-type -->
```java
System.out.println("Void.TYPE == void.class -> " + (Void.TYPE == void.class));
// => Void.TYPE == void.class -> true
System.out.println("Void.TYPE.getName() -> " + Void.TYPE.getName());
// => Void.TYPE.getName() -> void
System.out.println("Void.TYPE.isPrimitive() -> " + Void.TYPE.isPrimitive());
// => Void.TYPE.isPrimitive() -> true
System.out.println("Void.TYPE == Void.class -> " + (Void.TYPE == Void.class));
// => Void.TYPE == Void.class -> false
```
<!-- /doctest -->

**`Void.class` 代表 `Void` 类本身**

<!-- doctest java/lang/Void/VoidJob106.java#class-object -->
```java
System.out.println("Void.class.getName() -> " + Void.class.getName());
// => Void.class.getName() -> java.lang.Void
System.out.println("Void.class.isPrimitive() -> " + Void.class.isPrimitive());
// => Void.class.isPrimitive() -> false
System.out.println("Void.class.getSimpleName() -> " + Void.class.getSimpleName());
// => Void.class.getSimpleName() -> Void
```
<!-- /doctest -->

**反射：无返回值方法的返回类型**

<!-- doctest java/lang/Void/VoidJob106.java#reflection-return-type -->
```java
Method run = Runnable.class.getMethod("run");
System.out.println("Runnable.run 返回类型 -> " + run.getReturnType());
// => Runnable.run 返回类型 -> void
System.out.println("返回类型 == Void.TYPE -> " + (run.getReturnType() == Void.TYPE));
// => 返回类型 == Void.TYPE -> true
```
<!-- /doctest -->

**泛型占位：`Callable<Void>` 只返回 `null`**

<!-- doctest java/lang/Void/VoidJob106.java#generic-placeholder -->
```java
Callable<Void> task = new Callable<Void>() {
    public Void call() {
        return null;
    }
};
System.out.println("Callable<Void>.call() -> " + task.call());
// => Callable<Void>.call() -> null
```
<!-- /doctest -->

**没有公开构造器，无法实例化**

<!-- doctest java/lang/Void/VoidJob106.java#no-public-constructor -->
```java
System.out.println("公开构造器个数 -> " + Void.class.getConstructors().length);
// => 公开构造器个数 -> 0
System.out.println("声明的构造器个数 -> " + Void.class.getDeclaredConstructors().length);
// => 声明的构造器个数 -> 1
```
<!-- /doctest -->

{{Members java.lang.Void}}

## 版本兼容性

{{Compat java.lang.Void}}

{{MemberCompat java.lang.Void}}

## 参见

- [`Void.TYPE`](TYPE/) —— 表示 `void` 的 `Class` 对象
- {{Jref java.lang.Class#isPrimitive}} —— 判断 `Class` 是否表示基本类型
- {{Jref java.lang.Class#getConstructors}} —— 获取公开构造器
- {{Jref java.lang.Class#getDeclaredConstructors}} —— 获取全部声明的构造器
- [`java.lang`](../index.md) —— 本包全部类型
