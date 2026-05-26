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
package com.tngtech.junit.dataprovider;

import static com.tngtech.junit.dataprovider.resolver.DataProviderResolverContext.generateLocations;
import static java.util.Arrays.asList;
import org.junit.jupiter.api.extension.ExtensionContext;
import org.junit.platform.commons.support.ReflectionSupport;
import com.tngtech.junit.dataprovider.convert.ConverterContext;
import com.tngtech.junit.dataprovider.resolver.DataProviderResolverContext;

/**
 * Default implementation for using a dataprovider with an "external" dataprovider providing the test data.
 */
public class UseDataProviderExtension extends UseDataProviderInvocationContextProvider<UseDataProvider, DataProvider> {

    UseDataProviderExtension() {
        super(UseDataProvider.class, DataProvider.class);
    }

    @Override
    protected DataProviderResolverContext getDataProviderResolverContext(ExtensionContext extensionContext, UseDataProvider testAnnotation) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    protected ConverterContext getConverterContext(DataProvider dataProvider) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    protected boolean cacheDataProviderResult(DataProvider dataProviderAnnotation) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    protected DisplayNameContext getDisplayNameContext(DataProvider dataProvider) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
