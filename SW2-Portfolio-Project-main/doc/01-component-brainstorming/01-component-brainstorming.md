# Portfolio Part 1: Component Brainstorming

- **Name**: Hedya Sangam
- **Dot Number**: sangam.4
- **Due Date**: 12/9/2026 11:59pm

## Assignment Overview



The overall goal of the portfolio project is to have you design and implement
your own OSU component. There are no limits to what you choose to design and
implement, but your component must fit within the constraints of our software
sequence discipline. In other words, the component must extend from Standard and
must include both a kernel and a secondary interface.

Because this is a daunting project, we will be providing you with a series of
activities to aid in your design decisions. For example, the point of this
assignment is to help you brainstorm a few possible components and get some
feedback. For each of these components, you will need to specify the high-level
design in terms of the software sequence discipline. In other words, you will
describe a component, select a few kernel methods for your component, and select
a few secondary methods to layer on top of your kernel methods.

You are not required to specify contracts at this time. However, you are welcome
to be as detailed as you'd like. More detail means you will be able to get more
detailed feedback, which may help you decide which component to ultimately
implement.

## Assignment Checklist



To be sure you have completed everything on this assignment, we have littered
this document with TODO comments. You can browse all of them in VSCode by
opening the TODOs window from the sidebar. The icon looks like a tree and will
likely have a large number next to it indicating the number of TODOS. You'll
chip away at that number over the course of the semester. However, if you'd
like to remove this number, you can disable it by removing the following
line from the `settings.json` file:

```json
"todo-tree.general.showActivityBarBadge": true,
```

Which is not to be confused with the following setting that adds the counts
to the tree diagram (you may remove this one as well):

```json
"todo-tree.tree.showCountsInTree": true,
```

## Assignment Learning Objectives



Without learning objectives, there really is no clear reason why a particular
assessment or activity exists. Therefore, to be completely transparent, here is
what we're hoping you will learn through this particular aspect of the portfolio
project. Specifically, students should be able to:

1. Integrate their areas of interest in their personal lives and/or careers with
   their knowledge of software design
2. Determine the achievablility of a software design given time constraints
3. Design high-level software components following the software sequence
   discipline

## Assignment Rubric: 10 Points



Again, to be completely transparent, most of the portfolio project, except the
final submission, is designed as a formative assessment. Formative assessments
are meant to provide ongoing feedback in the learning process. Therefore,
the rubric is designed to assess the learning objectives *directly* in a way
that is low stakes—meaning you shouldn't have to worry about the grade. Just
do good work.

| Learning Objective                                                                                        | Subcategory                 | Weight | Missing                                                     | Beginning                                                                              | Developing                                                                                     | Meeting                                                                                 |
| --------------------------------------------------------------------------------------------------------- | --------------------------- | ------ | ----------------------------------------------------------- | -------------------------------------------------------------------------------------- | ---------------------------------------------------------------------------------------------- | --------------------------------------------------------------------------------------- |
| Students should be able to identify their values, interests, and/or goals as they relate to their designs | Metacognitive Memory        | 3      | (0) No attempt to summarize values, interests, and/or goals | (1) A brief description of values, interests, and/or goals is provided but lacks depth | (2) A description of values, interests, and/or goals is provided by are not related to designs | (3) A description of values, interests, and/or goals is provided and relates to designs |
| Students should be able to predict the feasibility of their designs                                       | Metacognitive Understanding | 3      | (0) No attempt to design components that are feasible       | (1) At least one component is feasible                                                 | (2) At least two components are feasible                                                       | (3) All three components are feasible                                                   |
| Students should be able to use the OSU discipline in all three designs                                    | Metacognitive Application   | 4      | (0) No attempt to follow the OSU discipline in designs      | (1) At least one design follows the OSU discipline                                     | (3) At least two designs follow the OSU discipline                                             | (4) All three designs follow the OSU discipline                                         |

Below is further rationale/explanation for the rubric items above:

