---
title: byteValue()
compat: java.lang.Integer#byteValue
---

# byteValue()

```java
public byte byteValue()
```

## 描述

继承自 `Number`：把包装的数值**窄化成 `byte`**。高 24 位直接截断，不做范围检查、不抛异常——300 变 44、65535 变 -1，全看截断后的 8 位补码。

## 返回值

截断到 8 位后的值。

## 示例

<!-- doctest java/lang/Integer/IntegerBasics.java#bytevalue -->
```java
System.out.println("300 截成 byte：" + Integer.valueOf(300).byteValue());
// => 300 截成 byte：44
System.out.println("-1 截成 byte：" + Integer.valueOf(-1).byteValue());
// => -1 截成 byte：-1
```
<!-- /doctest -->

**参见**：[shortValue()](../shortValue/) / [intValue()](../intValue/) —— 同族窄化，位数不同

## 版本兼容性

{{Compat java.lang.Integer#byteValue}}
