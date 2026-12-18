---
title: isPresent()
compat: java.util.Optional#isPresent
---

# isPresent()

```java
public boolean isPresent()
```

## 描述

`Optional` 的 **`isPresent`** 判断其中是否有值：有值返回 `true`，没有值返回 `false`。

`Optional` 中存放的值永远不为 `null`，所以「有值」等价于内部值非 `null`。要阻止用 `==` 和 `Optional.empty()` 比较实例的写法，规范明确建议改为调用 `isPresent()`。

## 返回值

有值返回 `true`，否则返回 `false`。

## 示例

<!-- doctest java/util/Optional/OptionalBasics.java#isPresent-basic -->
```java
System.out.println("Optional.of(\"a\").isPresent() = " + Optional.of("a").isPresent());
// => Optional.of("a").isPresent() = true
System.out.println("Optional.empty().isPresent() = " + Optional.<String>empty().isPresent());
// => Optional.empty().isPresent() = false
System.out.println("Optional.ofNullable(null).isPresent() = " + Optional.ofNullable((String) null).isPresent());
// => Optional.ofNullable(null).isPresent() = false
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.Optional#isPresent}}

## 参见

- {{Jref java.util.Optional#get}} —— 有值后取值
- {{Jref java.util.Optional#ifPresent}} —— 有值时才执行代码
- {{Jref java.util.Optional#empty}} —— 构造空 `Optional`
- [`Optional`](../index.md) —— 这个类型的全部成员
