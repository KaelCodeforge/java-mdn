---
title: rotateRight()
compat: java.lang.Integer#rotateRight
---

# rotateRight()

```java
public static int rotateRight(int value, int distance)
```

## 描述

静态位工具：**循环右移**——低位绕回高位。返回将指定的 `int` 值的二进制补码表示向右循环移动指定位置数后得到的值：从右侧（低位）移出的位会从左侧（高位）重新进入。

与 [rotateLeft()](../rotateLeft/) 互逆：`rotateRight(rotateLeft(x, d), d) == x`。负数位移的右循环等价于左循环：`rotateRight(value, -distance) == rotateLeft(value, distance)`。循环移动 32 的任意倍数都是空操作，因此除位移距离的最低 5 位之外都可以忽略，即使距离为负数也一样：`rotateRight(value, distance) == rotateRight(value, distance & 0x1F)`。

## 参数

<dl class="api-list">
<dt><code>value</code></dt>
<dd>要循环右移其各位的值。</dd>
<dt><code>distance</code></dt>
<dd>向右循环移动的位数。</dd>
</dl>

## 返回值

返回 `int`：将指定 `int` 值的二进制补码表示向右循环移动指定位数后得到的值，与 `rotateLeft(value, -distance)` 等价。

## 示例

<!-- doctest java/lang/Integer/IntegerBits.java#rotate-right -->
```java
System.out.println("3 循环右移 1 位：" + Integer.toHexString(Integer.rotateRight(3, 1)));
// => 3 循环右移 1 位：80000001
System.out.println("3 普通右移 1 位：" + Integer.toHexString(3 >>> 1));
// => 3 普通右移 1 位：1
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.Integer#rotateRight}}
