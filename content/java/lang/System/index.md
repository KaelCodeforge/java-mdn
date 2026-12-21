---
title: System
compat: java.lang.System
---

# System

**`System`** 是集中提供系统级设施的工具类：标准输入输出流、系统属性与环境变量、数组复制、高分辨率计时、本地库加载以及安全管理器查询等。它包含若干有用的类字段和静态方法，**不能被实例化**。

## 描述

按官方 javadoc 概述，`System` 类包含若干有用的类字段和方法，且不能被实例化。这个类提供的设施包括：

- 标准输入、标准输出和标准错误输出流；
- 访问外部定义的系统属性和环境变量；
- 加载文件和本地库的手段；
- 快速复制数组一部分的工具方法。

```java
public final class System
```

### 标准流与数组复制

{{Jref java.lang.System#in}}、{{Jref java.lang.System#out}} 和 {{Jref java.lang.System#err}} 是三个已经打开的流字段，分别对应标准输入、标准输出和标准错误输出。它们可以分别通过 {{Jref java.lang.System#setIn}}、{{Jref java.lang.System#setOut}} 和 {{Jref java.lang.System#setErr}} 重定向。需要与终端交互时，{{Jref java.lang.System#console}} 返回与控制台关联的 `Console` 对象；没有控制台时返回 `null`。

{{Jref java.lang.System#arraycopy}} 是底层的数组复制原语，支持任意类型的数组，并且在源数组与目标数组是同一个数组、区间重叠时也能按“先复制到临时数组”的语义得到正确结果。

### 系统属性与环境变量

**系统属性**是键和值都是字符串的集合，可通过 {{Jref java.lang.System#getProperties}}、{{Jref java.lang.System#getProperty-String}}、{{Jref java.lang.System#setProperty}}、{{Jref java.lang.System#clearProperty}} 和 {{Jref java.lang.System#setProperties}} 读写；**环境变量**通过 {{Jref java.lang.System#getenv}} 读取。两者都可以用来向进程传递用户自定义信息：环境变量对所有后代进程都可见、效果更全局，而且在不同操作系统上可能有不同的大小写等语义；系统属性只影响当前 Java 进程，更安全、更可控。给 Java 子进程传信息时一般优先使用系统属性，只有在需要全局效果或外部系统接口要求环境变量（例如 `PATH`）时才使用环境变量。

### 时间、标识与行分隔符

{{Jref java.lang.System#currentTimeMillis}} 返回自 1970-01-01 00:00:00 UTC 起的毫秒数（墙上时间）；{{Jref java.lang.System#nanoTime}} 返回虚拟机高分辨率时间源的纳秒值，只能用于测量流逝时间，不能当作日历时间使用。{{Jref java.lang.System#identityHashCode}} 返回对象的身份哈希码，不受对象重写 `hashCode()` 的影响，`null` 的哈希码为 `0`。{{Jref java.lang.System#lineSeparator}} 返回平台的行分隔符字符串。

### 运行时控制与安全

{{Jref java.lang.System#exit}} 终止当前虚拟机（等价于 `Runtime.getRuntime().exit`）；{{Jref java.lang.System#gc}} 建议虚拟机执行垃圾回收；{{Jref java.lang.System#runFinalization}} 建议虚拟机运行等待中的 finalizer；{{Jref java.lang.System#runFinalizersOnExit}} 是为兼容保留的废弃方法，调用总是抛出 UnsupportedOperationException。{{Jref java.lang.System#inheritedChannel}} 返回从创建虚拟机的实体继承的通道。

{{Jref java.lang.System#getSecurityManager}} 返回当前安装的安全管理器，没有时返回 `null`。许多 `System` 方法在访问敏感资源前都会检查安全管理器的权限：读写系统属性、读取环境变量、重定向标准流、加载本地库、调用 `exit` 等操作在安全管理器拒绝时都会抛出 `SecurityException`。安全相关的细节见 [`SecurityManager`](../SecurityManager/index.md)。

### 加载本地库

{{Jref java.lang.System#load}} 按绝对路径加载本地库，{{Jref java.lang.System#loadLibrary}} 按库名从系统库位置加载，{{Jref java.lang.System#mapLibraryName}} 把库名映射为平台相关的本地库文件名。它们等价于 `Runtime` 类中的同名方法。

### 一个简短示例

<!-- doctest java/lang/System/SystemJob038Examples.java#class-overview -->
```java
System.setProperty("java-mdn.job038.overview", "ok");
System.out.println("读取自定义系统属性 -> " + System.getProperty("java-mdn.job038.overview"));
// => 读取自定义系统属性 -> ok
System.clearProperty("java-mdn.job038.overview");
System.out.println("清理后再次读取 -> " + System.getProperty("java-mdn.job038.overview"));
// => 清理后再次读取 -> null
int[] source = {1, 2, 3};
int[] destination = new int[3];
System.arraycopy(source, 0, destination, 0, source.length);
System.out.println("arraycopy 复制结果 -> " + Arrays.toString(destination));
// => arraycopy 复制结果 -> [1, 2, 3]
System.out.println("行分隔符长度大于 0 -> " + (System.lineSeparator().length() > 0));
// => 行分隔符长度大于 0 -> true
```
<!-- /doctest -->

{{Members java.lang.System}}

## 版本兼容性

{{Compat java.lang.System}}

{{MemberCompat java.lang.System}}

## 参见

- [`java.lang`](../index.md)：本包全部类型
- [`ClassLoader`](../ClassLoader/index.md)：通过类加载器读取系统资源、定义类、设置断言与并行加载
- [`SecurityManager`](../SecurityManager/index.md)：`System` 各项敏感操作背后的权限检查
- {{Jref java.lang.Runtime#getRuntime}}：`exit`、`gc`、`load` 等方法最终转发到的运行时对象
