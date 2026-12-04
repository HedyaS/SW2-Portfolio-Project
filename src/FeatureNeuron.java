import components.map.Map;

/**
 * Enhanced interface for {@code FeatureNeuron}: adds prediction, training, and
 * interpretability on top of {@code FeatureNeuronKernel}. A client would be
 * able to compute the neuron's output for an example, train the neuron on
 * labeled examples, and ask which feature has the most influence on its
 * predictions.
 */
public interface FeatureNeuron extends FeatureNeuronKernel {

    /**
     * A default step size for {@code train}.
     */
    double DEFAULT_LEARNING_RATE = 0.1;

    /**
     * Reports the weighted sum of the given feature values: each feature's
     * weight times its value, all added together, plus the bias.
     *
     * @param features
     *            maps each feature name to its value for one example (e.g., one
     *            patient)
     * @return the weighted sum
     * @requires the names in features are exactly the names of the features of
     *           this
     * @ensures weightedSum = this.bias + the sum, over every (name, weight) in
     *          this.features, of weight * features(name).
     */
    double weightedSum(Map<String, Double> features);

    /**
     * Reports this neuron's prediction for the given feature values: the
     * sigmoid of the weighted sum.
     *
     * @param features
     *            maps each feature name to its value for one example
     * @return a value between 0 and 1; closer to 1 means more likely to be in
     *         the positive class (high risk)
     * @requires the names in features are exactly the names of the features of
     *           this
     * @ensures predict = 1/(1+ e^(-weightedSum(features)))
     */
    double predict(Map<String, Double> features);

    /**
     * Performs one step of training: nudges every weight and the bias so the
     * prediction for {@code features} moves closer to {@code label}.
     *
     * @param features
     *            maps each feature name to its value for one example
     * @param label
     *            the correct answer for this example (1 = positive, e.g. high
     *            risk; 0 = negative, e.g., low risk)
     * @param learningRate
     *            how big each nudge is (e.g. 0.5)
     * @updates this
     * @requires the names in features are exactly the names of the features of
     *           this, and learningRate > 0
     * @ensures [let error = label - (the prediction of #this for features)] and
     *          this has the same feature names as #this, and each weight w in
     *          #this becomes w + learningRate * error * features(name), and
     *          this.bias = #this.bias + learningRate * error
     */
    void train(Map<String, Double> features, double label, double learningRate);

    /**
     * Reports the name of the feature with the largest weight in size (ignoring
     * the sign).
     *
     * @return the name of the most influential feature
     * @requires numFeatures() > 0
     * @ensures mostInfluentialFeature is the name of a feature of this, and the
     *          absolute value of its weight is greater than or equal to the
     *          absolute value of every other weight in this
     */
    String mostInfluentialFeature();

}