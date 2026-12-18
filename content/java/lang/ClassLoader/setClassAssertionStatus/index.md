---
title: setClassAssertionStatus()
compat: java.lang.ClassLoader#setClassAssertionStatus
---

# setClassAssertionStatus()

```java
public void setClassAssertionStatus(String className, boolean enabled)
```

## 描述

`ClassLoader` 的 **`setClassAssertionStatus(String className, boolean enabled)`** 为当前类加载器将来初始化（如果会被初始化）的指定顶层类以及其中包含的所有嵌套类设置期望的断言状态。这个设置优先级最高：高于类加载器的默认断言状态，也高于任何适用的包默认断言状态。

如果指定的类已经初始化，此调用没有效果（类一旦初始化，断言状态就不能再改变）。如果传入的类名不是顶层类，该调用不会对任何类的实际断言状态产生影响。

## 参数

<dl class="api-list">
<dt><code>className</code></dt>
<dd>要设置断言状态的顶层类的全限定名（二进制名），例如 <code>java.lang.String</code>。</dd>
<dt><code>enabled</code></dt>
<dd><code>true</code> 表示该类被初始化时启用断言，<code>false</code> 表示禁用断言。</dd>
</dl>

## 返回值

没有返回值。

## 示例

下面的示例用隔离的类加载器加载一个尚未初始化的类，再通过 `desiredAssertionStatus()` 查询它将会获得的断言状态：

<!-- doctest java/lang/ClassLoader/ClassLoaderJob038Examples.java#setClassAssertionStatus-basic -->
```java
IsolatedJob038 classLoader = new IsolatedJob038();
classLoader.setDefaultAssertionStatus(false);
classLoader.setClassAssertionStatus(targetName, true);
Class<?> classEnabled = classLoader.loadClass(targetName);
System.out.println("单独为类开启断言后的 desiredAssertionStatus -> " + classEnabled.desiredAssertionStatus());
// => 单独为类开启断言后的 desiredAssertionStatus -> true
classLoader.setClassAssertionStatus(targetName, false);
System.out.println("再为同一个类关闭断言后的 desiredAssertionStatus -> " + classEnabled.desiredAssertionStatus());
// => 再为同一个类关闭断言后的 desiredAssertionStatus -> false
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.ClassLoader#setClassAssertionStatus}}

## 参见

- {{Jref java.lang.ClassLoader#setPackageAssertionStatus}}：按包设置默认断言状态
- {{Jref java.lang.ClassLoader#setDefaultAssertionStatus}}：设置类加载器级默认值
- {{Jref java.lang.ClassLoader#clearAssertionStatus}}：清空所有断言设置
- [`ClassLoader`](../index.md)：这个类型的全部成员
