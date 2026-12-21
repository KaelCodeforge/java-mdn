---
title: addSuppressed()
compat: java.lang.Throwable#addSuppressed
---

# addSuppressed()

```java
public final void addSuppressed(Throwable exception)
```

## 描述

`Throwable` 的 **`addSuppressed`** 把指定异常追加到“为了抛出本异常而被抑制的异常”列表里。这个方法线程安全，通常由 try-with-resources 语句自动、隐式地调用：当 try 块和关闭资源时各抛出一个异常，只有 try 块里的异常会被传播，关闭资源时抛出的异常则被添加到前者的抑制列表中。

“抑制”与“原因（cause）”是两种不同的关系：原因表示两个异常有因果联系（`A` 导致 `B`）；抑制用于两个**相互独立**的异常同时抛出、但只能传播其中一个的场景（例如 try-with-resources 中 try 块与 finally 块各自失败）。一个异常可以既有 cause，又有 suppressed 异常；cause 在创建时语义就已确定，而是否抑制其他异常通常要到抛出时才决定。手写代码在多个同级异常只能传播一个时，也可以直接调用这个方法。

除非构造时通过受保护的构造器禁用了抑制，否则抑制行为是启用的。禁用抑制时，本方法除了校验参数之外什么也不做。

## 参数

<dl class="api-list">
<dt><code>exception</code></dt>
<dd>要追加到抑制异常列表里的异常对象；不能是 <code>null</code>，也不能是本对象自己。</dd>
</dl>

## 返回值

没有返回值。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| `exception` 就是本对象自身（异常不能抑制自己），消息为 `Self-suppression not permitted` | `IllegalArgumentException` |
| `exception` 为 `null`，消息为 `Cannot suppress a null exception.` | `NullPointerException` |

## 示例

**基本用法：按调用顺序记录**

<!-- doctest java/lang/Throwable/ThrowableBasics.java#addSuppressed-basic -->
```java
Throwable primary = new IllegalStateException("主异常");
Throwable second = new IllegalArgumentException("第二个");
Throwable third = new RuntimeException("第三个");
primary.addSuppressed(second);
primary.addSuppressed(third);
Throwable[] suppressed = primary.getSuppressed();
System.out.println("数量: " + suppressed.length + "，顺序保留: " + (suppressed[0] == second && suppressed[1] == third));
// => 数量: 2，顺序保留: true
```
<!-- /doctest -->

**抑制自己**

<!-- doctest java/lang/Throwable/ThrowableBasics.java#addSuppressed-self -->
```java
Throwable self = new Throwable("自己");
try {
    self.addSuppressed(self);
} catch (IllegalArgumentException e) {
    System.out.println("自抑制: " + e.getClass().getSimpleName() + " - " + e.getMessage());
// => 自抑制: IllegalArgumentException - Self-suppression not permitted
}
```
<!-- /doctest -->

**传入 null**

<!-- doctest java/lang/Throwable/ThrowableBasics.java#addSuppressed-null -->
```java
Throwable holder = new Throwable("主异常");
try {
    holder.addSuppressed(null);
} catch (NullPointerException e) {
    System.out.println("传 null: " + e.getClass().getSimpleName() + " - " + e.getMessage());
// => 传 null: NullPointerException - Cannot suppress a null exception.
}
```
<!-- /doctest -->

**禁用抑制时仍会校验参数**

<!-- doctest java/lang/Throwable/ThrowableBasics.java#addSuppressed-disabled -->
```java
class QuietSuppress extends Exception {
    QuietSuppress() {
        super("禁用抑制", null, false, false);
    }
}
QuietSuppress quiet = new QuietSuppress();
quiet.addSuppressed(new IllegalStateException("会被忽略"));
System.out.println("禁用后长度: " + quiet.getSuppressed().length);
// => 禁用后长度: 0
try {
    quiet.addSuppressed(null);
} catch (NullPointerException e) {
    System.out.println("仍然校验参数: " + e.getClass().getSimpleName() + " - " + e.getMessage());
// => 仍然校验参数: NullPointerException - Cannot suppress a null exception.
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.Throwable#addSuppressed}}

## 参见

- {{Jref java.lang.Throwable#getSuppressed}} —— 读取被抑制的异常
- {{Jref java.lang.Throwable#getCause}} —— 与之相对的“原因”关系
- {{Jref java.lang.Throwable#printStackTrace}} —— 打印时带出 `Suppressed:` 行
- [`Throwable`](../index.md) —— 这个类型的全部成员
