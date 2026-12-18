---
title: NoSuchFieldException
compat: java.lang.NoSuchFieldException
---

# NoSuchFieldException

**`NoSuchFieldException`** 表示反射查找失败：指定的类里不存在给定名称的字段，由 `Class.getField`、`Class.getDeclaredField` 等反射 API 抛出。

```java
public class NoSuchFieldException extends ReflectiveOperationException
```

## 描述

`NoSuchFieldException` 表示一个类没有指定名称的字段。它是反射操作的受检异常：当代码通过 `Class` 按名称查找字段而找不到时抛出。

**两个查找入口的查找范围不同：**

| API | 查找范围 | 是否要求 `public` | 是否包含继承字段 |
|---|---|---|---|
| `Class.getField(String)` | 本类及父类、父接口中的字段 | 是，只找 `public` 字段 | 是 |
| `Class.getDeclaredField(String)` | 仅本类声明的字段 | 否，任何访问修饰符都可以 | 否 |

因此有两种常见的「字段明明存在却抛异常」：字段是私有的却用 `getField` 去查（`getField` 只认 `public` 字段，会抛 `NoSuchFieldException`，而不是 `IllegalAccessException`）；字段定义在父类里却用 `getDeclaredField` 去查（不会沿继承链查找）。名称区分大小写，拼写必须完全一致。

**它是受检异常。** `NoSuchFieldException` 继承自 `ReflectiveOperationException`，后者继承自 `Exception`。调用 `getField`、`getDeclaredField` 等反射 API 时必须捕获它，或者在方法签名里声明 `throws NoSuchFieldException`（或更通用的 `throws ReflectiveOperationException` / `Exception`）。反射操作的另一类受检异常（`ClassNotFoundException`、`NoSuchMethodException`、`IllegalAccessException` 等）都以 `ReflectiveOperationException` 为共同父类，可以用它统一接住。

**如何处理。** 捕获后应先核对字段名的大小写与拼写；确认字段是否真的声明在当前类上；非 `public` 字段改用 `getDeclaredField`，继承来的字段改为遍历父类（`Class.getSuperclass()`）查找，或者用 `getField` 查 `public` 字段。反射 API 抛出的异常消息通常就是缺失的字段名。

**与 `NoSuchFieldError` 的区别：**

| 对比项 | `NoSuchFieldException` | `NoSuchFieldError` |
|---|---|---|
| 父类 | `ReflectiveOperationException`（受检的 `Exception`） | `IncompatibleClassChangeError`（`Error`） |
| 典型来源 | 反射 API 按名称查找字段失败 | 已编译代码与运行时的类定义字段不兼容 |
| 是否受检 | 是，必须捕获或声明 | 否，不需要声明 `throws` |

**构造对象。** 它有两个构造器：无参构造器和 `NoSuchFieldException(String)`，详见 [`NoSuchFieldException(...)`](constructors/)。

## 示例

**`getDeclaredField` 找到私有字段**

<!-- doctest java/lang/NoSuchFieldException/NoSuchFieldExceptionBasics.java#reflection-get-declared-field -->
```java
Field declared = Account.class.getDeclaredField("balance");
System.out.println("getDeclaredField 找到私有字段 -> " + declared.getName());
// => getDeclaredField 找到私有字段 -> balance
System.out.println("字段类型 -> " + declared.getType().getSimpleName());
// => 字段类型 -> int
```
<!-- /doctest -->

**`getField` 找到公有字段**

<!-- doctest java/lang/NoSuchFieldException/NoSuchFieldExceptionBasics.java#reflection-get-public-field -->
```java
Field publicField = Account.class.getField("owner");
System.out.println("getField 找到公有字段 -> " + publicField.getName());
// => getField 找到公有字段 -> owner
```
<!-- /doctest -->

**字段不存在时抛出**

<!-- doctest java/lang/NoSuchFieldException/NoSuchFieldExceptionBasics.java#missing-declared-field -->
```java
try {
    Account.class.getDeclaredField("missing");
} catch (NoSuchFieldException e) {
    System.out.println("getDeclaredField 找不到 -> " + e.getClass().getName());
// => getDeclaredField 找不到 -> java.lang.NoSuchFieldException
    System.out.println("消息 -> " + e.getMessage());
// => 消息 -> missing
}
```
<!-- /doctest -->

**`getField` 不查找非 `public` 字段**

<!-- doctest java/lang/NoSuchFieldException/NoSuchFieldExceptionBasics.java#get-field-only-public -->
```java
try {
    Account.class.getField("balance");
} catch (NoSuchFieldException e) {
    System.out.println("getField 查私有字段 -> " + e.getClass().getSimpleName());
// => getField 查私有字段 -> NoSuchFieldException
    System.out.println("消息 -> " + e.getMessage());
// => 消息 -> balance
}
```
<!-- /doctest -->

**按父类 `ReflectiveOperationException` 捕获**

<!-- doctest java/lang/NoSuchFieldException/NoSuchFieldExceptionBasics.java#catch-as-reflective-operation-exception -->
```java
try {
    Account.class.getDeclaredField("noSuchField");
} catch (ReflectiveOperationException e) {
    System.out.println("按 ReflectiveOperationException 捕获 -> " + e.getClass().getName());
// => 按 ReflectiveOperationException 捕获 -> java.lang.NoSuchFieldException
    System.out.println("是受检异常 -> " + (e instanceof Exception));
// => 是受检异常 -> true
}
```
<!-- /doctest -->

{{Members java.lang.NoSuchFieldException}}

## 版本兼容性

{{Compat java.lang.NoSuchFieldException}}

{{MemberCompat java.lang.NoSuchFieldException}}

## 参见

- [`NoSuchFieldException` 构造器](./constructors/index.md) —— 两个构造器的用法与参数
- [`ReflectiveOperationException`](../ReflectiveOperationException/index.md) —— 直接父类
- [`NoSuchFieldError`](../NoSuchFieldError/index.md) —— 运行期解析字段引用失败时抛出的错误
- [`NoSuchMethodException`](../NoSuchMethodException/index.md) —— 反射找不到方法时抛出
- {{Jref java.lang.Class#getDeclaredField}} —— 按名称查找本类声明的字段
- {{Jref java.lang.Class#getField}} —— 按名称查找公有字段
- [`java.lang`](../index.md) —— 本包全部类型
