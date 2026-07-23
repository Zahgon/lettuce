package io.lettuce.core.protocol;

import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.List;
import io.lettuce.core.codec.StringCodec;
import io.lettuce.core.output.CommandOutput;
import io.netty.buffer.ByteBuf;

/**
 * Generic fallback command to collect arbitrary Redis responses in a {@link List} represented as String. Used as buffer when
 * received a Redis response without a command to correlate.
 *
 * @author Mark Paluch
 * @since 4.5
 */
class PristineFallbackCommand implements RedisCommand<String, String, List<String>> {

    private final CommandOutput<String, String, List<String>> output;

    private volatile boolean complete;

    PristineFallbackCommand() {
        this.output = new FallbackOutput();
    }

    @Override
    public CommandOutput<String, String, List<String>> getOutput() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void complete() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void cancel() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public CommandArgs<String, String> getArgs() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean completeExceptionally(Throwable throwable) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ProtocolKeyword getType() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void encode(ByteBuf buf) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean isCancelled() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean isDone() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void setOutput(CommandOutput<String, String, List<String>> output) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static class FallbackOutput extends CommandOutput<String, String, List<String>> {

        FallbackOutput() {
            super(StringCodec.ASCII, new ArrayList<>());
        }

        @Override
        public void set(ByteBuffer bytes) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public void set(long integer) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
}
