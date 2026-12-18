---
title: toString()
compat: java.lang.Throwable#toString
---

# toString()

```java
public String toString()
```

## 描述

`Throwable` 的 **`toString`** 方法返回这个异常的简短描述：类名、冒号加空格，再接 {{Jref java.lang.Throwable#getLocalizedMessage}} 的结果。如果 `getLocalizedMessage()` 返回 `null`，则只返回类名。

正因为用的是 `getLocalizedMessage()` 而不是 `getMessage()`，重写 `getLocalizedMessage` 的子类会改变 `toString()` 的输出。{{Jref java.lang.Throwable#printStackTrace}} 打印的第一行就是 `toString()` 的结果。

## 返回值

返回 `String`，格式为类名 + `": "` + 本地化消息；没有消息时只有类名（类名是 `getClass().getName()`，包含包名，嵌套类还会带外部类名和 `$`）。永远不为 `null`。

## 示例

**没有消息时只有类名**

<!-- doctest java/lang/Throwable/ThrowableBasics.java#toString-no-message -->
```java
Throwable bare = new Throwable();
System.out.println("无消息: " + bare.toString());
// => 无消息: java.lang.Throwable
```
<!-- /doctest -->

**有消息与异常子类**

<!-- doctest java/lang/Throwable/ThrowableBasics.java#toString-message -->
```java
Throwable described = new Throwable("文件缺失");
System.out.println("有消息: " + described.toString());
// => 有消息: java.lang.Throwable: 文件缺失
System.out.println("异常子类: " + new IllegalStateException("参数非法"));
// => 异常子类: java.lang.IllegalStateException: 参数非法
```
<!-- /doctest -->

**本地化消息参与拼接**

<!-- doctest java/lang/Throwable/ThrowableBasics.java#toString-localized -->
```java
class LocalizedToString extends Exception {
    LocalizedToString(String message) {
        super(message);
    }

    @Override
    public String getLocalizedMessage() {
        return "本地化[" + getMessage() + "]";
    }
}
LocalizedToString localizedMessage = new LocalizedToString("磁盘已满");
System.out.println("本地化消息: " + localizedMessage.getLocalizedMessage());
// => 本地化消息: 本地化[磁盘已满]
System.out.println("toString 末尾: " + localizedMessage.toString().substring(localizedMessage.toString().indexOf(": ")));
// => toString 末尾: : 本地化[磁盘已满]
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.Throwable#toString}}

## 参见

- {{Jref java.lang.Throwable#getLocalizedMessage}} —— 拼在类名后面的消息
- {{Jref java.lang.Throwable#getMessage}} —— 原始详细消息
- {{Jref java.lang.Throwable#printStackTrace}} —— 第一行使用本方法的结果
- [`Throwable`](../index.md) —— 这个类型的全部成员