1. Each design must align with your personal values and long-term
   goals. Because the goal of this project is to help your build out a
   portfolio, you really ought to care about what you're designing. We'll give
   you a chance to share your personal values, interests, and long-term goals
   below.
2. Each design must be achievable over the course of a single
   semester. Don't be afraid to design something very small. There is no shame
   in keeping it simple.
3. Each design must fit within the software sequence discipline. In
   other words, your design should expect to inherit from Standard, and it
   should contain both kernel and secondary methods. Also, null and aliasing
   must be avoided, when possible. The methods themselves must also be in
   justifiable locations, such as kernel or secondary.

## Pre-Assignment

> Before you jump in, we want you to take a moment to share your interests
> below. Use this space to talk about your career goals as well as your personal
> hobbies. These will help you clarify your values before you start
> brainstorming. Plus it helps us get to know you better! Feel free to share
> images in this section.

Answer:
  I am really interesting in working within the itersection of computer science and healthcare. Spesifically, i would like to work with LLMs ad AI as well. I have some experience reaserching the model STATE and i have tried to start my own projects before, but i never really saw them through. I am glad this assisngmed gives me the fredom to make my own project and also counts as a grade as it gived me motivation to finish a project of my own. I am currently iteresested in reaserch, I was recently introducd to bacteriophages on a previous class, and I am really interested by them, so I would like to somehow work iwth them in the future. But for now, I am trying to start some basic/introductory biology/health related projects.

## Assignment


As previously stated, you are tasked with brainstorming 3 possible components.
To aid you in this process, we have provided [some example components][example-components]
that may help you in your brainstorming. All of these components were made at
some point by one of your peers, so you should feel confident that you can
accomplish any of them.



There is no requirement that you use any of the components listed above.
If you want to model something else, go for it! Very common early object
projects usually attempt to model real-world systems like banks, cars,
etc. Make of this whatever seems interesting to you, and keep in mind that
you're just brainstorming right now. You do not have to commit to anything.

**Note**: Sometimes students will already know what they want to design
and will feel forced to make one-off designs for components they'll never
build. If that's you, you may submit three different designs for the same
component (rather than three different components). This will strengthen your
final design because you'll have an opportunity to think about different ways of
organizing the API. As an example, later in the course, you will see a tree
component that doesn't work by accessing the children through aliases but rather
by assembling and disassembling the tree. You will also see a variety of
list-like components that have different ways of manipulating the data. Think
about different ways you might allow a client to manipulate your component.

### Example Component



To help you brainstorm a few components, we've provided an example below of a
component you already know well: NaturalNumber. We highly recommend that you
mirror the formatting as close as possible in your designs. By following this
format, we can be more confident that your designs will be possible.

- Example Component: `NaturalNumber`
  - **Description**:
    - The purpose of this component is to model a non-negative
      integer. Our intent with this design was to keep a simple kernel that
      provides the minimum functionality needed to represent a natural number.
      Then, we provide more complex mathematical operations in the secondary
      interface.
  - **Kernel Methods**:
    - `void multiplyBy10(int k)`: multiplies `this` by 10 and adds `k`
    - `int divideBy10()`: divides `this` by 10 and reports the remainder
    - `boolean isZero()`: reports whether `this` is zero
  - **Secondary Methods**:
    - `void add(NaturalNumber n)`: adds `n` to `this`
    - `void subtract(NaturalNumber n)`: subtracts `n` from `this`
    - `void multiply(NaturalNumber n)`: multiplies `this` by `n`
    - `NaturalNumber divide(NaturalNumber n)`: divides `this` by `n`, returning
      the remainder
    - ...
  - **Additional Considerations** (*note*: "I don't know" is an acceptable
    answer for each of the following questions):
    - Would this component be mutable? Answer and explain:
      - Yes, basically all OSU components have to be mutable as long as they
        inherit from Standard. `clear`, `newInstance`, and `transferFrom` all
        mutate `this`.
    - Would this component rely on any internal classes (e.g., `Map.Pair`)?
      Answer and explain:
      - No. All methods work with integers or other NaturalNumbers.
    - Would this component need any enums or constants (e.g.,
      `Program.Instruction`)? Answer and explain:
      - Yes. NaturalNumber is base 10, and we track that in a constant called
          `RADIX`.
    - Can you implement your secondary methods using your kernel methods?
      Answer, explain, and give at least one example:
      - Yes. The kernel methods `multiplyBy10` and `divideBy10` can be used to
        manipulate our natural number as needed. For example, to implement
        `increment`, we can trim the last digit off with `divideBy10`, add 1 to
        it, verify that the digit hasn't overflown, and multiply the digit back.
        If the digit overflows, we reset it to zero and recursively call
        `increment`.

