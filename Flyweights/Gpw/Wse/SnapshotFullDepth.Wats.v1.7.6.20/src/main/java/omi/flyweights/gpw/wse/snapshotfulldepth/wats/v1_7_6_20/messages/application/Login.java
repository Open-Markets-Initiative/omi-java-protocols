package omi.flyweights.gpw.wse.snapshotfulldepth.wats.v1_7_6_20.messages.application;

import omi.flyweights.gpw.wse.snapshotfulldepth.wats.v1_7_6_20.types.Codec;
import omi.flyweights.gpw.wse.snapshotfulldepth.wats.v1_7_6_20.types.Flyweight;
import omi.flyweights.gpw.wse.snapshotfulldepth.wats.v1_7_6_20.types.Message;
import omi.flyweights.gpw.wse.snapshotfulldepth.wats.v1_7_6_20.types.TextView;

/**
 * Represents the Login message from the SnapshotFullDepth protocol.
 *
 * <p>
 * Login message to the Snapshot service
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class Login extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Login";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 11;

    /**
     * Where {@link #connectionId()} starts, from the message's start.
     */
    public static final int CONNECTION_ID_OFFSET = 0;

    /**
     * Where {@link #token()} starts, from the message's start.
     */
    public static final int TOKEN_OFFSET = 2;

    /**
     * Where {@link #filter()} starts, from the message's start.
     */
    public static final int FILTER_OFFSET = 10;

    private final TextView tokenView = new TextView(8, (byte) ' ', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public Login() {
    }

    @Override
    public String name() {
        return NAME;
    }

    @Override
    public int byteLength() {
        return BYTE_LENGTH;
    }

    /**
     * ID of the connection
     *
     * @return the value
     */
    public int connectionId() {
        return Codec.getShortLE(buffer, offset + CONNECTION_ID_OFFSET) & 0xFFFF;
    }

    /**
     * Client token
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView token() {
        return tokenView.wrap(buffer, offset + TOKEN_OFFSET);
    }

    /**
     * Client token
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long tokenRaw() {
        return Codec.getLongBE(buffer, offset + TOKEN_OFFSET);
    }

    /**
     * Bit flags indicating which message types filtered out in stream
     *
     * @return the whole container; prefer the named bit accessors
     */
    public byte filter() {
        return buffer.getByte(offset + FILTER_OFFSET);
    }

    /**
     * Enable trades
     *
     * @return bit 0 of {@link #filter()}
     */
    public boolean filterTrades() {
        return (filter() & 1L) != 0L;
    }

    /**
     * Enable ref_data
     *
     * @return bit 1 of {@link #filter()}
     */
    public boolean filterRefData() {
        return ((filter() >>> 1) & 1L) != 0L;
    }

    /**
     * Reserved 27 Message Filter
     *
     * @return bits 2 through 7 of {@link #filter()}
     */
    public int filterReserved27MessageFilter() {
        return (int) ((filter() >>> 2) & 0x3FL);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("connectionId=").append(connectionId());
        builder.append(", token=").append(token());
        builder.append(", filter=").append(filter());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
