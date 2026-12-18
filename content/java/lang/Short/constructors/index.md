---
title: Short(...)
compat: java.lang.Short#constructors
---

# Short(...)

`Short` 的构造器重载组：一个把 `String` 解析成 `short` 后包装，另一个直接包装给定的 `short` 值。

```java
public Short(String string)
public Short(short value)
```

## 参数

<dl class="api-list">
<dt><code>string</code></dt>
<dd>要转换成 <code>Short</code> 的字符串，按十进制 <code>parseShort</code> 的规则解析。</dd>
<dt><code>value</code></dt>
<dd>要包装的 <code>short</code> 值。</dd>
</dl>

## 返回值

没有返回值。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| `string` 不是合法的十进制 `short`（空串、非法字符或超出 `-32768` 到 `32767`） | `NumberFormatException` |

## 说明

`new Short(short)` 每次调用都会分配新对象；需要装箱时优先用 `Short.valueOf(short)` 或自动装箱，后者会对 `-128 ~ 127` 复用缓存对象。`new Short(String)` 等价于 `Short.valueOf(Short.parseShort(string))`，但不会复用缓存。

## 示例

<!-- doctest java/lang/Short/ShortJob046.java#constructors-basic -->
```java
Short fromPrimitive = new Short((short) 12);
Short fromString = new Short("123");
System.out.println("new Short((short) 12) = " + fromPrimitive);
// => new Short((short) 12) = 12
System.out.println("new Short(\"123\") = " + fromString);
// => new Short("123") = 123
System.out.println("new Short(\"-32768\") = " + new Short("-32768"));
// => new Short("-32768") = -32768
try {
    new Short("32768");
} catch (NumberFormatException e) {
    System.out.println("new Short(\"32768\") -> " + e.getClass().getSimpleName());
// => new Short("32768") -> NumberFormatException
    System.out.println("消息: " + e.getMessage());
// => 消息: Value out of range. Value:"32768" Radix:10
}
System.out.println("new 的对象与缓存对象不同: " + (new Short((short) 1) != Short.valueOf((short) 1)));
// => new 的对象与缓存对象不同: true
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.Short#Short-String, java.lang.Short#Short-short}}

## 参见

- {{Jref java.lang.Short#parseShort}} —— `Short(String)` 使用的解析规则
- {{Jref java.lang.Short#valueOf}} —— 更推荐的装箱入口
- [`Short`](../index.md) —— 这个类型的全部成员
