---
title: toString()
compat: java.util.EventObject#toString
---

# toString()

```java
public String toString()
```

## 描述

返回此 `EventObject` 的字符串表示，格式为「运行时类名 + `[source=` + 事件源的字符串表示 + `]`」。

实现是 `getClass().getName() + "[source=" + source + "]"`：前缀取对象实际的运行时类名，所以 `EventObject` 自身实例显示 `java.util.EventObject[source=...]`，子类实例则显示子类（含包名或外部类限定）的类名；`source` 部分调用事件源对象的 `toString()` 拼接而成。

## 返回值

返回一个新构造的 `String`，始终非 `null`：类名部分来自 `getClass().getName()`，事件源部分来自字段 `source` 的字符串拼接。它只用于日志、调试信息和异常描述等展示用途，不参与相等性比较。

## 示例

<!-- doctest java/util/EventObject/EventObjectBasics.java#toString-format -->
```java
EventObject tsEvent = new EventObject("按钮");
System.out.println(tsEvent.toString());
// => java.util.EventObject[source=按钮]
System.out.println("与「类名[source=事件源]」拼接一致: " + tsEvent.toString().equals("java.util.EventObject[source=按钮]"));
// => 与「类名[source=事件源]」拼接一致: true
HoverEvent tsHover = new HoverEvent("鼠标");
System.out.println(tsHover.toString());
// => EventObjectBasics$HoverEvent[source=鼠标]
System.out.println("子类前缀是自己的运行时类名: " + tsHover.toString().startsWith(HoverEvent.class.getName() + "[source="));
// => 子类前缀是自己的运行时类名: true
```
<!-- /doctest -->

直接构造的 `EventObject` 前缀是 `java.util.EventObject`，而 `HoverEvent` 实例的前缀是它自己的运行时类名 `EventObjectBasics$HoverEvent`，方括号内始终是 `source=事件源`。

## 版本兼容性

{{Compat java.util.EventObject#toString}}

## 参见

- {{Jref java.util.EventObject#getSource}} —— `toString` 中事件源部分的来源
- {{Jref java.util.EventObject#source}} —— 拼接进字符串的字段
- [`EventObject`](../index.md) —— 这个类型的全部成员