Keep in mind that the general idea when putting together these layered designs
is to put the minimal implementation in the kernel. In this case, the kernel is
only responsible for manipulating a digit at a time in the number. The secondary
methods use these manipulations to perform more complex operations like
adding two numbers together.

Also, keep in mind that we don't know the underlying implementation. It would be
completely reasonable to create a `NaturalNumber1L` class which layers the
kernel on top of the existing `BigInteger` class in Java. It would also be
reasonable to implement `NaturalNumber2` on top of `String` as seen in
Project 2. Do not worry about your implementations at this time.

On top of everything above, there is no expectation that you have a perfect
design. Part of the goal of this project is to have you actually use your
component once it's implemented to do something interesting. At which point, you
will likely refine your design to make your implementation easier to use.

### Component Designs

> Please use this section to share your designs.

- Component Design #1: Neuron
  - **Description**:
    - The purpous of this component is to model a single artificial neuron on a neural network. Its state is an ordered list of input weights(w) and a bias. Given inputs(x), the neuron computes the weighted sum as z and passes it through an activation function and it can adjust its weights to reduce its error(the training part). The intent of this design is to keep the kernal as small as possible. The kernal only adds/removes inputs and swaps sigle values in and out. All of the actual math should be in the secondary interface.
  - **Kernel Methods**:
    - void addInut(double w)- adds a new input to the end of this withough a weight of w, double replaceWeight(int i, double w)- replaces the weight of input i with w and reports the old weight (it reqiers 0<=i< numInputs()),double replaceBias(double b)- replaces the bias of this with b and reports the old bias, int numInputs()- reports the number of iputs/weights of this
  - **Secondary Methods**:
    - double weightedSum(doule[] inputs)- it reports the calculated weighted sum and reqiers inputs.length == numInputs(), double activate(double[] inputs, Activation f)- reports the f(weightedSum(inputs)) which is basically the neurons output, void train(doublt[] inputs, double target, double learnigRate, Activation f)- it does one step of perceptron learning rule and it edits/changed each weight and bias, void randomize(int n)- rests this to n inputs with small random weights and a bias of 0- how a standard neuron would start before training
  - **Additional Considerations** (*note*: "I don't know" is an acceptable
    answer for each of the following questions):
    - Would this component be mutable? Answer and explain:
      - yes- it inherits from standard so clear, new instance, and transferFrom mutate this, the main idea of a neuron is that its weights change while it learns, so addInut, replaceWeight, train, and randomize also all mutate this
    - Would this component rely on any internal classes (e.g., `Map.Pair`)?
      Answer and explain:
      - no, I don't think so, everyweight and bias is a double and the inputs are passed as a double so methods only take and return primitives. So o internal data are handed back to the client so it avoids aliasing
    - Would this component need any enums or constants (e.g.,
      `Program.Instruction`)? Answer and explain:
      - Yes, i thik i might add a constant learning rate, and an enum Neuron.Activation with values STEP, SIGMOID, RELU, and LINEAR would be helpful and let the client shoose the activation function
    - Can you implement your secondary methods using your kernel methods?
      Answer, explain, and give at least one example:
      - yes, replace weight and replaceBias both act as something which can be swaped, so every secodary method could be written with the 4 kernal methods, randomize uses clear and addInput
      example: weightedSum:

      public double weightedSum(double[] inputs){
        double b = this.replaceBiase(0.0);//reads bias by swappig it with 0.0
        this.replaceBias(b);//puts the real bias back
        double sum = b;
        for(int i = 0; i< this.numInputs(); i++){//reads the weight i the same way, swaps it out and the back in
          double w = this.replaceWeight(i, 0.0);
          this.replaceWeight(i,w);
          sum = sum+inputs[i];//adds the inputs contribution
        }
        return sum;
      }




