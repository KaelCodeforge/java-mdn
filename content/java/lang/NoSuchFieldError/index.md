---
title: NoSuchFieldError
compat: java.lang.NoSuchFieldError
---

# NoSuchFieldError

**`NoSuchFieldError`** 在应用程序尝试访问或修改对象上某个指定字段、而该对象已经不再拥有这个字段时抛出，通常是类在其调用方编译之后发生了不兼容变化导致的运行时错误。

```java
public class NoSuchFieldError extends IncompatibleClassChangeError
```

## 描述

当应用程序尝试访问或修改某个对象上的指定字段，而该对象所属的类已经不再拥有这个字段时，抛出 `NoSuchFieldError`。

javadoc 特别指出：**这类错误通常会在编译期被编译器发现**。只有当一个类的定义发生了不兼容的变化（例如字段被删除、改名、在实例字段与静态字段之间切换，或者依赖的版本不一致导致运行时加载到的是另一个版本的类）时，它才会在运行期出现。字节码里对字段的访问按「所属类、字段名、字段描述符」进行解析，其中任何一项在运行时的类定义里对不上，解析就会失败。

**它属于 `Error` 家族，是非受检的。** 继承链为 `NoSuchFieldError` → `IncompatibleClassChangeError` → `LinkageError` → `Error` → `Throwable`。它表示的是链接阶段的不兼容问题，而不是普通业务异常：`catch (Exception e)` 接不住它，也不建议在业务代码里捕获后继续运行，而应从依赖版本和编译产物上排查。

**与相邻类型的区别：**

| 类型 | 何时出现 | 是否受检 | 典型场景 |
|---|---|---|---|
| `NoSuchFieldError` | 运行期解析字段引用失败 | 否（`Error`） | 依赖里某个类删除了字段或字段变了修饰符 |
| `NoSuchMethodError` | 运行期解析方法引用失败 | 否（`Error`） | 方法被删除、改名或签名变化 |
| `NoSuchFieldException` | 反射 API 按名称查找字段失败 | 是（`ReflectiveOperationException`） | `Class.getField` / `Class.getDeclaredField` 找不到字段 |
| `IllegalAccessError` | 字段存在但访问权限不兼容 | 否（`Error`） | 把 `public` 字段改成了包私有 |

**常见排查方向。** 检查运行时的类路径上是否混入了同一类名的多个版本（依赖冲突、旧 jar 覆盖了新 jar）；确认编译调用方的类与运行时的类来自同一版本；如果是自己发布的库，删除或更改公开字段属于二进制不兼容的改动，需要提升主版本号并重新编译使用方。

**构造对象。** 它有两个构造器：无参构造器和 `NoSuchFieldError(String)`，详见 [`NoSuchFieldError(...)`](constructors/)。由于这个错误一般由虚拟机在链接字段引用时抛出，业务代码里手工构造它主要用于测试或模拟。

## 示例

**构造与继承关系**

<!-- doctest java/lang/NoSuchFieldError/NoSuchFieldErrorBasics.java#intro -->
```java
NoSuchFieldError noArg = new NoSuchFieldError();
System.out.println("无参构造的消息: " + noArg.getMessage());
// => 无参构造的消息: null
System.out.println("是 IncompatibleClassChangeError 吗: " + (noArg instanceof IncompatibleClassChangeError));
// => 是 IncompatibleClassChangeError 吗: true
System.out.println("是 LinkageError 吗: " + (noArg instanceof LinkageError));
// => 是 LinkageError 吗: true
System.out.println("是 Error 吗: " + (noArg instanceof Error));
// => 是 Error 吗: true
System.out.println("是 Throwable 吗: " + (noArg instanceof Throwable));
// => 是 Throwable 吗: true
```
<!-- /doctest -->

**指定详细消息**

<!-- doctest java/lang/NoSuchFieldError/NoSuchFieldErrorBasics.java#message -->
```java
NoSuchFieldError withMessage = new NoSuchFieldError("字段 value 在运行期已不存在");
System.out.println("带消息构造: " + withMessage.getMessage());
// => 带消息构造: 字段 value 在运行期已不存在
System.out.println("类名: " + withMessage.getClass().getName());
// => 类名: java.lang.NoSuchFieldError
```
<!-- /doctest -->

**作为 `Error` 抛出并捕获**

<!-- doctest java/lang/NoSuchFieldError/NoSuchFieldErrorBasics.java#catch-as-error -->
```java
try {
    throw new NoSuchFieldError("模拟字段被删除");
} catch (Error e) {
    System.out.println("按 Error 捕获: " + e.getClass().getSimpleName() + "，消息: " + e.getMessage());
// => 按 Error 捕获: NoSuchFieldError，消息: 模拟字段被删除
}
```
<!-- /doctest -->

**按 `LinkageError` 捕获**

<!-- doctest java/lang/NoSuchFieldError/NoSuchFieldErrorBasics.java#catch-as-linkage-error -->
```java
try {
    throw new NoSuchFieldError("模拟二进制不兼容");
} catch (LinkageError e) {
    System.out.println("按 LinkageError 捕获: " + e.getClass().getSimpleName() + "，消息: " + e.getMessage());
// => 按 LinkageError 捕获: NoSuchFieldError，消息: 模拟二进制不兼容
}
```
<!-- /doctest -->

**按自身类型精确捕获**

<!-- doctest java/lang/NoSuchFieldError/NoSuchFieldErrorBasics.java#catch-exact -->
```java
try {
    throw new NoSuchFieldError();
} catch (NoSuchFieldError e) {
    System.out.println("按 NoSuchFieldError 精确捕获，消息: " + e.getMessage());
// => 按 NoSuchFieldError 精确捕获，消息: null
}
```
<!-- /doctest -->

{{Members java.lang.NoSuchFieldError}}

## 版本兼容性

{{Compat java.lang.NoSuchFieldError}}

{{MemberCompat java.lang.NoSuchFieldError}}

## 参见

- [`NoSuchFieldError` 构造器](./constructors/index.md) —— 两个构造器的用法与参数
- [`IncompatibleClassChangeError`](../IncompatibleClassChangeError/index.md) —— 直接父类
- [`LinkageError`](../LinkageError/index.md) —— 更上层的链接错误
- [`NoSuchMethodError`](../NoSuchMethodError/index.md) —— 方法在运行期不存在时抛出
- [`NoSuchFieldException`](../NoSuchFieldException/index.md) —— 反射查找字段失败时抛出的受检异常
- [`java.lang`](../index.md) —— 本包全部类型
