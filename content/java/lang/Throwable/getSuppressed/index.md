---
title: getSuppressed()
compat: java.lang.Throwable#getSuppressed
---

# getSuppressed()

```java
public final Throwable[] getSuppressed()
```

## 描述

`Throwable` 的 **`getSuppressed`** 方法返回一个数组，包含为了抛出本异常而被抑制的所有异常，通常由 try-with-resources 语句通过 {{Jref java.lang.Throwable#addSuppressed}} 自动添加。

被抑制的异常与原因（cause）不同：try-with-resources 中如果 try 块抛出异常、关闭资源时又抛出异常，前者被传播，后者被加入前者的抑制列表。异常沿调用栈展开时可以累积多个被抑制的异常。一个异常可以同时拥有 cause 和一个或多个被抑制的异常。

这个方法线程安全。如果没有任何被抑制的异常，或者创建时禁用了抑制（受保护构造器的 `enableSuppression = false`），返回空数组。

## 返回值

返回 `Throwable[]`，包含所有被抑制的异常，按添加顺序排列。没有或被禁用时返回长度为 0 的数组（不是 `null`）。修改返回的数组不会影响之后的调用。

## 示例

**没有抑制异常时返回空数组**

<!-- doctest java/lang/Throwable/ThrowableBasics.java#getSuppressed-none -->
```java
Throwable noSuppressed = new Throwable("无抑制");
Throwable[] empty = noSuppressed.getSuppressed();
System.out.println("长度: " + empty.length);
// => 长度: 0
```
<!-- /doctest -->

**try-with-resources 产生的被抑制异常**

<!-- doctest java/lang/Throwable/ThrowableBasics.java#getSuppressed-twr -->
```java
class ResourceClose implements AutoCloseable {
    @Override
    public void close() {
        throw new IllegalStateException("关闭失败");
    }
}
try {
    try (ResourceClose resource = new ResourceClose()) {
        throw new IllegalArgumentException("业务失败");
    }
} catch (IllegalArgumentException e) {
    Throwable[] arisen = e.getSuppressed();
    System.out.println("主异常: " + e.getMessage());
// => 主异常: 业务失败
    System.out.println("suppressed 数量: " + arisen.length + "，内容: " + arisen[0].getMessage());
// => suppressed 数量: 1，内容: 关闭失败
}
```
<!-- /doctest -->

**返回的数组是副本**

<!-- doctest java/lang/Throwable/ThrowableBasics.java#getSuppressed-defensive-copy -->
```java
Throwable suppressHolder = new Throwable("主");
Throwable extra = new Throwable("附加");
suppressHolder.addSuppressed(extra);
Throwable[] firstRead = suppressHolder.getSuppressed();
firstRead[0] = null;
System.out.println("改返回数组不影响下一次: " + (suppressHolder.getSuppressed()[0] == extra));
// => 改返回数组不影响下一次: true
```
<!-- /doctest -->

**禁用抑制时始终为空数组**

<!-- doctest java/lang/Throwable/ThrowableBasics.java#getSuppressed-disabled -->
```java
class QuietSuppressed extends Exception {
    QuietSuppressed() {
        super("禁用抑制", null, false, true);
    }
}
QuietSuppressed disabled = new QuietSuppressed();
disabled.addSuppressed(new IllegalStateException("被忽略"));
System.out.println("禁用时长度: " + disabled.getSuppressed().length);
// => 禁用时长度: 0
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.Throwable#getSuppressed}}

## 参见

- {{Jref java.lang.Throwable#addSuppressed}} —— 手动添加被抑制的异常
- {{Jref java.lang.Throwable#getCause}} —— 因果链里的原因
- {{Jref java.lang.Throwable#printStackTrace}} —— 打印 `Suppressed:` 行
- [`Throwable`](../index.md) —— 这个类型的全部成员
