---
title: ClassCastException(...)
compat: java.lang.ClassCastException#constructors
---

# ClassCastException(...)

`ClassCastException` 的构造器重载组，共 2 个：无参构造器创建不带详细消息的实例；接收 `String` 的构造器把传入的字符串保存为详细消息，之后通过 `getMessage()` 读取。

```java
public ClassCastException()
public ClassCastException(String string)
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
- `ClassCastException` 继承自 `RuntimeException`，属于非受检异常，可以直接抛出而无需在方法签名里声明 `throws`。
- 虚拟机在强转失败时抛出的实例与手工构造的实例是同一个类，因此捕获 `ClassCastException` 的代码同样能接住手工抛出的实例。

## 示例

**无参构造器：没有详细消息**

<!-- doctest java/lang/ClassCastException/ClassCastExceptionConstructors.java#constructors-no-arg -->
```java
ClassCastException noArg = new ClassCastException();
System.out.println("getMessage() -> " + noArg.getMessage());
// => getMessage() -> null
System.out.println("getCause()   -> " + noArg.getCause());
// => getCause()   -> null
System.out.println("toString()   -> " + noArg);
// => toString()   -> java.lang.ClassCastException
```
<!-- /doctest -->

**指定详细消息**

<!-- doctest java/lang/ClassCastException/ClassCastExceptionConstructors.java#constructors-message -->
```java
ClassCastException withMessage = new ClassCastException("类型不匹配");
System.out.println("getMessage() -> " + withMessage.getMessage());
// => getMessage() -> 类型不匹配
System.out.println("toString()   -> " + withMessage);
// => toString()   -> java.lang.ClassCastException: 类型不匹配
```
<!-- /doctest -->

**消息传 `null`**

<!-- doctest java/lang/ClassCastException/ClassCastExceptionConstructors.java#constructors-null-message -->
```java
ClassCastException nullMessage = new ClassCastException((String) null);
System.out.println("getMessage() -> " + nullMessage.getMessage());
// => getMessage() -> null
```
<!-- /doctest -->

**作为非受检异常抛出并捕获**

<!-- doctest java/lang/ClassCastException/ClassCastExceptionConstructors.java#constructors-unchecked -->
```java
try {
    throw new ClassCastException("不能这样强转");
} catch (RuntimeException e) {
    System.out.println("按 RuntimeException 捕获 -> " + e.getClass().getName());
// => 按 RuntimeException 捕获 -> java.lang.ClassCastException
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.ClassCastException#ClassCastException, java.lang.ClassCastException#ClassCastException-String}}

## 参见

- [`ClassCastException`](../index.md) —— 这个类型的全部成员
- {{Jref java.lang.Throwable#getMessage}} —— 读取详细消息
- {{Jref java.lang.Throwable#getCause}} —— 读取根因
