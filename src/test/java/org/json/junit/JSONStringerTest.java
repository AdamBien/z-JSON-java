package org.json.junit;

/*
Public Domain.
*/

import static org.junit.Assert.*;

import java.math.BigDecimal;
import java.util.*;

import org.json.*;
import org.junit.Test;

import com.jayway.jsonpath.*;


/**
 * Tests for JSON-Java JSONWriter.create() (formerly JSONStringer) and JSONWriter.
 */
public class JSONStringerTest {

    /**
     * Object with a null key.
     * Expects an IllegalArgumentException.
     */
    @Test
    public void nullKeyException() {
        JSONWriter jsonWriter = JSONWriter.create();
        jsonWriter.object();
        try {
            jsonWriter.key(null);
            assertTrue("Expected an exception", false);
        } catch (IllegalArgumentException e) {
            assertTrue("Expected an exception message",
                    "Null key.".
                    equals(e.getMessage()));
        }
    }

    /**
     * Add a key with no object.
     * Expects an IllegalStateException.
     */
    @Test
    public void outOfSequenceException() {
        JSONWriter jsonWriter = JSONWriter.create();
        try {
            jsonWriter.key("hi");
            assertTrue("Expected an exception", false);
        } catch (IllegalStateException e) {
            assertTrue("Expected an exception message",
                    "Misplaced key.".
                    equals(e.getMessage()));
        }
    }

    /**
     * Missplace an array.
     * Expects an IllegalStateException.
     */
    @Test
    public void missplacedArrayException() {
        JSONWriter jsonWriter = JSONWriter.create();
        jsonWriter.object().endObject();
        try {
            jsonWriter.array();
            assertTrue("Expected an exception", false);
        } catch (IllegalStateException e) {
            assertTrue("Expected an exception message",
                    "Misplaced array.".
                    equals(e.getMessage()));
        }
    }

    /**
     * Missplace an endArray.
     * Expects an IllegalStateException.
     */
    @Test
    public void missplacedEndArrayException() {
        JSONWriter jsonWriter = JSONWriter.create();
        jsonWriter.object();
        try {
            jsonWriter.endArray();
            assertTrue("Expected an exception", false);
        } catch (IllegalStateException e) {
            assertTrue("Expected an exception message",
                    "Misplaced endArray.".
                    equals(e.getMessage()));
        }
    }

    /**
     * Missplace an endObject.
     * Expects an IllegalStateException.
     */
    @Test
    public void missplacedEndObjectException() {
        JSONWriter jsonWriter = JSONWriter.create();
        jsonWriter.array();
        try {
            jsonWriter.endObject();
            assertTrue("Expected an exception", false);
        } catch (IllegalStateException e) {
            assertTrue("Expected an exception message",
                    "Misplaced endObject.".
                    equals(e.getMessage()));
        }
    }

    /**
     * Missplace an object.
     * Expects an IllegalStateException.
     */
    @Test
    public void missplacedObjectException() {
        JSONWriter jsonWriter = JSONWriter.create();
        jsonWriter.object().endObject();
        try {
            jsonWriter.object();
            assertTrue("Expected an exception", false);
        } catch (IllegalStateException e) {
            assertTrue("Expected an exception message",
                    "Misplaced object.".
                    equals(e.getMessage()));
        }
    }

