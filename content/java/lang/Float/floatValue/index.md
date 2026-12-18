---
title: floatValue()
compat: java.lang.Float#floatValue
---

# floatValue()

```java
public float floatValue()
```

## 描述

返回 `Float` 对象包装的原始 `float` 值。它是继承自 `Number` 的抽象方法实现，也是拆箱时调用的方法，结果与对象中保存的值完全相同，不做任何转换或舍入。

`Float` 内部只保存一个 `float` 字段，所以本方法直接返回该值，包括 `NaN`、正负无穷以及带符号零 `-0.0f` 都会原样返回。从 `Float` 转换到更宽的类型用 `doubleValue`；转换到整型用 `intValue`、`longValue` 等，那些方法会做窄化并可能截断或饱和。

## 返回值

返回 `float`：该 `Float` 对象包装的原始 `float` 值，与创建对象时传入的值相同。

## 示例

<!-- doctest java/lang/Float/FloatJob32.java#floatValue-basic -->
```java
System.out.println("new Float(1.25f).floatValue() = " + new Float(1.25f).floatValue());
// => new Float(1.25f).floatValue() = 1.25
System.out.println("new Float(0.1f).floatValue() = " + new Float(0.1f).floatValue());
// => new Float(0.1f).floatValue() = 0.1
System.out.println("new Float(Float.MAX_VALUE).floatValue() == Float.MAX_VALUE: "
        + (new Float(Float.MAX_VALUE).floatValue() == Float.MAX_VALUE));
// => new Float(Float.MAX_VALUE).floatValue() == Float.MAX_VALUE: true
System.out.println("new Float(Float.NaN).floatValue() isNaN: "
        + Float.isNaN(new Float(Float.NaN).floatValue()));
// => new Float(Float.NaN).floatValue() isNaN: true
float negativeZeroFloat = new Float(-0.0f).floatValue();
System.out.println("new Float(-0.0f).floatValue() -> 1.0f / 它 = " + (1.0f / negativeZeroFloat));
// => new Float(-0.0f).floatValue() -> 1.0f / 它 = -Infinity
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.Float#floatValue}}

## 参见

- {{Jref java.lang.Float#doubleValue}}：拓宽为 `double`
- {{Jref java.lang.Float#intValue}}：窄化为 `int`
- {{Jref java.lang.Float#valueOf-float}}：装箱的对应方法
- [`Float`](../index.md) —— 这个类型的全部成员
