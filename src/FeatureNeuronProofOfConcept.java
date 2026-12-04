import components.map.Map;
import components.map.Map1L;

/**
 * Proof of concept for {@code FeatureNeuron}: an artificial neuron whose
 * weights are labeled by feature name (e.g., "age", "glucose").
 *
 * <p>
 * Given a set of feature values, the neuron computes a weighted sum, passes it
 * through the sigmoid function to get a prediction between 0 and 1, and can
 * adjust its weights (train) to make better predictions.
 *
 * @author Hedya Sangam
 */
public class FeatureNeuronProofOfConcept {

    // =====================================================================
    // Representation (fields)
    // =====================================================================

    /**
     * Maps each feature name to its weight.
     */
    private Map<String, Double> weights;

    /**
     * The bias: a weight whose input is always 1.
     */
    private double bias;

    // =====================================================================
    // Constructor
    // =====================================================================

    /**
     * Creates a neuron with no features and a bias of 0.
     *
     * @ensures numFeatures() = 0 and bias = 0
     */
    public FeatureNeuronProofOfConcept() {
        this.weights = new Map1L<>();
        this.bias = 0.0;
    }

    // =====================================================================
    // Kernel methods
    // =====================================================================

    /**
     * Adds the feature {@code name} with weight {@code w} to this neuron.
     *
     * @param name
     *            the name of the feature to add (e.g., "glucose")
     * @param w
     *            the starting weight of the feature
     * @updates this
     * @requires name is not already a feature of this
     * @ensures this has feature name with weight w (plus all old features)
     */
    public void addFeature(String name, double w) {
        this.weights.add(name, w);
    }

    /**
     * Removes any one feature from this neuron and reports it as a (name,
     * weight) pair.
     *
     * @return the feature that was removed
     * @updates this
     * @requires numFeatures() > 0
     * @ensures the returned pair was a feature of #this and is no longer in
     *          this
     */
    public Map.Pair<String, Double> removeAnyFeature() {
        return this.weights.removeAny();
    }

    /**
     * Reports how many features this neuron has.
     *
     * @return the number of features
     * @ensures numFeatures = |this.weights|
     */
    public int numFeatures() {
        return this.weights.size();
    }

    /**
     * Replaces the bias of this neuron with {@code b} and reports the old bias.
     *
     * @param b
     *            the new bias
     * @return the old bias
     * @updates this
     * @ensures bias = b and replaceBias = #bias
     */
    public double replaceBias(double b) {
        double oldBias = this.bias;
        this.bias = b;
        return oldBias;
    }

    // =====================================================================
    // Secondary methods (use ONLY the kernel methods above!)
    // =====================================================================

    /**
     * Reports the weighted sum of the given feature values: each feature's
     * weight times its value, all added together, plus the bias.
     *
     * @param features
     *            maps each feature name to its value for one example (e.g., one
     *            patient)
     * @return the weighted sum
     * @requires features has exactly the same names as the features of this
     * @ensures weightedSum = bias + sum of (weight(name) * features(name)) over
     *          every feature, and this is unchanged
     */
    public double weightedSum(Map<String, Double> features) {
        // reads bias by swapping with 0.0
        double b = this.replaceBias(0.0);
        // puts bias back in after reading
        this.replaceBias(b);
        // sum starts with the bias
        double sum = b;
        // Temporary map to hold features while we take them out of this
        Map<String, Double> temp = new Map1L<>();
        while (this.numFeatures() > 0) {
            // takes one (name,weight) pair out
            Map.Pair<String, Double> f = this.removeAnyFeature();
            // multiplies weight by matching input value
            sum = sum + f.value() * features.value(f.key());
            // stores it in temp so it isn't lost
            temp.add(f.key(), f.value());
        }
        // moves every feature back into this
        this.weights.transferFrom(temp);
        return sum;
    }

    /**
     * Reports the neuron's prediction for the given feature values: the sigmoid
     * of the weighted sum, which is always between 0 and 1.
     *
     * @param features
     *            maps each feature name to its value for one example
     * @return a value in (0, 1); closer to 1 means "more likely high risk"
     * @requires features has exactly the same names as the features of this
     * @ensures predict = 1 / (1 + e^(-weightedSum(features)))
     */
    public double predict(Map<String, Double> features) {
        double z = this.weightedSum(features);
        // the equation basically makes any number something in between 0 ad 1
        return 1.0 / (1.0 + Math.exp(-z));
    }

    /**
     * Performs one step of training: nudges every weight and the bias so the
     * prediction for {@code features} gets closer to {@code label}.
     *
     * @param features
     *            maps each feature name to its value for one example
     * @param label
     *            the correct answer for this example (1 = high risk, 0 = low
     *            risk)
     * @param learningRate
     *            how big each nudge is (e.g., 0.5)
     * @updates this
     * @requires features has exactly the same names as the features of this,
     *           and learningRate > 0
     * @ensures each weight w becomes w + learningRate * (label - predict) *
     *          value, and the bias becomes bias + learningRate * (label -
     *          predict)
     */
    public void train(Map<String, Double> features, double label,
            double learningRate) {
        // find the error first before the weight is changed
        double error = label - this.predict(features);
        // make the temporary map for the updated weights
        Map<String, Double> temp = new Map1L<>();
        while (this.numFeatures() > 0) {
            Map.Pair<String, Double> f = this.removeAnyFeature();
            // features with bigger values get a bigger change
            double newWeight = f.value()
                    + (learningRate * error * features.value(f.key()));
            // put the feature back with the new weight
            temp.add(f.key(), newWeight);
        }
        this.weights.transferFrom(temp);
        // the bias should be like a weight which input is always 1
        double b = this.replaceBias(0.0);
        this.replaceBias(b + learningRate * error);
    }

