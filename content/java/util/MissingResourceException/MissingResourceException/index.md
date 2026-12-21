---
title: MissingResourceException(...)
compat: java.util.MissingResourceException#MissingResourceException
---

# MissingResourceException(...)

```java
public MissingResourceException(String string, String className, String key)
```

## 描述

用详细消息、资源类名和缺失键构造异常实例。常由 `ResourceBundle` 在找不到资源包或资源包中缺少某个键时创建。

构造器把详细消息交给父类 `RuntimeException`，同时保存 `className` 与 `key`，分别由 `getClassName()`、`getKey()` 取回。与部分格式化异常不同，这个构造器不检查 `null`：三个参数都可以为 `null`，之后对应的读取方法会返回 `null`。

## 参数

<dl class="api-list">
<dt><code>string</code></dt>
<dd>详细消息，说明这次资源缺失的具体情况，由 <code>getMessage()</code> 返回。可以为 <code>null</code>。</dd>
<dt><code>className</code></dt>
<dd>请求的资源类（资源包基名）名称，由 <code>getClassName()</code> 返回。可以为 <code>null</code>。</dd>
<dt><code>key</code></dt>
<dd>缺失资源的键，由 <code>getKey()</code> 返回。资源包整体找不到时可能为空字符串；可以为 <code>null</code>。</dd>
</dl>

## 返回值

没有返回值。

## 示例

<!-- doctest java/util/MissingResourceException/MissingResourceExceptionBasics.java#MissingResourceException-ctor -->
```java
MissingResourceException ctorEx = new MissingResourceException("找不到资源", "com.example.Messages", "greeting");
System.out.println("getMessage(): " + ctorEx.getMessage());
// => getMessage(): 找不到资源
System.out.println("getClassName(): " + ctorEx.getClassName());
// => getClassName(): com.example.Messages
System.out.println("getKey(): " + ctorEx.getKey());
// => getKey(): greeting
MissingResourceException nullEx = new MissingResourceException(null, null, null);
System.out.println("三个参数都为 null 时不抛异常: message=" + nullEx.getMessage() + "，className=" + nullEx.getClassName() + "，key=" + nullEx.getKey());
// => 三个参数都为 null 时不抛异常: message=null，className=null，key=null
```
<!-- /doctest -->

构造后三个参数都能原样读回；三个参数全传 `null` 也不会抛异常，各读取方法均返回 `null`。

## 版本兼容性

{{Compat java.util.MissingResourceException#MissingResourceException}}

## 参见

- {{Jref java.util.MissingResourceException#getClassName}} —— 读取资源类名
- {{Jref java.util.MissingResourceException#getKey}} —— 读取缺失的键
- [`MissingResourceException`](../index.md) —— 这个类型的全部成员
