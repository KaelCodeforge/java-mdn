---
title: setDefaultAssertionStatus()
compat: java.lang.ClassLoader#setDefaultAssertionStatus
---

# setDefaultAssertionStatus()

```java
public void setDefaultAssertionStatus(boolean enabled)
```

## 描述

`ClassLoader` 的 **`setDefaultAssertionStatus(boolean enabled)`** 设置此类的加载器的默认断言状态。该设置决定今后由这个类加载器加载并初始化的类默认启用还是禁用断言。可以再通过 `setPackageAssertionStatus` 或 `setClassAssertionStatus` 按包、按类覆盖这一默认值。

## 参数

<dl class="api-list">
<dt><code>enabled</code></dt>
<dd><code>true</code> 表示此后由该类加载器加载的类默认启用断言，<code>false</code> 表示默认禁用断言。</dd>
</dl>

## 返回值

没有返回值。

## 示例

<!-- doctest java/lang/ClassLoader/ClassLoaderJob038Examples.java#setDefaultAssertionStatus-basic -->
```java
IsolatedJob038 defaultOnLoader = new IsolatedJob038();
defaultOnLoader.setDefaultAssertionStatus(true);
Class<?> defaultOnClass = defaultOnLoader.loadClass(targetName);
System.out.println("默认开启断言 -> " + defaultOnClass.desiredAssertionStatus());
// => 默认开启断言 -> true
IsolatedJob038 defaultOffLoader = new IsolatedJob038();
defaultOffLoader.setDefaultAssertionStatus(false);
Class<?> defaultOffClass = defaultOffLoader.loadClass(targetName);
System.out.println("默认关闭断言 -> " + defaultOffClass.desiredAssertionStatus());
// => 默认关闭断言 -> false
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.ClassLoader#setDefaultAssertionStatus}}

## 参见

- {{Jref java.lang.ClassLoader#setPackageAssertionStatus}}：按包覆盖默认断言状态
- {{Jref java.lang.ClassLoader#setClassAssertionStatus}}：按类覆盖默认断言状态
- {{Jref java.lang.ClassLoader#clearAssertionStatus}}：恢复为全部禁用并清空其他设置
- [`ClassLoader`](../index.md)：这个类型的全部成员
