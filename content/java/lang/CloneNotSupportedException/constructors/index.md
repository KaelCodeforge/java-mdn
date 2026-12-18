---
title: CloneNotSupportedException(...)
compat: java.lang.CloneNotSupportedException#constructors
---

# CloneNotSupportedException(...)

`CloneNotSupportedException` 的构造器重载组，共 2 个：无参构造器创建不带详细消息的实例；接收 `String` 的构造器把传入的字符串保存为详细消息，之后通过 `getMessage()` 读取。

```java
public CloneNotSupportedException()
public CloneNotSupportedException(String string)
```

## 参数

<dl class="api-list">
<dt><code>string</code></dt>
<dd>详细消息，保存在异常对象中供 <code>getMessage()</code> 读取；传 <code>null</code> 等同于不带消息。</dd>
</dl>

## 返回值

没有返回值。

## 说明

- `()`：不设置详细消息，`getMessage()` 与 `getCause()` 都返回 `null`。
- `(String)`：只设置详细消息，不设置 cause；消息允许为 `null`。
- 这个类继承自 `Exception`，属于**受检异常**：抛出它的方法必须在签名里声明 `throws CloneNotSupportedException`，调用方必须捕获或继续声明。
- `Object.clone()` 在类未实现 `Cloneable` 时抛出的实例以类名作为详细消息；自定义 `clone()` 时也可以自己 `new CloneNotSupportedException("说明")` 表示该对象不应被克隆。

## 示例

**无参构造器：没有详细消息**

<!-- doctest java/lang/CloneNotSupportedException/CloneNotSupportedExceptionConstructors.java#constructors-no-arg -->
```java
CloneNotSupportedException noArg = new CloneNotSupportedException();
System.out.println("getMessage() -> " + noArg.getMessage());
// => getMessage() -> null
System.out.println("getCause()   -> " + noArg.getCause());
// => getCause()   -> null
System.out.println("toString()   -> " + noArg);
// => toString()   -> java.lang.CloneNotSupportedException
```
<!-- /doctest -->

**指定详细消息**

<!-- doctest java/lang/CloneNotSupportedException/CloneNotSupportedExceptionConstructors.java#constructors-message -->
```java
CloneNotSupportedException withMessage = new CloneNotSupportedException("对象不可克隆");
System.out.println("getMessage() -> " + withMessage.getMessage());
// => getMessage() -> 对象不可克隆
System.out.println("toString()   -> " + withMessage);
// => toString()   -> java.lang.CloneNotSupportedException: 对象不可克隆
```
<!-- /doctest -->

**消息传 `null`**

<!-- doctest java/lang/CloneNotSupportedException/CloneNotSupportedExceptionConstructors.java#constructors-null-message -->
```java
CloneNotSupportedException nullMessage = new CloneNotSupportedException((String) null);
System.out.println("getMessage() -> " + nullMessage.getMessage());
// => getMessage() -> null
```
<!-- /doctest -->

**作为受检异常抛出并捕获**

<!-- doctest java/lang/CloneNotSupportedException/CloneNotSupportedExceptionConstructors.java#constructors-checked -->
```java
try {
    throw new CloneNotSupportedException("受检异常需要捕获或声明");
} catch (CloneNotSupportedException e) {
    System.out.println("按 CloneNotSupportedException 捕获 -> " + e.getClass().getName());
// => 按 CloneNotSupportedException 捕获 -> java.lang.CloneNotSupportedException
    System.out.println("消息 -> " + e.getMessage());
// => 消息 -> 受检异常需要捕获或声明
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.CloneNotSupportedException#CloneNotSupportedException, java.lang.CloneNotSupportedException#CloneNotSupportedException-String}}

## 参见

- [`CloneNotSupportedException`](../index.md) —— 这个类型的全部成员
- [`Exception`](../../Exception/index.md) —— 直接父类，受检异常的根
- {{Jref java.lang.Object#clone}} —— 未实现 `Cloneable` 时抛出本异常的方法
- {{Jref java.lang.Throwable#getMessage}} —— 读取详细消息
