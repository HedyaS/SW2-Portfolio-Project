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
        // the sum starts with the bias
        double b = bias(this);
        double sum = b;
        // empty neuron (same type as this) to hold features while looping
        FeatureNeuron temp = this.newInstance();
        // loop condition checks removeAnyfeature's precondition
        while (this.numFeatures() > 0) {
            Map.Pair<String, Double> f = this.removeAnyFeature();
            // check Map.Pair valu's precondition before calling it
            assert features.hasKey(f.key()) : "Violation of: features has "
                    + "evry feature name of this";
            sum = sum + f.value() * features.value(f.key());
            // all names are already unique, so f.key() is never already in temp
            // assert checks assFeature's precodition
            assert !temp.hasFeature(f.key()) : "Violation of: name is not "
                    + "already a feature of tem";
            temp.addFeature(f.key(), f.value());
        }
        // tem bias is 0, so give it real bias ad then restore this
        temp.replaceBias(b);
        this.transferFrom(temp);
        return sum;
    }

    @Override
    public double predict(Map<String, Double> features) {
        assert features != null : "Violation of: features os not null";
        // the sigmoid turns any number into between 0 and 1
        double z = this.weightedSum(features);
        return 1.0 / (1.0 + Math.exp(-z));
    }

    @Override
    public void train(Map<String, Double> features, double label,
            double learningRate) {
        assert features != null : "Violation of: features is not null";
        assert learningRate > 0 : "Violation of: learningRate >0";

        // compute the error first, usig the neuron before any cahnges
        double error = label = this.predict(features);
        double b = bias(this);

        FeatureNeuron temp = this.newInstance();
        while (this.numFeatures() > 0) {
            Map.Pair<String, Double> f = this.removeAnyFeature();
            assert features.hasKey(f.key()) : "Violation of: features has "
                    + "every feature name of this";
            // features with bigger values get a bigger change

            double newWeight = f.value()
                    + learningRate * error * features.value(f.key());
            assert !temp.hasFeature(f.key()) : "Violation of: name is not "
                    + "already a feature of temp";
            temp.addFeature(f.key(), newWeight);
        }
        // the bias is like a weight input whose input is always 1
        temp.replaceBias(b + learningRate * error);
        this.transferFrom(temp);
    }

    @Override
    public String mostInfluentialFeature() {
        assert this.numFeatures() > 0 : "violation of: numFeatures() > 0";
        String bestName = "";
        // -1 so the first feature is always bigger
        double bestSize = -1.0;
        double b = bias(this);
        FeatureNeuron temp = this.newInstance();
        while (this.numFeatures() > 0) {
            Map.Pair<String, Double> f = this.removeAnyFeature();
            // compare by soze, ignoring sign (big negitive matter too)
            if (Math.abs(f.value()) > bestSize) {
                bestSize = Math.abs(f.value());
                bestName = f.key();
            }
            assert !temp.hasFeature(f.key()) : "Violation of: name is not "
                    + "already a feature of temp";
            temp.addFeature(f.key(), f.value());
        }
        temp.replaceBias(b);
        this.transferFrom(temp);
        return bestName;
    }

    /*
     * Common methods (from Object) -----------------------------------------
     */

    @Override
    public String toString() {
        // builds something like : { bias = 0.5, features = {age = 0.2, glucose= 1.3}}
        double b = bias(this);
        StringBuilder sb = new StringBuilder("{bias =" + b + ", features ={");

        FeatureNeuron temp = this.newInstance();
        boolean first = true;
        while (this.numFeatures() > 0) {
            Map.Pair<String, Double> f = this.removeAnyFeature();
            //put a comma between features
            if (!first) {
                sb.append(", ");
            }
            sb.append(f.key()).append("=").append(f.value());
            first = false;
            assert !temp.hasFeature(f.key()) : "Violation of: name is not "
                    + "already a feature of temp";
            temp.addFeature(f.key(), f.value());
        }
        temp.replaceBias(b);
        this.transferFrom(temp);
        sb.append("}}");
        return sb.toString();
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