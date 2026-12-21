---
title: setProperties()
compat: java.lang.System#setProperties
---

# setProperties()

```java
public static void setProperties(java.util.Properties properties)
```

## 描述

`System` 的 **`setProperties`** 把整个系统属性表替换成传入的 `Properties` 对象。替换之后，`getProperty` 等方法读到的就是这张新表；传入 `null` 则会丢弃当前属性表，并按默认值重新初始化一套系统属性。

它会替换**整张表**，而不是合并：新表里没有的键（比如 `java.version`）读出来就是 `null`。所以调用前最好先保存 `System.getProperties()` 返回的旧表，用完再传回去恢复。如果安装了安全管理器，会先无参调用其 `checkPropertiesAccess` 检查权限。

## 参数

<dl class="api-list">
<dt><code>properties</code></dt>
<dd>新的系统属性表。传 <code>null</code> 时，当前系统属性会被忘记，并重新创建一套初始化的默认系统属性。</dd>
</dl>

## 返回值

没有返回值。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| 存在安全管理器，且其 `checkPropertiesAccess` 不允许访问系统属性 | `SecurityException` |

## 示例

**替换整张属性表并恢复原表**

<!-- doctest java/lang/System/SystemJob039.java#setProperties-basic -->
```java
Properties originalProps = System.getProperties();
Properties customProps = new Properties();
customProps.setProperty("demo.greeting", "hello");
System.setProperties(customProps);
System.out.println("新属性表里的 demo.greeting -> " + System.getProperty("demo.greeting"));
// => 新属性表里的 demo.greeting -> hello
System.out.println("新属性表里没有 java.version -> " + System.getProperty("java.version"));
// => 新属性表里没有 java.version -> null
System.setProperties(null);
System.out.println("setProperties(null) 后系统属性重新初始化，java.version 不为 null -> " + (System.getProperty("java.version") != null));
// => setProperties(null) 后系统属性重新初始化，java.version 不为 null -> true
System.setProperties(originalProps);
System.out.println("恢复后 demo.greeting -> " + System.getProperty("demo.greeting"));
// => 恢复后 demo.greeting -> null
System.out.println("恢复后 java.version 不为 null -> " + (System.getProperty("java.version") != null));
// => 恢复后 java.version 不为 null -> true
```
<!-- /doctest -->

新表里只有自己放进去的 `demo.greeting`，所以 `java.version` 读不到；`setProperties(null)` 会重新初始化默认属性；最后把保存的旧表传回去，原系统属性恢复，而自定义键消失。

## 版本兼容性

{{Compat java.lang.System#setProperties}}

## 参见

- {{Jref java.lang.System#getProperties}}：读取当前系统属性表
- {{Jref java.lang.System#setProperty}}：只设置单个系统属性
- {{Jref java.lang.System#clearProperty}}：删除单个系统属性
- [`System`](../index.md)：这个类型的全部成员
