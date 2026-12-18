---
title: AbstractMethodError(...)
compat: java.lang.AbstractMethodError#constructors
---

# AbstractMethodError(...)

```java
public AbstractMethodError()
public AbstractMethodError(String string)
```

## 描述

`AbstractMethodError` 的构造器重载组，共 2 个，二者都只是把参数（或没有消息）交给父类 `IncompatibleClassChangeError` 的构造器：

- `()`：创建没有明细消息的错误，实例的 `getMessage()` 返回 `null`。
- `(String)`：把传入的字符串作为明细消息，实例的 `getMessage()` 返回这个字符串。

这个错误通常由虚拟机在执行链接或调用时抛出，业务代码里创建它多见于测试和模拟。

## 参数

<dl class="api-list">
<dt><code>string</code></dt>
<dd>明细消息（detail message），之后可通过 <code>getMessage()</code> 取到；只属于带参构造器，无参构造器没有消息，<code>getMessage()</code> 返回 <code>null</code>。</dd>
</dl>

## 返回值

没有返回值。

## 异常

构造器本身不抛出异常。

## 示例

**无参构造**

<!-- doctest java/lang/AbstractMethodError/AbstractMethodErrorBasics.java#intro -->
```java
AbstractMethodError e1 = new AbstractMethodError();
System.out.println("无参构造的消息: " + e1.getMessage());
// => 无参构造的消息: null
System.out.println("是 Error 吗: " + (e1 instanceof Error));
// => 是 Error 吗: true
System.out.println("是 Throwable 吗: " + (e1 instanceof Throwable));
// => 是 Throwable 吗: true
```
<!-- /doctest -->

无参构造出的实例 `getMessage()` 为 `null`，它继承自 `Error` 与 `Throwable`。

**带明细消息构造**

<!-- doctest java/lang/AbstractMethodError/AbstractMethodErrorBasics.java#message -->
```java
AbstractMethodError e2 = new AbstractMethodError("实现类没有覆盖新加的抽象方法");
System.out.println("带消息构造: " + e2.getMessage());
// => 带消息构造: 实现类没有覆盖新加的抽象方法
System.out.println("类名: " + e2.getClass().getName());
// => 类名: java.lang.AbstractMethodError
```
<!-- /doctest -->

**作为 Error 抛出与捕获**

<!-- doctest java/lang/AbstractMethodError/AbstractMethodErrorBasics.java#catch-as-error -->
```java
try {
    throw new AbstractMethodError("模拟调用到抽象方法");
} catch (Error e) {
    System.out.println("按 Error 捕获: " + e.getClass().getSimpleName() + "，消息: " + e.getMessage());
// => 按 Error 捕获: AbstractMethodError，消息: 模拟调用到抽象方法
}
```
<!-- /doctest -->

它是非受检错误，可以用 `catch (Error e)` 或精确的 `catch (AbstractMethodError e)` 捕获。

## 版本兼容性

{{Compat java.lang.AbstractMethodError#AbstractMethodError, java.lang.AbstractMethodError#AbstractMethodError-String}}

## 参见

- [`AbstractMethodError`](../index.md) —— 这个类型的全部成员
