---
title: shortValue()
compat: java.lang.Integer#shortValue
---

# shortValue()

```java
public short shortValue()
```

## 描述

继承自 `Number`：把数值窄化成 `short`。高 16 位截断、不检查范围——65537 变 1。与 `byteValue` 一样是「看补码」而不是「看数值」。

## 返回值

截断到 16 位后的 `short`，超出范围时不抛异常、直接回绕。

## 示例

<!-- doctest java/lang/Integer/IntegerBasics.java#shortvalue -->
```java
System.out.println("300 截成 short：" + Integer.valueOf(300).shortValue());
// => 300 截成 short：300
System.out.println("65537 截成 short：" + Integer.valueOf(65537).shortValue());
// => 65537 截成 short：1
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.Integer#shortValue}}
