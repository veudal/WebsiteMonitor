import java.util.HashMap;
import java.util.Map;
import java.util.Random;


public class ContentSizeStrategy implements ComparisonStrategy {

    private final Map<String, Long> previousSizes = new HashMap<>();

    @Override
    public boolean hasChanged(String url) {
        long currentSize = fetchContentSize(url);
        long previous = previousSizes.getOrDefault(url, -1L);
        previousSizes.put(url, currentSize);
        return previous != -1 && currentSize != previous;
    }

    private long fetchContentSize(String url) {
        // Mockup: simulate occasionally different sizes
        return 1000 + (new Random().nextDouble() < 0.3 ? new Random().nextInt(500) : 0);
    }

    @Override
    public String getStrategyName() { return "CONTENT_SIZE"; }
}
