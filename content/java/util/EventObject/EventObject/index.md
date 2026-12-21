---
title: EventObject(...)
compat: java.util.EventObject#EventObject
---

# EventObject(...)

```java
public EventObject(Object source)
```

## 描述

`EventObject` 的构造器：创建一个原型事件对象，并记录事件最初发生的对象（事件源）。子类构造器通常第一时间调用 `super(source)`，把事件源交给父类保存。

构造器先检查 `source`，为 `null` 时抛出 `IllegalArgumentException`（消息为 `"null source"`）；否则把 `source` 引用赋给 `protected transient` 字段 `source`。

## 参数

<dl class="api-list">
<dt><code>source</code></dt>
<dd>事件最初发生的对象（事件源）。不能为 <code>null</code>，否则抛出 <code>IllegalArgumentException</code>。</dd>
</dl>

## 返回值

没有返回值。

## 异常

| 情况 | 抛出的异常 | 消息 |
|---|---|---|
| `source` 为 `null` | `IllegalArgumentException` | `"null source"` |

## 示例

<!-- doctest java/util/EventObject/EventObjectBasics.java#EventObject-ctor -->
```java
Object ctorSource = "确认按钮";
EventObject ctorEvent = new EventObject(ctorSource);
System.out.println("构造成功，getSource 返回: " + ctorEvent.getSource());
// => 构造成功，getSource 返回: 确认按钮
try {
    new EventObject(null);
} catch (IllegalArgumentException e) {
    System.out.println("source 为 null 抛: " + e.getClass().getSimpleName() + "，消息: " + e.getMessage());
// => source 为 null 抛: IllegalArgumentException，消息: null source
}
ClickEvent ctorClick = new ClickEvent("主窗口", "OK");
System.out.println("子类构造器调用 super(source) 后: " + ctorClick.getSource());
// => 子类构造器调用 super(source) 后: 主窗口
```
<!-- /doctest -->

传入普通对象即可成功构造，之后由 `getSource()` 原样取回；传 `null` 则被构造器拒绝，抛出 `IllegalArgumentException`。子类构造器里写 `super(source)` 走的也是同一个构造器。

## 版本兼容性

{{Compat java.util.EventObject#EventObject}}

## 参见

- {{Jref java.util.EventObject#getSource}} —— 取回构造时传入的事件源
- {{Jref java.util.EventObject#source}} —— 保存事件源的受保护字段
- [`EventObject`](../index.md) —— 这个类型的全部成员
