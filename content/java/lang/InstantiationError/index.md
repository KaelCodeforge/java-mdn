---
title: InstantiationError
compat: java.lang.InstantiationError
---

# InstantiationError

**`InstantiationError`** 表示应用程序试图使用 `new` 指令实例化一个抽象类或接口；正常情况下编译器会拦住这种写法，只有在运行时类定义发生了不兼容变更时才可能出现。

```java
public class InstantiationError extends IncompatibleClassChangeError
```

## 描述

当应用程序试图用 Java 的 `new` 构造去实例化抽象类或接口时抛出 `InstantiationError`。javadoc 强调：正常情况下这类代码会被编译器直接拒绝（编译错误），只有在运行时某个类的定义发生了不兼容变更时，这个错误才可能真正出现。例如编译时依赖的某个类型还是具体类，运行时类路径上加载到的同名类型却变成了 `abstract class` 或接口，旧的 `new` 字节码就会在运行时失败。

**它属于链接错误族。** 继承链是 `InstantiationError` → `IncompatibleClassChangeError` → `LinkageError` → `Error`，属于非受检的 `Error`，不应捕获后继续运行。它表示的是二进制不兼容，处理方式是重新编译、清理构建产物，并确认运行时的类路径里没有混入错误版本的类。

**与 `InstantiationException` 的区别：**

| 对比项 | `InstantiationError` | `InstantiationException` |
|---|---|---|
| 所属继承体系 | `Error` → `LinkageError` → `IncompatibleClassChangeError` | 受检的 `Exception` → `ReflectiveOperationException` |
| 触发方式 | 字节码中的 `new` 指令，只在类定义不兼容变更时运行时出现 | 通过反射调用 `Class.newInstance()` 等无法实例化目标类时 |
| 常见原因 | 类变成抽象类或接口等二进制不兼容 | 目标是抽象类、接口、数组、基本类型，或没有无参构造器 |
| 是否需要捕获 | 非受检，通常表示部署问题 | 受检，调用反射 API 时必须处理 |

**构造对象。** 它有两个构造器：无参构造器和 `InstantiationError(String)`，详见 [`InstantiationError(...)`](constructors/)。

## 示例

**手工构造并按父类捕获**

<!-- doctest java/lang/InstantiationError/InstantiationErrorBasics.java#manual-throw -->
```java
try {
    throw new InstantiationError("不能实例化抽象类或接口");
} catch (IncompatibleClassChangeError e) {
    System.out.println("按 IncompatibleClassChangeError 捕获 -> " + e.getClass().getName());
// => 按 IncompatibleClassChangeError 捕获 -> java.lang.InstantiationError
    System.out.println("是 LinkageError -> " + (e instanceof LinkageError));
// => 是 LinkageError -> true
    System.out.println("消息 -> " + e.getMessage());
// => 消息 -> 不能实例化抽象类或接口
}
```
<!-- /doctest -->

**与 `InstantiationException` 的继承体系对比**

<!-- doctest java/lang/InstantiationError/InstantiationErrorBasics.java#vs-instantiation-exception -->
```java
Error error = new InstantiationError();
Exception checked = new InstantiationException();
System.out.println("InstantiationError 是 Error -> " + (error instanceof Error));
// => InstantiationError 是 Error -> true
System.out.println("InstantiationException 是 Exception -> " + (checked instanceof Exception));
// => InstantiationException 是 Exception -> true
System.out.println("两者无继承关系 -> "
        + !InstantiationError.class.isAssignableFrom(InstantiationException.class)
        + " / " + !InstantiationException.class.isAssignableFrom(InstantiationError.class));
// => 两者无继承关系 -> true / true
```
<!-- /doctest -->

**按 `Error` 捕获**

<!-- doctest java/lang/InstantiationError/InstantiationErrorBasics.java#caught-as-error -->
```java
try {
    throw new InstantiationError();
} catch (Error e) {
    System.out.println("按 Error 捕获 -> " + e.getClass().getSimpleName());
// => 按 Error 捕获 -> InstantiationError
    System.out.println("getMessage() -> " + e.getMessage());
// => getMessage() -> null
}
```
<!-- /doctest -->

{{Members java.lang.InstantiationError}}

## 版本兼容性

{{Compat java.lang.InstantiationError}}

{{MemberCompat java.lang.InstantiationError}}

## 参见

- [`java.lang`](../index.md) —— 本包全部类型
- [`IncompatibleClassChangeError`](../IncompatibleClassChangeError/index.md) —— 直接父类
- [`InstantiationException`](../InstantiationException/index.md) —— 反射实例化失败时的受检异常
- [`LinkageError`](../LinkageError/index.md) —— 链接错误的共同父类
