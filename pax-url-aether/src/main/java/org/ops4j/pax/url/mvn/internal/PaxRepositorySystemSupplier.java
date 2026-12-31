/*
 * Copyright 2023 OPS4J.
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
package org.ops4j.pax.url.mvn.internal;

import java.util.HashMap;

import org.eclipse.aether.impl.LocalRepositoryProvider;
import org.eclipse.aether.internal.impl.DefaultLocalRepositoryProvider;
import org.eclipse.aether.internal.impl.EnhancedLocalRepositoryManagerFactory;
import org.eclipse.aether.spi.localrepo.LocalRepositoryManagerFactory;
import org.eclipse.aether.supplier.RepositorySystemSupplier;

/**
 * Extension of {@link RepositorySystemSupplier} to provide enhanced and Pax URL specific functionality to
 * the Maven Resolver if needed.
 */
public class PaxRepositorySystemSupplier extends RepositorySystemSupplier {

    public PaxRepositorySystemSupplier() {
        super();
    }

    @Override
    protected LocalRepositoryProvider createLocalRepositoryProvider() {
        HashMap<String, LocalRepositoryManagerFactory> localRepositoryProviders = new HashMap<>(2);
        // Pax URL version of enhanced manager factory
        localRepositoryProviders.put(
                EnhancedLocalRepositoryManagerFactory.NAME,
                new PaxLocalRepositoryManagerFactory(
                        getLocalPathComposer(),
                        getTrackingFileManager(),
                        getLocalPathPrefixComposerFactory(),
                        getUpdatePolicyAnalyzer(),
                        getRemoteRepositoryManager(),
                        getRepositoryKeyFunctionFactory()));
        return new DefaultLocalRepositoryProvider(localRepositoryProviders);
    }

}
