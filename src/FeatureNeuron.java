import components.map.Map;

/**
 * Proof of concept for FeatureNeuron: an artificial neuron whose weights are
 * labeled by feature name (e.g., "age", "glucose").
 */
public class FeatureNeuron {

    // ---------- Representation (fields) ----------
    // Maps each feature name to its weight
    private Map<String, Double> weights;
    // The bias (a weight whose input is always 1)
    private double bias;

    // Constructor: starts with no features and a bias of 0
    public FeatureNeuron() {
        // TODO: make weights a new Map1L, set bias to 0
    }

    // ---------- Kernel methods ----------
    // Adds feature `name` with weight `w`
    public void addFeature(String name, double w) {
        /* TODO: weights.add */ }

    // Removes any one feature and returns it as a (name, weight) pair
    public Map.Pair<String, Double> removeAnyFeature() {
        /* TODO */ }

    // Reports how many features this neuron has
    public int numFeatures() {
        /* TODO */ }

    // Swaps in a new bias and returns the old one
    public double replaceBias(double b) {
        /* TODO */ }

    // ---------- Secondary methods (use ONLY kernel methods!) ----------
    public double weightedSum(Map<String, Double> features) {
        /* TODO */ }

    public double predict(Map<String, Double> features) {
        /* TODO */ }

    public void train(Map<String, Double> features, double label,
            double learningRate) {
        /* TODO */ }

    public String mostInfluentialFeature() {
        /* TODO */ }

    // ---------- Main: the client view ----------
    public static void main(String[] args) {
        /* TODO */ }
}