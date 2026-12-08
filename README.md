# Topics detection

Identify key topics in your texts

## From text to topics

Pass a `TreeMap<Integer, String>` of numbered lines and analysis options to `TopicDetectionFunction.analyze`. [Cowo](https://github.com/seinecle/cowo-function) builds a semantic network. Gephi's Louvain algorithm groups connected terms and the library weights terms by their betweenness centrality within each community.

Read `getTopicsNumberToKeyTerms()` for the community terms, `getLinesAndTheirKeyTopics()` for topic weights by input line ID, and `getGexfOfSemanticNetwork()` for the graph. Use one instance per concurrent job. Pass a `CowoProgress` to `setProgressListener` to receive the underlying text-analysis stages. The nocodefunctions workflow reads these same three outputs.

From the repository root, `mvn clean test` checks two analyses on the same instance, including which input line IDs are returned on the second call.

# License

[MIT License](LICENCE.md).

# Author and attribution

Author: Clement Levallois

If you use "Topics detection" in an academic context, please cite:

Benabdelkrim, M., Levallois, C., Savinien, J., & Robardet, C. (2020). Opening Fields: A Methodological Contribution to the Identification of Heterogeneous Actors in Unbounded Relational Orders. M@ n@ gement, 23(1), 4-18.

# Contact

[Clement Levallois](https://twitter.com/seinecle)
