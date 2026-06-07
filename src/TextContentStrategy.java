import java.util.HashMap;
import java.util.Map;
import java.util.Random;

// Detects changes by comparing visible plain text only
public class TextContentStrategy implements ComparisonStrategy {

    private final Map<String, String> previousText = new HashMap<>();

    @Override
    public boolean hasChanged(String url) {
        String current = fetchText(url);
        String previous = previousText.getOrDefault(url, null);
        previousText.put(url, current);
        return previous != null && !current.equals(previous);
    }

    private String fetchText(String url) {
        // Mockup: simulate occasionally different text content
        String extra = new Random().nextDouble() < 0.3 ? " Updated!" : "";
        return "Content of " + url + extra;
    }

    @Override
    public String getStrategyName() { return "TEXT_CONTENT"; }
}
