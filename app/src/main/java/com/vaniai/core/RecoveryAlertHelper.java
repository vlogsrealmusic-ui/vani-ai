package com.vaniai.core;

public class RecoveryAlertHelper {
    public static String buildIntruderMessage(String gmailName) {
        String safeName = (gmailName == null || gmailName.isEmpty()) ? "User" : gmailName;
        return safeName + ", आपका फ़ोन किसी और ने छुआ है, मैंने फ़ोटो खींच ली है।";
    }
}