- Component Design #2: FeatureNeuron

  - **Description**:
    - I woul dsay the purpous of this componeent is to model an artificial nwhose weights are lableed by feature name instead of an index. For example a neuron which estimates a patirnts risk would have weights of age, heartrate, glucose, etc. It would also have a bias. The output uses the sigmoid function, so it would always be between 0 and 1 and can be read as a probability(like logistic regression). The advatage of this desig would be that this would be more interpritable- the client would be able to ask which feature has the leargest weight and that is the first step in explainning why a model can made that prediction. The kernal would bhave like a small Map from the names and weights and the secondary methods add the neuro behavior on top.
  - **Kernel Methods**:
    - void addFeature(String name, double w)- adds the feature name with the weight to this and it reqiers name that is not already in this, FeatureNeuron.Feature remove AnyFeature()- would remove and arbitary feature from this and reports it as a name,weigh pair and it would reqier numFeatures()>0. This would let secondary methods love over every feature ithought exposing the actual internal representaion, int numFeatures()- reports the number of features of this, double replaceBias(double b)- replaces the bias with b and reports the old bias
  - **Secondary Methods**:
    - double weightedSum(Map<String,Double> features)- would report sigmoid(weightedSum(features))- a value between 0-1, void train(Map<String,Double> features, double label, doub;e learningRate)- would preform one step of gradien decen for logistic regression, would change each weight by learningRate*(label-predict(features))*value and the bias would change by smth similarish, String mostInfluentialFeature()- reports the ame of the feature with the largest absolute weight, would reqire numFeatures()>0
  - **Additional Considerations** (*note*: "I don't know" is an acceptable
    answer for each of the following questions):
    - Would this component be mutable? Answer and explain:
      - Yes, like components that inherit from Standard, clear, newInstance, and trasferFrom mutate this. Adding features and training also mutate this.
    - Would this component rely on any internal classes (e.g., `Map.Pair`)?
      Answer and explain:


      - Yes, removeAnyFeature needs to return both a name and a weight, so i would add a small immutabe nested class FeatureNeauron.Feature with name() and weight() methods which would be similar to Map.Pair. Since it only holds a String (immutable) ad double returning it would not create aliasing problems.
    - Would this component need any enums or constants (e.g.,
      `Program.Instruction`)? Answer and explain:
      - No, I don't think this would need any enums because the design always uses the sigmoid activation
    - Can you implement your secondary methods using your kernel methods?
      Answer, explain, and give at least one example:
      - Yes, every secondary method uses a similar/same pattern. it would remove each feature with removeAnyFeature, se it, and store it in a remporary neuron, and then transferFrom the temproary neron back into this. train would use this pattern too, but it would add the updates weight to the temporary neuron instead of the old one.

      Example: weightedSum:

      public double weightedSum(Map<String,Double> features){
        double b = this.replaceBias(0.0);//reads bias by swapping with 0.0
        this.replaceBias(b);//puts bias back in after reading
        double sum = b;//sum starts with the bias
        Feature Neuron temp = this.ewInstance();//empty neuron to hold features while looping over this
        while(this.numFeatures() > 0){
          Feature f = this.remove AnyFeature();//takes one (name,weght) pair out
          sum = sum + f.weight()*features.value(f.name());//multiplies weight by matching input value
          temp.addFeature(f.name(), f.weight());//stores it in temp so it isn't lost
        }
        temp.replaceBias(b);//copy the real bias i first (rn its 0)
        this.transferFrom(temp);//move everything back ito this
        return sum;
      }


