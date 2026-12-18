---
title: removeShutdownHook()
compat: java.lang.Runtime#removeShutdownHook
---

# removeShutdownHook()

```java
public boolean removeShutdownHook(Thread hook)
```

## 描述

`Runtime` 的 **`removeShutdownHook(Thread)`** 注销一个之前通过 {{Jref java.lang.Runtime#addShutdownHook}} 注册过的虚拟机关闭钩子。

注销成功后，虚拟机关闭时不会再启动这个钩子。如果虚拟机已经处于关闭过程中，则无法注销，会抛 `IllegalStateException`。

## 参数

<dl class="api-list">
<dt><code>hook</code></dt>
<dd>要注销的钩子线程，应与注册时传入的是同一个 <code>Thread</code> 对象。</dd>
</dl>

## 返回值

返回 `boolean`：如果指定的钩子此前确实已注册并且成功注销，返回 `true`；否则（例如从未注册过，或已经注销过）返回 `false`。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| 虚拟机已经处于关闭过程中 | `IllegalStateException` |
| 存在安全管理器，且它拒绝 `RuntimePermission("shutdownHooks")` 权限 | `SecurityException` |

## 示例

**注销已注册的钩子**

<!-- doctest java/lang/Runtime/RuntimeJob056.java#removeShutdownHook-registered -->
```java
Runtime removeRuntime = Runtime.getRuntime();
Thread registered = new Thread();
removeRuntime.addShutdownHook(registered);
System.out.println("注销已注册的 hook -> " + removeRuntime.removeShutdownHook(registered));
// => 注销已注册的 hook -> true
System.out.println("再次注销同一个 hook -> " + removeRuntime.removeShutdownHook(registered));
// => 再次注销同一个 hook -> false
```
<!-- /doctest -->

**注销从未注册的钩子**

<!-- doctest java/lang/Runtime/RuntimeJob056.java#removeShutdownHook-unregistered -->
```java
Runtime unregRuntime = Runtime.getRuntime();
Thread neverRegistered = new Thread();
System.out.println("注销从未注册的 hook -> " + unregRuntime.removeShutdownHook(neverRegistered));
// => 注销从未注册的 hook -> false
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.Runtime#removeShutdownHook}}

## 参见

- {{Jref java.lang.Runtime#addShutdownHook}}：注册关闭钩子
- {{Jref java.lang.Runtime#exit}}：启动关闭序列
- [`Runtime`](../index.md)：这个类型的全部成员
