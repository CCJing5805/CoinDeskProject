package org.example.coindeskdemo.model;

public enum CurrencyEnum {
    USD("美元"),
    GBP("英鎊"),
    EUR("歐元");

    private final String chineseName;

    CurrencyEnum(String chineseName) {
        this.chineseName = chineseName;
    }

    public String getChineseName() {
        return this.chineseName;
    }

    /**
     * 根據幣別代碼取得中文名稱。
     * @param code 幣別代碼
     * @return 幣別的中文名稱，如果找不到則回傳 "Unknown"
     */
    public static String getChineseNameByCode(String code) {
        try {
            return CurrencyEnum.valueOf(code.toUpperCase()).getChineseName();
        } catch (IllegalArgumentException e) {
            return "Unknown";
        }
    }
}