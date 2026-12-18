---
title: nextToken()
compat: java.util.StringTokenizer#nextToken
---

# nextToken()

```java
public String nextToken()
public String nextToken(String delimiter)
```

## 描述

`StringTokenizer.nextToken()` 返回分词器中的下一个 token。无参重载使用当前分隔符集合；带 `String delimiter` 的重载会先把分隔符集合换成给定字符串里的字符，再返回下一个 token。

带参数的版本会推进当前位置越过识别出的 token，而且**新的分隔符集合在本次调用之后继续保留**，后续调用 `nextToken()` 仍按新分隔符切分。

## 参数

<dl class="api-list">
<dt><code>delimiter</code></dt>
<dd>新的分隔符字符集合（仅带参数的版本）。其中每个字符都当作分隔符，替换掉原来的分隔符集合。</dd>
</dl>

## 返回值

- 无参版本返回 `String`：当前位置之后的下一个 token。
- 带参数版本返回 `String`：切换分隔符集合之后的下一个 token。

没有更多 token 时不返回，直接抛异常。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| 已经没有更多 token（两个重载都是） | `NoSuchElementException` |
| 带参数版本中 `delimiter` 为 `null` | `NullPointerException` |

## 示例

**无参版本逐个取出，耗尽后抛异常**

<!-- doctest java/util/StringTokenizer/StringTokenizerJob084.java#nextToken-basic -->
```java
StringTokenizer nt = new StringTokenizer("alpha beta");
System.out.println(nt.nextToken());
// => alpha
System.out.println(nt.nextToken());
// => beta
try {
    nt.nextToken();
} catch (NoSuchElementException e) {
    System.out.println("无更多 token -> " + e.getClass().getSimpleName());
// => 无更多 token -> NoSuchElementException
}
```
<!-- /doctest -->

**带参数版本切换分隔符，且新分隔符保持生效**

<!-- doctest java/util/StringTokenizer/StringTokenizerJob084.java#nextToken-delim -->
```java
StringTokenizer sw = new StringTokenizer("a,b;c,d", ",");
System.out.println("默认分隔符: " + sw.nextToken());
// => 默认分隔符: a
System.out.println("切换为分号: " + sw.nextToken(";"));
// => 切换为分号: ,b
System.out.println("新分隔符保持: " + sw.nextToken());
// => 新分隔符保持: c,d
try {
    new StringTokenizer("a,b", ",").nextToken(null);
} catch (NullPointerException e) {
    System.out.println("nextToken(null) -> " + e.getClass().getSimpleName());
// => nextToken(null) -> NullPointerException
}
StringTokenizer exhausted = new StringTokenizer("a,b", ",");
exhausted.nextToken();
exhausted.nextToken();
try {
    exhausted.nextToken();
} catch (NoSuchElementException e) {
    System.out.println("已耗尽 -> " + e.getClass().getSimpleName());
// => 已耗尽 -> NoSuchElementException
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.StringTokenizer#nextToken, java.util.StringTokenizer#nextToken-String}}

## 参见

- {{Jref java.util.StringTokenizer#hasMoreTokens}} —— 调用前判断是否还有 token
- {{Jref java.util.StringTokenizer#countTokens}} —— 查看还剩多少个 token
- [`StringTokenizer`](../index.md) —— 这个类型的全部成员
