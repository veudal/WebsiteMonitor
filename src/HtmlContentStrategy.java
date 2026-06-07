import java.util.HashMap;
import java.util.Map;
import java.util.Random;

public class HtmlContentStrategy implements ComparisonStrategy {

    private final Map<String, String> previousHtml = new HashMap<>();

    @Override
    public boolean hasChanged(String url) {
        String current = fetchHtml(url);
        String previous = previousHtml.getOrDefault(url, null);
        previousHtml.put(url, current);
        return previous != null && !current.equals(previous);
    }

    private String fetchHtml(String url) {
        // Mockup: simulate occasionally different HTML
        String extra = new Random().nextDouble() < 0.3 ? "<p>new content</p>" : "";
        return "<html><body><p>Content of " + url + "</p>" + extra + "</body></html>";
    }

    @Override
    public String getStrategyName() { return "HTML_CONTENT"; }
}
