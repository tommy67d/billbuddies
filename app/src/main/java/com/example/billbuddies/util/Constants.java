package com.example.billbuddies.util;

public final class Constants {
    private Constants() {
    }

    public static final String COL_USERS = "users", COL_USERNAMES = "usernames", COL_GROUPS = "groups",
            COL_EXPENSES = "expenses", COL_PAYMENTS = "payments", COL_FEED = "feed";
    public static final String F_UID = "uid", F_CREATED_AT = "createdAt",
            F_MEMBER_UIDS = "memberUids", F_MEMBER_NAMES = "memberNames";
    public static final String EXTRA_GROUP_ID = "extra_group_id";

    public static final String FEED_GROUP_CREATED = "GROUP_CREATED", FEED_MEMBER_ADDED = "MEMBER_ADDED",
            FEED_MEMBER_LEFT = "MEMBER_LEFT", FEED_EXPENSE_ADDED = "EXPENSE_ADDED", FEED_PAYMENT = "PAYMENT";
    public static final String SPLIT_EQUAL = "EQUAL", SPLIT_AMOUNT = "AMOUNT",
            SPLIT_PERCENT = "PERCENT", SPLIT_SHARES = "SHARES";

    public static final String[] CATEGORIES =
            {"Essen", "Getränke", "Einkauf", "Miete", "Reise", "Freizeit", "Sonstiges"};
    // 3–20 Zeichen: a–z, 0–9 und _
    public static final String USERNAME_REGEX = "[a-z0-9_]{3,20}";
    public static final int FEED_LIMIT_PER_GROUP = 30;
    public static final String ERR_USERNAME_TAKEN = "USERNAME_TAKEN";
}
