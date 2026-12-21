---
title: BootstrapMethodError
compat: java.lang.BootstrapMethodError
---

# BootstrapMethodError

**`BootstrapMethodError`** 表示 `invokedynamic` 指令解析失败：找不到它的 bootstrap 方法，或者 bootstrap 方法没有返回目标类型正确的调用点。

```java
public class BootstrapMethodError extends LinkageError
```

## 描述

当 `invokedynamic` 指令未能找到它的 bootstrap 方法，或者 bootstrap 方法未能提供一个 `CallSite`——其目标（target）的方法类型（method type）正确——时，抛出 `BootstrapMethodError`。也就是说，失败有两种情形：找不到 bootstrap 方法；或者找到了，但返回的调用点目标的方法类型与调用点期望的不一致。

**`invokedynamic` 与 bootstrap 方法。** `invokedynamic` 是字节码里用于动态调用点的指令。第一次执行到某个动态调用点时，运行时会链接这个调用点：查找指令中引用的 bootstrap 方法，并调用它。bootstrap 方法返回一个 `CallSite`，其中包含真正要调用的目标 `MethodHandle`；运行时检查目标的类型是否与调用点期望的类型一致。查找失败、bootstrap 方法抛出异常、返回的调用点目标类型不匹配，都会导致链接失败并抛出 `BootstrapMethodError`。

**常见来源。** 编译器会为 lambda 表达式、方法引用和字符串拼接等语法生成 `invokedynamic` 指令，所以正常使用这些语法时不会手工写 `invokedynamic`；如果运行时类路径上缺少 bootstrap 方法所依赖的类，或者自定义的 `MethodHandle` / `CallSite` 代码返回了错误的目标类型，就可能看到这个错误。一些序列化、代理或动态语言库也会直接生成 `invokedynamic`。

**它是 `Error` 而不是 `Exception`。** `BootstrapMethodError` 继承自 `LinkageError`，再往上继承 `Error`，属于非受检错误。链接失败通常意味着类或字节码与运行时环境不兼容，程序一般无法在捕获后继续正常执行；捕获它主要用于诊断和输出更有用的日志。

**与同族异常的区别：**

| 异常 | 含义 |
|---|---|
| `BootstrapMethodError` | `invokedynamic` 的 bootstrap 方法解析或执行失败，或返回的调用点目标类型不对 |
| `NoClassDefFoundError` | 运行时找不到某个类的定义 |
| `VerifyError` | 类文件在验证阶段未通过 |

**构造对象。** 它有四个构造器：无参、指定详细消息、同时指定详细消息与 cause、仅指定 cause。bootstrap 方法抛出异常时，通常把该异常作为 cause 传给 `BootstrapMethodError(String, Throwable)` 或 `BootstrapMethodError(Throwable)`，详见 [`BootstrapMethodError(...)`](constructors/)。

## 示例

**抛出并按 `LinkageError` 捕获**

<!-- doctest java/lang/BootstrapMethodError/BootstrapMethodErrorBasics.java#throw-and-catch -->
```java
try {
    throw new BootstrapMethodError("bootstrap 方法返回的目标类型不正确");
} catch (BootstrapMethodError e) {
    System.out.println("捕获 -> " + e.getClass().getName());
// => 捕获 -> java.lang.BootstrapMethodError
    System.out.println("getMessage() -> " + e.getMessage());
// => getMessage() -> bootstrap 方法返回的目标类型不正确
    System.out.println("是 LinkageError -> " + (e instanceof LinkageError));
// => 是 LinkageError -> true
    System.out.println("是 Error -> " + (e instanceof Error));
// => 是 Error -> true
}
```
<!-- /doctest -->

**它是 `Error` 而不是 `Exception`**

<!-- doctest java/lang/BootstrapMethodError/BootstrapMethodErrorBasics.java#not-an-exception -->
```java
BootstrapMethodError error = new BootstrapMethodError();
System.out.println("是 Exception -> " + Exception.class.isInstance(error));
// => 是 Exception -> false
System.out.println("是 Throwable -> " + (error instanceof Throwable));
// => 是 Throwable -> true
```
<!-- /doctest -->

**包装底层 cause**

<!-- doctest java/lang/BootstrapMethodError/BootstrapMethodErrorBasics.java#wrap-cause -->
```java
IllegalStateException root = new IllegalStateException("bootstrap 方法执行失败");
BootstrapMethodError wrapped = new BootstrapMethodError(root);
System.out.println("getMessage() -> " + wrapped.getMessage());
// => getMessage() -> java.lang.IllegalStateException: bootstrap 方法执行失败
System.out.println("getCause() == root -> " + (wrapped.getCause() == root));
// => getCause() == root -> true
```
<!-- /doctest -->

{{Members java.lang.BootstrapMethodError}}

## 版本兼容性

{{Compat java.lang.BootstrapMethodError}}

{{MemberCompat java.lang.BootstrapMethodError}}

## 参见

- [`java.lang`](../index.md) —— 本包全部类型
- [`LinkageError`](../LinkageError/index.md) —— 直接父类，表示链接阶段的错误
- [`Error`](../Error/index.md) —— `Throwable` 中表示严重错误的基类
- [`NoClassDefFoundError`](../NoClassDefFoundError/index.md) —— 运行时找不到类定义
- {{Jref java.lang.Throwable#getCause}} —— 读取根因
- {{Jref java.lang.Throwable#getMessage}} —— 读取详细消息
