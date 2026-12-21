---
title: identityHashCode()
compat: java.lang.System#identityHashCode
---

# identityHashCode()

```java
public static int identityHashCode(Object object)
```

## 描述

`System` 的 **`identityHashCode(Object object)`** 返回给定对象的身份哈希码，结果与默认 `Object.hashCode()` 方法返回的相同，**无论该对象的类是否重写了 `hashCode()`**。`null` 引用的哈希码为 `0`。

对象的身份哈希码只取决于对象身份，与对象内容无关；同一个对象在同一个虚拟机中多次调用返回相同的值，不同对象通常得到不同的值。

## 参数

<dl class="api-list">
<dt><code>object</code></dt>
<dd>要计算身份哈希码的对象引用，可以为 <code>null</code>。</dd>
</dl>

## 返回值

返回 `int`：对象的身份哈希码；如果 `object` 为 `null`，返回 `0`。即使对象重写了 `hashCode()` 并返回自定义结果，该方法也不受影响。

## 示例

<!-- doctest java/lang/System/SystemJob038Examples.java#identityHashCode-basic -->
```java
System.out.println("null 的身份哈希码 -> " + System.identityHashCode(null));
// => null 的身份哈希码 -> 0
FixedHashCodeKey key = new FixedHashCodeKey();
System.out.println("对象自己重写的 hashCode -> " + key.hashCode());
// => 对象自己重写的 hashCode -> 7
System.out.println("身份哈希码对同一对象保持不变 -> "
        + (System.identityHashCode(key) == System.identityHashCode(key)));
// => 身份哈希码对同一对象保持不变 -> true
Object another = new Object();
System.out.println("普通对象的身份哈希码对同一对象也保持稳定 -> "
        + (System.identityHashCode(another) == System.identityHashCode(another)));
// => 普通对象的身份哈希码对同一对象也保持稳定 -> true
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.System#identityHashCode}}

## 参见

- {{Jref java.lang.Object#hashCode}}：可被重写的内容哈希约定
- {{Jref java.util.Objects#hashCode}}：容忍 <code>null</code> 的哈希工具
- [`System`](../index.md)：这个类型的全部成员
