---
title: clear()
compat: java.util.ArrayList#clear
---

# clear()

```java
public void clear()
```

## 描述

`ArrayList` 的 **`clear`** 删掉全部元素，`size()` 归零，但**容量保留**——底层数组不会被释放，列表可以立刻继续用。

清空有两种含义，`clear()` 只做前一半：

| 做法 | 元素 | 底层数组 | 之后还能用吗 |
|---|---|---|---|
| `clear()` | 全删 | 保留（长度不变） | 能，立刻就能 `add` |
| `list = null` | 交给 GC | 一起回收 | 不能，再调方法就 `NullPointerException` |

如果这个列表很大又长期不用，`clear()` 之后底层数组还占着内存；真想让内存还回去，`clear()` 完再调一次 {{Jref java.util.ArrayList#trimToSize}}。

## 返回值

没有返回值。

## 示例

**清空后继续用**

<!-- doctest java/util/ArrayList/Basics.java#clear -->
```java
ArrayList<Integer> nums = new ArrayList<Integer>(Arrays.asList(1, 2, 3));
nums.clear();
System.out.println("清空后: " + nums + "，size=" + nums.size());
// => 清空后: []，size=0
nums.add(9);
System.out.println("还能接着用: " + nums);
// => 还能接着用: [9]
```
<!-- /doctest -->

`clear()` 之后打印是 `[]`、`size` 是 0，然后照样能 `add(9)`——列表对象本身没有被作废。

## 版本兼容性

{{Compat java.util.ArrayList#clear}}

## 参见

- {{Jref java.util.ArrayList#isEmpty}} —— 清空之后它就是 `true`
- {{Jref java.util.ArrayList#removeAll}} —— 只删掉某一批而不是全部
- {{Jref java.util.ArrayList#trimToSize}} —— 清空后想让内存真的还回去
