---
title: setPackageAssertionStatus()
compat: java.lang.ClassLoader#setPackageAssertionStatus
---

# setPackageAssertionStatus()

```java
public void setPackageAssertionStatus(String packageName, boolean enabled)
```

## 描述

`ClassLoader` 的 **`setPackageAssertionStatus(String packageName, boolean enabled)`** 为指定包设置包级别的默认断言状态。该默认值决定了今后初始化的、属于该包及其任何“子包”的类使用什么断言状态。

一个名为 p 的包的子包，是指名字以 `p.` 开头的任何包。例如 `javax.swing.text` 是 `javax.swing` 的子包，而 `java.util` 和 `java.lang.reflect` 都是 `java` 的子包。

当多个包默认值同时适用于某个类时，最具体（名字最长）的那个包默认值优先。例如 `javax.lang` 和 `javax.lang.reflect` 都设置了包默认值，则 `javax.lang.reflect` 中的类适用后者的设置。

包默认值的优先级高于类加载器的默认断言状态，并且可以被 `setClassAssertionStatus` 按类覆盖。

## 参数

<dl class="api-list">
<dt><code>packageName</code></dt>
<dd>要设置包级别断言状态的包名。<code>null</code> 表示未命名包（默认包）。</dd>
<dt><code>enabled</code></dt>
<dd><code>true</code> 表示由该类加载器加载、属于此包或其子包的类默认启用断言，<code>false</code> 表示默认禁用断言。</dd>
</dl>

## 返回值

没有返回值。

## 示例

示例中的类位于未命名包，所以传入的包名是 `null`；同时演示了包默认值优先于类加载器默认值：

<!-- doctest java/lang/ClassLoader/ClassLoaderJob038Examples.java#setPackageAssertionStatus-basic -->
```java
IsolatedJob038 packageOnLoader = new IsolatedJob038();
packageOnLoader.setDefaultAssertionStatus(false);
packageOnLoader.setPackageAssertionStatus(null, true);
Class<?> packageOnClass = packageOnLoader.loadClass(targetName);
System.out.println("未命名包默认开启断言 -> " + packageOnClass.desiredAssertionStatus());
// => 未命名包默认开启断言 -> true
IsolatedJob038 packageOffLoader = new IsolatedJob038();
packageOffLoader.setDefaultAssertionStatus(true);
packageOffLoader.setPackageAssertionStatus(null, false);
Class<?> packageOffClass = packageOffLoader.loadClass(targetName);
System.out.println("未命名包默认关闭（覆盖加载器默认开启）-> " + packageOffClass.desiredAssertionStatus());
// => 未命名包默认关闭（覆盖加载器默认开启）-> false
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.ClassLoader#setPackageAssertionStatus}}

## 参见

- {{Jref java.lang.ClassLoader#setClassAssertionStatus}}：按类覆盖包默认值
- {{Jref java.lang.ClassLoader#setDefaultAssertionStatus}}：类加载器级默认断言状态
- {{Jref java.lang.ClassLoader#clearAssertionStatus}}：清空所有断言设置
- [`ClassLoader`](../index.md)：这个类型的全部成员
