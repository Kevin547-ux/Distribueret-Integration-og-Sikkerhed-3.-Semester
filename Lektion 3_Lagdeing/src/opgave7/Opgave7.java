package opgave7;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.net.URL;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class Opgave7 {
    public static void main(String[] args) throws IOException {
        URL url = new URL("https://dis.students.dk/example1.php");
        BufferedReader in = new BufferedReader(new InputStreamReader(url.openStream()));
        String str;

        Pattern pattern = Pattern.compile("This page has been seen (\\d+) times by everyone\\.");

        while ((str = in.readLine()) != null) {
            Matcher matcher = pattern.matcher(str);
            if (matcher.find()) {
                System.out.println(matcher.group(1));
                break;
            }
        }
        in.close();
    }
}
