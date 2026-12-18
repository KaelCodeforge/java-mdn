---
title: where()
compat: java.lang.ScopedValue#where
---

# where()

```java
public static ScopedValue.Carrier where(ScopedValue<T> key, T value)
```

## 描述

创建一个新的 `Carrier`，其中只包含一个从 `key` 到 `value` 的映射。

`Carrier` 用来累积多个映射，以便在全部作用域值都绑定到各自的值的情况下执行一个操作；例如 `ScopedValue.where(k1, v1).where(k2, v2).run(() -> ...)` 会让 `k1` 绑定（或重新绑定）到 `v1`，同时让 `k2` 绑定（或重新绑定）到 `v2`。`Carrier` 是不可变的，后续的 `where` 调用会返回新的 `Carrier`，不会修改已有的映射；单次 `where` 调用返回的 `Carrier` 同样可以被安全地共享。

## 参数

<dl class="api-list">
<dt><code>key</code></dt>
<dd>作用域值键，不能为 <code>null</code>；传入 <code>null</code> 会抛出 <code>NullPointerException</code>。</dd>
<dt><code>value</code></dt>
<dd>要绑定的值，可以为 <code>null</code>。</dd>
</dl>

## 返回值

返回一个新的 {{Jref java.lang.ScopedValue#Carrier}}，其中只包含 `key` 到 `value` 的一个映射。

## 示例

<!-- doctest java/lang/ScopedValue/ScopedValueJob073.java#where -->
```java
ScopedValue.where(NAME, "duke").run(() -> System.out.println("绑定后 get -> " + NAME.get()));
// => 绑定后 get -> duke
System.out.println("run 结束后恢复未绑定 -> " + !NAME.isBound());
// => run 结束后恢复未绑定 -> true
ScopedValue.where(NAME, null).run(() -> System.out.println("value 为 null 也可以绑定 -> " + NAME.isBound()));
// => value 为 null 也可以绑定 -> true
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.ScopedValue#where}}

## 参见

- [`Carrier`](../Carrier/index.md) —— 返回的映射载体，提供 `where`、`get`、`call`、`run`
- {{Jref java.lang.ScopedValue#newInstance}} —— 创建作用域值键
- {{Jref java.lang.ScopedValue#get}} —— 在绑定的作用域内读取值
- [`ScopedValue`](../index.md) —— 这个类型的全部成员
