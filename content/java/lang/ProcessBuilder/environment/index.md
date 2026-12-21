---
title: environment()
compat: java.lang.ProcessBuilder#environment
---

# environment()

```java
public Map<String, String> environment()
```

## 描述

返回该 `ProcessBuilder` 的进程环境（环境变量）的字符串映射视图。之后通过这个对象的 `start()` 启动的子进程会把这个映射当作自己的环境。

每当创建一个 `ProcessBuilder`，它的环境会被初始化为**当前进程环境的一份副本**（见 `System.getenv()`）。返回的对象可以用普通的 `Map` 操作修改，这些修改对之后通过 `start()` 启动的子进程可见。两个 `ProcessBuilder` 实例永远持有彼此独立的进程环境：修改返回的映射永远不会反映到其他 `ProcessBuilder` 实例，也不会影响 `System.getenv` 返回的值。

如果系统不支持环境变量，返回一个空映射。

返回的映射不允许 `null` 键或 `null` 值：尝试插入或查询 `null` 键或值会抛 `NullPointerException`；尝试查询不是 `String` 类型的键或值会抛 `ClassCastException`。

返回映射的行为与操作系统有关：系统可能不允许修改环境变量，或者禁止某些变量名或值；因此如果修改不被操作系统允许，修改操作可能抛 `UnsupportedOperationException` 或 `IllegalArgumentException`。

由于环境变量名和值的外部表示与系统相关，它们与 Java 的 Unicode 字符串之间不一定一一对应；不过映射的实现保证，没有被 Java 代码修改过的环境变量在子进程中会保持其未修改的本机表示。

返回的映射及其集合视图**未必遵守** `Object.equals` 和 `Object.hashCode` 的通用约定。返回的映射在所有平台上通常都是大小写敏感的。

向 Java 子进程传递信息时，一般更推荐使用系统属性而不是环境变量。

## 返回值

返回 `Map<String, String>`，即该 builder 的环境映射视图。它是可变的，修改会作用于之后启动的子进程；每个 builder 各自独立。没有环境变量支持的系统返回空映射。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| 存在安全管理器，且其 `checkPermission` 不允许访问进程环境 | `SecurityException` |

此外，对返回映射的操作还有系统相关的异常：`null` 键或值抛 `NullPointerException`，非 `String` 类型的查询抛 `ClassCastException`，系统不允许的修改可能抛 `UnsupportedOperationException` 或 `IllegalArgumentException`。

## 示例

**修改环境并传给子进程，两个 builder 环境互相独立**

<!-- doctest java/lang/ProcessBuilder/ProcessBuilderJob068.java#environment-modify -->
```java
ProcessBuilder envBuilder = new ProcessBuilder("/bin/sh", "-c", "echo $JAVA_MDN_JOB068_ENV");
Map<String, String> env = envBuilder.environment();
env.put("JAVA_MDN_JOB068_ENV", "from-builder");
System.out.println("System.getenv 看不到 builder 的修改 -> " + (System.getenv("JAVA_MDN_JOB068_ENV") == null));
// => System.getenv 看不到 builder 的修改 -> true
ProcessBuilder otherBuilder = new ProcessBuilder("/bin/echo", "other");
System.out.println("另一个 builder 的环境独立 -> " + !otherBuilder.environment().containsKey("JAVA_MDN_JOB068_ENV"));
// => 另一个 builder 的环境独立 -> true
Process envProcess = envBuilder.start();
System.out.println("子进程读到的环境变量 -> " + readOutput(envProcess));
// => 子进程读到的环境变量 -> from-builder
System.out.println("退出码 -> " + envProcess.waitFor());
// => 退出码 -> 0
```
<!-- /doctest -->

**环境映射不接受 null 键或 null 值**

<!-- doctest java/lang/ProcessBuilder/ProcessBuilderJob068.java#environment-null -->
```java
ProcessBuilder nullEnvBuilder = new ProcessBuilder("/bin/echo", "x");
Map<String, String> nullEnv = nullEnvBuilder.environment();
try {
    nullEnv.put(null, "value");
} catch (NullPointerException e) {
    System.out.println("put(null, value) -> " + e.getClass().getSimpleName());
// => put(null, value) -> NullPointerException
}
try {
    nullEnv.put("KEY", null);
} catch (NullPointerException e) {
    System.out.println("put(key, null) -> " + e.getClass().getSimpleName());
// => put(key, null) -> NullPointerException
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.ProcessBuilder#environment}}

## 参见

- {{Jref java.lang.ProcessBuilder#start}} —— 启动子进程时应用此环境
- {{Jref java.lang.ProcessBuilder#directory}} —— 工作目录
- {{Jref java.lang.ProcessBuilder#command}} —— 要执行的程序与参数
- [`Runtime`](../../Runtime/) —— 另一种传环境变量的 `exec` 重载
- [`ProcessBuilder`](../index.md) —— 这个类型的全部成员
