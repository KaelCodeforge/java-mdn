---
title: valueOf()
compat: java.util.BitSet#valueOf
---

# valueOf()

```java
public static BitSet valueOf(java.nio.ByteBuffer byteBuffer)
public static BitSet valueOf(java.nio.LongBuffer longBuffer)
public static BitSet valueOf(byte[] bytes)
public static BitSet valueOf(long[] longs)
```

## 描述

`BitSet` 的静态方法 **`valueOf`** 从一组按小端顺序排列的字节、`long` 或缓冲区构造一个新位集：输入里第 `n` 位为 1，新位集的下标 `n` 就是 `true`。四个重载分别接收 `byte[]`、`long[]`、`ByteBuffer` 和 `LongBuffer`，常用来把序列化好的位数据还原成 `BitSet`。

各重载的位映射规则：

| 重载 | 下标 `n` 的取值 |
|---|---|
| `valueOf(byte[] bytes)` | `(bytes[n/8] & (1 << (n%8))) != 0`，`n < 8 * bytes.length` |
| `valueOf(long[] longs)` | `(longs[n/64] & (1L << (n%64))) != 0`，`n < 64 * longs.length` |
| `valueOf(ByteBuffer byteBuffer)` | `(byteBuffer.get(byteBuffer.position()+n/8) & (1 << (n%8))) != 0`，`n < 8 * byteBuffer.remaining()` |
| `valueOf(LongBuffer longBuffer)` | `(longBuffer.get(longBuffer.position()+n/64) & (1L << (n%64))) != 0`，`n < 64 * longBuffer.remaining()` |

`valueOf(byte[])` 等价于 `valueOf(ByteBuffer.wrap(bytes))`，`valueOf(long[])` 等价于 `valueOf(LongBuffer.wrap(longs))`。两个缓冲区重载只读取 `position` 到 `limit` 之间的内容，**不修改缓冲区的 `position` 和 `limit`**，新位集也不保留对缓冲区的引用，之后改动缓冲区不会影响位集。数组和缓冲区末尾多余的 `0` 会被忽略，因此结果 `length()` 由最高的非零位决定。

## 参数

<dl class="api-list">
<dt><code>byteBuffer</code></dt>
<dd>字节缓冲区，内容是其 <code>position</code> 到 <code>limit</code> 之间的小端位序列，用来作为新位集的初始位；不会被本方法修改。</dd>
<dt><code>longBuffer</code></dt>
<dd><code>long</code> 缓冲区，内容是其 <code>position</code> 到 <code>limit</code> 之间的小端位序列，用来作为新位集的初始位；不会被本方法修改。</dd>
<dt><code>bytes</code></dt>
<dd>字节数组，按小端顺序表示一串位，用来作为新位集的初始位。</dd>
<dt><code>longs</code></dt>
<dd><code>long</code> 数组，按小端顺序表示一串位，用来作为新位集的初始位。</dd>
</dl>

## 返回值

返回一个**新建**的 `BitSet`，包含输入（整个数组，或缓冲区 `position` 到 `limit` 之间）里的全部位。输入全为 0 或长度为 0 时返回空位集（`isEmpty()` 为 `true`）。输入参数为 `null` 时抛 `NullPointerException`。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| 传入的数组或缓冲区为 `null` | `NullPointerException`（`byte[]` 走 `ByteBuffer.wrap`、缓冲区重载调用 `slice()`、`long[]` 重载读取 `length`，都会直接触发） |

## 示例

从 `byte[]` 构造位集（小端，`0x15` 的 bit0/2/4 与 `0x02` 的 bit1）：

<!-- doctest java/util/BitSet/BitSetJob041.java#valueOf-byte -->
```java
{
byte[] bytes = new byte[] {0x15, 0x02};
BitSet fromBytes = BitSet.valueOf(bytes);
System.out.println("valueOf(byte[]{0x15, 0x02}) -> " + fromBytes + "（小端：第 0 字节 bit0/2/4，第 1 字节 bit1 即下标 9）");
// => valueOf(byte[]{0x15, 0x02}) -> {0, 2, 4, 9}（小端：第 0 字节 bit0/2/4，第 1 字节 bit1 即下标 9）
System.out.println("get(0)=" + fromBytes.get(0) + "，get(2)=" + fromBytes.get(2) + "，get(9)=" + fromBytes.get(9));
// => get(0)=true，get(2)=true，get(9)=true
System.out.println("空数组 valueOf -> " + BitSet.valueOf(new byte[0]) + "，isEmpty=" + BitSet.valueOf(new byte[0]).isEmpty());
// => 空数组 valueOf -> {}，isEmpty=true
System.out.println("末尾多余的 0 字节被忽略 -> " + BitSet.valueOf(new byte[] {0x01, 0x00}));
// => 末尾多余的 0 字节被忽略 -> {0}
System.out.println("和 toByteArray 往返 -> " + Arrays.equals(bytes, fromBytes.toByteArray()));
// => 和 toByteArray 往返 -> true
try {
    BitSet.valueOf((byte[]) null);
} catch (NullPointerException ex) {
    System.out.println("valueOf((byte[]) null) -> " + ex.getClass().getName());
// => valueOf((byte[]) null) -> java.lang.NullPointerException
}
}
```
<!-- /doctest -->

从 `long[]` 构造位集，一个 `long` 对应 64 个下标：

