---
title: rotateLeft()
compat: java.lang.Integer#rotateLeft
---

# rotateLeft()

```java
public static int rotateLeft(int value, int distance)
```

## 描述

静态位工具：**循环左移**——移出的高位从最低位绕回来，不丢位。移位数按 33 取模（`rotateLeft(x, 33) == rotateLeft(x, 1)`），负移位数等于反向旋。对比普通 `<<`：最高位直接丢。

## 参数

<dl class="api-list">
<dt><code>value</code></dt>
<dd>待旋转的数。</dd>
<dt><code>distance</code></dt>
<dd>左旋位数，可负；按 32 取模，实际生效的是 <code>distance &amp; 31</code>。</dd>
</dl>

## 返回值

循环左移后的 `int`，位数移出多少就从另一头补回多少，不丢位。

## 示例

<!-- doctest java/lang/Integer/IntegerBits.java#rotate-left -->
```java
int top = 0x80000001;
System.out.println("0x80000001 循环左移 1 位：" + Integer.toHexString(Integer.rotateLeft(top, 1)));
// => 0x80000001 循环左移 1 位：3
System.out.println("同样的数普通左移会丢掉最高位：" + Integer.toHexString(top << 1));
// => 同样的数普通左移会丢掉最高位：2
System.out.println("旋 33 位等于旋 1 位：" + Integer.toHexString(Integer.rotateLeft(top, 33)));
// => 旋 33 位等于旋 1 位：3
```
<!-- /doctest -->

**参见**：[rotateRight()](../rotateRight/) —— 反方向

## 版本兼容性

{{Compat java.lang.Integer#rotateLeft}}
