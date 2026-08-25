package vn.edu.rikkei.session06.ex03;

import java.util.Locale;

public class EcommerceOrderLogParsingTool {
    private static final String BORDER = "+-------------------------------------------------------------+";
    private static final String SEPARATOR = "|-------------------------------------------------------------|";

    public static void main(String[] args) {
        String[] logs = {
                "ORD-001|2026-08-03|2500000.0|SUCCESS",
                "ORD-002|2026-08-03|1200000.0|CANCELLED",
                "ORD-003|2026-08-03|4800000.0|SUCCESS",
                "ORD-004|2026-08-03|850000.0|SUCCESS",
                "ORD-005|2026-08-03|3200000.0|FAILED"
        };

        double totalRevenue = 0.0;
        int successCount = 0;
        int invalidLogCount = 0;
        String maxOrderCode = "Không có";
        double maxOrderValue = 0.0;

        System.out.println("--- MODULE PHÂN TÍCH GIAO DỊCH E-COMMERCE ---");
        System.out.printf("Đang xử lý %d dòng nhật ký giao dịch...%n", logs.length);

        for (String log : logs) {
            String[] parts = log.split("\\|");
            if (parts.length != 4) {
                invalidLogCount++;
                continue;
            }

            if ("SUCCESS".equals(parts[3])) {
                try {
                    double orderValue = Double.parseDouble(parts[2]);
                    totalRevenue += orderValue;
                    successCount++;

                    if (orderValue > maxOrderValue) {
                        maxOrderValue = orderValue;
                        maxOrderCode = parts[0];
                    }
                } catch (NumberFormatException exception) {
                    invalidLogCount++;
                }
            }
        }

        System.out.println();
        System.out.println(BORDER);
        printRow("          BÁO CÁO DOANH THU ĐƠN HÀNG THÀNH CÔNG");
        System.out.println(BORDER);
        printRow("Tổng số giao dịch xử lý:       " + logs.length + " đơn hàng");
        printRow("Giao dịch thành công:          " + successCount + " đơn hàng");
        printRow("Dòng log không hợp lệ:         " + invalidLogCount + " dòng");
        System.out.println(SEPARATOR);
        printRow(String.format(Locale.US,
                "TỔNG DOANH THU HỢP LỆ:         %,.2f VNĐ", totalRevenue));

        if (successCount > 0) {
            printRow(String.format(Locale.US,
                    "ĐƠN HÀNG LỚN NHẤT:             %s (%,.0f VNĐ)",
                    maxOrderCode, maxOrderValue));
        } else {
            printRow("ĐƠN HÀNG LỚN NHẤT:             Không có");
        }
        System.out.println(BORDER);
    }

    private static void printRow(String content) {
        System.out.printf("| %-59s |%n", content);
    }
}
