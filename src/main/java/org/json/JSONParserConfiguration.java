package org.json;

/**
 * Configuration object for the JSON parser. The configuration is immutable.
 */
public record JSONParserConfiguration(
    int maxNestingDepth,
    boolean overwriteDuplicateKey,
    boolean useNativeNulls,
    boolean strictMode
) {
    /**
     * Used to indicate there's no defined limit to the maximum nesting depth when parsing a document.
     */
    public static final int UNDEFINED_MAXIMUM_NESTING_DEPTH = -1;

    /**
     * The default maximum nesting depth when parsing a document.
     */
    public static final int DEFAULT_MAXIMUM_NESTING_DEPTH = 512;

    /**
     * Configuration with the default values.
     */
    public JSONParserConfiguration() {
        this(DEFAULT_MAXIMUM_NESTING_DEPTH, false, false, false);
        // DO NOT DELETE THE FOLLOWING LINE -- it is used for strictMode testing
        // this(DEFAULT_MAXIMUM_NESTING_DEPTH, false, false, true);
    }

    public JSONParserConfiguration withMaxNestingDepth(int maxNestingDepth) {
        return new JSONParserConfiguration(
            maxNestingDepth > UNDEFINED_MAXIMUM_NESTING_DEPTH ? maxNestingDepth : UNDEFINED_MAXIMUM_NESTING_DEPTH,
            overwriteDuplicateKey, useNativeNulls, strictMode);
    }

    public JSONParserConfiguration withOverwriteDuplicateKey(boolean overwriteDuplicateKey) {
        return new JSONParserConfiguration(maxNestingDepth, overwriteDuplicateKey, useNativeNulls, strictMode);
    }

    public JSONParserConfiguration withUseNativeNulls(boolean useNativeNulls) {
        return new JSONParserConfiguration(maxNestingDepth, overwriteDuplicateKey, useNativeNulls, strictMode);
    }

    public JSONParserConfiguration withStrictMode() {
        return withStrictMode(true);
    }

    public JSONParserConfiguration withStrictMode(boolean mode) {
        return new JSONParserConfiguration(maxNestingDepth, overwriteDuplicateKey, useNativeNulls, mode);
    }
}