    /**
     * Exceeds implementation max nesting depth.
     * Expects an IllegalStateException.
     */
    @Test
    public void exceedNestDepthException() {
        try {
            JSONWriter s = JSONWriter.create();
            s.object().
            key("k").object().key("k").object().key("k").object().key("k").object().key("k").object().
            key("k").object().key("k").object().key("k").object().key("k").object().key("k").object().
            key("k").object().key("k").object().key("k").object().key("k").object().key("k").object().
            key("k").object().key("k").object().key("k").object().key("k").object().key("k").object().
            key("k").object().key("k").object().key("k").object().key("k").object().key("k").object().
            key("k").object().key("k").object().key("k").object().key("k").object().key("k").object().
            key("k").object().key("k").object().key("k").object().key("k").object().key("k").object().
            key("k").object().key("k").object().key("k").object().key("k").object().key("k").object().
            key("k").object().key("k").object().key("k").object().key("k").object().key("k").object().
            key("k").object().key("k").object().key("k").object().key("k").object().key("k").object().
            key("k").object().key("k").object().key("k").object().key("k").object().key("k").object().
            key("k").object().key("k").object().key("k").object().key("k").object().key("k").object().
            key("k").object().key("k").object().key("k").object().key("k").object().key("k").object().
            key("k").object().key("k").object().key("k").object().key("k").object().key("k").object().
            key("k").object().key("k").object().key("k").object().key("k").object().key("k").object().
            key("k").object().key("k").object().key("k").object().key("k").object().key("k").object().
            key("k").object().key("k").object().key("k").object().key("k").object().key("k").object().
            key("k").object().key("k").object().key("k").object().key("k").object().key("k").object().
            key("k").object().key("k").object().key("k").object().key("k").object().key("k").object().
            key("k").object().key("k").object().key("k").object().key("k").object().key("k").object().
            key("k").object().key("k").object().key("k").object().key("k").object().key("k").object().
            key("k").object().key("k").object().key("k").object().key("k").object().key("k").object().
            key("k").object().key("k").object().key("k").object().key("k").object().key("k").object().
            key("k").object().key("k").object().key("k").object().key("k").object().key("k").object().
            key("k").object().key("k").object().key("k").object().key("k").object().key("k").object().
            key("k").object().key("k").object().key("k").object().key("k").object().key("k").object().
            key("k").object().key("k").object().key("k").object().key("k").object().key("k").object().
            key("k").object().key("k").object().key("k").object().key("k").object().key("k").object().
            key("k").object().key("k").object().key("k").object().key("k").object().key("k").object().
            key("k").object().key("k").object().key("k").object().key("k").object().key("k").object().
            key("k").object().key("k").object().key("k").object().key("k").object().key("k").object().
            key("k").object().key("k").object().key("k").object().key("k").object().key("k").object().
            key("k").object().key("k").object().key("k").object().key("k").object().key("k").object().
            key("k").object().key("k").object().key("k").object().key("k").object().key("k").object().
            key("k").object().key("k").object().key("k").object().key("k").object().key("k").object().
            key("k").object().key("k").object().key("k").object().key("k").object().key("k").object().
            key("k").object().key("k").object().key("k").object().key("k").object().key("k").object().
            key("k").object().key("k").object().key("k").object().key("k").object().key("k").object();
            s.key("k").object().key("k").object().key("k").object().key("k").object().key("k").object().
            key("k").object().key("k").object().key("k").object().key("k").object().key("k").object().
            key("k").object().key("k").object().key("k").object().key("k").object().key("k").object().
            key("k").object().key("k").object().key("k").object().key("k").object().key("k").object().
            key("k").object().key("k").object().key("k").object().key("k").object().key("k").object().
            key("k").object().key("k").object().key("k").object().key("k").object().key("k").object().
            key("k").object().key("k").object().key("k").object().key("k").object().key("k").object().
            key("k").object().key("k").object().key("k").object().key("k").object().key("k").object().
            key("k").object().key("k").object().key("k").object().key("k").object().key("k").object().
            key("k").object().key("k").object().key("k").object().key("k").object().key("k").object().
            key("k").object().key("k").object().key("k").object().key("k").object().key("k").object().
            key("k").object().key("k").object().key("k").object().key("k").object().key("k").object().
            key("k").object().key("k").object().key("k").object().key("k").object().key("k").object().
            key("k").object().key("k").object().key("k").object().key("k").object().key("k").object().
            key("k").object().key("k").object().key("k").object().key("k").object().key("k").object().
            key("k").object().key("k").object().key("k").object().key("k").object().key("k").object().
            key("k").object().key("k").object().key("k").object().key("k").object().key("k").object().
            key("k").object().key("k").object().key("k").object().key("k").object().key("k").object().
            key("k").object().key("k").object().key("k").object().key("k").object().key("k").object().
            key("k").object().key("k").object().key("k").object().key("k").object().key("k").object().
            key("k").object().key("k").object().key("k").object().key("k").object().key("k").object().
            key("k").object().key("k").object().key("k").object().key("k").object().key("k").object().
            key("k").object().key("k").object().key("k").object().key("k").object().key("k").object().
            key("k").object().key("k").object().key("k").object().key("k").object().key("k").object().
            key("k").object().key("k").object().key("k").object().key("k").object().key("k").object().
            key("k").object().key("k").object().key("k").object().key("k").object().key("k").object().
            key("k").object().key("k").object().key("k").object().key("k").object().key("k").object().
            key("k").object().key("k").object().key("k").object().key("k").object().key("k").object().
            key("k").object().key("k").object().key("k").object().key("k").object().key("k").object().
            key("k").object().key("k").object().key("k").object().key("k").object().key("k").object().
            key("k").object().key("k").object().key("k").object().key("k").object().key("k").object().
            key("k").object().key("k").object().key("k").object().key("k").object().key("k").object().
            key("k").object().key("k").object().key("k").object().key("k").object().key("k").object().
            key("k").object().key("k").object().key("k").object().key("k").object().key("k").object().
            key("k").object().key("k").object().key("k").object().key("k").object().key("k").object().
            key("k").object().key("k").object().key("k").object().key("k").object().key("k").object().
            key("k").object().key("k").object().key("k").object().key("k").object().key("k").object().
            key("k").object().key("k").object().key("k").object().key("k").object().key("k").object().
            key("k").object().key("k").object().key("k").object().key("k").object().key("k").object().
            key("k").object().key("k").object().key("k").object().key("k").object().key("k").object();
            fail("Expected an exception message");
        } catch (IllegalStateException e) {
            assertTrue("Expected an exception message",
                    "Nesting too deep.".
                    equals(e.getMessage()));
        }
    }

