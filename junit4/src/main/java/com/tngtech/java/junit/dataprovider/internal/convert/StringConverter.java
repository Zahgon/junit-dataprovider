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
package com.tngtech.java.junit.dataprovider.internal.convert;

import java.lang.annotation.Annotation;
import com.tngtech.java.junit.dataprovider.DataProvider;
import com.tngtech.junit.dataprovider.convert.ConverterContext;
import com.tngtech.junit.dataprovider.format.DataProviderTestNameFormatter;
import edu.umd.cs.findbugs.annotations.SuppressFBWarnings;

@SuppressFBWarnings(value = "NM_SAME_SIMPLE_NAME_AS_SUPERCLASS", justification = "for backwards compatibility and easier migration to core")
public class StringConverter extends com.tngtech.junit.dataprovider.convert.StringConverter {

    protected static final Object OBJECT_NO_CONVERSION = com.tngtech.junit.dataprovider.convert.StringConverter.OBJECT_NO_CONVERSION;

    /**
     * Converts the given {@code data} to its corresponding arguments using the given {@code parameterTypes} and other
     * provided information.
     *
     * @param data regex-separated {@link String} of parameters for test method
     * @param isVarargs determines whether test method has a varargs parameter
     * @param parameterTypes target types of parameters to which corresponding values in regex-separated {@code data}
     *            should be converted
     * @param dataProvider containing settings which should be used to convert given {@code data}
     * @param rowIdx index of current {@code data} (row) for better error messages
     * @return split, trimmed and converted {@code Object[]} of supplied regex-separated {@code data}
     * @throws IllegalArgumentException iif count of split data and parameter types does not match or argument cannot be
     *             converted to required type
     */
    public Object[] convert(String data, boolean isVarargs, Class<?>[] parameterTypes, DataProvider dataProvider, int rowIdx) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    protected String[] splitBy(String data, String regex) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    protected void checkArgumentsAndParameterCount(int argCount, int paramCount, boolean isVarargs, int rowIdx) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    protected Object customConvertValue(String str, Class<?> targetType, ConverterContext context) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * This method purely exists as potential extension point by overriding it.
     *
     * @param str value to be converted
     * @param targetType target type into which value should be converted
     * @param dataProvider containing settings which should be used to convert given {@code data}
     * @return to target type converted {@link String} or {@link #OBJECT_NO_CONVERSION} if no conversion was applied.
     *         Later will imply that normal conversions try to apply.
     */
    protected Object customConvertValue(String str, Class<?> targetType, DataProvider dataProvider) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    protected Object convertPrimaryOrWrapper(String str, Class<?> targetType) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    protected Object convertToLong(String str) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    @SuppressWarnings("rawtypes")
    protected Object convertToEnumValue(String str, Class<Enum> enumType, boolean ignoreEnumCase) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    protected Object tryConvertUsingSingleStringParamConstructor(String str, Class<?> targetType) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private DataProvider createProxyDataProvider(final ConverterContext context) {
        return new DataProvider() {

            @Override
            public Class<? extends Annotation> annotationType() {
                throw new UnsupportedOperationException("STUB: not implemented");
            }

            @Override
            public String[] value() {
                throw new UnsupportedOperationException("STUB: not implemented");
            }

            @Override
            public boolean trimValues() {
                throw new UnsupportedOperationException("STUB: not implemented");
            }

            @Override
            public String splitBy() {
                throw new UnsupportedOperationException("STUB: not implemented");
            }

            @Override
            public boolean ignoreEnumCase() {
                throw new UnsupportedOperationException("STUB: not implemented");
            }

            @Override
            public boolean cache() {
                throw new UnsupportedOperationException("STUB: not implemented");
            }

            @Override
            public String format() {
                throw new UnsupportedOperationException("STUB: not implemented");
            }

            @Override
            public Class<? extends DataProviderTestNameFormatter> formatter() {
                throw new UnsupportedOperationException("STUB: not implemented");
            }

            @Override
            public boolean convertNulls() {
                throw new UnsupportedOperationException("STUB: not implemented");
            }
        };
    }
}
