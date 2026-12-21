---
title: getSource()
compat: java.util.EventObject#getSource
---

# getSource()

```java
public Object getSource()
```

## 描述

返回事件最初发生的对象（事件源），也就是构造 `EventObject` 时传入的那个 `source`。

事件源的类型声明为 `Object`，因为内置类库和自定义事件可能由任何对象触发；调用方通常按自己所知的事件类型把它强转回具体的源对象。

## 返回值

返回类型为 `Object`，就是构造时传入的事件源对象**同一个引用**（直接返回字段 `source` 的值，不复制、不包装、不做类型转换）。在同一实例上反复调用返回的都是同一个引用；由于构造器拒绝 `null`，正常构造出来的实例此方法不会返回 `null`。

## 示例

<!-- doctest java/util/EventObject/EventObjectBasics.java#getSource-identity -->
```java
Object srcOrigin = new Object() {
    public String toString() {
        return "自定义事件源";
    }
};
EventObject srcEvent = new EventObject(srcOrigin);
System.out.println("getSource 返回事件源: " + srcEvent.getSource());
// => getSource 返回事件源: 自定义事件源
System.out.println("返回的是同一个引用: " + (srcEvent.getSource() == srcOrigin));
// => 返回的是同一个引用: true
System.out.println("多次调用返回同一引用: " + (srcEvent.getSource() == srcEvent.getSource()));
// => 多次调用返回同一引用: true
ClickEvent srcClick = new ClickEvent(srcOrigin, "保存");
System.out.println("子类实例通过 getSource 取到同一个事件源: " + (srcClick.getSource() == srcOrigin));
// => 子类实例通过 getSource 取到同一个事件源: true
```
<!-- /doctest -->

三处 `==` 比较都输出 `true`，说明 `getSource()` 返回的是创建事件时传入的那个对象本身，而不是副本或包装对象。

## 版本兼容性

{{Compat java.util.EventObject#getSource}}

## 参见

- {{Jref java.util.EventObject#source}} —— 本方法返回的 `protected` 字段
- {{Jref java.util.EventObject#EventObject}} —— 构造时传入事件源
- [`EventObject`](../index.md) —— 这个类型的全部成员
