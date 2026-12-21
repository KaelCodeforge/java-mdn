---
title: ensureCapacity()
compat: java.util.ArrayList#ensureCapacity
---

# ensureCapacity()

```java
public void ensureCapacity(int minimumCapacity)
```

## 描述

`ArrayList` 的 **`ensureCapacity`** 先把底层数组撑到至少这么大，避免后续连续 `add` 时反复扩容。

它的参数是**容量**，不是 `size`，也不会改变 `size()`——撑完还是那么多元素，只是「还有多少空位」变多了。

### 值得知道的原因

`add` 追加是均摊常数时间，但「均摊」意味着某一次 `add` 会突然变慢：数组满了要新开 1.5 倍大的数组、把老元素全拷过去。要连续塞一万个元素，就会有十几次这样的拷贝。提前 `ensureCapacity(10000)` 能把这些拷贝一次省掉。

| 场景 | 建议 |
|---|---|
| 要循环加几千个以上元素，且能提前知道大概数量 | 先用 `ensureCapacity(n)` |
| 数量完全不确定 | 不用管，扩容策略已经足够好 |
| 构造时就知道数量 | 直接用 `new ArrayList<>(n)`，不必再 `ensureCapacity` |

## 参数

<dl class="api-list">
<dt><code>minimumCapacity</code></dt>
<dd>期望的最小容量。比当前容量小的话什么都不做，也不会缩容（缩容用 {{Jref java.util.ArrayList#trimToSize}}）。传负数等于传 0。</dd>
</dl>

## 返回值

没有返回值。

## 示例

**先留位再装满**

<!-- doctest java/util/ArrayList/Iterate.java#ensure-capacity -->
```java
ArrayList<Integer> planned = new ArrayList<Integer>();
planned.ensureCapacity(1000);
for (int i = 0; i < 1000; i++) {
    planned.add(i);
}
System.out.println("先把数组留好位置再装满: size=" + planned.size());
// => 先把数组留好位置再装满: size=1000
```
<!-- /doctest -->

撑到 1000 再装 1000 个元素，中间不会发生扩容拷贝。注意 `size` 依然是装进去的个数，不是 1000。

## 版本兼容性

{{Compat java.util.ArrayList#ensureCapacity}}

## 参见

- {{Jref java.util.ArrayList#trimToSize}} —— 反方向：把多余的容量还回去
- {{Jref java.util.ArrayList#ArrayList}} —— 一开始就知道数量时直接在构造器里给
- {{Jref java.util.ArrayList#add}} —— 每次追加都可能触发扩容
