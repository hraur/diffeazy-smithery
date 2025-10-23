# diffeazy-smithery
DiffEazy is a Java differential privacy library focused on stream processing. The current repository (diffeazy-smithery) contains proof-of-concepts, ideas and experiments related with designing the first stable version of DiffEazy library.

If you think that this library makes any sense, don't hesitate to drop a line.

# Directions
- The DP stream wrapper provided should cover Java Streams, Apache Flink, Kafka, etc.
- The library should offer an extensive list of pre-processing and aggregations capabilities in an expressive way.
- The DP Budget should be tracked in an auditable manner.

# TODO
1. Pre-processing functions: binning, drop nulls, imputation, sampling, windowing, key by.
2. min(), max(), mean(), variance() statistics for numerical streams.
3. Research on estimations for pre-processing capabilities (e.g. clip by percentiles, normalize).
4. Should add validators for streams? k-Anonymity, l-Diversity, t-Closeness tests.
5. ...
