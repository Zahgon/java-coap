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
package com.mbed.coap.cli;

import java.io.FileInputStream;
import java.security.KeyStore;
import java.security.KeyStoreException;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Enumeration;
import java.util.LinkedList;
import java.util.List;

public class KeystoreUtils {

    private KeystoreUtils() {
    }

    public static char[] secret() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static KeyStore loadKeystore(String keystoreFile) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static String findKeyAlias(KeyStore ks) throws KeyStoreException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static List<X509Certificate> readCAs(KeyStore ks) throws KeyStoreException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
