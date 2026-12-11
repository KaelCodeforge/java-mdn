// Integer 的解析侧：parseInt / parseUnsignedInt / decode / getInteger
public class IntegerParse {

    static void section(String name) {
        System.out.println("@@@ " + name);
    }

    public static void main(String[] args) {

        section("parse-int");
        System.out.println("parseInt(\"42\") = " + Integer.parseInt("42"));
        System.out.println("parseInt(\"-42\") = " + Integer.parseInt("-42"));
        System.out.println("parseInt(\"+7\") = " + Integer.parseInt("+7"));
        System.out.println("parseInt(\"ff\", 16) = " + Integer.parseInt("ff", 16));
        try {
            Integer.parseInt(" 42");
        } catch (NumberFormatException e) {
            System.out.println("前后带空格不认，抛 NumberFormatException");
        }
        try {
            Integer.parseInt("2147483648");
        } catch (NumberFormatException e) {
            System.out.println("2147483648 超出 int 范围，抛 NumberFormatException");
        }

        section("parse-unsigned");
        System.out.println("parseUnsignedInt(\"4294967295\") = " + Integer.parseUnsignedInt("4294967295"));
        System.out.println("它的位模式和 -1 完全一样：" + (Integer.parseUnsignedInt("4294967295") == -1));
        System.out.println("按 16 进制解析 ffffffff = " + Integer.parseUnsignedInt("ffffffff", 16));
        try {
            Integer.parseUnsignedInt("4294967296");
        } catch (NumberFormatException e) {
            System.out.println("4294967296 超出 32 位无符号范围，抛 NumberFormatException");
        }

        section("decode");
        System.out.println("decode(\"31\") = " + Integer.decode("31"));
        System.out.println("decode(\"0x1f\") = " + Integer.decode("0x1f"));
        System.out.println("decode(\"#1f\") = " + Integer.decode("#1f"));
        System.out.println("decode(\"037\")（前导 0 是八进制）= " + Integer.decode("037"));
        System.out.println("decode(\"-0x10\") = " + Integer.decode("-0x10"));

        section("getinteger");
        System.setProperty("java-mdn.port", "2048");
        System.setProperty("java-mdn.bad", "八零端口");
        System.out.println("读存在的属性：" + Integer.getInteger("java-mdn.port"));
        System.out.println("读不存在的属性：" + Integer.getInteger("java-mdn.nope"));
        System.out.println("属性不是数字：" + Integer.getInteger("java-mdn.bad"));
        System.out.println("不存在时用 int 默认值：" + Integer.getInteger("java-mdn.nope", 80));
        System.out.println("不是数字时用 Integer 默认值：" + Integer.getInteger("java-mdn.bad", Integer.valueOf(81)));
    }
}
