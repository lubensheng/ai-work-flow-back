package com.example.aiworkflowback.utils;

import java.net.URLDecoder;
import java.nio.charset.StandardCharsets;

public final class HttpPublicHeaderStringConstants {
  public static final String userHeaderName = "user-Name";
  public static final String tokenHeaderName = "token";
  public static String decodeHeaderValue(String val) {
    try {
      return URLDecoder.decode(val, StandardCharsets.UTF_8);
    } catch (Exception e) {
      return val;
    }
  }
}
