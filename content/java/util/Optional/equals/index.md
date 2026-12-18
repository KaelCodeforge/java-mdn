---
title: equals()
compat: java.util.Optional#equals
---

# equals()

```java
public boolean equals(Object object)
```

## 描述

`Optional` 的 **`equals`** 判断另一个对象是否与本实例「相等」。

对方被认为相等需要同时满足：它也是 `Optional`；两个实例都没有值，或者两者包含的值通过 `equals()` 判等。因此所有值为空的 `Optional` 彼此相等，有值的 `Optional` 按**值的 `equals`** 比较，而不是按引用身份。`Optional` 是基于值的类，规范建议避免用 `==` 判断实例是否相等，统一使用 `equals`。

## 参数

<dl class="api-list">
<dt><code>object</code></dt>
<dd>要与此 <code>Optional</code> 比较相等性的对象；不是 <code>Optional</code> 或为 <code>null</code> 时返回 <code>false</code>。</dd>
</dl>

## 返回值

对方与本实例相等时返回 `true`，否则返回 `false`；同一个实例与自身比较总是返回 `true`。

## 示例

<!-- doctest java/util/Optional/OptionalBasics.java#equals-basic -->
```java
Optional<String> a = Optional.of("abc");
Optional<String> b = Optional.of(new String("abc"));
Optional<String> empty1 = Optional.<String>empty();
Optional<String> empty2 = Optional.<String>empty();
System.out.println("值相等 = " + a.equals(b));
// => 值相等 = true
System.out.println("空 equals 空 = " + empty1.equals(empty2));
// => 空 equals 空 = true
System.out.println("有值 equals 空 = " + a.equals(empty1));
// => 有值 equals 空 = false
System.out.println("值不同 = " + a.equals(Optional.of("abd")));
// => 值不同 = false
System.out.println("与非 Optional 比较 = " + a.equals("abc"));
// => 与非 Optional 比较 = false
System.out.println("与 null 比较 = " + a.equals(null));
// => 与 null 比较 = false
System.out.println("同一个实例 = " + a.equals(a));
// => 同一个实例 = true
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.Optional#equals}}

## 参见

- {{Jref java.util.Optional#hashCode}} —— 与 `equals` 配套的哈希值
- {{Jref java.util.Optional#ofNullable}} —— 构造可能为空的实例
- [`Optional`](../index.md) —— 这个类型的全部成员
