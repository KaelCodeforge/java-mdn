---
title: ClassCircularityError(...)
compat: java.lang.ClassCircularityError#constructors
---

# ClassCircularityError(...)

```java
public ClassCircularityError()
public ClassCircularityError(String string)
```

## 描述

`ClassCircularityError` 的构造器重载组，共 2 个：无参构造器创建不带详细消息的实例；接收 `String` 的构造器把传入的字符串保存为详细消息，之后通过 `getMessage()` 读取。

- `()`：不设置详细消息，`getMessage()` 与 `getCause()` 都返回 `null`。
- `(String)`：只设置详细消息，不设置 cause；消息允许为 `null`。
- 这个类继承自 `LinkageError`，再往上是 `Error`，属于非受检的 `Throwable`；按 `LinkageError` 或 `Error` 捕获即可，`catch (Exception e)` 接不住它。
- 类加载时检测到的循环继承由虚拟机抛出；手工构造主要用于测试或模拟类加载失败的场景。

## 参数

<dl class="api-list">
<dt><code>string</code></dt>
<dd>详细消息，保存在错误对象中供 <code>getMessage()</code> 读取；传 <code>null</code> 等同于不带消息。</dd>
</dl>

## 返回值

没有返回值。

## 示例

**无参构造器：没有详细消息**

<!-- doctest java/lang/ClassCircularityError/ClassCircularityErrorConstructors.java#constructors-no-arg -->
```java
ClassCircularityError noArg = new ClassCircularityError();
System.out.println("getMessage() -> " + noArg.getMessage());
// => getMessage() -> null
System.out.println("getCause()   -> " + noArg.getCause());
// => getCause()   -> null
System.out.println("toString()   -> " + noArg);
// => toString()   -> java.lang.ClassCircularityError
```
<!-- /doctest -->

**指定详细消息**

<!-- doctest java/lang/ClassCircularityError/ClassCircularityErrorConstructors.java#constructors-message -->
```java
ClassCircularityError withMessage = new ClassCircularityError("父类层次出现循环");
System.out.println("getMessage() -> " + withMessage.getMessage());
// => getMessage() -> 父类层次出现循环
System.out.println("toString()   -> " + withMessage);
// => toString()   -> java.lang.ClassCircularityError: 父类层次出现循环
```
<!-- /doctest -->

**消息传 `null`**

<!-- doctest java/lang/ClassCircularityError/ClassCircularityErrorConstructors.java#constructors-null-message -->
```java
ClassCircularityError nullMessage = new ClassCircularityError((String) null);
System.out.println("getMessage() -> " + nullMessage.getMessage());
// => getMessage() -> null
```
<!-- /doctest -->

**作为链接错误抛出并捕获**

<!-- doctest java/lang/ClassCircularityError/ClassCircularityErrorConstructors.java#constructors-throw -->
```java
try {
    throw new ClassCircularityError("模拟虚拟机抛出的错误");
} catch (LinkageError e) {
    System.out.println("按 LinkageError 捕获 -> " + e.getClass().getName());
// => 按 LinkageError 捕获 -> java.lang.ClassCircularityError
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.ClassCircularityError#ClassCircularityError, java.lang.ClassCircularityError#ClassCircularityError-String}}

## 参见

- [`ClassCircularityError`](../index.md) —— 这个类型的全部成员
- [`LinkageError`](../../LinkageError/index.md) —— 直接父类
- {{Jref java.lang.Throwable#getMessage}} —— 读取详细消息
- {{Jref java.lang.Throwable#getCause}} —— 读取根因
