---
title: Calendar(...)
compat: java.util.Calendar#constructors
---

# Calendar(...)

```java
protected Calendar()
protected Calendar(java.util.TimeZone zone, java.util.Locale locale)
```

## 描述

`Calendar` 的两个受保护构造器，供子类初始化日历状态：一个使用默认时区和默认的 `FORMAT` 语言区域，另一个接受指定的时区和语言区域。普通调用方用静态工厂 `getInstance` 获取实例，不能直接 `new Calendar(...)`。

构造器只分配字段数组、记录时区并根据 `locale` 读入周定义数据；具体的日期计算规则由子类实现。两个构造器都是 `protected`，只能由子类的构造器通过 `super(...)` 调用。`locale` 为 `null` 时构造过程会抛 `NullPointerException`。

## 参数

`protected Calendar()` 没有参数；它使用默认时区和默认 `FORMAT` 类别的语言区域。另一个重载的参数：

<dl class="api-list">
<dt><code>zone</code></dt>
<dd>要使用的时区。</dd>
<dt><code>locale</code></dt>
<dd>提供周数据（一周的第一天、第一周的最少天数）的语言区域。</dd>
</dl>

## 返回值

没有返回值。

## 示例

**无参构造器：使用默认时区与默认语言区域的周数据**

<!-- doctest java/util/Calendar/CalendarJob005Constructors.java#constructors-default -->
```java
DemoCalendar defaultCal = new DemoCalendar();
Calendar factory = Calendar.getInstance();
System.out.println("时区是默认时区 -> " + defaultCal.getTimeZone().equals(TimeZone.getDefault()));
// => 时区是默认时区 -> true
System.out.println("一周第一天与 Calendar.getInstance() 一致 -> " + (defaultCal.getFirstDayOfWeek() == factory.getFirstDayOfWeek()));
// => 一周第一天与 Calendar.getInstance() 一致 -> true
System.out.println("第一周最少天数与 Calendar.getInstance() 一致 -> " + (defaultCal.getMinimalDaysInFirstWeek() == factory.getMinimalDaysInFirstWeek()));
// => 第一周最少天数与 Calendar.getInstance() 一致 -> true
System.out.println("默认是宽松模式 -> " + defaultCal.isLenient());
// => 默认是宽松模式 -> true
```
<!-- /doctest -->

**指定时区与语言区域：本地化周数据由 locale 决定**

<!-- doctest java/util/Calendar/CalendarJob005Constructors.java#constructors-zone-locale -->
```java
DemoCalendar usCal = new DemoCalendar(TimeZone.getTimeZone("UTC"), Locale.US);
System.out.println("时区 id = " + usCal.getTimeZone().getID());
// => 时区 id = UTC
System.out.println("Locale.US 一周第一天 = " + usCal.getFirstDayOfWeek() + "（SUNDAY = " + Calendar.SUNDAY + "）");
// => Locale.US 一周第一天 = 1（SUNDAY = 1）
System.out.println("Locale.US 第一周最少天数 = " + usCal.getMinimalDaysInFirstWeek());
// => Locale.US 第一周最少天数 = 1
DemoCalendar frCal = new DemoCalendar(TimeZone.getTimeZone("UTC"), Locale.FRANCE);
System.out.println("Locale.FRANCE 一周第一天 = " + frCal.getFirstDayOfWeek() + "（MONDAY = " + Calendar.MONDAY + "）");
// => Locale.FRANCE 一周第一天 = 2（MONDAY = 2）
System.out.println("Locale.FRANCE 第一周最少天数 = " + frCal.getMinimalDaysInFirstWeek());
// => Locale.FRANCE 第一周最少天数 = 4
try {
    new DemoCalendar(TimeZone.getTimeZone("UTC"), null);
} catch (NullPointerException ex) {
    System.out.println("locale 为 null -> " + ex.getClass().getName());
// => locale 为 null -> java.lang.NullPointerException
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.Calendar#Calendar, java.util.Calendar#Calendar-TimeZone-Locale}}

## 参见

- {{Jref java.util.Calendar#getInstance}}：普通调用方获取日历实例的入口
- {{Jref java.util.Calendar#getFirstDayOfWeek}}：构造时由 locale 决定的一周第一天
- {{Jref java.util.Calendar#getMinimalDaysInFirstWeek}}：构造时由 locale 决定的第一周最少天数
- {{Jref java.util.Calendar#setFirstDayOfWeek}}：构造后显式覆盖一周第一天
- {{Jref java.util.Calendar#setMinimalDaysInFirstWeek}}：构造后显式覆盖第一周最少天数
- [`Calendar`](../index.md)：这个类型的全部成员
