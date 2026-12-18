import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.NotSerializableException;
import java.io.ObjectOutputStream;
import java.util.InvalidPropertiesFormatException;
import java.util.Properties;

/** InvalidPropertiesFormatException：构造器与 Properties.loadFromXML 的格式校验。 */
public class InvalidPropertiesFormatExceptionDemo {

    static void section(String name) {
        System.out.println("@@@ " + name);
    }

    public static void main(String[] args) throws Exception {
        section("class-overview");
        String badXml = "<properties><entry key=\"a\">1</entry></properties>";
        Properties props = new Properties();
        try {
            props.loadFromXML(new ByteArrayInputStream(badXml.getBytes("UTF-8")));
        } catch (InvalidPropertiesFormatException e) {
            System.out.println("loadFromXML 缺少 DOCTYPE -> " + e.getClass().getName());
            System.out.println("是 IOException 的子类 -> " + (e instanceof IOException));
            System.out.println("getCause() 是否为非 null -> " + (e.getCause() != null));
        }

        section("load-from-xml-ok");
        String xml = "<?xml version=\"1.0\" encoding=\"UTF-8\"?>\n"
                + "<!DOCTYPE properties SYSTEM \"http://java.sun.com/dtd/properties.dtd\">\n"
                + "<properties><entry key=\"name\">java-mdn</entry></properties>";
        Properties ok = new Properties();
        ok.loadFromXML(new ByteArrayInputStream(xml.getBytes("UTF-8")));
        System.out.println("合法 XML 读取到 -> " + ok.getProperty("name"));

        section("constructors-message");
        InvalidPropertiesFormatException withMessage =
                new InvalidPropertiesFormatException("属性文件 XML 格式不合法");
        System.out.println("getMessage() -> " + withMessage.getMessage());
        System.out.println("getCause()   -> " + withMessage.getCause());
        System.out.println("toString()   -> " + withMessage);

        section("constructors-cause");
        IllegalArgumentException root = new IllegalArgumentException("缺少 DOCTYPE");
        InvalidPropertiesFormatException withCause = new InvalidPropertiesFormatException(root);
        System.out.println("getMessage() -> " + withCause.getMessage());
        System.out.println("getCause() 是同一个对象 -> " + (withCause.getCause() == root));

        section("constructors-null-cause");
        InvalidPropertiesFormatException nullCause =
                new InvalidPropertiesFormatException((Throwable) null);
        System.out.println("cause 为 null 时 getMessage() -> " + nullCause.getMessage());
        System.out.println("cause 为 null 时 getCause()   -> " + nullCause.getCause());

        section("not-serializable");
        try {
            ObjectOutputStream out = new ObjectOutputStream(new ByteArrayOutputStream());
            out.writeObject(new InvalidPropertiesFormatException("不可序列化"));
            out.close();
        } catch (NotSerializableException e) {
            System.out.println("序列化抛出 -> " + e.getClass().getName());
            System.out.println("消息 -> " + e.getMessage());
        }
    }
}
