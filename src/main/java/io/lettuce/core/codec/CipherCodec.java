package io.lettuce.core.codec;

import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.security.GeneralSecurityException;
import javax.crypto.Cipher;
import io.lettuce.core.internal.LettuceAssert;
import io.netty.buffer.ByteBuf;

/**
 * A crypto {@link RedisCodec} that that allows transparent encryption/decryption of values. This codec uses {@link Cipher}
 * instances provided by {@link CipherSupplier} to process encryption and decryption.
 * <p/>
 * This codec supports various encryption keys by encoding the key name and used key version in the value that is stored in
 * Redis. The message format for encryption is:
 *
 * <pre class="code">
 *     $&lt;key name&gt;+&lt;key version&gt;$&lt;cipher text&gt;
 * </pre>
 *
 * Each value is prefixed with the key message that is enclosed with dollar ({@code $}) signs and using the plus sign
 * ({@code +}) to denote the key version. Decryption decodes the key name and requests a {@link Cipher} from
 * {@link CipherSupplier} to decrypt values with an appropriate key/{@link Cipher}.
 * <p/>
 * This {@link RedisCodec codec} does not provide re-wrapping or key rotation features.
 *
 * @author Mark Paluch
 * @since 5.2
 * @see CipherSupplier
 * @see KeyDescriptor
 */
public abstract class CipherCodec {

    private CipherCodec() {
    }

    @SuppressWarnings({ "rawtypes", "unchecked" })
    public static <K, V> RedisCodec<K, V> forValues(RedisCodec<K, V> delegate, CipherSupplier encrypt, CipherSupplier decrypt) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @SuppressWarnings("unchecked")
    private static class CipherCodecWrapper implements RedisCodec<Object, Object>, ToByteBufEncoder<Object, Object> {

        private RedisCodec<Object, Object> delegate;

        private CipherSupplier encrypt;

        private CipherSupplier decrypt;

        CipherCodecWrapper(RedisCodec<Object, Object> delegate, CipherSupplier encrypt, CipherSupplier decrypt) {
            this.delegate = delegate;
            this.encrypt = encrypt;
            this.decrypt = decrypt;
        }

        @Override
        public Object decodeKey(ByteBuffer bytes) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public Object decodeValue(ByteBuffer bytes) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public void encodeKey(Object key, ByteBuf target) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public void encodeValue(Object value, ByteBuf target) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public int estimateSize(Object keyOrValue) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public ByteBuffer encodeKey(Object key) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public ByteBuffer encodeValue(Object value) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        private void doWithCipher(Cipher cipher, ByteBuf serialized, ByteBuf target) throws GeneralSecurityException {
            ByteBuffer intermediate = ByteBuffer.allocate(cipher.getOutputSize(serialized.readableBytes()));
            ByteBuffer buffer = serialized.nioBuffer();
            cipher.update(buffer, intermediate);
            cipher.doFinal(buffer, intermediate);
            intermediate.flip();
            target.writeBytes(intermediate);
            serialized.readerIndex(serialized.writerIndex());
        }

        private ByteBuffer doWithCipher(Cipher cipher, ByteBuffer source) throws GeneralSecurityException {
            byte[] encrypted = new byte[source.remaining()];
            source.get(encrypted);
            byte[] update = cipher.update(encrypted);
            byte[] finalBytes = cipher.doFinal();
            ByteBuffer buffer = ByteBuffer.allocate(update.length + finalBytes.length);
            buffer.put(update).put(finalBytes).flip();
            return buffer;
        }
    }

    /**
     * Represents a supplier of {@link Cipher}. Requires to return a new {@link Cipher} instance as ciphers are one-time use
     * only.
     */
    @FunctionalInterface
    public interface CipherSupplier {

        /**
         * Creates a new {@link Cipher}.
         *
         * @return a new {@link Cipher}.
         * @throws GeneralSecurityException
         * @param keyDescriptor the key to use for the returned {@link Cipher}.
         */
        Cipher get(KeyDescriptor keyDescriptor) throws GeneralSecurityException;

        default KeyDescriptor encryptionKey() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    /**
     * Descriptor to determine which crypto key to use. Allows versioning and usage of named keys. Key names must not contain
     * dollar {@code $} or plus {@code +} characters as these characters are used within the message format to encode key name
     * and key version.
     */
    public static class KeyDescriptor {

        private static final KeyDescriptor UNNAMED = new KeyDescriptor("".getBytes(StandardCharsets.US_ASCII), 0);

        private final byte[] name;

        private final int version;

        private KeyDescriptor(byte[] name, int version) {
            for (byte b : name) {
                if (b == '+' || b == '$') {
                    throw new IllegalArgumentException(String.format("Key name %s must not contain plus (+) or dollar ($) characters", new String(name)));
                }
            }
            this.name = name;
            this.version = version;
        }

        public static KeyDescriptor unnamed() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public static KeyDescriptor create(String name) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public static KeyDescriptor create(String name, int version) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public static KeyDescriptor create(String name, int version, Charset charset) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        static KeyDescriptor from(ByteBuffer bytes) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public int getVersion() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public String getName() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public String getName(Charset charset) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        void writeTo(ByteBuf target) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        void writeTo(ByteBuffer target) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
}
