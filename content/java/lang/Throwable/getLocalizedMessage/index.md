---
title: getLocalizedMessage()
compat: java.lang.Throwable#getLocalizedMessage
---

# getLocalizedMessage()

```java
public String getLocalizedMessage()
```

## 描述

`Throwable` 的 **`getLocalizedMessage`** 方法返回这个异常的本地化描述。子类可以重写它来生成与语言环境相关的消息；没有重写时，默认实现与 {{Jref java.lang.Throwable#getMessage}} 的结果相同。

{{Jref java.lang.Throwable#toString}} 使用 `getLocalizedMessage()` 而不是 `getMessage()`，所以重写这个方法会同时改变 `toString()` 和 {{Jref java.lang.Throwable#printStackTrace}} 首行里的消息文本。

## 返回值

返回本地化的描述字符串 `String`。默认实现直接返回 `getMessage()`，因此没有详细消息时返回 `null`；重写后可以返回任何字符串，也可以返回 `null`。

## 示例

**默认实现等同 getMessage()**

<!-- doctest java/lang/Throwable/ThrowableBasics.java#getLocalizedMessage-default -->
```java
Throwable localizedDefault = new Throwable("详情");
System.out.println("默认 getLocalizedMessage: " + localizedDefault.getLocalizedMessage());
// => 默认 getLocalizedMessage: 详情
System.out.println("与 getMessage 相同: " + localizedDefault.getLocalizedMessage().equals(localizedDefault.getMessage()));
// => 与 getMessage 相同: true
Throwable silent = new Throwable();
System.out.println("无消息时: " + silent.getLocalizedMessage());
// => 无消息时: null
```
<!-- /doctest -->

**重写以提供本地化消息**

<!-- doctest java/lang/Throwable/ThrowableBasics.java#getLocalizedMessage-override -->
```java
class Localized extends Exception {
    Localized(String message) {
        super(message);
    }

    @Override
    public String getLocalizedMessage() {
        return "本地化[" + getMessage() + "]";
    }
}
Localized localized = new Localized("文件不存在");
System.out.println("getLocalizedMessage: " + localized.getLocalizedMessage());
// => getLocalizedMessage: 本地化[文件不存在]
System.out.println("toString 用的是本地化消息: " + localized.toString().endsWith(": 本地化[文件不存在]"));
// => toString 用的是本地化消息: true
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.Throwable#getLocalizedMessage}}

## 参见

- {{Jref java.lang.Throwable#getMessage}} —— 原始详细消息
- {{Jref java.lang.Throwable#toString}} —— 用本地化消息拼出摘要
- [`Throwable`](../index.md) —— 这个类型的全部成员
