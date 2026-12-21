---
title: setSigners()
compat: java.lang.ClassLoader#setSigners
---

# setSigners()

```java
protected final void setSigners(Class<?> type, Object[] signers)
```

## 描述

`ClassLoader` 的 **`setSigners(Class<?> type, Object[] signers)`** 设置指定类的签名者（signers）。通常应在定义了一个类之后调用它。设置后的签名者可以通过 `Class.getSigners()` 读取。

## 参数

<dl class="api-list">
<dt><code>type</code></dt>
<dd>要设置签名者的 <code>Class</code> 对象。</dd>
<dt><code>signers</code></dt>
<dd>该类的签名者数组；传 <code>null</code> 表示没有签名者。</dd>
</dl>

## 返回值

没有返回值。

## 示例

<!-- doctest java/lang/ClassLoader/ClassLoaderJob038Examples.java#setSigners-basic -->
```java
IsolatedJob038 signersLoader = new IsolatedJob038();
Class<?> signersClass = signersLoader.loadClass(targetName);
signersLoader.assignSigners(signersClass, new Object[] {"signer-A", "signer-B"});
System.out.println("设置后的 signers -> " + Arrays.toString(signersClass.getSigners()));
// => 设置后的 signers -> [signer-A, signer-B]
signersLoader.assignSigners(signersClass, null);
System.out.println("清空后的 signers -> " + signersClass.getSigners());
// => 清空后的 signers -> null
System.out.println("通过自定义 ClassLoader 子类调用 setSigners -> "
        + ClassLoader.class.isAssignableFrom(IsolatedJob038.class));
// => 通过自定义 ClassLoader 子类调用 setSigners -> true
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.ClassLoader#setSigners}}

## 参见

- {{Jref java.lang.Class#getSigners}}：读取类的签名者
- {{Jref java.lang.ClassLoader#defineClass-String-byte-int-int}}：定义类
- [`ClassLoader`](../index.md)：这个类型的全部成员
