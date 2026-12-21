---
title: setCharAt()
compat: java.lang.StringBuffer#setCharAt
---

# setCharAt()

```java
public void setCharAt(int index, char character)
```

## 描述

`StringBuffer` 的 **`setCharAt`** 把指定下标处的字符改成给定的 `ch`：修改后的序列表示的新字符序列与旧字符序列完全相同，唯一区别是位置 `index` 上的字符变成了 `ch`。序列其余部分保持不变，只替换 `index` 位置上的那一个 `char`。

`index` 必须大于等于 `0` 且小于 `length()`。方法是原地修改：传入的 `ch` 覆盖原来的字符，序列长度不变。

## 参数

<dl class="api-list">
<dt><code>index</code></dt>
<dd>要修改的字符下标，范围是 <code>0</code> 到 <code>length() - 1</code>。</dd>
<dt><code>character</code></dt>
<dd>要写入该位置的新字符。</dd>
</dl>

## 返回值

没有返回值。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| `index < 0` 或 `index >= length()` | `IndexOutOfBoundsException`（实际抛出其子类 `StringIndexOutOfBoundsException`） |

## 示例

**原地修改指定位置的字符**

<!-- doctest java/lang/StringBuffer/StringBufferJob042Core.java#setCharAt-basic -->
```java
{
StringBuffer sb = new StringBuffer("hello");
sb.setCharAt(0, 'H');
sb.setCharAt(4, '!');
System.out.println("修改后 -> " + sb);
// => 修改后 -> Hell!
try {
    sb.setCharAt(5, 'x');
} catch (IndexOutOfBoundsException ex) {
    System.out.println("index == length -> " + ex.getClass().getName());
// => index == length -> java.lang.StringIndexOutOfBoundsException
}

}
```
<!-- /doctest -->

**非法下标的异常**

<!-- doctest java/lang/StringBuffer/StringBufferJob042Core.java#setCharAt-invalid -->
```java
{
StringBuffer sb = new StringBuffer("hi");
try {
    sb.setCharAt(-1, 'x');
} catch (IndexOutOfBoundsException ex) {
    System.out.println("index < 0 -> " + ex.getClass().getSimpleName());
// => index < 0 -> StringIndexOutOfBoundsException
}
System.out.println("不变 -> " + sb);
// => 不变 -> hi

}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.StringBuffer#setCharAt}}

## 参见

- {{Jref java.lang.StringBuffer#charAt}}：读取指定位置的字符
- {{Jref java.lang.StringBuffer#deleteCharAt}}：删除指定位置的字符
- {{Jref java.lang.StringBuffer#replace}}：用字符串替换一段内容
- [`StringBuffer`](../index.md)：这个类型的全部成员
