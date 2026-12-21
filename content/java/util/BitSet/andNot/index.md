---
title: andNot()
compat: java.util.BitSet#andNot
---

# andNot()

```java
public void andNot(java.util.BitSet set)
```

## 描述

`BitSet` 的 **`andNot`** 清除当前位集中所有在参数位集里对应位置为 `true` 的位，相当于"当前位集 AND NOT 参数位集"。

结果原地写入当前位集。参数 `set` 不会被修改。当前位集里那些在 `set` 中未置位的位保持原样。用自己作为参数调用 `andNot` 会把所有位清零。

## 参数

<dl class="api-list">
<dt><code>set</code></dt>
<dd>用作掩码的位集：它的置位会从当前位集中被清除。</dd>
</dl>

## 返回值

没有返回值。

## 示例

从 `{0,1,2,3}` 中清掉 `{1,3}` 这两个位，以及自己减去自己的边界情况：

<!-- doctest java/util/BitSet/BitSetJob040.java#andNot-basic -->
```java
BitSet mask = of(0, 1, 2, 3);
mask.andNot(of(1, 3));
System.out.println("{0,1,2,3} andNot {1,3} -> " + mask);
// => {0,1,2,3} andNot {1,3} -> {0, 2}
BitSet clearAll = of(0, 1, 2);
clearAll.andNot(clearAll);
System.out.println("自己 andNot 自己 -> " + clearAll);
// => 自己 andNot 自己 -> {}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.BitSet#andNot}}

## 参见

- {{Jref java.util.BitSet#and}} —— 逻辑与
- {{Jref java.util.BitSet#clear-int-int}} —— 按区间清除位
- [`BitSet`](../index.md) —— 这个类型的全部成员
