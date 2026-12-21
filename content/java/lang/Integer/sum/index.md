---
title: sum()
compat: java.lang.Integer#sum
---

# sum()

```java
public static int sum(int value, int other)
```

## 描述

静态工具：两数相加，等价于 `+`。为函数式 API（`Integer::sum` 当 `BinaryOperator`）而加入，**不做溢出保护**——`sum(MAX_VALUE, 1)` 回绕成负数。要防溢出用 `Math.addExact`。

## 参数

<dl class="api-list">
<dt><code>value</code></dt>
<dd>相加的第一个数。</dd>
<dt><code>other</code></dt>
<dd>相加的第二个数。溢出时结果回绕，不做检查。</dd>
</dl>

## 返回值

两数之和，类型 `int`；溢出时回绕，不做检查。

## 示例

<!-- doctest java/lang/Integer/IntegerArith.java#sum -->
```java
System.out.println("sum(MAX_VALUE, 1) 回绕成：" + Integer.sum(Integer.MAX_VALUE, 1));
// => sum(MAX_VALUE, 1) 回绕成：-2147483648
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.Integer#sum}}
