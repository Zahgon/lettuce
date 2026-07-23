/*
 * Copyright 2011-Present, Redis Ltd. and Contributors
 * All rights reserved.
 *
 * Licensed under the MIT License.
 *
 * This file contains contributions from third-party contributors
 * licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *      https://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */
package io.lettuce.core;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.net.URL;
import java.security.GeneralSecurityException;
import java.security.KeyStore;
import java.security.KeyStoreException;
import java.security.NoSuchAlgorithmException;
import java.security.cert.CertificateException;
import java.time.Duration;
import java.util.Arrays;
import java.util.function.Consumer;
import java.util.function.Supplier;
import javax.net.ssl.KeyManagerFactory;
import javax.net.ssl.SSLParameters;
import javax.net.ssl.TrustManagerFactory;
import io.lettuce.core.internal.LettuceAssert;
import io.lettuce.core.internal.LettuceStrings;
import io.netty.handler.ssl.OpenSsl;
import io.netty.handler.ssl.SslContextBuilder;
import io.netty.handler.ssl.SslProvider;

/**
 * Options to configure SSL options for the connections kept to Redis servers.
 *
 * @author Mark Paluch
 * @author Amin Mohtashami
 * @author Felipe Ruiz
 * @since 4.3
 */
public class SslOptions {

    public static final SslProvider DEFAULT_SSL_PROVIDER = SslProvider.JDK;

    private final String keyStoreType;

    private final SslProvider sslProvider;

    private final URL keystore;

    private final char[] keystorePassword;

    private final URL truststore;

    private final char[] truststorePassword;

    private final String[] protocols;

    private final String[] cipherSuites;

    private final Consumer<SslContextBuilder> sslContextBuilderCustomizer;

    private final Supplier<SSLParameters> sslParametersSupplier;

    private final KeystoreAction keymanager;

    private final KeystoreAction trustmanager;

    private final Duration handshakeTimeout;

    protected SslOptions(Builder builder) {
        this.keyStoreType = builder.keyStoreType;
        this.sslProvider = builder.sslProvider;
        this.handshakeTimeout = builder.sslHandshakeTimeout;
        this.keystore = builder.keystore;
        this.keystorePassword = builder.keystorePassword;
        this.truststore = builder.truststore;
        this.truststorePassword = builder.truststorePassword;
        this.protocols = builder.protocols;
        this.cipherSuites = builder.cipherSuites;
        this.sslContextBuilderCustomizer = builder.sslContextBuilderCustomizer;
        this.sslParametersSupplier = builder.sslParametersSupplier;
        this.keymanager = builder.keymanager;
        this.trustmanager = builder.trustmanager;
    }

    protected SslOptions(SslOptions original) {
        this.keyStoreType = original.keyStoreType;
        this.sslProvider = original.getSslProvider();
        this.handshakeTimeout = original.handshakeTimeout;
        this.keystore = original.keystore;
        this.keystorePassword = original.keystorePassword;
        this.truststore = original.getTruststore();
        this.truststorePassword = original.getTruststorePassword();
        this.protocols = original.protocols;
        this.cipherSuites = original.cipherSuites;
        this.sslContextBuilderCustomizer = original.sslContextBuilderCustomizer;
        this.sslParametersSupplier = original.sslParametersSupplier;
        this.keymanager = original.keymanager;
        this.trustmanager = original.trustmanager;
    }

    public static SslOptions copyOf(SslOptions options) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static SslOptions.Builder builder() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static SslOptions create() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Builder for {@link SslOptions}.
     */
    public static class Builder {

        private SslProvider sslProvider = DEFAULT_SSL_PROVIDER;

        private String keyStoreType;

        private URL keystore;

        private char[] keystorePassword = new char[0];

        private URL truststore;

        private char[] truststorePassword = new char[0];

        private String[] protocols = null;

        private String[] cipherSuites = null;

        private Consumer<SslContextBuilder> sslContextBuilderCustomizer = contextBuilder -> {
        };

        private Supplier<SSLParameters> sslParametersSupplier = SSLParameters::new;

        private KeystoreAction keymanager = KeystoreAction.NO_OP;

        private KeystoreAction trustmanager = KeystoreAction.NO_OP;

        private Duration sslHandshakeTimeout = Duration.ofSeconds(10);

        private Builder() {
        }

        public Builder cipherSuites(String... cipherSuites) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder jdkSslProvider() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder openSslProvider() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        private Builder sslProvider(SslProvider sslProvider) {
            if (sslProvider == SslProvider.OPENSSL) {
                if (!OpenSsl.isAvailable()) {
                    throw new IllegalStateException("OpenSSL SSL Provider is not available");
                }
            }
            this.sslProvider = sslProvider;
            return this;
        }

