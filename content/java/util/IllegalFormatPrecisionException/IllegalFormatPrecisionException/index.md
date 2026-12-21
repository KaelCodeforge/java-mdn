---
title: IllegalFormatPrecisionException(...)
compat: java.util.IllegalFormatPrecisionException#IllegalFormatPrecisionException
---

# IllegalFormatPrecisionException(...)

```java
public IllegalFormatPrecisionException(int value)
```

## 描述

用指定的精度值构造异常实例。通常由格式化器在解析格式说明符的精度失败时自动创建，也可以直接构造用来携带一个不合法的精度值。

构造器把传入的 `int` 原样保存为精度，不做范围或合法性校验；`getPrecision()` 返回这个值，`getMessage()` 返回它的十进制字符串形式。

## 参数

<dl class="api-list">
<dt><code>value</code></dt>
<dd>不合法的精度值，例如在不支持精度的转换符上写出的 <code>2</code>，或负数（<code>-1</code> 以外的负数按规范都属于非法精度）。</dd>
</dl>

## 返回值

没有返回值。

## 示例

<!-- doctest java/util/IllegalFormatPrecisionException/IllegalFormatPrecisionBasics.java#IllegalFormatPrecisionException-ctor -->
```java
IllegalFormatPrecisionException ctorEx = new IllegalFormatPrecisionException(3);
System.out.println("构造后读取 precision=" + ctorEx.getPrecision());
// => 构造后读取 precision=3
System.out.println("getMessage(): " + ctorEx.getMessage());
// => getMessage(): 3
IllegalFormatPrecisionException negativeEx = new IllegalFormatPrecisionException(-2);
System.out.println("构造器不校验取值，new(-2).getPrecision()=" + negativeEx.getPrecision());
// => 构造器不校验取值，new(-2).getPrecision()=-2
System.out.println("new(-2).getMessage()=" + negativeEx.getMessage());
// => new(-2).getMessage()=-2
```
<!-- /doctest -->

构造器不校验取值：传入 `3` 得到精度 `3` 与消息 `3`，传入 `-2` 也原样保存并返回 `-2`。

## 版本兼容性

{{Compat java.util.IllegalFormatPrecisionException#IllegalFormatPrecisionException}}

## 参见

- {{Jref java.util.IllegalFormatPrecisionException#getPrecision}} —— 读取构造时传入的精度值
- {{Jref java.util.IllegalFormatPrecisionException#getMessage}} —— 把精度值转成诊断消息
- [`IllegalFormatPrecisionException`](../index.md) —— 这个类型的全部成员
