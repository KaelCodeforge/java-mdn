---
title: orElse()
compat: java.lang.ScopedValue#orElse
---

# orElse()

```java
public T orElse(T other)
```

## 描述

当前线程已绑定该作用域值时返回绑定的值，否则返回给定的默认值 `other`。

## 参数

<dl class="api-list">
<dt><code>other</code></dt>
<dd>未绑定时返回的默认值，可以为 <code>null</code>。</dd>
</dl>

## 返回值

返回类型为 `T`。当前线程已绑定该作用域值时返回绑定的值，否则返回 `other`。是否绑定按 {{Jref java.lang.ScopedValue#isBound}} 判断：如果绑定的值就是 `null`，返回的是 `null`，而不是 `other`。本方法不会抛出 `NoSuchElementException`。

## 示例

<!-- doctest java/lang/ScopedValue/ScopedValueJob073.java#orElse -->
```java
System.out.println("未绑定 -> " + NAME.orElse("guest"));
// => 未绑定 -> guest
ScopedValue.where(NAME, "duke").run(() -> System.out.println("已绑定 -> " + NAME.orElse("guest")));
// => 已绑定 -> duke
ScopedValue.where(NAME, null).run(() -> System.out.println("绑定到 null -> " + NAME.orElse("guest")));
// => 绑定到 null -> null
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.ScopedValue#orElse}}

## 参见

- {{Jref java.lang.ScopedValue#get}} —— 未绑定时抛 `NoSuchElementException` 的读取方式
- {{Jref java.lang.ScopedValue#orElseThrow}} —— 未绑定时抛出自定义异常
- {{Jref java.lang.ScopedValue#isBound}} —— 判断是否绑定
- [`ScopedValue`](../index.md) —— 这个类型的全部成员