        public Builder handshakeTimeout(Duration timeout) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder keyStoreType(String keyStoreType) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder keystore(File keystore) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder keystore(File keystore, char[] keystorePassword) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder keystore(URL keystore) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder keystore(URL keystore, char[] keystorePassword) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder keyManager(File keyCertChainFile, File keyFile, char[] keyPassword) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder keyManager(Resource keyCertChain, Resource key, char[] keyPassword) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder keyManager(KeyManagerFactory keyManagerFactory) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder keystore(Resource resource, char[] keystorePassword) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder protocols(String... protocols) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder truststore(File truststore) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder truststore(File truststore, String truststorePassword) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder truststore(URL truststore) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder truststore(URL truststore, String truststorePassword) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder trustManager(File certCollection) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder trustManager(Resource certCollection) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder trustManager(TrustManagerFactory trustManagerFactory) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder truststore(Resource resource, char[] truststorePassword) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder sslContext(Consumer<SslContextBuilder> contextBuilderCustomizer) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder sslParameters(Supplier<SSLParameters> sslParametersSupplier) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public SslOptions build() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    public SslContextBuilder createSslContextBuilder() throws IOException, GeneralSecurityException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public SSLParameters createSSLParameters() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public SslOptions.Builder mutate() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * @return the configured {@link SslProvider}.
     */
    @Deprecated
    public SslProvider getSslProvider() {
        return sslProvider;
    }

    /**
     * @return the keystore {@link URL}.
     * @deprecated since 5.3, {@link javax.net.ssl.KeyManager} is configured via {@link #createSslContextBuilder()}.
     */
    @Deprecated
    public URL getKeystore() {
        return keystore;
    }

    public String[] getProtocols() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String[] getCipherSuites() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Duration getHandshakeTimeout() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * @return the password for the keystore. May be empty.
     * @deprecated since 5.3, {@link javax.net.ssl.KeyManager} is configured via {@link #createSslContextBuilder()}.
     */
    @Deprecated
    public char[] getKeystorePassword() {
        return Arrays.copyOf(keystorePassword, keystorePassword.length);
    }

    /**
     * @return the truststore {@link URL}.
     * @deprecated since 5.3, {@link javax.net.ssl.TrustManager} is configured via {@link #createSslContextBuilder()}.
     */
    @Deprecated
    public URL getTruststore() {
        return truststore;
    }

    /**
     * @return the password for the truststore. May be empty.
     * @deprecated since 5.3, {@link javax.net.ssl.TrustManager} is configured via {@link #createSslContextBuilder()}.
     */
    @Deprecated
    public char[] getTruststorePassword() {
        return Arrays.copyOf(truststorePassword, truststorePassword.length);
    }

    private static KeyManagerFactory createKeyManagerFactory(InputStream inputStream, char[] storePassword, String keyStoreType) throws GeneralSecurityException, IOException {
        KeyStore keyStore = getKeyStore(inputStream, storePassword, keyStoreType);
        KeyManagerFactory keyManagerFactory = KeyManagerFactory.getInstance(TrustManagerFactory.getDefaultAlgorithm());
        keyManagerFactory.init(keyStore, storePassword == null ? new char[0] : storePassword);
        return keyManagerFactory;
    }

    private static KeyStore getKeyStore(InputStream inputStream, char[] storePassword, String keyStoreType) throws KeyStoreException, IOException, NoSuchAlgorithmException, CertificateException {
        KeyStore keyStore = KeyStore.getInstance(LettuceStrings.isEmpty(keyStoreType) ? KeyStore.getDefaultType() : keyStoreType);
        try {
            keyStore.load(inputStream, storePassword);
        } finally {
            inputStream.close();
        }
        return keyStore;
    }

    private static TrustManagerFactory createTrustManagerFactory(InputStream inputStream, char[] storePassword, String keystoreType) throws GeneralSecurityException, IOException {
        KeyStore trustStore = getKeyStore(inputStream, storePassword, keystoreType);
        TrustManagerFactory trustManagerFactory = TrustManagerFactory.getInstance(TrustManagerFactory.getDefaultAlgorithm());
        trustManagerFactory.init(trustStore);
        return trustManagerFactory;
    }

    private static char[] getPassword(String truststorePassword) {
        return LettuceStrings.isNotEmpty(truststorePassword) ? truststorePassword.toCharArray() : null;
    }

    private static char[] getPassword(char[] chars) {
        return chars != null ? Arrays.copyOf(chars, chars.length) : null;
    }

    @FunctionalInterface
    interface KeystoreAction {

        static KeystoreAction NO_OP = (builder, keyStoreType) -> {
        };

        void accept(SslContextBuilder sslContextBuilder, String keyStoreType) throws IOException, GeneralSecurityException;
    }

    /**
     * Supplier for a {@link InputStream} representing a resource. The resulting {@link InputStream} must be closed by the
     * calling code.
     *
     * @since 5.3
     */
    @FunctionalInterface
    public interface Resource {

        static Resource from(URL url) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        static Resource from(File file) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        /**
         * Obtains the {@link InputStream}.
         *
         * @return the {@link InputStream}.
         * @throws IOException
         */
        InputStream get() throws IOException;
    }
}
