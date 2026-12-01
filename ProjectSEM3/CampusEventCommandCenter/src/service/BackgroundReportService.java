
package service;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class BackgroundReportService {

    // Create a thread pool
    private ExecutorService executor =
            Executors.newFixedThreadPool(2);

    private ReportService reportService =
            new ReportService();

    // Generate event report in background
    public void generateReportInBackground(int eventId) {

        executor.submit(() -> {

            try {
                System.out.println(
                    "\nGenerating report in background..."
                );

                reportService.generateEventReport(eventId);

                System.out.println(
                    "\nBackground report generation completed!"
                );

            } catch (Exception e) {

                System.out.println(
                    "Background report error: " + e.getMessage()
                );
            }
        });
    }

    // Shut down thread pool
    public void shutdown() {

        executor.shutdown();

        System.out.println(
            "Background report service stopped."
        );
    }
}