    /**
     * Reports the name of the feature with the largest absolute weight, i.e.,
     * the feature that has the most influence on the prediction.
     *
     * @return the name of the most influential feature
     * @requires numFeatures() > 0
     * @ensures |weight(mostInfluentialFeature)| is the largest of all
     *          |weight(name)|, and this is unchanged
     */
    public String mostInfluentialFeature() {
        String bestName = "";
        // -1 so the feature is always bigger(abs value of weight is > 0)
        double bestSize = -1.0;

        Map<String, Double> temp = new Map1L<>();
        while (this.numFeatures() > 0) {
            Map.Pair<String, Double> f = this.removeAnyFeature();
            // compare by size and ignore the sign
            // because a big negative weight also counts
            if (Math.abs(f.value()) > bestSize) {
                bestSize = Math.abs(f.value());
                bestName = f.key();
            }
            // put the feature back- unchanged
            temp.add(f.key(), f.value());
        }
        this.weights.transferFrom(temp);
        return bestName;
    }

    // =====================================================================
    // Main: the client view
    // =====================================================================

    /**
     * Builds one patient's feature map from age, heart rate, and glucose
     * values. Each value is already scaled to be between 0 and 1
     *
     * @param age
     *            scaled age
     * @param heartRate
     *            scaled heart rate
     * @param glucose
     *            scaled glucose
     * @return a map of feature names to values
     */
    private static Map<String, Double> makePatient(double age, double heartRate,
            double glucose) {
        Map<String, Double> p = new Map1L<>();
        p.add("age", age);
        p.add("heartRate", heartRate);
        p.add("glucose", glucose);
        return p;
    }

    /**
     * Trains a FeatureNeuron on a small made up patient dataset and shows what
     * it learned. The data is invented for demonstration only, this is not a
     * medical tool.
     *
     * @param args
     *            the command line arguments (not used)
     */
    public static void main(String[] args) {
        final int label = 3;
        // Build the neuron with three health features all starting at 0
        FeatureNeuronProofOfConcept neuron = new FeatureNeuronProofOfConcept();
        neuron.addFeature("age", 0.0);
        neuron.addFeature("heartRate", 0.0);
        neuron.addFeature("glucose", 0.0);
        System.out.println("Neuron created with " + neuron.numFeatures()
                + " features: age, heartRate, glucose");

        // made up patients - [age, heartRate, glucose, label]
        final double[][] data = { { 0.3, 0.4, 0.9, 1 }, { 0.5, 0.5, 0.8, 1 },
                { 0.7, 0.6, 0.85, 1 }, { 0.6, 0.5, 0.2, 0 },
                { 0.2, 0.3, 0.1, 0 }, { 0.8, 0.6, 0.3, 0 } };

        // predictions before training (all the weights are 0)
        System.out.println("\nBefore training: ");
        for (int i = 0; i < data.length; i++) {
            Map<String, Double> p = makePatient(data[i][0], data[i][1],
                    data[i][2]);
            String actual = "low";
            if (data[i][label] == 1) {
                actual = "HIGH";
            }

            System.out.println("  Patient " + (i + 1) + " (actual " + actual
                    + "): predicted risk " + neuron.predict(p));
        }

        // train- show every patient to the neuron many times
        final int epochs = 1000;
        final double learningRate = 0.5;
        for (int e = 0; e < epochs; e++) {
            for (int i = 0; i < data.length; i++) {
                Map<String, Double> p = makePatient(data[i][0], data[i][1],
                        data[i][2]);
                neuron.train(p, data[i][label], learningRate);
            }
        }
        // predictions after training
        System.out.println("\nAfter training(" + epochs + " rounds):");
        for (int i = 0; i < data.length; i++) {
            Map<String, Double> p = makePatient(data[i][0], data[i][1],
                    data[i][2]);
            String actual = "low";
            if (data[i][label] == 1) {
                actual = "HIGH";
            }

            System.out.println("  Patient " + (i + 1) + " (actual " + actual
                    + "): predicted risk " + neuron.predict(p));
        }

        // which feature mattered the most
        System.out.println("\nMost influential feature: "
                + neuron.mostInfluentialFeature());

        // new patient
        final double newAge = 0.4;
        final double newHeartRate = 0.5;
        final double newGlucose = 0.75;
        Map<String, Double> newPatient = makePatient(newAge, newHeartRate,
                newGlucose);
        System.out.printf(
                "%nNew patient (glucose: %.2f): predicted risk %.3f%n",
                newGlucose, neuron.predict(newPatient));

        // note
        System.out.println("\nNote: THIS DATA IS MADE UP FOR DEMONSTRATION."
                + "\nTHIS IS NOT A MEDICAL TOOL.");

    }

}
