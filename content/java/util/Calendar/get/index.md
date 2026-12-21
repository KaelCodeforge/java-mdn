---
title: get()
compat: java.util.Calendar#get
---

# get()

```java
public int get(int field)
```

## 描述

返回指定日历字段的值。读取前会先调用 `complete()` 补全字段：宽松模式下所有日历字段会被规范化，非宽松模式下会校验字段范围，字段越界时抛出异常。

## 参数

<dl class="api-list">
<dt><code>field</code></dt>
<dd>要读取的日历字段编号，例如 <code>Calendar.YEAR</code>、<code>Calendar.MONTH</code>。</dd>
</dl>

## 返回值

返回给定日历字段的当前值，类型为 `int`；值按该字段的编号体系表示（例如 `MONTH` 从 0 开始）。

## 异常

| 情况 | 异常类型 |
|---|---|
| `field < 0` 或 `field >= Calendar.FIELD_COUNT` | `ArrayIndexOutOfBoundsException` |

## 示例

<!-- doctest java/util/Calendar/CalendarJob007Methods.java#get-basic -->
```java
Calendar getCal = new GregorianCalendar(TimeZone.getTimeZone("UTC"), Locale.US);
getCal.clear();
getCal.set(2024, Calendar.JUNE, 15, 13, 30, 45);
System.out.println("YEAR=" + getCal.get(Calendar.YEAR) + " MONTH=" + getCal.get(Calendar.MONTH)
        + " DAY_OF_MONTH=" + getCal.get(Calendar.DAY_OF_MONTH));
// => YEAR=2024 MONTH=5 DAY_OF_MONTH=15
System.out.println("HOUR_OF_DAY=" + getCal.get(Calendar.HOUR_OF_DAY)
        + " MINUTE=" + getCal.get(Calendar.MINUTE) + " SECOND=" + getCal.get(Calendar.SECOND));
// => HOUR_OF_DAY=13 MINUTE=30 SECOND=45
try {
    getCal.get(-1);
} catch (ArrayIndexOutOfBoundsException e) {
    System.out.println("get(-1) 抛出 " + e.getClass().getSimpleName() + "，消息：" + e.getMessage());
// => get(-1) 抛出 ArrayIndexOutOfBoundsException，消息：-1
}
try {
    getCal.get(Calendar.FIELD_COUNT);
} catch (ArrayIndexOutOfBoundsException e) {
    System.out.println("get(FIELD_COUNT) 抛出 " + e.getClass().getSimpleName() + "，消息：" + e.getMessage());
// => get(FIELD_COUNT) 抛出 ArrayIndexOutOfBoundsException，消息：17
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.Calendar#get}}

## 参见

- {{Jref java.util.Calendar#set}}：设置日历字段的值
- {{Jref java.util.Calendar#complete}}：读取前用于补全字段的方法
- {{Jref java.util.Calendar#getActualMaximum}}：查询字段在当前日期下的实际上限
- {{Jref java.util.Calendar#FIELD_COUNT}}：合法字段编号的上界
- [`Calendar`](../index.md)：这个类型的全部成员
