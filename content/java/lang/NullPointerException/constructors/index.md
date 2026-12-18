---
title: NullPointerException(...)
compat: java.lang.NullPointerException#constructors
---

# NullPointerException(...)

`NullPointerException` 的构造器重载组，共 2 个：无参构造器创建不带详细消息的异常；带 `String` 参数的构造器把传入的字符串保存为详细消息，之后可通过 `getMessage()` 读取。

```java
public NullPointerException()
public NullPointerException(String string)
```

两个构造器都调用父类 `RuntimeException` 的对应构造器。由虚拟机在运行期抛出的空指针异常消息可能为空；需要给出清晰提示时，应像下面示例那样显式构造并抛出带消息的实例。

## 参数

<dl class="api-list">
<dt><code>string</code></dt>
<dd>详细消息（detail message），保存在异常对象中供 <code>getMessage()</code> 读取；只属于带参构造器，无参构造器没有消息，<code>getMessage()</code> 返回 <code>null</code>。传 <code>null</code> 等同于不带消息。</dd>
</dl>

## 返回值

没有返回值。

## 说明

- `()`：不设置详细消息，`getMessage()` 与 `getCause()` 都返回 `null`。
- `(String)`：只设置详细消息，不设置 cause；消息允许为 `null`。
- 两个构造器创建的异常都继承自 `RuntimeException`，属于非受检异常，可以直接抛出而无需在方法签名里声明 `throws`。
- 建议在消息里说明是哪个参数或哪个变量不能为 `null`，便于在日志里直接定位问题。

## 示例

**无参构造器：没有详细消息**

<!-- doctest java/lang/NullPointerException/NullPointerExceptionConstructors.java#constructors-no-arg -->
```java
NullPointerException noArg = new NullPointerException();
System.out.println("getMessage() -> " + noArg.getMessage());
// => getMessage() -> null
System.out.println("getCause()   -> " + noArg.getCause());
// => getCause()   -> null
System.out.println("toString()   -> " + noArg);
// => toString()   -> java.lang.NullPointerException
```
<!-- /doctest -->

**指定详细消息**

<!-- doctest java/lang/NullPointerException/NullPointerExceptionConstructors.java#constructors-message -->
```java
NullPointerException withMessage = new NullPointerException("参数 name 不能为空");
System.out.println("getMessage() -> " + withMessage.getMessage());
// => getMessage() -> 参数 name 不能为空
System.out.println("toString()   -> " + withMessage);
// => toString()   -> java.lang.NullPointerException: 参数 name 不能为空
System.out.println("getCause()   -> " + withMessage.getCause());
// => getCause()   -> null
```
<!-- /doctest -->

**消息传 `null`**

<!-- doctest java/lang/NullPointerException/NullPointerExceptionConstructors.java#constructors-null-message -->
```java
NullPointerException nullMessage = new NullPointerException((String) null);
System.out.println("getMessage() -> " + nullMessage.getMessage());
// => getMessage() -> null
System.out.println("toString()   -> " + nullMessage);
// => toString()   -> java.lang.NullPointerException
```
<!-- /doctest -->

**作为非受检异常抛出并捕获**

<!-- doctest java/lang/NullPointerException/NullPointerExceptionConstructors.java#constructors-unchecked -->
```java
try {
    throw new NullPointerException("直接抛出");
} catch (RuntimeException e) {
    System.out.println("按 RuntimeException 捕获 -> " + e.getClass().getName());
// => 按 RuntimeException 捕获 -> java.lang.NullPointerException
    System.out.println("消息 -> " + e.getMessage());
// => 消息 -> 直接抛出
}
```
<!-- /doctest -->

**按自身类型精确捕获**

<!-- doctest java/lang/NullPointerException/NullPointerExceptionConstructors.java#constructors-exact-catch -->
```java
try {
    throw new NullPointerException();
} catch (NullPointerException e) {
    System.out.println("按 NullPointerException 精确捕获 -> " + e.getClass().getSimpleName());
// => 按 NullPointerException 精确捕获 -> NullPointerException
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.NullPointerException#NullPointerException, java.lang.NullPointerException#NullPointerException-String}}

## 参见

- [`NullPointerException`](../index.md) —— 这个类型的全部成员
- {{Jref java.lang.Throwable#getMessage}} —— 读取详细消息
- {{Jref java.lang.Throwable#getCause}} —— 读取根因
