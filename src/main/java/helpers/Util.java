package helpers;

import javax.servlet.http.HttpServletRequest;

public class Util {

  public static String[] pathSegments(HttpServletRequest req) {
    String pathInfo = req.getPathInfo();

    if (pathInfo == null || pathInfo.equals("/")) {
      return new String[0];
    }

    return pathInfo.substring(1).split("/");
  }

}
