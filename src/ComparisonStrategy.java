public interface ComparisonStrategy {
    boolean hasChanged(String url);
    String getStrategyName();
}