    /**
     * Build a JSON doc using JSONWriter API calls,
     * then convert to JSONObject
     */
    @Test
    public void simpleObjectString() {
        JSONWriter jsonWriter = JSONWriter.create();
        jsonWriter.object();
        jsonWriter.key("trueValue").value(true);
        jsonWriter.key("falseValue").value(false);
        jsonWriter.key("nullValue").value(null);
        jsonWriter.key("stringValue").value("hello world!");
        jsonWriter.key("complexStringValue").value("h\be\tllo w\u1234orld!");
        jsonWriter.key("intValue").value(42);
        jsonWriter.key("doubleValue").value(-23.45e67);
        jsonWriter.endObject();
        String str = jsonWriter.toString();
        JSONObject jsonObject = new JSONObject(str);

        // validate JSON content
        Object doc = Configuration.defaultConfiguration().jsonProvider().parse(jsonObject.toString());
        assertTrue("expected 7 top level items", ((Map<?,?>)(JsonPath.read(doc, "$"))).size() == 7);
        assertTrue("expected true", Boolean.TRUE.equals(jsonObject.get("trueValue")));
        assertTrue("expected false", Boolean.FALSE.equals(jsonObject.get("falseValue")));
        assertTrue("expected null", JSONObject.NULL.equals(jsonObject.get("nullValue")));
        assertTrue("expected hello world!", "hello world!".equals(jsonObject.get("stringValue")));
        assertTrue("expected h\be\tllo w\u1234orld!", "h\be\tllo w\u1234orld!".equals(jsonObject.get("complexStringValue")));
        assertTrue("expected 42", Integer.valueOf(42).equals(jsonObject.get("intValue")));
        assertTrue("expected -23.45e67", BigDecimal.valueOf(-23.45e67).equals(jsonObject.get("doubleValue")));
    }

    /**
     * Build a JSON doc using JSONWriter API calls,
     * then convert to JSONArray
     */
    @Test
    public void simpleArrayString() {
        JSONWriter jsonWriter = JSONWriter.create();
        jsonWriter.array();
        jsonWriter.value(true);
        jsonWriter.value(false);
        jsonWriter.value(null);
        jsonWriter.value("hello world!");
        jsonWriter.value(42);
        jsonWriter.value(-23.45e67);
        jsonWriter.endArray();
        String str = jsonWriter.toString();
        JSONArray jsonArray = new JSONArray(str);

        // validate JSON content
        Object doc = Configuration.defaultConfiguration().jsonProvider().parse(jsonArray.toString());
        assertTrue("expected 6 top level items", ((List<?>)(JsonPath.read(doc, "$"))).size() == 6);
        assertTrue("expected true", Boolean.TRUE.equals(jsonArray.get(0)));
        assertTrue("expected false", Boolean.FALSE.equals(jsonArray.get(1)));
        assertTrue("expected null", JSONObject.NULL.equals(jsonArray.get(2)));
        assertTrue("expected hello world!", "hello world!".equals(jsonArray.get(3)));
        assertTrue("expected 42", Integer.valueOf(42).equals(jsonArray.get(4)));
        assertTrue("expected -23.45e67", BigDecimal.valueOf(-23.45e67).equals(jsonArray.get(5)));
    }

