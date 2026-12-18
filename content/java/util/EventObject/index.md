---
title: EventObject
compat: java.util.EventObject
---

# EventObject

**`EventObject`** 是所有事件状态对象的**根类**：自定义事件对象应当继承它，并在构造时把事件最初发生的那个对象（事件源，source）交给父类保存。

## 描述

所有事件状态对象都应当从 `EventObject` 派生。每个事件都带有一个对「事件源」对象的引用：事件源在逻辑上就是该事件最初发生的那个对象。例如按钮点击事件的源就是被点击的按钮，窗口关闭事件的源就是那个窗口。

类里保存事件源的字段是 `protected transient Object source`，构造器要求 `source` 不能为 `null`，否则抛出 `IllegalArgumentException`（消息为 `"null source"`）。这个字段声明为 `transient`：默认序列化时它不会被写入序列化流，反序列化后为 `null`，需要序列化的事件子类通常要自行恢复事件源。

| 成员 | 作用 |
|---|---|
| [`EventObject(...)`](EventObject/index.md) | 构造事件对象并记录事件源；`source` 为 `null` 时抛异常 |
| [`getSource()`](getSource/index.md) | 取回构造时传入的事件源引用 |
| [`source`](source/index.md) | 保存事件源的 `protected transient` 字段 |
| [`toString()`](toString/index.md) | 返回 `类名[source=事件源]` 形式的字符串 |

**惯用写法**：写一个子类，在子类构造器里首先调用 `super(source)`，再添加该事件特有的状态字段并提供各自的读取方法。`java.beans` 里的 `PropertyChangeEvent`，以及 `javax.swing.event` 下的大部分事件类都遵循这一模式。这样的事件对象只承载「发生了什么」的数据，具体分发由监听器注册表负责。

`toString()` 返回 `getClass().getName() + "[source=" + source + "]"`：前缀取运行时的实际类名，所以子类实例显示子类自己的名字；`source` 部分来自事件源对象的字符串表示。

`EventObject` 实现了 `Serializable`，因此事件子类可以声明为可序列化；由于 `source` 字段是 `transient`，序列化只保存子类自己的字段，事件源在反序列化后需要另行恢复。

```java
public class EventObject implements java.io.Serializable
```

## 示例

下面定义一个 `ClickEvent` 继承 `EventObject`，用 `super(source)` 把事件源交给父类，并添加按钮名作为附加状态：

<!-- doctest java/util/EventObject/EventObjectBasics.java#EventObject-class -->
```java
ClickEvent classClick = new ClickEvent("主窗口", "保存");
System.out.println("事件源: " + classClick.getSource() + "，描述: " + classClick.describe());
// => 事件源: 主窗口，描述: 点击了按钮 保存（事件源: 主窗口）
System.out.println("toString: " + classClick);
// => toString: EventObjectBasics$ClickEvent[source=主窗口]
Object classOrigin = classClick.getSource();
System.out.println("getSource 返回构造时传入的同一个引用: " + (classOrigin == "主窗口"));
// => getSource 返回构造时传入的同一个引用: true
System.out.println("ClickEvent 是 EventObject 的子类: " + (classClick instanceof EventObject));
// => ClickEvent 是 EventObject 的子类: true
```
<!-- /doctest -->

`getSource()` 返回的就是构造时传入的「主窗口」字符串引用；`toString()` 的前缀是子类运行时类名。

{{Members java.util.EventObject}}

## 版本兼容性

{{Compat java.util.EventObject}}

{{MemberCompat java.util.EventObject}}

## 参见

- [`java.util`](../index.md) —— 本包全部类型
- [`EventListener`](../EventListener/index.md) —— 与事件对象配套的监听器标记接口
- {{Jref java.util.EventObject#getSource}} —— 读取事件源
- {{Jref java.util.EventObject#toString}} —— 调试和日志中常用的事件字符串表示
