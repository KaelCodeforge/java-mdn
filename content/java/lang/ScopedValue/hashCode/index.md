---
title: hashCode()
compat: java.lang.ScopedValue#hashCode
---

# hashCode()

```java
public int hashCode()
```

## 描述

返回该 `ScopedValue` 对象的哈希码。

## 返回值

返回 `int` 类型的哈希码。哈希码由对象本身决定，与当前线程是否绑定了它、绑定了什么值无关；同一对象重复调用 `hashCode()` 结果稳定。`ScopedValue` 不重写 `equals`，按对象身份比较，因此通过 {{Jref java.lang.ScopedValue#newInstance}} 分别创建的两个对象即使绑定相同的值也不相等。

## 示例

<!-- doctest java/lang/ScopedValue/ScopedValueJob073.java#hashCode -->
```java
ScopedValue<String> h = ScopedValue.newInstance();
int before = h.hashCode();
ScopedValue.where(h, "v").run(() -> System.out.println("绑定前后哈希码不变 -> " + (before == h.hashCode())));
// => 绑定前后哈希码不变 -> true
System.out.println("重复调用结果稳定 -> " + (h.hashCode() == h.hashCode()));
// => 重复调用结果稳定 -> true
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.ScopedValue#hashCode}}

## 参见

- {{Jref java.lang.ScopedValue#newInstance}} —— 创建作用域值对象
- {{Jref java.lang.Object#equals}} —— `ScopedValue` 沿用对象身份判等
- [`ScopedValue`](../index.md) —— 这个类型的全部成员
