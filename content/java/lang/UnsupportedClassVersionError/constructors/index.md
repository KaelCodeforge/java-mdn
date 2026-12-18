---
title: UnsupportedClassVersionError(...)
compat: java.lang.UnsupportedClassVersionError#constructors
---

# UnsupportedClassVersionError(...)

`UnsupportedClassVersionError` 的构造器重载组，共 2 个：无参构造器创建不带详细消息的实例；接收 `String` 的构造器把传入的字符串保存为详细消息，之后通过 `getMessage()` 读取。

```java
public UnsupportedClassVersionError()
public UnsupportedClassVersionError(String string)
```

## 参数

<dl class="api-list">
<dt><code>string</code></dt>
<dd>详细消息，保存在错误对象中供 <code>getMessage()</code> 读取；传 <code>null</code> 等同于不带消息。</dd>
</dl>

## 返回值

没有返回值。

## 说明

- `()`：不设置详细消息，`getMessage()` 与 `getCause()` 都返回 `null`。
- `(String)`：只设置详细消息，不设置 cause；消息允许为 `null`。
- 这个类继承自 `ClassFormatError`，属于 `Error` 分支的非受检 `Throwable`；按 `ClassFormatError`、`LinkageError` 或 `Error` 捕获即可。
- 虚拟机发现 class 文件版本不受支持时抛出的实例通常带有版本信息；手工构造主要用于测试或模拟。

## 示例

**无参构造器：没有详细消息**

<!-- doctest java/lang/UnsupportedClassVersionError/UnsupportedClassVersionErrorConstructorsJob106.java#constructors-no-arg -->
```java
UnsupportedClassVersionError noArg = new UnsupportedClassVersionError();
System.out.println("getMessage() -> " + noArg.getMessage());
// => getMessage() -> null
System.out.println("getCause()   -> " + noArg.getCause());
// => getCause()   -> null
System.out.println("toString()   -> " + noArg);
// => toString()   -> java.lang.UnsupportedClassVersionError
```
<!-- /doctest -->

**指定详细消息**

<!-- doctest java/lang/UnsupportedClassVersionError/UnsupportedClassVersionErrorConstructorsJob106.java#constructors-message -->
```java
UnsupportedClassVersionError withMessage =
        new UnsupportedClassVersionError("Unsupported major.minor version 99.0");
System.out.println("getMessage() -> " + withMessage.getMessage());
// => getMessage() -> Unsupported major.minor version 99.0
System.out.println("toString()   -> " + withMessage);
// => toString()   -> java.lang.UnsupportedClassVersionError: Unsupported major.minor version 99.0
```
<!-- /doctest -->

**消息传 `null`**

<!-- doctest java/lang/UnsupportedClassVersionError/UnsupportedClassVersionErrorConstructorsJob106.java#constructors-null-message -->
```java
UnsupportedClassVersionError nullMessage = new UnsupportedClassVersionError((String) null);
System.out.println("getMessage() -> " + nullMessage.getMessage());
// => getMessage() -> null
```
<!-- /doctest -->

**作为格式错误抛出并捕获**

<!-- doctest java/lang/UnsupportedClassVersionError/UnsupportedClassVersionErrorConstructorsJob106.java#constructors-throw -->
```java
try {
    throw new UnsupportedClassVersionError("模拟读取高版本 class 文件");
} catch (ClassFormatError e) {
    System.out.println("按 ClassFormatError 捕获 -> " + e.getClass().getName());
// => 按 ClassFormatError 捕获 -> java.lang.UnsupportedClassVersionError
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.UnsupportedClassVersionError#UnsupportedClassVersionError, java.lang.UnsupportedClassVersionError#UnsupportedClassVersionError-String}}

## 参见

- [`UnsupportedClassVersionError`](../index.md) —— 这个类型的全部成员
- [`ClassFormatError`](../../ClassFormatError/index.md) —— 直接父类
- {{Jref java.lang.Throwable#getMessage}} —— 读取详细消息
- {{Jref java.lang.Throwable#getCause}} —— 读取根因
