---
title: IllegalFormatWidthException(...)
compat: java.util.IllegalFormatWidthException#IllegalFormatWidthException
---

# IllegalFormatWidthException(...)

```java
public IllegalFormatWidthException(int value)
```

## 描述

用指定的宽度值构造异常实例。通常由格式化器在解析格式说明符的宽度失败时自动创建，也可以直接构造用来携带一个不合法的宽度值。

构造器把传入的 `int` 原样保存为宽度，不做范围或合法性校验；`getWidth()` 返回这个值，`getMessage()` 返回它的十进制字符串形式。

## 参数

<dl class="api-list">
<dt><code>value</code></dt>
<dd>不合法的宽度值，例如给不支持宽度的转换符写出的 <code>10</code>，或负数（<code>-1</code> 以外的负数按规范都属于非法宽度）。</dd>
</dl>

## 返回值

没有返回值。

## 示例

<!-- doctest java/util/IllegalFormatWidthException/IllegalFormatWidthBasics.java#IllegalFormatWidthException-ctor -->
```java
IllegalFormatWidthException ctorEx = new IllegalFormatWidthException(10);
System.out.println("构造后读取 width=" + ctorEx.getWidth());
// => 构造后读取 width=10
System.out.println("getMessage(): " + ctorEx.getMessage());
// => getMessage(): 10
IllegalFormatWidthException negativeEx = new IllegalFormatWidthException(-3);
System.out.println("构造器不校验取值，new(-3).getWidth()=" + negativeEx.getWidth());
// => 构造器不校验取值，new(-3).getWidth()=-3
System.out.println("new(-3).getMessage()=" + negativeEx.getMessage());
// => new(-3).getMessage()=-3
```
<!-- /doctest -->

构造器不校验取值：传入 `10` 得到宽度 `10` 与消息 `10`，传入 `-3` 也原样保存并返回 `-3`。

## 版本兼容性

{{Compat java.util.IllegalFormatWidthException#IllegalFormatWidthException}}

## 参见

- {{Jref java.util.IllegalFormatWidthException#getWidth}} —— 读取构造时传入的宽度值
- {{Jref java.util.IllegalFormatWidthException#getMessage}} —— 把宽度值转成诊断消息
- [`IllegalFormatWidthException`](../index.md) —— 这个类型的全部成员
