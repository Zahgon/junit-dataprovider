/*
 * Copyright 2019 TNG Technology Consulting GmbH
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *     http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */
package com.tngtech.junit.dataprovider.placeholder;

import java.util.Arrays;
import edu.umd.cs.findbugs.annotations.SuppressFBWarnings;

/**
 * This abstract placeholder is able to format arguments of a dataprovider test as comma-separated {@link String}
 * according to the given index or range subscript. Furthermore the following arguments are treated specially:
 * <table>
 * <caption>Special {@link String} treatment</caption>
 * <tr>
 * <th>Argument value</th>
 * <th>target {@link String}</th>
 * </tr>
 * <tr>
 * <td>null</td>
 * <td>&lt;null&gt;</td>
 * </tr>
 * <tr>
 * <td>&quot;&quot; (= empty string)</td>
 * <td>&lt;empty string&gt;</td>
 * </tr>
 * <tr>
 * <td>array (e.g. String[])</td>
 * <td>{@code "[" + formatPattern(array) + "]"}</td>
 * </tr>
 * <tr>
 * <td>other</td>
 * <td>{@link Object#toString()}</td>
 * </tr>
 * </table>
 */
abstract class AbstractArgumentPlaceholder extends BasePlaceholder {

    protected static final class FromAndTo {

        protected final int from;

        protected final int to;

        protected FromAndTo(int from, int to) {
            this.from = from;
            this.to = to;
        }
    }

    /**
     * {@link String} representation of {@code null}
     */
    protected static final String STRING_NULL = "<null>";

    /**
     * {@link String} representation of {@code ""}
     */
    protected static final String STRING_EMPTY = "<empty string>";

    /**
     * {@link String} representation of an non-printable character
     */
    protected static final String STRING_NON_PRINTABLE = "<np>";

    AbstractArgumentPlaceholder(String placeholderRegex) {
        super(placeholderRegex);
    }

    /**
     * @param placeholder containing the subscript
     * @param subscriptStartIndex starting index of first subscript inner digit (to parse part within {@code []})
     * @param argumentCount used to apply the parsed subscript values and derive real {@code from} and {@code to}
     * @return the wrapped {@link FromAndTo} for the subscript contained in given {@code placeholder} starting at given
     *         position {@code subscriptStartIndex} and applied on the given {@code argumentCount}
     */
    FromAndTo calcFromAndToForSubscriptAndArguments(String placeholder, int subscriptStartIndex, int argumentCount) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @SuppressFBWarnings(value = "RCN_REDUNDANT_NULLCHECK_OF_NONNULL_VALUE", justification = "false positive if 'param.toString()' returns 'null'")
    protected String format(Object param) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private String formatPrimitiveArray(Object primitiveArray) {
        Class<?> componentType = primitiveArray.getClass().getComponentType();
        if (boolean.class.equals(componentType)) {
            return Arrays.toString((boolean[]) primitiveArray);
        } else if (byte.class.equals(componentType)) {
            return Arrays.toString((byte[]) primitiveArray);
        } else if (char.class.equals(componentType)) {
            return Arrays.toString((char[]) primitiveArray);
        } else if (short.class.equals(componentType)) {
            return Arrays.toString((short[]) primitiveArray);
        } else if (int.class.equals(componentType)) {
            return Arrays.toString((int[]) primitiveArray);
        } else if (long.class.equals(componentType)) {
            return Arrays.toString((long[]) primitiveArray);
        } else if (float.class.equals(componentType)) {
            return Arrays.toString((float[]) primitiveArray);
        } else if (double.class.equals(componentType)) {
            return Arrays.toString((double[]) primitiveArray);
        }
        throw new IllegalStateException("Called 'formatPrimitiveArray' on non-primitive array");
    }

    private String formatArray(Object[] array) {
        StringBuilder stringBuilder = new StringBuilder();
        for (int i = 0; i < array.length; i++) {
            stringBuilder.append(format(array[i]));
            if (i < array.length - 1) {
                stringBuilder.append(", ");
            }
        }
        return stringBuilder.toString();
    }

    private String replaceNonPrintableChars(String input, String replacement) {
        StringBuilder result = new StringBuilder();
        for (int offset = 0; offset < input.length(); ) {
            int codePoint = input.codePointAt(offset);
            offset += Character.charCount(codePoint);
            // Replace invisible control characters and unused code points
            switch(Character.getType(codePoint)) {
                // \p{Cc}
                case Character.CONTROL:
                // \p{Cf}
                case Character.FORMAT:
                // \p{Co}
                case Character.PRIVATE_USE:
                // \p{Cs}
                case Character.SURROGATE:
                case // \p{Cn}
                Character.UNASSIGNED:
                    result.append(replacement);
                    break;
                default:
                    result.append(Character.toChars(codePoint));
                    break;
            }
        }
        return result.toString();
    }
}
