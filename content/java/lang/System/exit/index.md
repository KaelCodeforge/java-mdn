---
title: exit()
compat: java.lang.System#exit
---

# exit()

```java
public static void exit(int status)
```

## 描述

`System` 的 **`exit(int status)`** 终止当前正在运行的 Java 虚拟机。参数用作状态码：按照约定，非零状态码表示异常终止。此方法调用 `Runtime` 类的 `exit` 方法，永远不会正常返回；`System.exit(n)` 等价于 `Runtime.getRuntime().exit(n)`。

## 参数

<dl class="api-list">
<dt><code>status</code></dt>
<dd>退出状态码。<code>0</code> 通常表示正常终止，非零值表示异常终止。</dd>
</dl>

## 返回值

没有返回值。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| 存在安全管理器，且它的 `checkExit` 方法不允许以指定状态码退出 | `SecurityException` |

## 示例

直接调用 `System.exit` 会结束当前虚拟机，所以示例安装了一个自定义的 `SecurityManager`，在 `checkExit` 中抛出 `SecurityException` 来拦截退出请求，然后恢复正常的安全管理器：

<!-- doctest java/lang/System/SystemJob038Examples.java#exit-intercepted -->
```java
RecordingSecurityManager exitManager = new RecordingSecurityManager();
SecurityManager savedForExit = System.getSecurityManager();
try {
    System.setSecurityManager(exitManager);
    System.exit(7);
} catch (SecurityException e) {
    System.out.println("System.exit(7) 被安全管理器拦截 -> " + e.getClass().getSimpleName());
// => System.exit(7) 被安全管理器拦截 -> SecurityException
} finally {
    System.setSecurityManager(savedForExit);
}
System.out.println("checkExit 收到的状态码 -> " + exitManager.exitStatus);
// => checkExit 收到的状态码 -> 7
System.out.println("安全管理器已恢复 -> " + (System.getSecurityManager() == savedForExit));
// => 安全管理器已恢复 -> true
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.System#exit}}

## 参见

- {{Jref java.lang.Runtime#exit}}：实际执行退出的方法
- {{Jref java.lang.SecurityManager#checkExit}}：安全管理器对退出的检查
- {{Jref java.lang.System#runFinalizersOnExit}}：已废弃，调用总是抛出 `UnsupportedOperationException`
- [`System`](../index.md)：这个类型的全部成员
