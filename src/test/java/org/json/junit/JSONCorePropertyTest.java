package org.json.junit;

import com.pholser.junit.quickcheck.Property;
import com.pholser.junit.quickcheck.runner.JUnitQuickcheck;
import org.json.JSONArray;
import org.json.JSONObject;
import org.junit.runner.RunWith;

import java.util.Random;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertTrue;

/**
 * Property-based tests verifying core JSON API preservation after refactoring.
 * Uses junit-quickcheck to validate universal properties across random inputs.
 */
@RunWith(JUnitQuickcheck.class)
public class JSONCorePropertyTest {

    /**
     * Feature: json-core-refactoring, Property 1: JSONObject put/get round-trip
     *
     * For any valid key (non-null String) and any valid JSON value (String, Number,
     * Boolean, JSONObject, JSONArray, or JSONObject.NULL), putting the value into a
     * JSONObject under that key and then retrieving it via get(key) should return
     * an equivalent value.
     *
     * Validates: Requirements 5.1, 5.2
     */
    @Property(trials = 100)
    public void jsonObjectPutGetRoundTrip(String key, int valueSeed) {
        JSONObject obj = new JSONObject();
        Object value = generateJsonValue(valueSeed);

        obj.put(key, value);
        Object retrieved = obj.get(key);

        assertJsonValuesEquivalent(value, retrieved);
    }

    /**
     * Feature: json-core-refactoring, Property 2: JSONArray add/get round-trip
     *
     * For any valid JSON value, appending the value to a JSONArray and then
     * retrieving it via get(length - 1) should return an equivalent value.
     *
     * Validates: Requirements 5.3, 5.4
     */
    @Property(trials = 100)
    public void jsonArrayAddGetRoundTrip(int valueSeed) {
        JSONArray arr = new JSONArray();
        Object value = generateJsonValue(valueSeed);

        arr.put(value);
        Object retrieved = arr.get(arr.length() - 1);

        assertJsonValuesEquivalent(value, retrieved);
    }

    /**
     * Feature: json-core-refactoring, Property 3: JSON serialization round-trip
     *
     * For any JSONObject or JSONArray, serializing it via toString() and then parsing
     * the resulting string back should produce a structure where all keys and values
     * are equivalent to the original.
     *
     * Validates: Requirements 5.5, 5.6
     */
    @Property(trials = 100)
    public void jsonSerializationRoundTrip(long seed) {
        Random rng = new Random(seed);
        boolean useObject = rng.nextBoolean();

        if (useObject) {
            JSONObject original = generateRandomJsonObject(rng, 2);
            String serialized = original.toString();
            JSONObject parsed = new JSONObject(serialized);
            assertEquals(
                "JSONObject round-trip failed for: " + serialized,
                original.toString(), parsed.toString()
            );
        } else {
            JSONArray original = generateRandomJsonArray(rng, 2);
            String serialized = original.toString();
            JSONArray parsed = new JSONArray(serialized);
            assertEquals(
                "JSONArray round-trip failed for: " + serialized,
                original.toString(), parsed.toString()
            );
        }
    }

    // --- Helper methods ---

    /**
     * Generates a valid JSON value based on a seed, cycling through the six
     * JSON value types: String, Integer, Double, Boolean, JSONObject, JSONArray, NULL.
     */
    static Object generateJsonValue(int seed) {
        int type = Math.abs(seed % 7);
        switch (type) {
            case 0: return "string_" + seed;
            case 1: return seed;
            case 2: return (double) seed / 3.0;
            case 3: return seed % 2 == 0;
            case 4:
                JSONObject nested = new JSONObject();
                nested.put("inner", seed);
                return nested;
            case 5:
                JSONArray arr = new JSONArray();
                arr.put(seed);
                return arr;
            case 6: return JSONObject.NULL;
            default: return "fallback";
        }
    }

    /**
     * Generates a simple JSON-compatible value (no nested structures).
     */
    static Object generateSimpleValue(Random rng) {
        int type = rng.nextInt(5);
        switch (type) {
            case 0: return "val_" + rng.nextInt(1000);
            case 1: return rng.nextInt(10000);
            case 2: return rng.nextDouble() * 100;
            case 3: return rng.nextBoolean();
            case 4: return JSONObject.NULL;
            default: return "default";
        }
    }

    /**
     * Generates a random JSONObject with the given maximum nesting depth.
     */
    static JSONObject generateRandomJsonObject(Random rng, int maxDepth) {
        JSONObject obj = new JSONObject();
        int numKeys = 1 + rng.nextInt(4);
        for (int i = 0; i < numKeys; i++) {
            String key = "k" + i;
            if (maxDepth > 0 && rng.nextInt(3) == 0) {
                obj.put(key, generateRandomJsonObject(rng, maxDepth - 1));
            } else if (maxDepth > 0 && rng.nextInt(3) == 0) {
                obj.put(key, generateRandomJsonArray(rng, maxDepth - 1));
            } else {
                obj.put(key, generateSimpleValue(rng));
            }
        }
        return obj;
    }

    /**
     * Generates a random JSONArray with the given maximum nesting depth.
     */
    static JSONArray generateRandomJsonArray(Random rng, int maxDepth) {
        JSONArray arr = new JSONArray();
        int numElements = 1 + rng.nextInt(4);
        for (int i = 0; i < numElements; i++) {
            if (maxDepth > 0 && rng.nextInt(3) == 0) {
                arr.put(generateRandomJsonObject(rng, maxDepth - 1));
            } else if (maxDepth > 0 && rng.nextInt(3) == 0) {
                arr.put(generateRandomJsonArray(rng, maxDepth - 1));
            } else {
                arr.put(generateSimpleValue(rng));
            }
        }
        return arr;
    }

    /**
     * Asserts that two JSON values are equivalent, handling JSONObject and JSONArray
     * comparison via the similar() method.
     */
    static void assertJsonValuesEquivalent(Object expected, Object actual) {
        if (expected instanceof JSONObject && actual instanceof JSONObject) {
            assertEquals(
                "JSONObject values not equal",
                expected.toString(), actual.toString()
            );
        } else if (expected instanceof JSONArray && actual instanceof JSONArray) {
            assertEquals(
                "JSONArray values not equal",
                expected.toString(), actual.toString()
            );
        } else {
            assertEquals(expected, actual);
        }
    }
}