- Component Design #3: TrainableNeuron
  - **Description**:
    - I would say the purpose of this neuron would be to model and artificial neuro that also rememberes its own activation fuction. Instead of swapping single weightss n and out, the kernal moves the entire weight vector in and out at once, the same idea as the tree componentthat is built by assemblig and dsassembling instead of usig aliases. A secondary method disassembles the neuron nto an OSU Sequence<double> of weights plus a biasworks with them and assembles them back. Because the activation function is part of the state the client does not pass it into every call, and training can use that functions derrivitive. This design would be the closest to how real neuronal network libraries trat a neiron.
  - **Kernel Methods**:
    - void assemble(Sequence<Double> weights, double bias)- it replaces the weights of this with the entries of weights in order and the bias with bias, weights would be cleared and the activation function would be unchanged, double disassemble(Sequence<Double> weights)- would move all the weights of ths into weights and it would reort the bias and leave this with no inputs and a bias of 0 and a\the activation function would be unchaged. Activation replaceActivation(Activaion f)- would replace the activation functio of this with f and report the old one
  - **Secondary Methods**:
    - void addInput(double w) would add a new input to the end of this with a weight f w, double output(Sequence<Double> inputs)- would report a formula where f(w0*x0+ ...+ w(n-1)*x(n-1) + b) where f is the stored activation, it would reqier inputs as one entry per weight, void train(Sequence<Double> inputs, double target, double learingRate)- would preform one step of the delta rule, it would change each weight by a formula and the bias by another formula, void applyWeightDecay(double lambda)- would multiply every weight by(1-lamda) - a simple form of regularization that would help prevent overfitting
  - **Additional Considerations** (*note*: "I don't know" is an acceptable
    answer for each of the following questions):
    - Would this component be mutable? Answer and explain:
      - Yes, it inherits from standard(clear, new instance, transferFrom mutate this) and assemble, disassemble, replaceActivatio and train all change the neuron
    - Would this component rely on any internal classes (e.g., `Map.Pair`)?
      Answer and explain:
      - No, there would not be any new internal classes but it uses the OSU Sequence<Double> component for passing weights and inputs. Because assemble moves/clears the clients sequence ad disassemble fills the clients sequence, the neuron never shares a reference with the client, which avoids aliasing
    - Would this component need any enums or constants (e.g.,
      `Program.Instruction`)? Answer and explain:
      - Yes, an enum TrainableNeuron.Activation with SIGMOID, RELU, and LINEAR- training needs each function's derivitive, so the enum would provide both apply(z) and derivitive(z), and a constant of a dfault leanrning rate of 0.1 would also be useful
    - Can you implement your secondary methods using your kernel methods?
      Answer, explain, and give at least one example:
      - Yes, every secondary methos follows the same patter thwre it disassembles, works with the Sequence, and then assembles.
      Example: addInput-

      public void addInput(double w){
        //pulls thw weights out and remembers the bias
        Sequence<Double> weights = new Sequence1L<>();
        double b = this.disassemble(weights);
        weights.add(weights.length(),w);
        this.assemble(weights,b);
      }

## Post-Assignment

The following sections detail everything that you should do once you've
completed the assignment.

### Changelog

<!-- TODO: create CHANGELOG then delete this comment -->

At the end of every assignment, you should update the
[CHANGELOG.md](../../CHANGELOG.md) file found in the root of the project folder.
Since this is likely the first time you've done this, we would recommend
browsing the existing file. It includes all of the changes made to the portfolio
project template. When you're ready, you should delete this file and start your
own. Here's what I would expect to see at the minimum:

```markdown
# Changelog

All notable changes to this project will be documented in this file.

The format is based on [Keep a Changelog](https://keepachangelog.com/en/1.1.0/),
and this project adheres to [Calendar Versioning](https://calver.org/) of
the following form: YYYY.0M.0D.

## YYYY.MM.DD

### Added

- Designed a <!-- insert name of component 1 here --> component
- Designed a <!-- insert name of component 2 here --> component
- Designed a <!-- insert name of component 3 here --> component
```
2026.12.02
Added interests section
Added component 1 (neuron) design
Added component 1 (FeatureNeuron) design




