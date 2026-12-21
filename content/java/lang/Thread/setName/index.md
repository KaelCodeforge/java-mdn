---
title: setName()
compat: java.lang.Thread#setName
---

# setName()

```java
public final void setName(String name)
```

## 描述

将该线程的名称修改为参数 `name` 的值。方法会先无参调用该线程的 `checkAccess`，这可能抛出 `SecurityException`。

## 参数

<dl class="api-list">
<dt><code>name</code></dt>
<dd>该线程的新名称。</dd>
</dl>

## 返回值

没有返回值。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| 当前线程无权修改该线程 | `SecurityException` |
| `name` 为 `null` | `NullPointerException` |

## 示例

<!-- doctest java/lang/Thread/ThreadJob022Examples.java#setName-basic -->
```java
Thread nameDemo = new Thread(() -> {}, "before-name");
System.out.println("初始名称 -> " + nameDemo.getName());
// => 初始名称 -> before-name
nameDemo.setName("worker-1");
System.out.println("setName 后 -> " + nameDemo.getName());
// => setName 后 -> worker-1
try {
    nameDemo.setName(null);
} catch (NullPointerException ex) {
    System.out.println("setName(null) -> " + ex.getClass().getName());
// => setName(null) -> java.lang.NullPointerException
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.Thread#setName}}

## 参见

- {{Jref java.lang.Thread#getName}}：读取线程名称
- {{Jref java.lang.Thread#setPriority}}：调整线程优先级
- [`Thread`](../index.md)：这个类型的全部成员
