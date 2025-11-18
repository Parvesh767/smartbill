package com.smartbill.tenant;

public class TenantContext {
    private static final ThreadLocal<Long> currentShop = new ThreadLocal<>();

    public static void setCurrentShop(Long shopId) {
        currentShop.set(shopId);
    }

    public static Long getCurrentShop() {
        return currentShop.get();
    }

    public static void clear() {
        currentShop.remove();
    }
}
