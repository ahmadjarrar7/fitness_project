package emailservices;

import java.io.FileNotFoundException;
import org.yaml.snakeyaml.Yaml;
import java.io.FileInputStream;
import java.io.InputStream;
import java.util.Map;
public class YmlHandler {
    private YmlHandler() {}

    private static Map<String, Object> init(String fileName) throws FileNotFoundException {
        Map<String, Object> data;
        InputStream inputStream = new FileInputStream( "src/main/resources/" + fileName + ".yml");
        Yaml yml = new Yaml();
        data = yml.load(inputStream);
        return data;
    }

        public static String getValue(String fileName, String key) throws FileNotFoundException {
            return init(fileName).get(key).toString();
        }
}
