---
title: signum()
compat: java.lang.Long#signum
---

# signum()

```java
public static int signum(long value)
```

## 描述

返回指定 `long` 的符号函数值：负数返回 `-1`，零返回 `0`，正数返回 `1`。

写法上比 `(value > 0) ? 1 : (value < 0 ? -1 : 0)` 更简洁，也比 `value == 0 ? 0 : (value > 0 ? 1 : -1)` 更不容易写漏分支。

## 参数

<dl class="api-list">
<dt><code>value</code></dt>
<dd>要计算符号函数的值。</dd>
</dl>

## 返回值

返回 `int`：`value` 为负时是 `-1`，为 `0` 时是 `0`，为正时是 `1`。边界值同样适用：`Long.MIN_VALUE` 返回 `-1`，`Long.MAX_VALUE` 返回 `1`，不会出现取绝对值溢出的问题。

## 示例

<!-- doctest java/lang/Long/LongExtrasMath.java#signum-basic -->
```java
System.out.println("signum(-5) = " + Long.signum(-5L));
// => signum(-5) = -1
System.out.println("signum(0) = " + Long.signum(0L));
// => signum(0) = 0
System.out.println("signum(9) = " + Long.signum(9L));
// => signum(9) = 1
System.out.println("signum(Long.MIN_VALUE) = " + Long.signum(Long.MIN_VALUE));
// => signum(Long.MIN_VALUE) = -1
System.out.println("signum(Long.MAX_VALUE) = " + Long.signum(Long.MAX_VALUE));
// => signum(Long.MAX_VALUE) = 1
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.Long#signum}}

## 参见

- {{Jref java.lang.Long#compare}}：比较两个 `long` 的大小
- {{Jref java.lang.Long#compareUnsigned}}：按无符号比较
- {{Jref java.lang.Math#signum}}：浮点版本
- [`Long`](../index.md) —— 这个类型的全部成员
