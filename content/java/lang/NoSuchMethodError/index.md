---
title: NoSuchMethodError
compat: java.lang.NoSuchMethodError
---

# NoSuchMethodError

**`NoSuchMethodError`** 在应用程序尝试调用某个类（静态或实例）的指定方法、而该类已经不再拥有该方法的定义时抛出，是运行期方法与已编译字节码不匹配的典型错误。

```java
public class NoSuchMethodError extends IncompatibleClassChangeError
```

## 描述

当应用程序尝试调用某个类（无论是静态方法还是实例方法）上的指定方法，而该类已经不再拥有该方法的定义时，抛出 `NoSuchMethodError`。

javadoc 特别指出：**这类错误通常会在编译期被编译器发现**。只有当一个类的定义发生了不兼容的变化时，它才会在运行期出现。字节码里的方法调用按「所属类、方法名、方法描述符」进行解析，描述符编码了参数类型与返回类型；只要方法被删除、改名、增删或更改了参数/返回类型，原有调用在运行期就找不到对应的方法定义。

**它属于 `Error` 家族，是非受检的。** 继承链为 `NoSuchMethodError` → `IncompatibleClassChangeError` → `LinkageError` → `Error` → `Throwable`。它表示链接阶段的不兼容，不是普通业务异常：`catch (Exception e)` 接不住它，业务代码捕获后继续运行通常也没有意义，应从依赖版本和编译产物上排查。

**常见的运行期成因：**

- 编译时依赖的是新版本库，运行时类路径上却加载了旧版本，旧版本里没有这个新方法（依赖冲突、版本回退）。
- 方法被删除、重命名，或者参数列表、返回类型发生了变化。
- 实例方法与静态方法之间互改：字节码里调用静态方法的指令和调用实例方法的指令不同，运行期解析会失败（同类问题也可能表现为 `IncompatibleClassChangeError`）。
- 泛型方法的桥接方法（bridge method）在运行时的类版本里缺失。

**与相邻类型的区别：**

| 类型 | 何时出现 | 是否受检 | 典型场景 |
|---|---|---|---|
| `NoSuchMethodError` | 运行期解析方法引用失败 | 否（`Error`） | 依赖版本不一致、方法被删除或签名变化 |
| `NoSuchFieldError` | 运行期解析字段引用失败 | 否（`Error`） | 字段被删除、改名或修饰符变化 |
| `NoSuchMethodException` | 反射 API 按名称与参数类型查找方法失败 | 是（`ReflectiveOperationException`） | `Class.getMethod` / `Class.getDeclaredMethod` 找不到方法 |
| `AbstractMethodError` | 调用到的抽象方法没有具体实现 | 否（`Error`） | 实现类没有覆盖新增加的抽象方法 |
| `IllegalAccessError` | 方法存在但访问权限不兼容 | 否（`Error`） | 方法的可见性被收窄 |

**常见排查方向。** 用依赖树工具核对同一个类是否来自多个 jar；确认所有模块针对同一个版本的依赖重新编译；运行时抛出的消息里通常带有方法的描述符（如 `java.lang.String.format(Ljava/lang/String;)V`），可据此找到是哪个方法、哪个签名缺失。

**构造对象。** 它有两个构造器：无参构造器和 `NoSuchMethodError(String)`，详见 [`NoSuchMethodError(...)`](constructors/)。由于这个错误一般由虚拟机在链接方法引用时抛出，业务代码里手工构造它主要用于测试或模拟。

## 示例

**构造与继承关系**

<!-- doctest java/lang/NoSuchMethodError/NoSuchMethodErrorBasics.java#intro -->
```java
NoSuchMethodError noArg = new NoSuchMethodError();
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

<!-- doctest java/lang/NoSuchMethodError/NoSuchMethodErrorBasics.java#message -->
```java
NoSuchMethodError withMessage = new NoSuchMethodError("方法 format(Ljava/lang/String;)V 在运行期已不存在");
System.out.println("带消息构造: " + withMessage.getMessage());
// => 带消息构造: 方法 format(Ljava/lang/String;)V 在运行期已不存在
System.out.println("类名: " + withMessage.getClass().getName());
// => 类名: java.lang.NoSuchMethodError
```
<!-- /doctest -->

**作为 `Error` 抛出并捕获**

<!-- doctest java/lang/NoSuchMethodError/NoSuchMethodErrorBasics.java#catch-as-error -->
```java
try {
    throw new NoSuchMethodError("模拟方法签名变化");
} catch (Error e) {
    System.out.println("按 Error 捕获: " + e.getClass().getSimpleName() + "，消息: " + e.getMessage());
// => 按 Error 捕获: NoSuchMethodError，消息: 模拟方法签名变化
}
```
<!-- /doctest -->

**按 `LinkageError` 捕获**

<!-- doctest java/lang/NoSuchMethodError/NoSuchMethodErrorBasics.java#catch-as-linkage-error -->
```java
try {
    throw new NoSuchMethodError("模拟依赖版本不兼容");
} catch (LinkageError e) {
    System.out.println("按 LinkageError 捕获: " + e.getClass().getSimpleName() + "，消息: " + e.getMessage());
// => 按 LinkageError 捕获: NoSuchMethodError，消息: 模拟依赖版本不兼容
}
```
<!-- /doctest -->

**按自身类型精确捕获**

<!-- doctest java/lang/NoSuchMethodError/NoSuchMethodErrorBasics.java#catch-exact -->
```java
try {
    throw new NoSuchMethodError();
} catch (NoSuchMethodError e) {
    System.out.println("按 NoSuchMethodError 精确捕获，消息: " + e.getMessage());
// => 按 NoSuchMethodError 精确捕获，消息: null
}
```
<!-- /doctest -->

{{Members java.lang.NoSuchMethodError}}

## 版本兼容性

{{Compat java.lang.NoSuchMethodError}}

{{MemberCompat java.lang.NoSuchMethodError}}

## 参见

- [`NoSuchMethodError` 构造器](./constructors/index.md) —— 两个构造器的用法与参数
- [`IncompatibleClassChangeError`](../IncompatibleClassChangeError/index.md) —— 直接父类
- [`LinkageError`](../LinkageError/index.md) —— 更上层的链接错误
- [`AbstractMethodError`](../AbstractMethodError/index.md) —— 调用到抽象方法时抛出
- [`NoSuchFieldError`](../NoSuchFieldError/index.md) —— 字段在运行期不存在时抛出
- [`NoSuchMethodException`](../NoSuchMethodException/index.md) —— 反射查找方法失败时抛出的受检异常
- [`java.lang`](../index.md) —— 本包全部类型
