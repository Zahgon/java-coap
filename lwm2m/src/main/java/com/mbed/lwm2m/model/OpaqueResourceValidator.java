/*
 * Copyright (C) 2022-2023 java-coap contributors (https://github.com/open-coap/java-coap)
 * Copyright (C) 2011-2018 ARM Limited. All rights reserved.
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
package com.mbed.lwm2m.model;

public class OpaqueResourceValidator {

    private static class OpaqueValidator implements ResourceValidator {

        @Override
        public boolean isValid(byte[] value) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public boolean isValid(int value) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public boolean isValid(String value) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    private static class OpaqueLengthValidator extends OpaqueValidator {

        private final int lengthMin;

        private final int lengthMax;

        public OpaqueLengthValidator(String range) {
            String[] length = range.split(",");
            if ("".equals(range)) {
                lengthMin = 0;
                lengthMax = Integer.MAX_VALUE;
            } else if (length.length == 1) {
                lengthMin = lengthMax = Integer.parseInt(length[0]);
            } else if (length.length > 1) {
                lengthMin = Integer.parseInt(length[0]);
                lengthMax = Integer.parseInt(length[1]);
            } else {
                lengthMax = 0;
                lengthMin = 0;
            }
        }

        @Override
        public boolean isValid(byte[] value) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    static ResourceValidator createResourceValidator(String range) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