<!-- doctest java/util/BitSet/BitSetJob041.java#valueOf-long -->
```java
{
long[] longs = new long[] {0b101L, 0b11L};
BitSet fromLongs = BitSet.valueOf(longs);
System.out.println("valueOf(long[]{5, 3}) -> " + fromLongs + "（第 1 个 long 的 bit0、bit1 即下标 64、65）");
// => valueOf(long[]{5, 3}) -> {0, 2, 64, 65}（第 1 个 long 的 bit0、bit1 即下标 64、65）
System.out.println("get(0)=" + fromLongs.get(0) + "，get(2)=" + fromLongs.get(2) + "，get(64)=" + fromLongs.get(64) + "，get(65)=" + fromLongs.get(65));
// => get(0)=true，get(2)=true，get(64)=true，get(65)=true
System.out.println("空数组 valueOf -> " + BitSet.valueOf(new long[0]) + "，isEmpty=" + BitSet.valueOf(new long[0]).isEmpty());
// => 空数组 valueOf -> {}，isEmpty=true
System.out.println("末尾 0 long 被忽略 -> " + BitSet.valueOf(new long[] {1L, 0L}));
// => 末尾 0 long 被忽略 -> {0}
System.out.println("和 toLongArray 往返 -> " + Arrays.equals(new long[] {5L, 3L}, fromLongs.toLongArray()));
// => 和 toLongArray 往返 -> true
try {
    BitSet.valueOf((long[]) null);
} catch (NullPointerException ex) {
    System.out.println("valueOf((long[]) null) -> " + ex.getClass().getName());
// => valueOf((long[]) null) -> java.lang.NullPointerException
}
}
```
<!-- /doctest -->

从 `ByteBuffer` 构造，只读 `position` 到 `limit`，且不修改缓冲区：

<!-- doctest java/util/BitSet/BitSetJob041.java#valueOf-ByteBuffer -->
```java
{
ByteBuffer bb = ByteBuffer.wrap(new byte[] {0x05, 0x02});
BitSet fromBb = BitSet.valueOf(bb);
System.out.println("position=0 的 ByteBuffer -> " + fromBb);
// => position=0 的 ByteBuffer -> {0, 2, 9}
System.out.println("调用后 buffer 的 position/limit 不变 -> " + bb.position() + "/" + bb.limit());
// => 调用后 buffer 的 position/limit 不变 -> 0/2
ByteBuffer sliced = ByteBuffer.wrap(new byte[] {0x05, 0x02});
sliced.position(1);
System.out.println("position=1 只读 [position, limit) -> " + BitSet.valueOf(sliced) + "（0x02 的 bit1 成为下标 1）");
// => position=1 只读 [position, limit) -> {1}（0x02 的 bit1 成为下标 1）
System.out.println("position 仍为 -> " + sliced.position());
// => position 仍为 -> 1
ByteBuffer mutable = ByteBuffer.wrap(new byte[] {0x01});
BitSet snapshot = BitSet.valueOf(mutable);
mutable.put(0, (byte) 0x00);
System.out.println("之后修改 buffer 不影响已构造的 BitSet -> " + snapshot);
// => 之后修改 buffer 不影响已构造的 BitSet -> {0}
try {
    BitSet.valueOf((ByteBuffer) null);
} catch (NullPointerException ex) {
    System.out.println("valueOf((ByteBuffer) null) -> " + ex.getClass().getName());
// => valueOf((ByteBuffer) null) -> java.lang.NullPointerException
}
}
```
<!-- /doctest -->

从 `LongBuffer` 构造，规则与 `ByteBuffer` 相同，只是单位为 64 位：

<!-- doctest java/util/BitSet/BitSetJob041.java#valueOf-LongBuffer -->
```java
{
LongBuffer lb = LongBuffer.wrap(new long[] {5L, 2L});
BitSet fromLb = BitSet.valueOf(lb);
System.out.println("position=0 的 LongBuffer -> " + fromLb + "（5 的 bit0、bit2，2 的 bit1 即下标 65）");
// => position=0 的 LongBuffer -> {0, 2, 65}（5 的 bit0、bit2，2 的 bit1 即下标 65）
System.out.println("调用后 buffer 的 position/limit 不变 -> " + lb.position() + "/" + lb.limit());
// => 调用后 buffer 的 position/limit 不变 -> 0/2
LongBuffer sliced = LongBuffer.wrap(new long[] {7L, 6L});
sliced.position(1);
System.out.println("position=1 只读 [position, limit) -> " + BitSet.valueOf(sliced) + "（6 的 bit1、bit2 成为下标 1、2）");
// => position=1 只读 [position, limit) -> {1, 2}（6 的 bit1、bit2 成为下标 1、2）
System.out.println("position 仍为 -> " + sliced.position());
// => position 仍为 -> 1
try {
    BitSet.valueOf((LongBuffer) null);
} catch (NullPointerException ex) {
    System.out.println("valueOf((LongBuffer) null) -> " + ex.getClass().getName());
// => valueOf((LongBuffer) null) -> java.lang.NullPointerException
}
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.BitSet#valueOf-ByteBuffer, java.util.BitSet#valueOf-LongBuffer, java.util.BitSet#valueOf-byte, java.util.BitSet#valueOf-long}}

## 参见

- {{Jref java.util.BitSet#toByteArray}}：字节形式的逆操作
- {{Jref java.util.BitSet#toLongArray}}：`long` 形式的逆操作
- {{Jref java.util.BitSet#toString}}：直接看还原出了哪些下标
- [`BitSet`](../index.md)：这个类型的全部成员
