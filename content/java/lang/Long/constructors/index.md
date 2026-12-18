---
title: Long(...)
compat: java.lang.Long#constructors
---

# Long(...)

`Long` 的构造器重载组，两个重载都分配一个新的 `Long` 对象：`Long(long)` 直接包装给定的 `long` 值；`Long(String)` 把十进制字符串按 `parseLong(s, 10)` 的规则解析成 `long` 后包装。

```java
public Long(String string)
public Long(long value)
```

## 参数

<dl class="api-list">
<dt><code>string</code></dt>
<dd>要转换为 <code>Long</code> 的十进制字符串，解析规则与 <code>parseLong(string, 10)</code> 相同，可带前导 <code>+</code> 或 <code>-</code>，不允许空格和其他进制前缀。</dd>
<dt><code>value</code></dt>
<dd>这个 <code>Long</code> 对象要表示的 <code>long</code> 值。</dd>
</dl>

## 返回值

没有返回值。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| `string` 不包含可解析的 `long`（为空、含非数字字符、超出 `long` 范围等） | `NumberFormatException` |

## 说明

构造器每次 `new` 都产生新对象，不走装箱缓存；只是想把基本类型装箱时优先用 `valueOf(long)` 或自动装箱，解析文本时也常直接用 `parseLong` 或 `valueOf(String)`。

## 示例

**两个重载的正常用法**

<!-- doctest java/lang/Long/LongJob24.java#constructors-basic -->
```java
Long fromLong = new Long(42L);
Long fromString = new Long("123");
System.out.println("new Long(42L) = " + fromLong);
// => new Long(42L) = 42
System.out.println("new Long(\"123\") = " + fromString);
// => new Long("123") = 123
System.out.println("new Long(\"-9223372036854775808\") = " + new Long("-9223372036854775808"));
// => new Long("-9223372036854775808") = -9223372036854775808
```
<!-- /doctest -->

**非法字符串抛 NumberFormatException**

<!-- doctest java/lang/Long/LongJob24.java#constructors-invalid -->
```java
try {
    new Long("abc");
} catch (NumberFormatException ex) {
    System.out.println("new Long(\"abc\") -> " + ex.getClass().getName());
// => new Long("abc") -> java.lang.NumberFormatException
    System.out.println("message: " + ex.getMessage());
// => message: For input string: "abc"
}
try {
    new Long("");
} catch (NumberFormatException ex) {
    System.out.println("new Long(\"\") -> " + ex.getClass().getName());
// => new Long("") -> java.lang.NumberFormatException
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.Long#Long-String, java.lang.Long#Long-long}}

## 参见

- {{Jref java.lang.Long#valueOf-long}}：带缓存的装箱工厂
- {{Jref java.lang.Long#parseLong-String}}：十进制文本解析
- {{Jref java.lang.Long#decode}}：识别进制前缀的解码
- [`Long`](../index.md)：这个类型的全部成员
