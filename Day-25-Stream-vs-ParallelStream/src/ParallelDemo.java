import java.time.Duration;
import java.time.Instant;
import java.util.stream.LongStream;

public class ParallelDemo {
    // Parallel chỉ dùng cho các tác vụ CPU bound, không được dùng với I/O vì nó dùng chung ForkJoinPool.commonPool() cho toàn bộ app, nếu tắc thì sẽ block ở nơi khác
    // Đối với các tác vụ I/O-bound (chờ đợi), hãy dùng CompletableFuture với một ExecutorService (Thread Pool) riêng tự định nghĩa

    // 500 triệu phần tử
    private static final long N = 500_000_000L;

    public static void main(String[] args) {

        System.out.println("Bắt đầu tính toán trên " + N + " số.");
        System.out.println("Số nhân CPU của máy: " + Runtime.getRuntime().availableProcessors());
        System.out.println("----------------------------------------");

        // --- 1. Chạy Tuần tự (Sequential) ---
        Instant startSequential = Instant.now();
        long sumSequential = LongStream.rangeClosed(1, N)
                                       .reduce(0, Long::sum);
        Instant endSequential = Instant.now();
        System.out.println("Sequential Sum: " + sumSequential);
        System.out.println("Sequential Time: " + Duration.between(startSequential, endSequential).toMillis() + " ms");

        System.out.println("----------------------------------------");

        // --- 2. Chạy Song song (Parallel) ---
        Instant startParallel = Instant.now();
        long sumParallel = LongStream.rangeClosed(1, N)
                                     .parallel() // <-- Chỉ thêm dòng này
                                     .reduce(0, Long::sum);
        Instant endParallel = Instant.now();
        System.out.println("Parallel Sum: " + sumParallel);
        System.out.println("Parallel Time: " + Duration.between(startParallel, endParallel).toMillis() + " ms");
    }
}