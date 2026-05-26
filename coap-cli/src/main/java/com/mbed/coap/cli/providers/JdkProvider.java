/*
 * Copyright (C) 2022-2023 java-coap contributors (https://github.com/open-coap/java-coap)
 * Copyright (C) 2011-2021 ARM Limited. All rights reserved.
 * SPDX-License-Identifier: Apache-2.0
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 * http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */
package com.mbed.coap.cli.providers;

import static com.mbed.coap.cli.KeystoreUtils.secret;
import com.mbed.coap.cli.TransportProvider;
import com.mbed.coap.transport.CoapTcpTransport;
import com.mbed.coap.transport.javassl.SSLSocketClientTransport;
import java.net.InetSocketAddress;
import java.security.GeneralSecurityException;
import java.security.KeyStore;
import java.security.cert.X509Certificate;
import java.util.Enumeration;
import javax.net.ssl.KeyManagerFactory;
import javax.net.ssl.SSLContext;
import javax.net.ssl.TrustManagerFactory;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class JdkProvider implements TransportProvider {

    private static final Logger LOGGER = LoggerFactory.getLogger(JdkProvider.class);

    @Override
    public CoapTcpTransport createTCP(InetSocketAddress destAdr, KeyStore ks) throws GeneralSecurityException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected static SSLContext sslContextFromKeystore(KeyStore ks) throws GeneralSecurityException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
