---
title: initCause()
compat: java.lang.Throwable#initCause
---

# initCause()

```java
public Throwable initCause(Throwable cause)
```

## 描述

`Throwable` 的 **`initCause`** 方法把本异常的**原因**（cause）初始化为指定值。原因就是导致本异常被抛出的那个异常。

这个方法最多只能调用一次，一般在构造器内部或创建异常之后立刻调用。如果本异常是用 `Throwable(Throwable)` 或 `Throwable(String, Throwable)` 创建的（哪怕传入的 cause 是 `null`），原因在创建时就已初始化，一次都不能再调用。

典型用途是为没有“带 cause 构造器”的遗留异常类型补上原因：

```java
try {
    lowLevelOp();
} catch (LowLevelException le) {
    throw (HighLevelException) new HighLevelException().initCause(le);
}
```

## 参数

<dl class="api-list">
<dt><code>cause</code></dt>
<dd>原因，之后由 <code>getCause()</code> 取出。允许传 <code>null</code>，表示原因不存在或未知。</dd>
</dl>

## 返回值

返回 `this`，即本 `Throwable` 实例的引用（不是新对象），便于链式调用 `throw (HighLevelException) new HighLevelException().initCause(le)`。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| `cause` 就是本对象自身（异常不能做自己的原因），消息为 `Self-causation not permitted` | `IllegalArgumentException` |
| 本异常由 `Throwable(Throwable)` 或 `Throwable(String, Throwable)` 创建（包括显式传 `null`），或者这个方法已经被调用过一次 | `IllegalStateException` |

## 示例

**设置原因，返回自身**

<!-- doctest java/lang/Throwable/ThrowableBasics.java#initCause-basic -->
```java
Throwable toInitialize = new Throwable("外层");
IllegalStateException bottom = new IllegalStateException("底层");
Throwable same = toInitialize.initCause(bottom);
System.out.println("返回的是自身: " + (same == toInitialize));
// => 返回的是自身: true
System.out.println("getCause() 就是传入对象: " + (toInitialize.getCause() == bottom));
// => getCause() 就是传入对象: true
Throwable allowedNull = new Throwable("可空");
allowedNull.initCause(null);
System.out.println("initCause(null) 允许: " + allowedNull.getCause());
// => initCause(null) 允许: null
```
<!-- /doctest -->

**只能调用一次**

<!-- doctest java/lang/Throwable/ThrowableBasics.java#initCause-twice -->
```java
Throwable twice = new Throwable("外层");
twice.initCause(new IllegalStateException("第一次"));
try {
    twice.initCause(new IllegalStateException("第二次"));
} catch (IllegalStateException e) {
    System.out.println("重复调用: " + e.getClass().getSimpleName() + " - " + e.getMessage());
// => 重复调用: IllegalStateException - Can't overwrite cause with java.lang.IllegalStateException: 第二次
}
```
<!-- /doctest -->

**不能把自己当作原因**

<!-- doctest java/lang/Throwable/ThrowableBasics.java#initCause-self -->
```java
Throwable selfCause = new Throwable("自己");
try {
    selfCause.initCause(selfCause);
} catch (IllegalArgumentException e) {
    System.out.println("自因: " + e.getClass().getSimpleName() + " - " + e.getMessage());
// => 自因: IllegalArgumentException - Self-causation not permitted
}
```
<!-- /doctest -->

**构造器已带原因时不能再调用**

<!-- doctest java/lang/Throwable/ThrowableBasics.java#initCause-after-ctor-with-cause -->
```java
Throwable builtWithCause = new Throwable("外层", new IllegalStateException("已有原因"));
try {
    builtWithCause.initCause(new IllegalArgumentException("想覆盖"));
} catch (IllegalStateException e) {
    System.out.println("构造器已带 cause: " + e.getClass().getSimpleName());
// => 构造器已带 cause: IllegalStateException
}
Throwable builtWithNull = new Throwable("外层", null);
try {
    builtWithNull.initCause(new IllegalArgumentException("想补上"));
} catch (IllegalStateException e) {
    System.out.println("显式传 null 也算已初始化: " + e.getClass().getSimpleName());
// => 显式传 null 也算已初始化: IllegalStateException
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.Throwable#initCause}}

## 参见

- {{Jref java.lang.Throwable#getCause}} —— 读取原因
- [Throwable(...)](../constructors/index.md) —— 在构造时指定原因
- [`Throwable`](../index.md) —— 这个类型的全部成员
