package com.express.storage;

import com.express.entity.ExceptionPackage;
import com.express.entity.Package;
import com.express.entity.ReturnPackage;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

public class DataStorage {
    public static final Map<String, Package> PACKAGE_MAP = new ConcurrentHashMap<>();
    public static final Map<String, String> PICK_CODE_MAP = new ConcurrentHashMap<>();
    public static final Map<String, Boolean> SHELF_OCCUPANCY_MAP = new ConcurrentHashMap<>();
    public static final Map<String, ExceptionPackage> EXCEPTION_PACKAGE_MAP = new ConcurrentHashMap<>();
    public static final Map<String, ReturnPackage> RETURN_PACKAGE_MAP = new ConcurrentHashMap<>();
    public static final List<String> OVERDUE_REMIND_LIST = new ArrayList<>();

    public static final int MAX_SHELF_ROW = 5;
    public static final int MAX_SHELF_COL = 10;

    static {
        for (int i = 1; i <= MAX_SHELF_ROW; i++) {
            for (int j = 1; j <= MAX_SHELF_COL; j++) {
                SHELF_OCCUPANCY_MAP.put(i + "-" + j, false);
            }
        }
    }
}
