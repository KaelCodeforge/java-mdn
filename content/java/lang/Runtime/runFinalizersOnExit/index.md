---
title: runFinalizersOnExit()
compat: java.lang.Runtime#runFinalizersOnExit
---

# runFinalizersOnExit()

`Runtime` 的静态方法 **`runFinalizersOnExit(boolean)`** 启用或禁用退出时终结：启用后，所有尚未被自动调用的 finalizer 会在 Java 运行时退出之前运行。默认情况下退出时终结是**禁用**的。

```java
public static void runFinalizersOnExit(boolean value)
```

如果存在安全管理器，会先以 `0` 为参数调用它的 `checkExit` 方法确认允许退出，否则可能抛 `SecurityException`。

本方法**已废弃**且本质上不安全：它可能导致 finalizer 在其他线程仍在操作对象时被调用，造成不可预期的行为甚至死锁。

## 参数

<dl class="api-list">
<dt><code>value</code></dt>
<dd><code>true</code> 表示启用退出时终结，<code>false</code> 表示禁用。</dd>
</dl>

## 返回值

没有返回值。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| 存在安全管理器，且它的 `checkExit` 方法不允许退出 | `SecurityException`（消息为 `runFinalizersOnExit`） |

## 示例

<!-- doctest java/lang/Runtime/RuntimeJob056.java#runFinalizersOnExit-basic -->
```java
Runtime.runFinalizersOnExit(false);
System.out.println("runFinalizersOnExit(false) 调用完成，退出时终结保持关闭");
// => runFinalizersOnExit(false) 调用完成，退出时终结保持关闭
BlockingSecurityManager finManager = new BlockingSecurityManager();
System.setSecurityManager(finManager);
try {
    Runtime.runFinalizersOnExit(true);
} catch (SecurityException e) {
    System.out.println("安全管理器拒绝 -> " + e.getMessage());
// => 安全管理器拒绝 -> runFinalizersOnExit
} finally {
    System.setSecurityManager(null);
}
System.out.println("checkExit 收到的状态码 -> " + finManager.lastExitStatus);
// => checkExit 收到的状态码 -> 0
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.Runtime#runFinalizersOnExit}}

## 参见

- {{Jref java.lang.Runtime#exit}}：启动关闭序列
- {{Jref java.lang.Runtime#gc}}：建议运行垃圾回收器
- {{Jref java.lang.Runtime#runFinalization}}：立即建议运行待执行的 finalizer
