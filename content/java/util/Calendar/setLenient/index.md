---
title: setLenient()
compat: java.util.Calendar#setLenient
---

# setLenient()

```java
public void setLenient(boolean lenient)
```

## 描述

`Calendar` 的 **`setLenient(boolean)`** 方法指定日期时间解释是否采用宽松模式。宽松模式下，像“1996 年 2 月 942 日”这样的日期会被解释为 1996 年 2 月 1 日之后的第 941 天；严格（非宽松）模式下，这种越界日期会在计算时抛出异常。默认是宽松模式。

宽松与严格的差别主要体现在读取字段或计算时间时：宽松模式会把越界值归一化成合法日期，严格模式则校验字段值并抛出 `IllegalArgumentException`。`set` 写入值本身不受这个标志影响。

## 参数

<dl class="api-list">
<dt><code>lenient</code></dt>
<dd><code>true</code> 打开宽松模式，<code>false</code> 关闭宽松模式（使用严格模式）。</dd>
</dl>

## 返回值

没有返回值。

## 示例

<!-- doctest java/util/Calendar/CalendarJob009Setters.java#setLenient-basic -->
```java
Calendar lenient = utc();
lenient.clear();
System.out.println("默认 isLenient() -> " + lenient.isLenient());
// => 默认 isLenient() -> true
lenient.set(2024, Calendar.DECEMBER, 1);
lenient.set(Calendar.MONTH, 12);
System.out.println("宽松模式 MONTH=12 归一为 " + ymd(lenient));
// => 宽松模式 MONTH=12 归一为 2025-1-1
lenient.setLenient(false);
System.out.println("setLenient(false) 后 isLenient() -> " + lenient.isLenient());
// => setLenient(false) 后 isLenient() -> false
lenient.clear();
lenient.set(2024, Calendar.DECEMBER, 1);
lenient.set(Calendar.MONTH, 12);
try {
    lenient.get(Calendar.YEAR);
} catch (IllegalArgumentException ex) {
    System.out.println("非宽松模式读取越界 MONTH -> " + ex.getClass().getName());
// => 非宽松模式读取越界 MONTH -> java.lang.IllegalArgumentException
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.Calendar#setLenient}}

## 参见

- {{Jref java.util.Calendar#isLenient}} —— 查询当前是否宽松模式
- {{Jref java.util.Calendar#set-int-int}} —— 写入字段值
- {{Jref java.util.Calendar#get}} —— 读取时触发归一化或校验
- [`Calendar`](../index.md) —— 这个类型的全部成员
