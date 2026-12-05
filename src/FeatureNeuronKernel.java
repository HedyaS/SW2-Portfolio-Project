import components.map.Map;
import components.standard.Standard;

/**
 * Kernel interface for {@code FeatureNeuron}: an artificial neuron whose
 * weights are labeled by feature name (e.g., "age", "glucose").
 *
 * * @mathmodel type FeatureNeuronKernel is modeled by (features: a finite set
 * of (name: string, weight: real) pairs where no two pairs have the same name,
 * bias: real)
 *
 * @initially <pre>
 * ():
 *  ensures this = (features: {}, bias: 0)
 * </pre>
 */
public interface FeatureNeuronKernel extends Standard<FeatureNeuron> {

    /**
     * Adds the feature {@code name} with weight {@code w} to this.
     *
     * @param name
     *            the name of the feature to add (e.g. "age")
     * @param w
     *            the starting weight of the feature
     * @updates this
     * @requires name is not already the name of a feature of this
     * @ensures this.features = #this.features with the pair (name, w) added,
     *          and this.bias = #this.bias
     */
    void addFeature(String name, double w);

    /**
     * Reports whether {@code name} is the name of a feature of this.
     *
     * @param name
     *            the feature name to look for
     * @return true if name is a feature of this, false otherwise
     * @ensures hasFeature = (name is the name of a pair in this.features)
     */
    boolean hasFeature(String name);

    /**
     * Removes any one feature from this and reports it as a (name, weight)
     * pair.
     *
     * @return the feature that was removed
     * @updates this
     * @requires numFeatures() > 0
     * @ensures removeAnyFeature is a pair in #this.features, and this.features
     *          = #this.features with removeAnyFeature removed, and this.bias =
     *          #this.bias
     */
    Map.Pair<String, Double> removeAnyFeature();

    /**
     * Reports the number of features in this.
     *
     * @return the number of features
     * @ensures numFeatures = the number of pairs in this.features
     */
    int numFeatures();

    /**
     * Replaces the bias of this with {@code b} and reports the old bias.
     *
     * @param b
     *            the new bias
     * @return the old bias
     * @updates this
     * @ensures this.bias = b, and this.features = #this.features, and
     *          replaceBias = #this.bias
     */
    double replaceBias(double b);

}