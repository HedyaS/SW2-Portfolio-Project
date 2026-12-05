import components.map.Map;

/**
 * Layered implementations of the secondary methods of {@code FeatureNeuron},
 * plus the common methods {@code equals}, {@code hashCode}, and
 * {@code toString}.
 *
 * @author Hedya Sangam
 */
public abstract class FeatureNeuronSecondary implements FeatureNeuron {

    /*
     * Private helper -------------------------------------------------------
     */

    /**
     * Reports the bias of {@code n} without changing it.
     *
     * @param n
     *            the neuron to read the bias of
     * @return the bias of n
     * @ensures bias = n.bias and n = #n
     */
    private static double bias(FeatureNeuron n) {
        double b = n.replaceBias(0.0);
        n.replaceBias(b);
        return b; // placeholder; replace
    }

    /*
     * Secondary methods ----------------------------------------------------
     *
     * THE PATTERN (used by almost every method below): 1. double b =
     * bias(this); 2. FeatureNeuron temp = this.newInstance(); 3. while
     * (this.numFeatures() > 0) { take one pair out with removeAnyFeature ...
     * use it ... temp.addFeature(key, weight) (new weight in train) } 4.
     * temp.replaceBias(b); (temp starts with bias 0!) 5.
     * this.transferFrom(temp); (puts everything back into this)
     *
     * CONTRACT CHECKS (rubric row 3): - removeAnyFeature requires numFeatures()
     * > 0 -> the while condition checks it - addFeature requires the name is
     * not already in temp -> assert !temp.hasFeature(f.key()) : "..."; -
     * Map.value(key) requires features.hasKey(key) -> assert
     * features.hasKey(f.key()) : "..."; - Also assert YOUR OWN
     * method's @requires at the top (e.g., learningRate > 0, numFeatures() > 0)
     */

    @Override
    public double weightedSum(Map<String, Double> features) {
        assert features != null : "Violation of: features is not null";
        double b = bias(this);
        double sum = b;
        FeatureNeuro temp = this.newInstance();
        while (this.numFeatures() > 0) {
            Map.Pair<String, Double> f = this.removeAnyFeature();
            assert features.hasKey(f.key()) : "Violation of: features has "
                    + "evry feature name of this";
            sum = sum + f.value() * features.value(f.key());
            assert !temp.hasFeature(f.key()) : "Violation of: name is not "
                    + "already a feature of tem";
            temp.addFeature(f.key(), f.value());
        }
        temp.replaceBias(b);
        this.transferFrom(temp);
        return sum;
    }

    @Override
    public double predict(Map<String, Double> features) {
        // TODO: call weightedSum, then return 1.0 / (1.0 + Math.exp(-z))
        return 0.0; // placeholder; replace
    }

    @Override
    public void train(Map<String, Double> features, double label,
            double learningRate) {
        // TODO: assert features != null and learningRate > 0
        // TODO: error = label - predict(features)   (do this FIRST)
        // TODO: THE PATTERN, but add each feature to temp with its NEW
        //       weight: w + learningRate * error * features.value(name)
        // TODO: step 4 is different here: give temp the NEW bias,
        //       b + learningRate * error
    }

    @Override
    public String mostInfluentialFeature() {
        // TODO: assert numFeatures() > 0 (this method's own @requires)
        // TODO: THE PATTERN; track the name with the biggest
        //       Math.abs(weight) (start bestSize at -1.0)
        return ""; // placeholder; replace
    }

    /*
     * Common methods (from Object) -----------------------------------------
     */

    @Override
    public String toString() {
        // TODO: build a String like
        //       {bias=0.5, features={age=0.2, glucose=1.3}}
        // hint: use a StringBuilder and THE PATTERN; use a boolean "first"
        //       so you only put ", " BETWEEN features
        return ""; // placeholder; replace
    }

    @Override
    public boolean equals(Object obj) {
        // TODO, in this order:
        // 1. if obj == this, return true
        // 2. if !(obj instanceof FeatureNeuron), return false
        //    (this also handles obj == null)
        // 3. cast: FeatureNeuron other = (FeatureNeuron) obj;
        // 4. if numFeatures differ, return false
        // 5. if biases differ, return false
        //    (compare doubles with Double.compare(a, b) != 0)
        // 6. copy other's features into a Map1L<String, Double> using
        //    THE PATTERN on other (so other gets restored)
        // 7. THE PATTERN on this: for each pair, check the Map hasKey and
        //    the weights match; remember the result in a boolean
        //    (don't return early in the middle, or this won't be restored!)
        // 8. return that boolean
        return false; // placeholder; replace
    }

    @Override
    public int hashCode() {
        // TODO: equal neurons MUST give equal hash codes.
        // hint: start with Double.hashCode(bias), then for each feature ADD
        //       f.key().hashCode() ^ Double.hashCode(f.value())
        //       (adding means the order features come out doesn't matter)
        // hint: THE PATTERN again, so this gets restored
        return 0; // placeholder; replace
    }

}