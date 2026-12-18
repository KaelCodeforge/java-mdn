---
title: ClassFormatError(...)
compat: java.lang.ClassFormatError#constructors
---

# ClassFormatError(...)

```java
public ClassFormatError()
public ClassFormatError(String string)
```

## 描述

`ClassFormatError` 的构造器重载组，共 2 个：无参构造器创建不带详细消息的实例；接收 `String` 的构造器把传入的字符串保存为详细消息，之后通过 `getMessage()` 读取。

- `()`：不设置详细消息，`getMessage()` 与 `getCause()` 都返回 `null`。
- `(String)`：只设置详细消息，不设置 cause；消息允许为 `null`。
- 这个类继承自 `LinkageError`，属于 `Error` 分支的非受检 `Throwable`；按 `LinkageError` 或 `Error` 捕获即可。
- 虚拟机读取格式非法的 class 文件时抛出的实例通常带有具体原因的消息；手工构造主要用于测试或模拟。

## 参数

<dl class="api-list">
<dt><code>string</code></dt>
<dd>详细消息，保存在错误对象中供 <code>getMessage()</code> 读取；传 <code>null</code> 等同于不带消息。</dd>
</dl>

## 返回值

没有返回值。

## 示例

**无参构造器：没有详细消息**

<!-- doctest java/lang/ClassFormatError/ClassFormatErrorConstructors.java#constructors-no-arg -->
```java
ClassFormatError noArg = new ClassFormatError();
System.out.println("getMessage() -> " + noArg.getMessage());
// => getMessage() -> null
System.out.println("getCause()   -> " + noArg.getCause());
// => getCause()   -> null
System.out.println("toString()   -> " + noArg);
// => toString()   -> java.lang.ClassFormatError
```
<!-- /doctest -->

**指定详细消息**

<!-- doctest java/lang/ClassFormatError/ClassFormatErrorConstructors.java#constructors-message -->
```java
ClassFormatError withMessage = new ClassFormatError("不支持的 class 文件版本");
System.out.println("getMessage() -> " + withMessage.getMessage());
// => getMessage() -> 不支持的 class 文件版本
System.out.println("toString()   -> " + withMessage);
// => toString()   -> java.lang.ClassFormatError: 不支持的 class 文件版本
```
<!-- /doctest -->

**消息传 `null`**

<!-- doctest java/lang/ClassFormatError/ClassFormatErrorConstructors.java#constructors-null-message -->
```java
ClassFormatError nullMessage = new ClassFormatError((String) null);
System.out.println("getMessage() -> " + nullMessage.getMessage());
// => getMessage() -> null
```
<!-- /doctest -->

**作为链接错误抛出并捕获**

<!-- doctest java/lang/ClassFormatError/ClassFormatErrorConstructors.java#constructors-throw -->
```java
try {
    throw new ClassFormatError("模拟读 class 文件失败");
} catch (LinkageError e) {
    System.out.println("按 LinkageError 捕获 -> " + e.getClass().getName());
// => 按 LinkageError 捕获 -> java.lang.ClassFormatError
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.ClassFormatError#ClassFormatError, java.lang.ClassFormatError#ClassFormatError-String}}

## 参见

- [`ClassFormatError`](../index.md) —— 这个类型的全部成员
- [`LinkageError`](../../LinkageError/index.md) —— 直接父类
- {{Jref java.lang.Throwable#getMessage}} —— 读取详细消息
- {{Jref java.lang.Throwable#getCause}} —— 读取根因
