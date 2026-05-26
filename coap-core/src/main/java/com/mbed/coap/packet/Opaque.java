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
package com.mbed.coap.packet;

import com.mbed.coap.CoapConstants;
import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.nio.charset.StandardCharsets;
import java.util.Arrays;

public final class Opaque {

    private final static String HEX_DIGIT_STRING = "0123456789abcdef";

    private final static char[] HEX_DIGITS = HEX_DIGIT_STRING.toCharArray();

    private final byte[] data;

    public static final Opaque EMPTY = new Opaque(new byte[0]);

    public Opaque(byte[] data) {
        this.data = data;
    }

    public static Opaque of(byte... data) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Opaque ofBytes(int... unsignedBytes) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Opaque of(String text) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Opaque variableUInt(long num) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Opaque decodeHex(String hex) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static int hexIndex(char ch) {
        int index = HEX_DIGIT_STRING.indexOf(ch);
        if (index < 0) {
            throw new IllegalArgumentException("Illegal hex character");
        }
        return index;
    }

    public static Opaque read(InputStream inputStream, int len) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int size() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void writeTo(OutputStream outputStream) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String toString() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String toHex() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String toHex(int maxLen) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    String toHexShort(final int maxLen) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private String encodeToHex(final int len) {
        final char[] retVal = new char[len * 2];
        int k = 0;
        for (int i = 0; i < len; i++) {
            retVal[k++] = HEX_DIGITS[(data[i] & 0xf0) >>> 4];
            retVal[k++] = HEX_DIGITS[data[i] & 0x0f];
        }
        return new String(retVal);
    }

    public long toLong() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int toInt() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String toUtf8String() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isEmpty() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean nonEmpty() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Opaque concat(Opaque other) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Opaque slice(int indexFrom, int len) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Opaque fragment(int num, int fragmentLen, int maxNumOfFragments) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Opaque fragment(int num, int fragmentLen) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public byte[] getBytes() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean equals(Object o) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public int hashCode() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
