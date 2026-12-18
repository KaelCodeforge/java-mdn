---
title: runFinalizersOnExit()
compat: java.lang.System#runFinalizersOnExit
---

# runFinalizersOnExit()

`System` 的 **`runFinalizersOnExit(boolean value)`** 启用或禁用退出时的终结。启用后，Java 运行时退出之前，所有尚未自动调用 `finalize` 方法的对象的 finalizer 都会被执行。默认情况下，退出时的终结是禁用的。

```java
public static void runFinalizersOnExit(boolean value)
```

如果存在安全管理器，会先以参数 `0` 调用它的 `checkExit` 方法，确认允许退出；这可能抛出 `SecurityException`。

此方法已被标记为废弃：它本质上不安全。它可能导致在存活对象仍被其他线程并发操作时调用这些对象的 finalizer，从而引发不可预测的行为或死锁。

## 参数

<dl class="api-list">
<dt><code>value</code></dt>
<dd><code>true</code> 表示启用退出时的终结，<code>false</code> 表示禁用。</dd>
</dl>

## 返回值

没有返回值。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| 存在安全管理器，且它的 `checkExit` 方法不允许退出（传入状态码 `0` 时被拒绝） | `SecurityException` |

## 示例

<!-- doctest java/lang/System/SystemJob038Examples.java#runFinalizersOnExit-basic -->
```java
System.runFinalizersOnExit(false);
System.out.println("禁用退出时终结正常返回 -> true");
// => 禁用退出时终结正常返回 -> true
RecordingSecurityManager finalizerManager = new RecordingSecurityManager();
SecurityManager savedForFinalizer = System.getSecurityManager();
try {
    System.setSecurityManager(finalizerManager);
    System.runFinalizersOnExit(true);
} catch (SecurityException e) {
    System.out.println("启用时被安全管理器拦截 -> " + e.getClass().getSimpleName());
// => 启用时被安全管理器拦截 -> SecurityException
} finally {
    System.setSecurityManager(savedForFinalizer);
}
System.out.println("checkExit 收到的状态码 -> " + finalizerManager.exitStatus);
// => checkExit 收到的状态码 -> 0
System.out.println("安全管理器已恢复 -> " + (System.getSecurityManager() == savedForFinalizer));
// => 安全管理器已恢复 -> true
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.System#runFinalizersOnExit}}

## 参见

- {{Jref java.lang.Runtime#runFinalizersOnExit}}：转发的目标方法
- {{Jref java.lang.Runtime#exit}}：虚拟机的退出过程
- {{Jref java.lang.SecurityManager#checkExit}}：安全管理器对退出请求的检查
- {{Jref java.lang.System#runFinalization}}：尽力运行等待中的 finalizer
- [`System`](../index.md)：这个类型的全部成员
