---
title: toString()
compat: java.util.OptionalInt#toString
---

# toString()

```java
public String toString()
```

## 描述

`OptionalInt` 的 **`toString`** 返回适合调试的非空字符串表示：有值时包含具体的值，空实例有另一种写法，两者能够明确区分。

规范没有固定确切的输出格式，它可能随不同实现或版本变化，所以这个返回值只适合用于调试和日志，不要解析它来判断有没有值或做业务逻辑。

## 返回值

返回一个非空字符串。有值时结果必须包含所持有值的字符串表示；空实例的结果与有值实例明确不同。当前实现下，有值实例形如 `OptionalInt[42]`，空实例是 `OptionalInt.empty`。

## 示例

**有值与空值的字符串表示**

<!-- doctest java/util/OptionalInt/OptionalIntOps.java#to-string -->
```java
OptionalInt tsPresent = OptionalInt.of(42);
OptionalInt tsAbsent = OptionalInt.empty();
System.out.println("有值: " + tsPresent);
// => 有值: OptionalInt[42]
System.out.println("空值: " + tsAbsent);
// => 空值: OptionalInt.empty
System.out.println("都不为空串: " + (!tsPresent.toString().isEmpty() && !tsAbsent.toString().isEmpty()));
// => 都不为空串: true
System.out.println("两者不同: " + !tsPresent.toString().equals(tsAbsent.toString()));
// => 两者不同: true
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.OptionalInt#toString}}

## 参见

- {{Jref java.util.OptionalInt#isPresent}} —— 判断有没有值应该用它，而不是解析字符串
- {{Jref java.util.OptionalInt#of}} —— 创建有值实例
- {{Jref java.util.OptionalInt#empty}} —— 创建空实例
- [`OptionalInt`](../index.md) —— 这个类型的全部成员