    /**
     * Build a nested JSON doc using JSONWriter API calls, then convert to
     * JSONObject. Will create a long cascade of output by reusing the
     * returned values..
     */
    @Test
    public void complexObjectString() {
        JSONWriter jsonWriter = JSONWriter.create();
        jsonWriter.object().
            key("trueValue").value(true).
            key("falseValue").value(false).
            key("nullValue").value(null).
            key("stringValue").value("hello world!").
            key("object2").object().
            key("k1").value("v1").
            key("k2").value("v2").
            key("k3").value("v3").
            key("array1").array().
            value(1).
            value(2).
            object().
            key("k4").value("v4").
            key("k5").value("v5").
            key("k6").value("v6").
            key("array2").array().
            value(5).
            value(6).
            value(7).
            value(8).
            endArray().
            endObject().
            value(3).
            value(4).
            endArray().
            endObject().
            key("complexStringValue").value("h\be\tllo w\u1234orld!").
            key("intValue").value(42).
            key("doubleValue").value(-23.45e67).
            endObject();
        String str = jsonWriter.toString();
        JSONObject jsonObject = new JSONObject(str);

        // validate JSON content
        Object doc = Configuration.defaultConfiguration().jsonProvider().parse(jsonObject.toString());
        assertTrue("expected 8 top level items", ((Map<?,?>)(JsonPath.read(doc, "$"))).size() == 8);
        assertTrue("expected 4 object2 items", ((Map<?,?>)(JsonPath.read(doc, "$.object2"))).size() == 4);
        assertTrue("expected 5 array1 items", ((List<?>)(JsonPath.read(doc, "$.object2.array1"))).size() == 5);
        assertTrue("expected 4 array[2] items", ((Map<?,?>)(JsonPath.read(doc, "$.object2.array1[2]"))).size() == 4);
        assertTrue("expected 4 array1[2].array2 items", ((List<?>)(JsonPath.read(doc, "$.object2.array1[2].array2"))).size() == 4);
        assertTrue("expected true", Boolean.TRUE.equals(jsonObject.get("trueValue")));
        assertTrue("expected false", Boolean.FALSE.equals(jsonObject.get("falseValue")));
        assertTrue("expected null", JSONObject.NULL.equals(jsonObject.get("nullValue")));
        assertTrue("expected hello world!", "hello world!".equals(jsonObject.get("stringValue")));
        assertTrue("expected 42", Integer.valueOf(42).equals(jsonObject.get("intValue")));
        assertTrue("expected -23.45e67", BigDecimal.valueOf(-23.45e67).equals(jsonObject.get("doubleValue")));
        assertTrue("expected h\be\tllo w\u1234orld!", "h\be\tllo w\u1234orld!".equals(jsonObject.get("complexStringValue")));
        assertTrue("expected v1", "v1".equals(jsonObject.getJSONObject("object2").get("k1")));
        assertTrue("expected v2", "v2".equals(jsonObject.getJSONObject("object2").get("k2")));
        assertTrue("expected v3", "v3".equals(jsonObject.getJSONObject("object2").get("k3")));
        assertTrue("expected 1", Integer.valueOf(1).equals(jsonObject.getJSONObject("object2").getJSONArray("array1").get(0)));
        assertTrue("expected 2", Integer.valueOf(2).equals(jsonObject.getJSONObject("object2").getJSONArray("array1").get(1)));
        assertTrue("expected v4", "v4".equals(jsonObject.getJSONObject("object2").getJSONArray("array1").getJSONObject(2).get("k4")));
        assertTrue("expected v5", "v5".equals(jsonObject.getJSONObject("object2").getJSONArray("array1").getJSONObject(2).get("k5")));
        assertTrue("expected v6", "v6".equals(jsonObject.getJSONObject("object2").getJSONArray("array1").getJSONObject(2).get("k6")));
        assertTrue("expected 5", Integer.valueOf(5).equals(jsonObject.getJSONObject("object2").getJSONArray("array1").getJSONObject(2).getJSONArray("array2").get(0)));
        assertTrue("expected 6", Integer.valueOf(6).equals(jsonObject.getJSONObject("object2").getJSONArray("array1").getJSONObject(2).getJSONArray("array2").get(1)));
        assertTrue("expected 7", Integer.valueOf(7).equals(jsonObject.getJSONObject("object2").getJSONArray("array1").getJSONObject(2).getJSONArray("array2").get(2)));
        assertTrue("expected 8", Integer.valueOf(8).equals(jsonObject.getJSONObject("object2").getJSONArray("array1").getJSONObject(2).getJSONArray("array2").get(3)));
        assertTrue("expected 3", Integer.valueOf(3).equals(jsonObject.getJSONObject("object2").getJSONArray("array1").get(3)));
        assertTrue("expected 4", Integer.valueOf(4).equals(jsonObject.getJSONObject("object2").getJSONArray("array1").get(4)));
    }

}
