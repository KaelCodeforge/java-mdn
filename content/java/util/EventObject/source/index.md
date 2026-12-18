---
title: source
compat: java.util.EventObject#source
---

# source

```java
protected Object source
```

## 描述

保存事件最初发生的对象的字段，声明为 `protected transient Object source`。

`protected` 使子类可以直接读取它（例如在 `toString` 或自定义描述方法中），类外部的调用者只能通过 `getSource()` 获取。构造器保证通过正常途径创建的事件对象该字段非 `null`，并把它初始化为传入的事件源引用。

字段带 `transient` 修饰符：对 `EventObject` 及其子类做默认序列化时，事件源不会被写入序列化流，反序列化后该字段为 `null`。如果事件对象需要跨进程传递或持久化，子类通常要自行保存并恢复事件源。

## 字段值

类型为 `Object`。值是构造时传入的事件源对象的引用；事件对象创建后该字段不会指向别的对象（除非子类自行改写它）。构造器不接受 `null`，因此新构造的事件对象上该字段值非 `null`。

## 示例

<!-- doctest java/util/EventObject/EventObjectBasics.java#source-field -->
```java
PlainEvent fieldEvent = new PlainEvent("保存按钮");
Object viaField = fieldEvent.readProtectedField();
System.out.println("子类内部可直接读 protected 字段 source: " + viaField);
// => 子类内部可直接读 protected 字段 source: 保存按钮
System.out.println("与 getSource() 是同一个引用: " + (viaField == fieldEvent.getSource()));
// => 与 getSource() 是同一个引用: true
ClickEvent fieldClick = new ClickEvent("登录按钮", "login");
System.out.println("子类在自定义方法里使用 source: " + fieldClick.describe());
// => 子类在自定义方法里使用 source: 点击了按钮 login（事件源: 登录按钮）
```
<!-- /doctest -->

`PlainEvent` 的方法直接读取了继承来的 `source` 字段，结果与 `getSource()` 返回的是同一个引用；`ClickEvent.describe()` 也是在子类内部直接使用 `source` 拼接描述文本。

## 版本兼容性

{{Compat java.util.EventObject#source}}

## 参见

- {{Jref java.util.EventObject#getSource}} —— 对外暴露该字段值的公开方法
- {{Jref java.util.EventObject#EventObject}} —— 构造时初始化该字段
- [`EventObject`](../index.md) —— 这个类型的全部成员
