import java.util.InputMismatchException;
import java.util.Locale;
import java.util.NoSuchElementException;
import java.util.Scanner;
import java.util.regex.Pattern;

/** Scanner 的 token 读取、定界符、基数、区域与状态重置示例 */
public class ScannerJob028 {

    static void section(String name) {
        System.out.println("@@@ " + name);
    }

    public static void main(String[] args) {
        section("nextBoolean-basic");
        Scanner bools = new Scanner("true FALSE TrUe");
        System.out.println("true -> " + bools.nextBoolean());
        System.out.println("FALSE -> " + bools.nextBoolean());
        System.out.println("TrUe（大小写不敏感）-> " + bools.nextBoolean());

        section("nextBoolean-errors");
        Scanner badBool = new Scanner("yes");
        try {
            badBool.nextBoolean();
        } catch (InputMismatchException e) {
            System.out.println("非法 token -> " + e.getClass().getSimpleName());
        }
        System.out.println("失败后 token 未被消耗 -> " + badBool.next());
        Scanner emptyBool = new Scanner("");
        try {
            emptyBool.nextBoolean();
        } catch (NoSuchElementException e) {
            System.out.println("输入耗尽 -> " + e.getClass().getSimpleName());
        }
        Scanner closedBool = new Scanner("true");
        closedBool.close();
        try {
            closedBool.nextBoolean();
        } catch (IllegalStateException e) {
            System.out.println("已关闭 -> " + e.getClass().getSimpleName());
        }

        section("nextByte-basic");
        Scanner bytes = new Scanner("-12 127");
        System.out.println("nextByte() -> " + bytes.nextByte());
        System.out.println("nextByte() -> " + bytes.nextByte());

        section("nextByte-radix");
        Scanner hexByte = new Scanner("7f 10");
        System.out.println("nextByte(16) 读 7f -> " + hexByte.nextByte(16));
        System.out.println("nextByte(2) 读 10 -> " + hexByte.nextByte(2));

        section("nextByte-errors");
        Scanner bigByte = new Scanner("128");
        try {
            bigByte.nextByte();
        } catch (InputMismatchException e) {
            System.out.println("超出 byte 范围 -> " + e.getClass().getSimpleName());
        }
        Scanner badByte = new Scanner("abc");
        try {
            badByte.nextByte();
        } catch (InputMismatchException e) {
            System.out.println("非数字 token -> " + e.getClass().getSimpleName());
        }
        Scanner emptyByte = new Scanner("");
        try {
            emptyByte.nextByte();
        } catch (NoSuchElementException e) {
            System.out.println("输入耗尽 -> " + e.getClass().getSimpleName());
        }
        Scanner closedByte = new Scanner("1");
        closedByte.close();
        try {
            closedByte.nextByte();
        } catch (IllegalStateException e) {
            System.out.println("已关闭 -> " + e.getClass().getSimpleName());
        }

        section("nextDouble-basic");
        Scanner doubles = new Scanner("3.14 -2.5e2 NaN Infinity").useLocale(Locale.US);
        System.out.println("3.14 -> " + doubles.nextDouble());
        System.out.println("-2.5e2 -> " + doubles.nextDouble());
        System.out.println("NaN -> " + doubles.nextDouble());
        System.out.println("Infinity -> " + doubles.nextDouble());

        section("nextDouble-errors");
        Scanner badDouble = new Scanner("1.2.3");
        try {
            badDouble.nextDouble();
        } catch (InputMismatchException e) {
            System.out.println("非法 double -> " + e.getClass().getSimpleName());
        }
        Scanner emptyDouble = new Scanner("");
        try {
            emptyDouble.nextDouble();
        } catch (NoSuchElementException e) {
            System.out.println("输入耗尽 -> " + e.getClass().getSimpleName());
        }
        Scanner closedDouble = new Scanner("1.0");
        closedDouble.close();
        try {
            closedDouble.nextDouble();
        } catch (IllegalStateException e) {
            System.out.println("已关闭 -> " + e.getClass().getSimpleName());
        }

        section("nextFloat-basic");
        Scanner floats = new Scanner("1.5 -0.25 3.4e2").useLocale(Locale.US);
        System.out.println("1.5 -> " + floats.nextFloat());
        System.out.println("-0.25 -> " + floats.nextFloat());
        System.out.println("3.4e2 -> " + floats.nextFloat());

        section("nextFloat-errors");
        Scanner badFloat = new Scanner("1.2.3");
        try {
            badFloat.nextFloat();
        } catch (InputMismatchException e) {
            System.out.println("非法 float -> " + e.getClass().getSimpleName());
        }
        Scanner emptyFloat = new Scanner("");
        try {
            emptyFloat.nextFloat();
        } catch (NoSuchElementException e) {
            System.out.println("输入耗尽 -> " + e.getClass().getSimpleName());
        }
        Scanner closedFloat = new Scanner("1.0");
        closedFloat.close();
        try {
            closedFloat.nextFloat();
        } catch (IllegalStateException e) {
            System.out.println("已关闭 -> " + e.getClass().getSimpleName());
        }

        section("nextInt-basic");
        Scanner ints = new Scanner("42 -7 0");
        System.out.println("nextInt() -> " + ints.nextInt());
        System.out.println("nextInt() -> " + ints.nextInt());
        System.out.println("nextInt() -> " + ints.nextInt());

        section("nextInt-radix");
        Scanner hexInts = new Scanner("ff 1a");
        System.out.println("nextInt(16) 读 ff -> " + hexInts.nextInt(16));
        System.out.println("nextInt(16) 读 1a -> " + hexInts.nextInt(16));

        section("nextInt-errors");
        Scanner bigInt = new Scanner("3000000000");
        try {
            bigInt.nextInt();
        } catch (InputMismatchException e) {
            System.out.println("超出 int 范围 -> " + e.getClass().getSimpleName());
        }
        System.out.println("失败后 token 仍在 -> " + bigInt.next());
        Scanner badInt = new Scanner("12.5");
        try {
            badInt.nextInt();
        } catch (InputMismatchException e) {
            System.out.println("非整数 token -> " + e.getClass().getSimpleName());
        }
        Scanner emptyInt = new Scanner("");
        try {
            emptyInt.nextInt();
        } catch (NoSuchElementException e) {
            System.out.println("输入耗尽 -> " + e.getClass().getSimpleName());
        }
        Scanner closedInt = new Scanner("1");
        closedInt.close();
        try {
            closedInt.nextInt();
        } catch (IllegalStateException e) {
            System.out.println("已关闭 -> " + e.getClass().getSimpleName());
        }

        section("nextLine-basic");
        Scanner lines = new Scanner("第一行\n第二行\r\n第三行");
        System.out.println("第 1 行 -> " + lines.nextLine());
        System.out.println("第 2 行 -> " + lines.nextLine());
        System.out.println("第 3 行 -> " + lines.nextLine());

        section("nextLine-mixed");
        Scanner mixed = new Scanner("42\nhello");
        System.out.println("nextInt() -> " + mixed.nextInt());
        System.out.println("nextInt 后 nextLine() 得到行内剩余内容 -> [" + mixed.nextLine() + "]");
        System.out.println("再调 nextLine() -> " + mixed.nextLine());

        section("nextLine-errors");
        Scanner emptyLine = new Scanner("");
        try {
            emptyLine.nextLine();
        } catch (NoSuchElementException e) {
            System.out.println("没有下一行 -> " + e.getClass().getSimpleName());
        }
        Scanner closedLine = new Scanner("x");
        closedLine.close();
        try {
            closedLine.nextLine();
        } catch (IllegalStateException e) {
            System.out.println("已关闭 -> " + e.getClass().getSimpleName());
        }

        section("nextLong-basic");
        Scanner longs = new Scanner("9000000000 -5");
        System.out.println("nextLong() -> " + longs.nextLong());
        System.out.println("nextLong() -> " + longs.nextLong());

        section("nextLong-radix");
        Scanner hexLongs = new Scanner("ffffffff 10");
        System.out.println("nextLong(16) 读 ffffffff -> " + hexLongs.nextLong(16));
        System.out.println("nextLong(2) 读 10 -> " + hexLongs.nextLong(2));

        section("nextLong-errors");
        Scanner bigLong = new Scanner("99999999999999999999");
        try {
            bigLong.nextLong();
        } catch (InputMismatchException e) {
            System.out.println("超出 long 范围 -> " + e.getClass().getSimpleName());
        }
        Scanner badLong = new Scanner("abc");
        try {
            badLong.nextLong();
        } catch (InputMismatchException e) {
            System.out.println("非整数 token -> " + e.getClass().getSimpleName());
        }
        Scanner emptyLong = new Scanner("");
        try {
            emptyLong.nextLong();
        } catch (NoSuchElementException e) {
            System.out.println("输入耗尽 -> " + e.getClass().getSimpleName());
        }
        Scanner closedLong = new Scanner("1");
        closedLong.close();
        try {
            closedLong.nextLong();
        } catch (IllegalStateException e) {
            System.out.println("已关闭 -> " + e.getClass().getSimpleName());
        }

        section("nextShort-basic");
        Scanner shorts = new Scanner("32767 -12");
        System.out.println("nextShort() -> " + shorts.nextShort());
        System.out.println("nextShort() -> " + shorts.nextShort());

        section("nextShort-radix");
        Scanner hexShorts = new Scanner("7fff 10");
        System.out.println("nextShort(16) 读 7fff -> " + hexShorts.nextShort(16));
        System.out.println("nextShort(2) 读 10 -> " + hexShorts.nextShort(2));

        section("nextShort-errors");
        Scanner bigShort = new Scanner("40000");
        try {
            bigShort.nextShort();
        } catch (InputMismatchException e) {
            System.out.println("超出 short 范围 -> " + e.getClass().getSimpleName());
        }
        Scanner badShort = new Scanner("abc");
        try {
            badShort.nextShort();
        } catch (InputMismatchException e) {
            System.out.println("非整数 token -> " + e.getClass().getSimpleName());
        }
        Scanner emptyShort = new Scanner("");
        try {
            emptyShort.nextShort();
        } catch (NoSuchElementException e) {
            System.out.println("输入耗尽 -> " + e.getClass().getSimpleName());
        }
        Scanner closedShort = new Scanner("1");
        closedShort.close();
        try {
            closedShort.nextShort();
        } catch (IllegalStateException e) {
            System.out.println("已关闭 -> " + e.getClass().getSimpleName());
        }

        section("radix-basic");
        Scanner radixScanner = new Scanner("10");
        System.out.println("初始 radix() -> " + radixScanner.radix());
        radixScanner.useRadix(16);
        System.out.println("useRadix(16) 后 radix() -> " + radixScanner.radix());
        radixScanner.reset();
        System.out.println("reset() 后 radix() -> " + radixScanner.radix());

        section("radix-number");
        Scanner hexNumber = new Scanner("ff").useRadix(16);
        System.out.println("radix()=" + hexNumber.radix() + "，nextInt()=" + hexNumber.nextInt());

        section("remove-basic");
        Scanner removeScanner = new Scanner("a b");
        System.out.println("先读一个 token -> " + removeScanner.next());
        try {
            removeScanner.remove();
        } catch (UnsupportedOperationException e) {
            System.out.println("remove() -> " + e.getClass().getSimpleName());
        }
        System.out.println("后面的 token 仍可读 -> " + removeScanner.next());

        section("reset-basic");
        Scanner resetScanner = new Scanner("10");
        resetScanner.useRadix(16).useDelimiter(",");
        System.out.println("修改后 radix()=" + resetScanner.radix()
                + "，delimiter()=" + resetScanner.delimiter().pattern());
        Scanner returned = resetScanner.reset();
        System.out.println("reset() 返回自身 -> " + (returned == resetScanner));
        System.out.println("reset 后 radix() -> " + resetScanner.radix());
        System.out.println("reset 后 delimiter() -> " + resetScanner.delimiter().pattern());

        section("skip-string");
        Scanner skipString = new Scanner("abc123def");
        Scanner skipSame = skipString.skip("abc\\d*");
        System.out.println("skip() 返回自身 -> " + (skipSame == skipString));
        System.out.println("跳过后 next() -> " + skipString.next());

        section("skip-pattern");
        Scanner skipPattern = new Scanner("ID:42 name extra");
        skipPattern.skip(Pattern.compile("ID:\\d+"));
        System.out.println("跳过 ID 后 next() -> " + skipPattern.next());
        System.out.println("再 next() -> " + skipPattern.next());

        section("skip-errors");
        Scanner noMatch = new Scanner("xyz");
        try {
            noMatch.skip("abc");
        } catch (NoSuchElementException e) {
            System.out.println("模式不匹配 -> " + e.getClass().getSimpleName());
        }
        System.out.println("不匹配时不消耗输入 -> " + noMatch.next());
        Scanner zeroWidth = new Scanner("abc");
        System.out.println("可匹配空串的模式 -> " + (zeroWidth.skip("[ \\t]*") == zeroWidth));
        System.out.println("输入仍可读 -> " + zeroWidth.next());
        Scanner closedSkip = new Scanner("abc");
        closedSkip.close();
        try {
            closedSkip.skip("a");
        } catch (IllegalStateException e) {
            System.out.println("已关闭 -> " + e.getClass().getSimpleName());
        }

        section("toString-basic");
        Scanner toStringScanner = new Scanner("hello world");
        String repr = toStringScanner.toString();
        System.out.println("以 java.util.Scanner[ 开头 -> " + repr.startsWith("java.util.Scanner["));
        System.out.println("包含 delimiters 信息 -> " + repr.contains("delimiters="));
        toStringScanner.next();
        System.out.println("读取 token 后包含 position 信息 -> "
                + toStringScanner.toString().contains("position="));

        section("useDelimiter-string");
        Scanner fish = new Scanner("1 fish 2 fish red fish blue fish");
        Scanner fishSame = fish.useDelimiter("\\s*fish\\s*");
        System.out.println("useDelimiter() 返回自身 -> " + (fishSame == fish));
        System.out.println("token -> " + fish.nextInt() + ", " + fish.nextInt()
                + ", " + fish.next() + ", " + fish.next());

        section("useDelimiter-pattern");
        Scanner csv = new Scanner("a,b,,c");
        csv.useDelimiter(Pattern.compile(","));
        while (csv.hasNext()) {
            System.out.println("token -> [" + csv.next() + "]");
        }
        csv.reset();
        System.out.println("reset 后 delimiter() -> " + csv.delimiter().pattern());

        section("useLocale-basic");
        Scanner us = new Scanner("1.5");
        Scanner usSame = us.useLocale(Locale.US);
        System.out.println("useLocale() 返回自身 -> " + (usSame == us));
        System.out.println("US 解析 1.5 -> " + us.nextDouble());
        Scanner germany = new Scanner("1,5").useLocale(Locale.GERMANY);
        System.out.println("GERMANY 解析 1,5 -> " + germany.nextDouble());
        Scanner usComma = new Scanner("1,5").useLocale(Locale.US);
        try {
            usComma.nextDouble();
        } catch (InputMismatchException e) {
            System.out.println("US 遇到逗号小数 -> " + e.getClass().getSimpleName());
        }
        germany.reset();
        System.out.println("reset 恢复初始区域 -> "
                + germany.locale().equals(Locale.getDefault(Locale.Category.FORMAT)));

        section("useRadix-basic");
        Scanner useHex = new Scanner("ff");
        Scanner useHexSame = useHex.useRadix(16);
        System.out.println("useRadix() 返回自身 -> " + (useHexSame == useHex));
        System.out.println("radix() -> " + useHex.radix());
        System.out.println("16 进制 ff -> " + useHex.nextInt());

        section("useRadix-errors");
        Scanner badRadix = new Scanner("1");
        try {
            badRadix.useRadix(1);
        } catch (IllegalArgumentException e) {
            System.out.println("radix=1 -> " + e.getClass().getSimpleName() + "，消息 " + e.getMessage());
        }
        try {
            badRadix.useRadix(37);
        } catch (IllegalArgumentException e) {
            System.out.println("radix=37 -> " + e.getClass().getSimpleName() + "，消息 " + e.getMessage());
        }
        System.out.println("失败后 radix() 仍是 -> " + badRadix.radix());
    }
}
