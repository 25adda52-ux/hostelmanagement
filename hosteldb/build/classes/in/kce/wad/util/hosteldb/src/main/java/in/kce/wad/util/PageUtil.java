
package in.kce.wad.util;

import java.io.PrintWriter;
import java.util.Date;

public class PageUtil {

    public static final String REGISTER_NO =
        "721225adda42";

    public static void printFooter(PrintWriter out) {

        out.println("<hr>");

        out.println("<p>Register Number: "
                + REGISTER_NO + "</p>");

        out.println("<p>Server Time: "
                + new Date() + "</p>");
    }

    public static String escape(String value) {

        if (value == null) {
            return "";
        }

        return value.replace("&", "&amp;")
                    .replace("<", "&lt;")
                    .replace(">", "&gt;")
                    .replace("\"", "&quot;")
                    .replace("'", "&#39;");
    }
}
