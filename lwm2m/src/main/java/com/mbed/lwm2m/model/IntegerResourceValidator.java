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

import java.util.HashSet;
import java.util.Set;

class IntegerResourceValidator {

    private static class IntegerValidator implements ResourceValidator {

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

    private static class IntegerRangeValidator extends IntegerValidator {

        private int rangeMin;

        private int rangeMax;

        public IntegerRangeValidator(String range) {
            int index = range.indexOf('-');
            try {
                rangeMin = Integer.parseInt(range.substring(0, index));
            } catch (NumberFormatException exception) {
                rangeMin = Integer.MIN_VALUE;
            }
            try {
                rangeMax = Integer.parseInt(range.substring(index + 1));
            } catch (NumberFormatException exception) {
                rangeMax = Integer.MAX_VALUE;
            }
        }

        @Override
        public boolean isValid(int value) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    private static class IntegerOptionsValidator extends IntegerValidator {

        private final Set<Integer> options = new HashSet<>();

        public IntegerOptionsValidator(String range) {
            for (String option : range.split(",")) {
                try {
                    options.add(Integer.parseInt(option));
                } catch (NumberFormatException exception) {
                    // Skip non-integer values
                }
            }
        }

        @Override
        public boolean isValid(int value) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    static ResourceValidator createResourceValidator(String range) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
