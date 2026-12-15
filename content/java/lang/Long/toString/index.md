---
title: toString()
compat: java.lang.Long#toString
generated: true
---

# toString()

`Long` 的 `toString` 是实例方法，不接收参数，返回 `String`，共 3 个重载。

```java
public String toString()
public static String toString(long value)
public static String toString(long value, int radix)
```

> 规范原文：Returns a String object representing this Long's value. The value is converted to signed decimal representation and returned as a string, exactly as if the long value were given as an argument to the java.lang.Long#toString(long) method

> 其余重载：Returns a String object representing the specified long. The argument is converted to signed decimal representation and returned as a string, exactly as if the argument and the radix 10 were given as arguments to the int) method

> 其余重载：Returns a string representation of the first argument in the radix specified by the second argument. If the radix is smaller than Character.MIN_RADIX or larger than Character.MAX_RADIX, then the radix 10 is used instead. If the first argument is negative, the first element of the result is the ASCII…

## 参数

*下面的释义是 javadoc 原文。*

<dl class="api-list">
<dt><code>value</code></dt>
<dd>a long to be converted</dd>
<dt><code>radix</code></dt>
<dd>the radix to use in the string representation</dd>
</dl>

## 返回值

- a string representation of the value of this object in base 10
- a string representation of the argument in base 10
- a string representation of the argument in the specified radix

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.lang.Long#toString, java.lang.Long#toString-long, java.lang.Long#toString-long-int}}

## 参见

- {{Jref java.lang.Long#bitCount}} —— 同类的方法，放在一起看更清楚
- {{Jref java.lang.Long#byteValue}} —— 同类的方法，放在一起看更清楚
- [`Long`](../index.md) —— 这个类型的全部成员