Here `YYYY.MM.DD` would be the date of your submission, such as 2024.04.21.

You may notice that things are nicely linked in the root CHANGELOG. If you'd
like to accomplish that, you will need to make GitHub releases after each pull
request merge (or at least tag your commits). This is not required.

In the future, the CHANGELOG will be used to document changes in your
designs, so we can gauge your progress. Please keep it updated at each stage
of development.

### Submission

<!-- TODO: read the submission instructions then delete this comment -->

If you have completed the assignment using this template, we recommend that
you convert it to a PDF before submission. If you're not sure how, check out
this [Markdown to PDF guide][markdown-to-pdf-guide]. However, PDFs should be
created for you automatically every time you save, so just double check that
all your work is there before submitting. For future assignments, you will
just be submitting a link to a pull request. This will be the only time
you have to submit any PDFs.

<!-- TODO: upload a PDF of this document and the CHANGELOG to Carmen then delete this comment -->

### Peer Review

<!-- TODO: review the peer review guidelines then delete this comment -->

Following the completion of this assignment, you will be assigned three
students' component brainstorming assignments for review. Your job during the
peer review process is to help your peers flesh out their designs. Specifically,
you should be helping them determine which of their designs would be most
practical to complete this semester. When reviewing your peers' assignments,
please treat them with respect. Note also that we can see your comments, which
could help your case if you're looking to become a grader. Ultimately, we
recommend using the following feedback rubric to ensure that your feedback is
both helpful and respectful (you may want to render the markdown as HTML or a
PDF to read this rubric as a table).

| Criteria of Constructive Feedback | Missing                                                                                                                           | Developing                                                                                                                                                                                                                                | Meeting                                                                                                                                                               |
| --------------------------------- | --------------------------------------------------------------------------------------------------------------------------------- | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- | --------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| Specific                          | All feedback is general (not specific)                                                                                            | Some (but not all) feedback is specific and some examples may be provided.                                                                                                                                                                | All feedback is specific, with examples provided where possible                                                                                                       |
| Actionable                        | None of the feedback provides actionable items or suggestions for improvement                                                     | Some feedback provides suggestions for improvement, while some do not                                                                                                                                                                     | All (or nearly all) feedback is actionable; most criticisms are followed by suggestions for improvement                                                               |
| Prioritized                       | Feedback provides only major or minor concerns, but not both. Major and minar concerns are not labeled or feedback is unorganized | Feedback provides both major and minor concerns, but it is not clear which is which and/or the feedback is not as well organized as it could be                                                                                           | Feedback clearly labels major and minor concerns. Feedback is organized in a way that allows the reader to easily understand which points to prioritize in a revision |
| Balanced                          | Feedback describes either strengths or areas of improvement, but not both                                                         | Feedback describes both strengths and areas for improvement, but it is more heavily weighted towards one or the other, and/or descusses both but does not clearly identify which part of the feedback is a strength/area for improvement  | Feedback provides balanced discussion of the document's strengths and areas for improvement. It is clear which piece of feedback is which                             |
| Tactful                           | Overall tone and language are not appropriate (e.g., not considerate, could be interpreted as personal criticism or attack)       | Overall feedback tone and language are general positive, tactul, and non-threatening, but one or more feedback comments could be interpretted as not tactful and/or feedback leans toward personal criticism, not focused on the document | Feedback tone and language are positive, tactful, and non-threatening. Feedback addesses the document, not the writer                                                 |

### Assignment Feedback

If you'd like to give feedback for this assignment (or any assignment, really),
make use of [this survey][survey]. Your feedback helps make assignments
better for future students.

<!-- TODO: follow the link to share your feedback then delete this comment -->

[example-components]: https://therenegadecoder.com/code/the-never-ending-list-of-small-programming-project-ideas/
[markdown-to-pdf-guide]: https://therenegadecoder.com/blog/how-to-convert-markdown-to-a-pdf-3-quick-solutions/
[survey]: https://forms.gle/dumXHo6A4Enucdkq9
